/*
 * Java Executor Framework Example
 * Demonstrates:
 * 1. SingleThreadExecutor - Executes tasks sequentially in a single thread
 * 2. CachedThreadPool - Creates threads as needed, reuses idle threads
 */

import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.List;

class Task implements Runnable {
    private final int taskId;
    private final String taskName;
    private final int duration;
    
    public Task(int taskId, String taskName, int duration) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.duration = duration;
    }
    
    @Override
    public void run() {
        System.out.println(String.format(
            "\n[Task %d] Started - %s", taskId, taskName));
        System.out.println(String.format(
            "[Task %d] Thread: %s (ID: %d)", 
            taskId, 
            Thread.currentThread().getName(),
            Thread.currentThread().getId()));
        
        try {
            // Simulate work
            for (int i = 1; i <= 3; i++) {
                System.out.println(String.format(
                    "[Task %d] Processing step %d/3...", taskId, i));
                Thread.sleep(duration);
            }
            System.out.println(String.format(
                "[Task %d] Completed successfully!", taskId));
        } catch (InterruptedException e) {
            System.err.println(String.format(
                "[Task %d] Interrupted: %s", taskId, e.getMessage()));
            Thread.currentThread().interrupt();
        }
    }
}

public class JavaExecutorExample {
    
    private static void printSeparator() {
        System.out.println("\n" + "=".repeat(60));
    }
    
    private static void demonstrateSingleThreadExecutor() {
        printSeparator();
        System.out.println("  SINGLE THREAD EXECUTOR DEMONSTRATION");
        printSeparator();
        System.out.println("Description: All tasks execute sequentially in ONE thread");
        System.out.println("Use Case: Tasks must be executed in order\n");
        
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        System.out.println("Submitting 5 tasks to SingleThreadExecutor...");
        
        List<Future<?>> futures = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            Task task = new Task(i, "Sequential Task " + i, 500);
            Future<?> future = executor.submit(task);
            futures.add(future);
        }
        
        // Wait for all tasks to complete
        for (Future<?> future : futures) {
            try {
                future.get(); // Block until task completes
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        
        executor.shutdown();
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        
        System.out.println("\nSingleThreadExecutor completed all tasks!");
    }
    
    private static void demonstrateCachedThreadPool() {
        printSeparator();
        System.out.println("  CACHED THREAD POOL DEMONSTRATION");
        printSeparator();
        System.out.println("Description: Creates threads as needed, reuses idle threads");
        System.out.println("Use Case: Many short-lived concurrent tasks\n");
        
        ExecutorService executor = Executors.newCachedThreadPool();
        
        System.out.println("Submitting 10 tasks to CachedThreadPool...");
        System.out.println("Notice: Multiple threads will run concurrently!\n");
        
        List<Future<?>> futures = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Task task = new Task(i, "Concurrent Task " + i, 1000);
            Future<?> future = executor.submit(task);
            futures.add(future);
        }
        
        // Wait for all tasks to complete
        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        
        executor.shutdown();
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        
        System.out.println("\nCachedThreadPool completed all tasks!");
    }
    
    private static void compareExecutors() {
        printSeparator();
        System.out.println("  COMPARISON SUMMARY");
        printSeparator();
        
        System.out.println("\nSingleThreadExecutor:");
        System.out.println("  ✓ Uses only ONE thread");
        System.out.println("  ✓ Tasks execute in order (FIFO)");
        System.out.println("  ✓ Good for sequential operations");
        System.out.println("  ✗ No parallelism");
        
        System.out.println("\nCachedThreadPool:");
        System.out.println("  ✓ Creates threads as needed");
        System.out.println("  ✓ Reuses idle threads (60-second keep-alive)");
        System.out.println("  ✓ Excellent for many concurrent tasks");
        System.out.println("  ✓ No limit on thread count");
        System.out.println("  ✗ Can create too many threads if not careful");
    }
    
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     JAVA EXECUTOR FRAMEWORK DEMONSTRATION");
        System.out.println("=".repeat(60));
        
        try {
            // Demonstrate SingleThreadExecutor
            demonstrateSingleThreadExecutor();
            
            // Small delay between demonstrations
            Thread.sleep(2000);
            
            // Demonstrate CachedThreadPool
            demonstrateCachedThreadPool();
            
            // Show comparison
            compareExecutors();
            
            printSeparator();
            System.out.println("  ALL DEMONSTRATIONS COMPLETED SUCCESSFULLY!");
            printSeparator();
            
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
        }
    }
}
