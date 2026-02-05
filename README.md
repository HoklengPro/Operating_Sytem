# Multi-Threading Programming Assignment

This repository contains implementations of multi-threading across different platforms and frameworks as part of an Operating Systems/Concurrent Programming course.

## 📁 Files Included

### Source Code Files
1. **`linux_pthreads.c`** - Linux threading using POSIX Threads (Pthreads)
2. **`windows_threads.c`** - Windows threading using Win32 API
3. **`JavaExecutorExample.java`** - Java Executor Framework (SingleThread & CachedThreadPool)
4. **`JavaForkJoinExample.java`** - Java Fork-Join parallelism demonstration

### Documentation
5. **`THREADING_REPORT.md`** - Comprehensive report with analysis and results
6. **`README.md`** - This file

## 🚀 Quick Start

### Linux Pthreads

```bash
# Compile
gcc -pthread linux_pthreads.c -o linux_pthreads

# Run
./linux_pthreads
```

**What it does:** Creates 5 concurrent threads, each performing a task and displaying thread information.

### Windows Threading

```bash
# Compile (using MinGW)
gcc windows_threads.c -o windows_threads.exe

# Run
windows_threads.exe
```

**What it does:** Creates 10 threads that can be visualized in Process Explorer.

**To visualize:**
1. Download Process Explorer from Microsoft Sysinternals
2. Run the executable
3. Open Process Explorer and find the process by PID
4. View the "Threads" tab to see all 10 worker threads

### Java Executor Framework

```bash
# Compile
javac JavaExecutorExample.java

# Run
java JavaExecutorExample
```

**What it demonstrates:**
- **SingleThreadExecutor**: Sequential execution in one thread
- **CachedThreadPool**: Concurrent execution with multiple threads

### Java Fork-Join Framework

```bash
# Compile
javac JavaForkJoinExample.java

# Run
java JavaForkJoinExample
```

**What it demonstrates:**
- **Parallel Array Sum**: Using RecursiveTask with divide-and-conquer
- **Parallel Merge Sort**: Using RecursiveAction for in-place sorting
- **Work-Stealing**: Automatic load balancing across threads

## 📊 What Each Example Demonstrates

| Example | Key Concepts |
|---------|--------------|
| **Linux Pthreads** | Thread creation, joining, data passing, thread IDs |
| **Windows Threads** | Win32 API, Process Explorer visualization, WaitForMultipleObjects |
| **Java Executor** | Thread pools, task submission, managed concurrency |
| **Java Fork-Join** | Divide-and-conquer, work-stealing, recursive parallelism |

## 🔍 Expected Outputs

### Linux Pthreads Output
- Shows 5 threads with unique pthread and Linux TIDs
- Demonstrates concurrent execution with interleaved output
- Returns calculated values from each thread

### Windows Threads Output
- Creates 10 threads with unique Windows TIDs
- Displays process and thread IDs for Process Explorer lookup
- Shows thread completion status and exit codes

### Java Executor Output
- **SingleThreadExecutor**: All tasks run on same thread (pool-1-thread-1)
- **CachedThreadPool**: Creates 10 threads (pool-2-thread-1 through thread-10)
- Clear comparison between sequential and concurrent execution

### Java Fork-Join Output
- Shows fork and join operations with thread names
- Demonstrates divide-and-conquer decomposition
- Displays performance comparison (parallel vs sequential)
- Validates correctness of parallel algorithms

## 📸 Execution Screenshots

### Screenshot 1
![Threading Execution Result 1](screenshot1.png)

### Screenshot 2
![Threading Execution Result 2](screenshot2.png)

### Screenshot 3
![Threading Execution Result 3](screenshot3.png)

## 📋 Requirements

### For Linux Examples
- GCC compiler
- pthread library (usually included)
- Linux OS (or WSL on Windows)

### For Windows Examples
- MinGW or Visual Studio
- Windows OS
- Process Explorer (optional, for visualization)

### For Java Examples
- JDK 8 or higher
- No additional libraries needed (uses standard library)

## 📖 Detailed Report

See **`THREADING_REPORT.md`** for:
- Detailed explanation of each implementation
- Code analysis and key observations
- Comparative analysis across platforms
- Performance characteristics
- Use case recommendations
- References and further reading

## 🎯 Learning Objectives

This assignment covers:

1. ✅ Understanding thread creation and management
2. ✅ Synchronization mechanisms (join, wait)
3. ✅ Data passing between threads
4. ✅ Thread pools and executor services
5. ✅ Fork-join parallelism and work-stealing
6. ✅ Platform-specific threading APIs
7. ✅ Performance analysis and trade-offs

## 🛠️ Troubleshooting

### Linux: "undefined reference to pthread_create"
**Solution:** Make sure to use `-pthread` flag: `gcc -pthread linux_pthreads.c -o linux_pthreads`

### Windows: Missing Process Explorer
**Solution:** Download from https://docs.microsoft.com/en-us/sysinternals/downloads/process-explorer

### Java: "javac not found"
**Solution:** Install JDK and add to PATH, or use full path to javac

### Java: Deprecated API warnings
**Solution:** This is just a warning, the code runs fine. The deprecated APIs are intentionally used for educational purposes.

## 💡 Key Takeaways

1. **Native threads** (Pthreads, Win32) offer low-level control
2. **Java Executors** provide high-level abstraction and management
3. **Fork-Join** excels at divide-and-conquer parallel algorithms
4. **Proper synchronization** is essential for correctness
5. **Different tools** for different use cases

## 📞 Support

If you have questions about the code or report, please refer to:
- Comments in source code files
- THREADING_REPORT.md for detailed explanations
- Official documentation linked in the report

---

**Author:** [Your Name]  
**Date:** February 5, 2026  
**Course:** Operating Systems / Concurrent Programming
