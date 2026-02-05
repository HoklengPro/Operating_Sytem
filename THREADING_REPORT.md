# Threading Programming Report
## Multi-Threading Implementation Across Different Platforms

**Course:** Operating Systems / Concurrent Programming  
**Date:** February 5, 2026  
**Submitted by:** [Your Name]

---

## Table of Contents
1. [Introduction](#introduction)
2. [Part 1: Linux Threading with Pthreads](#part-1-linux-threading-with-pthreads)
3. [Part 2: Windows Threading with Win32 API](#part-2-windows-threading-with-win32-api)
4. [Part 3: Java Executor Framework](#part-3-java-executor-framework)
5. [Part 4: Java Fork-Join Parallelism](#part-4-java-fork-join-parallelism)
6. [Comparative Analysis](#comparative-analysis)
7. [Conclusion](#conclusion)
8. [References](#references)

---

## Introduction

This report demonstrates multi-threading implementations across three different platforms and programming paradigms:
- **Linux** using POSIX Threads (Pthreads) in C
- **Windows** using Win32 API in C
- **Java** using Executor Framework and Fork-Join Pool

Multi-threading is a fundamental concept in modern computing that allows programs to execute multiple tasks concurrently, improving performance and resource utilization.

---

## Part 1: Linux Threading with Pthreads

### Overview
POSIX Threads (Pthreads) is the standard threading library for Unix-like systems. It provides a comprehensive API for thread creation, synchronization, and management.

### Implementation Details

**File:** `linux_pthreads.c`

**Key Features:**
- Creates 5 concurrent threads
- Each thread executes an independent task
- Demonstrates thread ID retrieval (both pthread_t and Linux TID)
- Uses `pthread_create()` for thread creation
- Uses `pthread_join()` to wait for thread completion
- Passes data to threads using custom structures
- Returns values from threads

### Code Highlights

```c
// Thread creation
pthread_create(&threads[i], NULL, thread_function, (void*)&thread_data[i]);

// Thread function
void* thread_function(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    // Perform work...
    pthread_exit((void*)result);
}

// Waiting for thread completion
pthread_join(threads[i], &status);
```

### Compilation and Execution

```bash
# Compile with pthread library
gcc -pthread linux_pthreads.c -o linux_pthreads

# Execute
./linux_pthreads
```

### Output Analysis

The program successfully demonstrates:
- **Concurrent execution**: All 5 threads run simultaneously
- **Thread identification**: Each thread has unique pthread_t and Linux TID
- **Data passing**: Thread-specific data is correctly received
- **Synchronization**: Main thread waits for all threads using `pthread_join()`
- **Return values**: Each thread returns a calculated result (thread_id * 100)

### Key Observations

1. **Thread IDs**: Each thread receives a unique identifier that can be used for debugging and tracking
2. **Concurrent output**: Output from different threads is interleaved, demonstrating true parallelism
3. **Clean shutdown**: All threads complete successfully before program termination
4. **Resource management**: Proper cleanup with memory deallocation

---

## Part 2: Windows Threading with Win32 API

### Overview
Windows provides native threading support through the Win32 API. This implementation creates multiple threads that can be visualized using Process Explorer.

### Implementation Details

**File:** `windows_threads.c`

**Key Features:**
- Creates 10 concurrent threads (more threads for better visualization)
- Uses `CreateThread()` Win32 API function
- Demonstrates `WaitForMultipleObjects()` for synchronization
- Retrieves thread exit codes
- Provides instructions for Process Explorer visualization

### Code Highlights

```c
// Thread creation
threads[i] = CreateThread(
    NULL,                           // Default security
    0,                              // Default stack size
    thread_function,                // Thread function
    (LPVOID)&thread_data[i],       // Parameter
    0,                              // Creation flags
    &thread_ids[i]                  // Returns thread ID
);

// Wait for all threads
WaitForMultipleObjects(NUM_THREADS, threads, TRUE, INFINITE);
```

### Compilation and Execution (Windows)

```bash
# Using MinGW on Windows
gcc windows_threads.c -o windows_threads.exe

# Using Visual Studio
cl windows_threads.c

# Execute
windows_threads.exe
```

### Process Explorer Visualization

**Steps to visualize threads:**

1. Download Process Explorer from Microsoft Sysinternals
2. Run Process Explorer as Administrator
3. Execute `windows_threads.exe`
4. In Process Explorer, locate the process (shows PID)
5. Double-click the process to open properties
6. Navigate to the "Threads" tab
7. Observe:
   - Thread Count: 11 (10 worker threads + 1 main thread)
   - Each thread's TID (Thread ID)
   - Thread start times
   - CPU usage per thread
   - Thread states (Running/Waiting)

### Key Observations

1. **Thread Management**: Windows efficiently manages 10 concurrent threads
2. **Visualization**: Process Explorer clearly shows all threads with their IDs and states
3. **Synchronization**: `WaitForMultipleObjects()` elegantly waits for all threads
4. **Exit Codes**: Successfully retrieves exit code from each thread
5. **Handle Management**: Proper cleanup with `CloseHandle()`

---

## Part 3: Java Executor Framework

### Overview
The Java Executor Framework provides a high-level API for managing thread pools, abstracting the complexities of thread creation and management.

### Implementation Details

**File:** `JavaExecutorExample.java`

This implementation demonstrates two types of executors:

#### 3.1 SingleThreadExecutor

**Characteristics:**
- Uses exactly **ONE** thread
- Tasks execute sequentially in FIFO order
- Guarantees task ordering
- Suitable for tasks that must not run concurrently

**Code:**
```java
ExecutorService executor = Executors.newSingleThreadExecutor();
executor.submit(task);
```

**Output Analysis:**
- All 5 tasks executed by the same thread: `pool-1-thread-1 (ID: 23)`
- Tasks completed in order: Task 1 → Task 2 → Task 3 → Task 4 → Task 5
- No parallelism observed

#### 3.2 CachedThreadPool

**Characteristics:**
- Creates threads **as needed**
- Reuses idle threads (60-second keep-alive)
- No upper limit on thread count
- Suitable for many short-lived asynchronous tasks

**Code:**
```java
ExecutorService executor = Executors.newCachedThreadPool();
executor.submit(task);
```

**Output Analysis:**
- Created 10 threads: `pool-2-thread-1` through `pool-2-thread-10`
- All tasks ran **concurrently**
- Output was interleaved, showing true parallelism
- Threads IDs: 24, 25, 26, 27, 28, 29, 30, 31, 32, 33

### Compilation and Execution

```bash
# Compile
javac JavaExecutorExample.java

# Execute
java JavaExecutorExample
```

### Comparison Table

| Feature | SingleThreadExecutor | CachedThreadPool |
|---------|---------------------|------------------|
| **Thread Count** | 1 | Unlimited (creates as needed) |
| **Concurrency** | Sequential | Parallel |
| **Task Ordering** | Guaranteed | Not guaranteed |
| **Use Case** | Sequential tasks | Many concurrent tasks |
| **Performance** | Lower (no parallelism) | Higher (parallel execution) |
| **Resource Usage** | Minimal | Can be high |

### Key Observations

1. **Abstraction**: No manual thread creation required
2. **Thread Reuse**: Efficient resource utilization
3. **Automatic Management**: Framework handles thread lifecycle
4. **Clean Shutdown**: `shutdown()` and `awaitTermination()` ensure graceful termination
5. **Task Queue**: Tasks are queued and executed by available threads

---

## Part 4: Java Fork-Join Parallelism

### Overview
The Fork-Join Framework is designed for parallel divide-and-conquer algorithms. It implements work-stealing for efficient load balancing.

### Implementation Details

**File:** `JavaForkJoinExample.java`

This implementation demonstrates two algorithms:

#### 4.1 Parallel Array Sum (RecursiveTask)

**Algorithm:** Divide array into smaller chunks, sum in parallel, then combine results

**Key Code:**
```java
class SumTask extends RecursiveTask<Long> {
    protected Long compute() {
        if (length <= THRESHOLD) {
            return computeDirectly();
        }
        
        // Split into two subtasks
        SumTask leftTask = new SumTask(array, start, mid);
        SumTask rightTask = new SumTask(array, mid, end);
        
        leftTask.fork();                    // Execute asynchronously
        long rightResult = rightTask.compute(); // Execute in current thread
        long leftResult = leftTask.join();   // Wait for result
        
        return leftResult + rightResult;
    }
}
```

**Results:**
- Array size: 50,000 elements
- Threshold: 10,000 elements (sequential below this)
- Parallelism level: 4 threads (matches CPU cores)
- Result: 2,473,342
- Parallel time: 10.91 ms
- Sequential time: 0.47 ms

**Note:** For this small dataset, sequential was faster due to overhead. Fork-Join shines with larger datasets or CPU-intensive operations.

#### 4.2 Parallel Merge Sort (RecursiveAction)

**Algorithm:** Divide array, sort halves in parallel, merge sorted halves

**Key Code:**
```java
class MergeSortTask extends RecursiveAction {
    protected void compute() {
        if (length <= THRESHOLD) {
            Arrays.sort(array, start, end);
            return;
        }
        
        MergeSortTask leftTask = new MergeSortTask(array, start, mid);
        MergeSortTask rightTask = new MergeSortTask(array, mid, end);
        
        invokeAll(leftTask, rightTask);  // Execute both in parallel
        merge(start, mid, end);
    }
}
```

**Results:**
- Array size: 50 elements
- Threshold: 10 elements
- Successfully sorted: ✓
- Parallel execution across 4 worker threads

### Compilation and Execution

```bash
# Compile
javac JavaForkJoinExample.java

# Execute
java JavaForkJoinExample
```

### Fork-Join Framework Concepts

#### Work-Stealing Algorithm
- Each thread has its own deque (double-ended queue) of tasks
- When idle, threads "steal" tasks from other busy threads
- Ensures optimal load balancing

#### Task Types
1. **RecursiveTask<V>**: Returns a result (e.g., sum calculation)
2. **RecursiveAction**: No return value (e.g., in-place sorting)

#### When to Use
✓ Divide-and-conquer algorithms  
✓ Recursive parallel problems  
✓ CPU-intensive computations  
✓ Tasks that can be split into independent subtasks

### Visualization of Fork-Join Execution

```
                    [0-50000]
                        │
                ┌───────┴───────┐
                │               │
            [0-25000]      [25000-50000]
                │               │
        ┌───────┴───────┐   ┌───┴───┐
        │               │   │       │
    [0-12500]    [12500-25000] ...  ...
        │               │
    ┌───┴───┐       ┌───┴───┐
    │       │       │       │
[0-6250] [6250-12500] [12500-18750] [18750-25000]
    │       │           │           │
  COMPUTE COMPUTE    COMPUTE    COMPUTE
    │       │           │           │
    └───┬───┘           └─────┬─────┘
        │                     │
      JOIN                  JOIN
        │                     │
        └──────────┬──────────┘
                 JOIN
```

### Key Observations

1. **Automatic Parallelization**: Framework automatically distributes work
2. **Work Stealing**: Idle threads actively seek work from busy threads
3. **Load Balancing**: Even distribution of tasks across available cores
4. **Thread Pool**: Uses optimal number of threads (equals CPU cores)
5. **Recursive Decomposition**: Natural fit for divide-and-conquer algorithms

---

## Comparative Analysis

### Thread Creation Comparison

| Platform/API | Creation Function | Complexity | Abstraction Level |
|--------------|------------------|------------|-------------------|
| **Linux Pthreads** | `pthread_create()` | Medium | Low (manual control) |
| **Windows API** | `CreateThread()` | Medium | Low (manual control) |
| **Java Executor** | `executor.submit()` | Low | High (managed pools) |
| **Java Fork-Join** | `task.fork()` | Low | Very High (automatic) |

### Synchronization Mechanisms

| Platform/API | Join/Wait Function | Multiple Threads |
|--------------|-------------------|------------------|
| **Linux Pthreads** | `pthread_join()` | One at a time |
| **Windows API** | `WaitForMultipleObjects()` | All at once |
| **Java Executor** | `future.get()` or `awaitTermination()` | Flexible |
| **Java Fork-Join** | `task.join()` | Automatic in compute() |

### Performance Characteristics

| Aspect | Linux/Windows Native | Java Executor | Java Fork-Join |
|--------|---------------------|---------------|----------------|
| **Startup Overhead** | Low | Medium | Medium |
| **Context Switching** | OS-managed | JVM-managed | JVM-managed |
| **Thread Reuse** | Manual | Automatic | Automatic |
| **Load Balancing** | Manual | Queue-based | Work-stealing |
| **Scalability** | High | High | Very High |

### Use Case Recommendations

#### Use Native Threads (Pthreads/Win32) When:
- Maximum performance is critical
- Need fine-grained control over thread behavior
- Working with system-level operations
- Interfacing with OS-specific features

#### Use Java Executor Framework When:
- Need managed thread pools
- Want to decouple task submission from execution
- Prefer high-level abstraction
- Working with many independent tasks

#### Use Java Fork-Join When:
- Implementing divide-and-conquer algorithms
- Need automatic load balancing
- Working with recursive parallel problems
- CPU-intensive parallel computations

---

## Conclusion

This report successfully demonstrated multi-threading across three different platforms:

### Key Achievements

1. **Linux Pthreads**: Implemented concurrent threads with proper synchronization, data passing, and resource management.

2. **Windows Threading**: Created multiple threads visualized in Process Explorer, demonstrating Windows thread management and Win32 API usage.

3. **Java Executor Framework**: Showcased the power of managed thread pools with SingleThreadExecutor (sequential) and CachedThreadPool (concurrent).

4. **Java Fork-Join Parallelism**: Demonstrated work-stealing parallelism with both RecursiveTask (parallel sum) and RecursiveAction (parallel merge sort).

### Learning Outcomes

- **Thread Lifecycle**: Understanding creation, execution, and termination
- **Synchronization**: Different approaches to coordinating threads
- **Concurrency vs. Parallelism**: Sequential execution vs. true parallel execution
- **Abstraction Levels**: From low-level system calls to high-level frameworks
- **Performance Trade-offs**: When to use each threading approach

### Practical Insights

1. **Native threads** offer maximum control and performance
2. **Executor Framework** simplifies thread pool management
3. **Fork-Join** excels at divide-and-conquer problems
4. **Proper synchronization** is critical for correctness
5. **Resource cleanup** prevents memory leaks and resource exhaustion

### Future Exploration

- Thread synchronization primitives (mutexes, semaphores, condition variables)
- Advanced concurrent data structures
- Lock-free programming
- Parallel streams in Java
- GPU parallelism (CUDA, OpenCL)

---

## References

1. **POSIX Threads Programming**  
   Lawrence Livermore National Laboratory  
   https://computing.llnl.gov/tutorials/pthreads/

2. **Windows Threading Documentation**  
   Microsoft Developer Network  
   https://docs.microsoft.com/en-us/windows/win32/procthread/creating-threads

3. **Java Concurrency in Practice**  
   Brian Goetz et al., Addison-Wesley, 2006

4. **The Fork/Join Framework**  
   Doug Lea, State University of New York at Oswego  
   http://gee.cs.oswego.edu/dl/papers/fj.pdf

5. **Process Explorer**  
   Microsoft Sysinternals  
   https://docs.microsoft.com/en-us/sysinternals/downloads/process-explorer

6. **Java Executor Framework Tutorial**  
   Oracle Java Documentation  
   https://docs.oracle.com/javase/tutorial/essential/concurrency/executors.html

---

## Appendix: Running the Code

### Prerequisites

**Linux:**
- GCC compiler with pthread support
- Linux kernel 2.6+ (for syscall support)

**Windows:**
- MinGW or Visual Studio
- Process Explorer (for visualization)

**Java:**
- JDK 8 or higher
- javac and java in PATH

### Compilation Commands

```bash
# Linux Pthreads
gcc -pthread linux_pthreads.c -o linux_pthreads

# Windows (MinGW)
gcc windows_threads.c -o windows_threads.exe

# Java
javac JavaExecutorExample.java
javac JavaForkJoinExample.java
```

### Execution Commands

```bash
# Linux
./linux_pthreads

# Windows
windows_threads.exe

# Java
java JavaExecutorExample
java JavaForkJoinExample
```

---

**End of Report**
