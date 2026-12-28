# [BB.TT] Nama Topik

- **Area:** Nama Bab (contoh: 01. Kotlin Language Internals)
- **Status:** `In Progress` / `Completed`
- **Modul Terkait:** `:lab-kotlin-internals` / `:lab-android-runtime`
- **Tanggal Mulai:** YYYY-MM-DD
- **Target Kedalaman:** Langkah 1–6 (Eksperimen + Build from Scratch)
- **Git Tag Milestone:** `vBB.TT-<slug>`

---

## 1. Fundamental & Hipotesis Awal

- **Masalah inti:** Masalah apa yang sebenarnya ingin diselesaikan teknologi/mekanisme ini?
- **Asumsi sebelum membedah:** Apa yang selama ini saya kira terjadi di balik layar?

## 2. Internal Mechanism

Ringkasan cara kerja internal secara ringkas dan runtut (alur data, struktur memori, *lifecycle*, atau transformasi *compiler*).

## 3. Source Code Exploration

Catatan hasil membaca *source code* asli (AOSP di `cs.android.com`, `JetBrains/kotlin`, atau `Kotlin/kotlinx.coroutines`):

- **File / Class:** `NamaClass.kt` atau `NamaClass.java`
- **Bagian Kunci:** Jelaskan metode/mekanisme krusial yang ditemukan dan kenapa didesain seperti itu.

## 4. Experiment & Bukti

Tautkan kode eksperimen di monorepo (misal: `lab-kotlin-internals/src/test/...`) dan catat hasil observasi nyata.

- **Skenario Uji:** Apa yang dijalankan atau disengaja untuk diamati?
- **Hasil Observasi:** Tempel potongan *decompiled bytecode*, output `javap`, *stacktrace*, angka *benchmark*, atau gambar dari `docs/assets/`.

```
// Cuplikan kode eksperimen atau hasil decompile paling penting
```

- **Koreksi Asumsi:** Apa yang ternyata berbeda dari hipotesis awal di bagian 1?

## 5. Build from Scratch

Catatan saat membangun versi mini dari mekanisme ini sendiri—bagian mana yang paling sulit ditiru dan *edge case* apa yang baru terasa saat membangunnya sendiri.

## 6. Advanced Challenge & Production Impact

- **Advanced Challenge:** Ide eksplorasi lanjutan jika ingin mendalami lebih jauh.
- **Dampak ke Pekerjaan Produksi:** 2–3 poin konkret bagaimana temuan ini mengubah cara saya menulis kode, mendesain arsitektur, atau melakukan *code review* di proyek nyata.

---

## Checklist Penutupan Topik (Definition of Done)

- [ ] Status di `docs/00-roadmap.md` diubah dari `[/]` ke `[x]`
- [ ] Kode spesimen, *unit test*, dan prototipe (*Build from Scratch*) sudah di-`commit` dan `push`
- [ ] Verifikasi lokal `./gradlew :lab-kotlin-internals:test :lab-android-runtime:assembleDebug` hijau (`BUILD SUCCESSFUL`)
- [ ] Catatan 6 langkah terisi lengkap, di-`commit`, dan `push`
- [ ] Workflow GitHub Actions CI pada commit penutup berstatus hijau
- [ ] *Annotated tag* `vBB.TT-<slug>` dibuat pada commit penutup dan di-`push` ke `origin`