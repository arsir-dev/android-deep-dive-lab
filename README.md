# Android Deep Dive Lab

Laboratorium eksplorasi teknis untuk memahami Android dan Kotlin secara menyeluruh—dari lapisan *compiler*, *runtime* (JVM & ART), *rendering pipeline*, *concurrency*, *build system*, hingga *security*.

Repositori ini bukan kumpulan aplikasi demo, melainkan tempat eksperimen terstruktur untuk membedah mekanisme internal, membuktikannya lewat kode dan *profiling* di Android Studio, serta mendokumentasikan dampaknya terhadap kualitas *engineering* di produksi.

## Struktur Monorepo

```
android-deep-dive-lab/
├── .github/workflows/       # GitHub Actions CI untuk verifikasi otomatis
├── docs/
│   ├── 00-roadmap.md        # Tracker progres 11 area (120 topik) & proyek tantangan
│   ├── templates/           # Template catatan eksperimen 6 langkah
│   ├── notes/               # Catatan hasil bedah per topik (format: BB-TT-slug.md)
│   └── assets/              # Screenshot Profiler, Perfetto, heap dump, diagram
├── lab-kotlin-internals/    # Modul JVM murni (bytecode, compiler, coroutines, JUnit 5)
└── lab-android-runtime/     # Modul Android (ART, memory, rendering, framework, Profiler)
```

## Perintah Verifikasi Utama

Jalankan semua *unit test* di modul JVM murni:

```./gradlew :lab-kotlin-internals:test```


Kompilasi APK debug modul Android:

```./gradlew :lab-android-runtime:assembleDebug```


Verifikasi penuh seluruh modul (identik dengan GitHub Actions CI):

```./gradlew :lab-kotlin-internals:test :lab-android-runtime:assembleDebug```

## Pola Eksplorasi (6 Langkah)

Setiap topik di `docs/notes/` dibedah menggunakan template `docs/templates/lab-note.md`:

1. **Fundamental** — Masalah inti yang diselesaikan teknologi tersebut.
2. **Internal Mechanism** — Cara kerja di balik layar.
3. **Source Code Exploration** — Penelusuran langsung ke kode sumber AOSP / Kotlin.
4. **Experiment** — Pembuktian lewat *decompile bytecode*, `javap`, *unit test*, atau *profiling*.
5. **Build from Scratch** — Prototipe implementasi mini sendiri.
6. **Production Impact** — Penerapan nyata pada arsitektur, *debugging*, dan *code review*.

## Definition of Done (DoD) per Topik

Sebuah topik **belum dianggap selesai** dan dilarang lanjut ke topik berikutnya sebelum seluruh 6 tahap berikut tuntas secara berurutan:

1. **Inisiasi:** Ubah status di `docs/00-roadmap.md` dari `[ ]` menjadi `[/]`, salin `docs/templates/lab-note.md` ke `docs/notes/BB-TT-<slug>.md`, lalu `commit` dan `push`.
2. **Spesimen & Inspeksi:** Buat kode spesimen, jalankan inspeksi nyata (`javap`, *Decompile*, atau Profiler), lalu `commit` dan `push`.
3. **Verifikasi Otomatis:** Tulis *unit test* pembuktian, pastikan `./gradlew` hijau, lalu `commit` dan `push`.
4. **Build from Scratch:** Bangun prototipe mini beserta *unit test*-nya, pastikan `./gradlew` hijau, lalu `commit` dan `push`.
5. **Penutupan Dokumentasi & CI:** Lengkapi catatan 6 langkah beserta checklist penutupannya, ubah status di `docs/00-roadmap.md` menjadi `[x]`, jalankan verifikasi penuh lokal (`./gradlew :lab-kotlin-internals:test :lab-android-runtime:assembleDebug`), `commit` dan `push`, lalu pastikan workflow CI di GitHub Actions hijau.
6. **Kunci Milestone Tag:** Buat *annotated tag* pada commit penutup dan `push` ke `origin`, lalu verifikasi dengan `git tag -l` dan `git ls-remote --tags origin`.

## Konvensi Commit & Git Tag

Seluruh commit wajib memakai **Conventional Commits** (`feat:`, `test:`, `docs:`, `build:`, `refactor:`, `ci:`, `chore:`).

Konvensi *annotated tag* yang berlaku permanen:

- **Fondasi Lab:** `v0.x-<milestone>` (`v0.1-monorepo-setup`, `v0.2-ci-ready`, `v0.3-docs-ready`)
- **Topik Eksplorasi:** `vBB.TT-<slug>` (contoh: `v01.01-kotlin-compiler-architecture`)
- **Proyek Tantangan:** `vBB.challenge-<slug>` (contoh: `v01.challenge-kotlin-bytecode-explorer`)

*Catatan:* Commit pemeliharaan tata kelola repositori (seperti pembaruan `README.md` atau template) tidak diberi tag baru.

## Referensi Cepat

- Roadmap & Progres: [docs/00-roadmap.md](docs/00-roadmap.md)
- Template Catatan: [docs/templates/lab-note.md](docs/templates/lab-note.md)