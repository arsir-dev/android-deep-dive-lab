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


Kompilasi APK debug modul Android untuk eksperimen *runtime* dan *profiling*:

```./gradlew :lab-android-runtime:assembleDebug```


Verifikasi seluruh modul sekaligus:

```./gradlew :lab-kotlin-internals:test :lab-android-runtime:assembleDebug```

## Pola Eksplorasi (6 Langkah)

Setiap topik di `docs/notes/` dibedah menggunakan template `docs/templates/lab-note.md`:

1. **Fundamental** — Masalah inti yang diselesaikan teknologi tersebut.
2. **Internal Mechanism** — Cara kerja di balik layar.
3. **Source Code Exploration** — Penelusuran langsung ke kode sumber AOSP / Kotlin.
4. **Experiment** — Pembuktian lewat *decompile bytecode*, *unit test*, atau *profiling*.
5. **Build from Scratch** — Prototipe implementasi mini sendiri.
6. **Production Impact** — Penerapan nyata pada arsitektur, *debugging*, dan *code review*.

## Referensi Cepat

- Roadmap & Progres: [docs/00-roadmap.md](docs/00-roadmap.md)
- Template Catatan: [docs/templates/lab-note.md](docs/templates/lab-note.md)