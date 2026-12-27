# [01.01] Kotlin Compiler Architecture

- **Area:** 01. Kotlin Language Internals
- **Status:** `Completed`
- **Modul Terkait:** `:lab-kotlin-internals`
- **Tanggal Mulai:** 2026-12-28
- **Target Kedalaman:** Langkah 1–6 (Eksperimen + Build from Scratch)

---

## 1. Fundamental & Hipotesis Awal

- **Masalah inti:** Bahasa Kotlin memiliki banyak fitur tingkat tinggi (*null safety*, *default arguments*, *data class*, *smart cast*, *top-level function*, *coroutines*) yang **tidak ada secara native di JVM maupun platform target lain** (JS, Native, Wasm). Compiler harus menjembatani fitur bahasa modern tersebut ke target eksekusi rendah tanpa menduplikasi logika analisis bahasa di setiap platform.
- **Asumsi sebelum membedah:** Sebelumnya saya mengira compiler Kotlin langsung menerjemahkan file `.kt` ke `.class` secara linear seperti *transpiler* sederhana, dan *null-safety* hanya dicek saat kompilasi tanpa meninggalkan kode tambahan di *bytecode*.

## 2. Internal Mechanism

Arsitektur **Kotlin K2 Compiler** memisahkan proses kompilasi menjadi empat tahap utama dengan **Kotlin IR (Intermediate Representation)** sebagai batas tengah yang netral terhadap platform:

```text
Source (.kt)
  │
  ▼ 1. Lexer & Parser       → Mengubah teks menjadi Syntax Tree (PSI / LightTree). Belum tahu tipe data.
  ▼ 2. Frontend (FIR)       → Name resolution, type inference, smart cast, control-flow, diagnostics.
  ▼ 3. FIR2IR & IR Lowering → Konversi ke IR netral platform, lalu desugaring (default args, data class, suspend).
  ▼ 4. Backend (JVM / ASM)  → Mengubah IR menjadi JVM Bytecode (.class) + menyuntikkan null-safety guard.
```

Pemisahan ini membuat seluruh validasi bahasa cukup ditulis satu kali di **Frontend (FIR)**, sedangkan penyesuaian spesifik target (seperti membungkus *top-level function* ke dalam class `*Kt` di JVM) baru terjadi di fase **IR Lowering** dan **Backend**.

## 3. Source Code Exploration

Rujukan arsitektur pada repositori resmi `JetBrains/kotlin`:

- **File / Direktori:** `compiler/fir/` (khususnya `FirResolvePhase`)
    - **Bagian Kunci:** Resolusi di Frontend dilakukan secara bertahap (dari `RAW_FIR` → `IMPORTS` → `SUPER_TYPES` → `TYPES` → `STATUS` → `BODY_RESOLVE`) agar compiler bisa menyelesaikan *type inference* dan *smart cast* secara cepat dan terstruktur.
- **File / Direktori:** `compiler/ir/ir.tree/` (`IrElement`, `IrFunction`) & `compiler/ir/backend.jvm/` (`JvmIrCodegenFactory`, `DefaultArgumentStubGenerator`, `DataClassMembersGenerator`)
    - **Bagian Kunci:** Fitur seperti *default parameter* dan method bawaan `data class` bukan di-hardcode di Frontend, melainkan disintesis lewat fase *IR Lowering* sebelum memasuki generasi bytecode ASM.

## 4. Experiment & Bukti

- **Kode Spesimen:** `lab-kotlin-internals/src/main/kotlin/dev/lab/kotlin/compiler/CompilerPipelineSpecimen.kt`
- **Verifikasi Otomatis:** `lab-kotlin-internals/src/test/kotlin/dev/lab/kotlin/compiler/CompilerPipelineSpecimenTest.kt`
- **Skenario Uji:**
    1. Mengompilasi `TokenSpecimen` (`data class`), `greet` (*top-level function* dengan *default argument*), dan `measureIfString` (*smart cast*).
    2. Membongkar hasilnya menggunakan **Show Kotlin Bytecode → Decompile** dan `javap -c -p`.
    3. Memverifikasi keberadaan class facade, stub `greet$default`, bitmask parameter, dan method sintetis `data class` lewat JUnit 5 reflection test.

- **Hasil Observasi (Decompiled Java / Bytecode Kunci):**

```java
public final class CompilerPipelineSpecimenKt {
    public static final String greet(@NotNull String name, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return prefix + ", " + name + '!';
    }

    // Disintesis saat IR Lowering: bitmask (var2 & 2) menentukan parameter indeks ke-1 pakai default value
    public static String greet$default(String var0, String var1, int var2, Object var3) {
        if ((var2 & 2) != 0) {
            var1 = "Hello";
        }
        return greet(var0, var1);
    }

    public static final int measureIfString(@NotNull Object input) {
        Intrinsics.checkNotNullParameter(input, "input");
        // Smart cast di Frontend → INSTANCEOF + CHECKCAST di JVM Bytecode
        return input instanceof String ? ((String) input).length() : -1;
    }
}
```

- **Koreksi Asumsi:**
    1. *Null safety* tidak hanya berhenti di Frontend; untuk fungsi publik, JVM Backend tetap menyuntikkan `Intrinsics.checkNotNullParameter` di *runtime* untuk melindungi batas interoperabilitas Java.
    2. *Default argument* tidak menghasilkan banyak overload method seperti `@JvmOverloads`, melainkan satu method sintetis `$default` dengan mekanisme **bitmask** (`int`).

## 5. Build from Scratch

- **Implementasi:** `lab-kotlin-internals/src/main/kotlin/dev/lab/kotlin/compiler/MiniCompilerPipeline.kt`
- **Unit Test:** `lab-kotlin-internals/src/test/kotlin/dev/lab/kotlin/compiler/MiniCompilerPipelineTest.kt`

Membangun prototipe 4 tahap (`lex` → `parse` → `analyze` → `emitBytecode`) untuk mengompilasi `"val total = 10 + 25 + 5"` menjadi urutan instruksi *stack machine* (`IConst`, `IAdd`, `IStore`) memperjelas tanggung jawab tiap lapisan:
- **Lexer** hanya peduli pada karakter dan token valid, tidak tahu apakah urutan token masuk akal.
- **Parser** membentuk pohon struktur (`AstValDecl`, `AstExpr`) tanpa mengetahui tipe data.
- **Frontend/Analyzer** menempelkan semantik dan tipe (`IrValDecl`, `IrExpr`).
- **Backend** tidak lagi memikirkan sintaks sumber, cukup berjalan menelusuri IR (*post-order traversal*) untuk memancarkan instruksi *stack*.

*Edge case* yang langsung terasa saat membangun sendiri: menambahkan prioritas operator (`*` vs `+`), tanda kurung, atau multi-tipe (`Int` + `String`) akan langsung menuntut pembaruan di Parser dan tipe pengecekan di Frontend, sementara Backend tetap relatif terisolasi.

## 6. Advanced Challenge & Production Impact

- **Advanced Challenge:** Memperluas `MiniCompilerPipeline` dengan dukungan operator `*`, tanda kurung, tipe `String`, serta *constant folding* di fase IR Lowering (`10 + 25 + 5` dilipat langsung menjadi `IConst(40)` sebelum masuk Backend).
- **Dampak ke Pekerjaan Produksi:**
    1. **Kesadaran atas DEX Method Count & Binary Compatibility:** Menambahkan *default parameter* atau mengubah `data class` pada *public API* menghasilkan method sintetis (`$default`, `copy$default`, `componentN`). Pada *library* atau modul *core* yang dipakai banyak modul lain, perubahan ini berdampak langsung pada ukuran DEX dan kompatibilitas biner.
    2. **Biaya Tersembunyi Null-Safety Guard:** Pada *hot path* (misalnya kode di dalam loop *rendering* atau *parser* yang dipanggil ribuan kali per detik), setiap parameter non-null di fungsi publik memicu pemanggilan `Intrinsics.checkNotNullParameter`. Memahami hal ini membantu saat membedah *CPU profiling* atau konfigurasi R8 (`-assumenosideeffects`).
    3. **Debugging Lebih Tajam Saat Code Review:** Tidak lagi menebak-nebak perilaku fitur Kotlin di runtime—kini terbiasa langsung memeriksa *decompiled bytecode* dan membedakan apakah sebuah batasan berasal dari *Frontend* (compile-time) atau *JVM Backend* (runtime).