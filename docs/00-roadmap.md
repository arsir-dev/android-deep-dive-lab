# Deep Android & Kotlin Engineering Roadmap (120 Topik)

Status legend: `[ ]` Belum mulai · `[/]` Sedang dibedah · `[x]` Selesai + terdokumentasi di `docs/notes/`

## Prioritas Utama & Proyek Tantangan

| Prioritas | Area | Proyek Tantangan Utama |
| :--- | :--- | :--- |
| **1** | Kotlin Compiler & Language Engineering | Kotlin Bytecode Explorer |
| **2** | Android Runtime & OS Internals | Android Runtime Inspector |
| **3** | Developer Tooling & Build Engineering | Custom DI Framework & Dependency Graph Plugin |
| **4** | Android Rendering & Graphics | Android Rendering Profiler |
| **5** | Concurrency Internals | Coroutine Visualizer |
| **6** | Reverse Engineering & Mobile Security | Mobile Security Analyzer (Own APK) |

---

## 01. Kotlin Language Internals
- [/] 01.01 Kotlin Compiler Architecture
- [ ] 01.02 Kotlin Frontend Compiler
- [ ] 01.03 Kotlin Intermediate Representation (IR)
- [ ] 01.04 Kotlin Bytecode Generation
- [ ] 01.05 Kotlin Type System Internals
- [ ] 01.06 Type Inference Engine
- [ ] 01.07 Smart Cast Mechanism
- [ ] 01.08 Reified Type Parameters
- [ ] 01.09 Inline Function Internals
- [ ] 01.10 Value Classes
- [ ] 01.11 Delegated Properties Internals
- [ ] 01.12 Extension Function Internals
- **Challenge Proyek:** Kotlin Bytecode Explorer

## 02. Kotlin Compiler & Language Engineering
- [ ] 02.01 Custom Kotlin Compiler Plugin
- [ ] 02.02 Kotlin Symbol Processing (KSP) Internals
- [ ] 02.03 Annotation Processing Internals
- [ ] 02.04 Custom Annotation Processor
- [ ] 02.05 Custom Code Generator
- [ ] 02.06 Kotlin IR Transformation
- [ ] 02.07 Compiler Diagnostics
- [ ] 02.08 Custom Language Inspection
- [ ] 02.09 Kotlin DSL Engineering
- [ ] 02.10 Compiler Plugin Performance
- **Challenge Proyek:** `@AutoFactory` dengan KSP Processor

## 03. Kotlin Runtime & JVM Internals
- [ ] 03.01 JVM Architecture
- [ ] 03.02 Class Loading Mechanism
- [ ] 03.03 Class Loader Hierarchy
- [ ] 03.04 JVM Memory Model
- [ ] 03.05 Garbage Collector Internals
- [ ] 03.06 GC Algorithms (Serial, Parallel, G1, ZGC)
- [ ] 03.07 JIT Compiler
- [ ] 03.08 Escape Analysis
- [ ] 03.09 Object Allocation Optimization
- [ ] 03.10 Java Memory Model (visibility, ordering, happens-before)
- [ ] 03.11 Reflection Internals
- [ ] 03.12 JNI (Java Native Interface)
- **Challenge Proyek:** Benchmark & Comparator Bytecode vs Alokasi Runtime

## 04. Android Runtime & Operating System
- [ ] 04.01 Android Runtime (ART) Internals
- [ ] 04.02 DEX File Format
- [ ] 04.03 DEX Bytecode Analysis
- [ ] 04.04 D8 & R8 Internals
- [ ] 04.05 Android Zygote Process
- [ ] 04.06 Android Application Process Creation
- [ ] 04.07 Binder IPC Mechanism
- [ ] 04.08 Android Service Manager
- [ ] 04.09 Android System Server
- [ ] 04.10 Android Framework Architecture (Framework, Native, HAL, Kernel)
- [ ] 04.11 Android HAL (Hardware Abstraction Layer)
- [ ] 04.12 Android Linux Kernel Interaction
- **Challenge Proyek:** Android Runtime Inspector

## 05. Android Framework Internals
- [ ] 05.01 ActivityTaskManager Internals
- [ ] 05.02 Activity Lifecycle Internals
- [ ] 05.03 WindowManager Internals
- [ ] 05.04 ViewRootImpl Internals
- [ ] 05.05 View Measurement & Layout Engine
- [ ] 05.06 Choreographer Internals
- [ ] 05.07 Input Event Dispatching
- [ ] 05.08 Broadcast Internals
- [ ] 05.09 Service Lifecycle Internals
- [ ] 05.10 ContentProvider IPC
- [ ] 05.11 PackageManager Internals
- [ ] 05.12 Permission Enforcement
- **Challenge Proyek:** Input Event Dispatch Diagnostic App

## 06. Android Rendering & Graphics Engineering
- [ ] 06.01 Android Rendering Pipeline
- [ ] 06.02 Hardware Accelerated Rendering
- [ ] 06.03 Skia Graphics Engine
- [ ] 06.04 OpenGL ES
- [ ] 06.05 Vulkan API
- [ ] 06.06 SurfaceFlinger Internals
- [ ] 06.07 BufferQueue Mechanism
- [ ] 06.08 Frame Pacing
- [ ] 06.09 Jank Detection
- [ ] 06.10 Custom Rendering Engine
- **Challenge Proyek:** Custom Animation Engine & Rendering Profiler

## 07. Memory, Performance & Optimization Engineering
- [ ] 07.01 Memory Allocation Profiling
- [ ] 07.02 Heap Dump Analysis
- [ ] 07.03 Memory Leak Detection Engine
- [ ] 07.04 Reference Types Internals (Strong, Weak, Soft, Phantom)
- [ ] 07.05 Object Pooling
- [ ] 07.06 Startup Optimization Internals
- [ ] 07.07 CPU Profiling
- [ ] 07.08 Battery Consumption Analysis
- [ ] 07.09 Thermal Management
- [ ] 07.10 Android Benchmark Engineering
- [ ] 07.11 Performance Regression Detection
- [ ] 07.12 Low Memory Behavior
- **Challenge Proyek:** Mini Performance Monitoring SDK

## 08. Concurrency & Asynchronous Programming
- [ ] 08.01 Coroutine Internals
- [ ] 08.02 Continuation Passing Style (CPS)
- [ ] 08.03 Coroutine State Machine
- [ ] 08.04 Coroutine Dispatcher Internals
- [ ] 08.05 Structured Concurrency Internals
- [ ] 08.06 Lock-Free Programming
- [ ] 08.07 Atomic Operations
- [ ] 08.08 Thread Scheduling
- [ ] 08.09 Thread Pool Engineering
- [ ] 08.10 Reactive Streams Internals
- [ ] 08.11 Flow Internals
- [ ] 08.12 Race Condition Detection
- **Challenge Proyek:** Mini Coroutine Scheduler & Coroutine Visualizer

## 09. Android Build System & Dependency Injection Internals
- [ ] 09.01 Gradle Build Lifecycle
- [ ] 09.02 Gradle Task Graph
- [ ] 09.03 Gradle Plugin Development
- [ ] 09.04 Gradle Configuration Cache
- [ ] 09.05 Incremental Compilation
- [ ] 09.06 Dependency Resolution Engine
- [ ] 09.07 Dagger Component Generation
- [ ] 09.08 Dagger Binding Graph Internals
- [ ] 09.09 Hilt Aggregated Dependencies
- [ ] 09.10 Custom Dependency Injection Framework
- [ ] 09.11 Dependency Graph Validation
- [ ] 09.12 Build Performance Engineering
- **Challenge Proyek:** Custom DI Framework & Gradle Dependency Graph Plugin

## 10. Android Security & Reverse Engineering
- [ ] 10.01 APK Structure Analysis
- [ ] 10.02 Smali & DEX Reverse Engineering
- [ ] 10.03 Static Application Analysis
- [ ] 10.04 Dynamic Instrumentation (Frida)
- [ ] 10.05 Android App Sandbox
- [ ] 10.06 Keystore Internals
- [ ] 10.07 Android SELinux
- [ ] 10.08 Certificate Pinning Internals
- [ ] 10.09 Cryptographic Implementation Analysis
- [ ] 10.10 Mobile Application Threat Modeling
- **Challenge Proyek:** Mobile Security Analyzer (Own APK)

## 11. Kotlin Multiplatform & Native Engineering
- [ ] 11.01 Kotlin/Native Internals
- [ ] 11.02 Kotlin Multiplatform Memory Model
- [ ] 11.03 Kotlin Native Interoperability
- [ ] 11.04 Kotlin/Native Compiler
- [ ] 11.05 Compose Multiplatform Rendering
- [ ] 11.06 Native Library Development (JNI / Interop)
- **Challenge Proyek:** KMP Cross-Platform Library & Compilation Analysis