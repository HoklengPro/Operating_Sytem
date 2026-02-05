/*
 * Java Fork-Join Framework Example
 * Demonstrates parallel computation using Fork-Join pool
 * Example: Parallel array sum using divide-and-conquer approach
 */

import java.util.concurrent.*;
import java.util.Random;
import java.util.Arrays;

/**
 * RecursiveTask for computing sum of array elements in parallel
 */
class SumTask extends RecursiveTask<Long> {
    private static final int THRESHOLD = 10000; // Threshold for sequential processing
    private final long[] array;
    private final int start;
    private final int end;
    
    public SumTask(long[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }
    
    @Override
    protected Long compute() {
        int length = end - start;
        
        // If task is small enough, compute directly
        if (length <= THRESHOLD) {
            return computeDirectly();
        }
        
        // Split task into two subtasks
        int mid = start + length / 2;
        
        System.out.println(String.format(
            "[%s] Forking task: [%d-%d] -> [%d-%d] + [%d-%d]",
            Thread.currentThread().getName(),
            start, end, start, mid, mid, end));
        
        SumTask leftTask = new SumTask(array, start, mid);
        SumTask rightTask = new SumTask(array, mid, end);
        
        // Fork left task (execute asynchronously)
        leftTask.fork();
        
        // Compute right task directly (in current thread)
        long rightResult = rightTask.compute();
        
        // Join left task (wait for result)
        long leftResult = leftTask.join();
        
        // Combine results
        long total = leftResult + rightResult;
        
        System.out.println(String.format(
            "[%s] Joining: %d + %d = %d",
            Thread.currentThread().getName(),
            leftResult, rightResult, total));
        
        return total;
    }
    
    private long computeDirectly() {
        long sum = 0;
        System.out.println(String.format(
            "[%s] Computing directly: range [%d-%d] (%d elements)",
            Thread.currentThread().getName(),
            start, end, end - start));
        
        for (int i = start; i < end; i++) {
            sum += array[i];
        }
        
        return sum;
    }
}

/**
 * RecursiveAction for parallel merge sort
 */
class MergeSortTask extends RecursiveAction {
    private static final int THRESHOLD = 10;
    private final int[] array;
    private final int start;
    private final int end;
    
    public MergeSortTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }
    
    @Override
    protected void compute() {
        int length = end - start;
        
        if (length <= THRESHOLD) {
            Arrays.sort(array, start, end);
            System.out.println(String.format(
                "[%s] Sorted directly: range [%d-%d]",
                Thread.currentThread().getName(), start, end));
            return;
        }
        
        int mid = start + length / 2;
        
        System.out.println(String.format(
            "[%s] Forking sort: [%d-%d] -> [%d-%d] + [%d-%d]",
            Thread.currentThread().getName(),
            start, end, start, mid, mid, end));
        
        MergeSortTask leftTask = new MergeSortTask(array, start, mid);
        MergeSortTask rightTask = new MergeSortTask(array, mid, end);
        
        // Execute both tasks in parallel
        invokeAll(leftTask, rightTask);
        
        // Merge sorted halves
        merge(start, mid, end);
    }
    
    private void merge(int start, int mid, int end) {
        int[] temp = new int[end - start];
        int i = start, j = mid, k = 0;
        
        while (i < mid && j < end) {
            if (array[i] <= array[j]) {
                temp[k++] = array[i++];
            } else {
                temp[k++] = array[j++];
            }
        }
        
        while (i < mid) temp[k++] = array[i++];
        while (j < end) temp[k++] = array[j++];
        
        System.arraycopy(temp, 0, array, start, temp.length);
        
        System.out.println(String.format(
            "[%s] Merged: range [%d-%d]",
            Thread.currentThread().getName(), start, end));
    }
}

public class JavaForkJoinExample {
    
    private static void printSeparator() {
        System.out.println("\n" + "=".repeat(70));
    }
    
    private static void demonstrateParallelSum() {
        printSeparator();
        System.out.println("  FORK-JOIN: PARALLEL ARRAY SUM");
        printSeparator();
        
        // Create large array
        int size = 50000;
        long[] array = new long[size];
        Random random = new Random();
        
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }
        
        System.out.println("Array size: " + size + " elements");
        System.out.println("Threshold for sequential: 10,000 elements\n");
        
        // Create ForkJoinPool
        ForkJoinPool pool = new ForkJoinPool();
        
        System.out.println("ForkJoinPool parallelism level: " + 
                          pool.getParallelism() + " threads\n");
        
        System.out.println("Starting parallel computation...\n");
        
        // Create and execute task
        SumTask task = new SumTask(array, 0, array.length);
        long startTime = System.nanoTime();
        long result = pool.invoke(task);
        long endTime = System.nanoTime();
        
        double duration = (endTime - startTime) / 1_000_000.0;
        
        System.out.println("\n--- RESULTS ---");
        System.out.println("Parallel sum result: " + result);
        System.out.println("Time taken: " + String.format("%.2f", duration) + " ms");
        
        // Compare with sequential
        startTime = System.nanoTime();
        long sequentialSum = 0;
        for (long value : array) {
            sequentialSum += value;
        }
        endTime = System.nanoTime();
        double seqDuration = (endTime - startTime) / 1_000_000.0;
        
        System.out.println("\nSequential sum result: " + sequentialSum);
        System.out.println("Sequential time: " + String.format("%.2f", seqDuration) + " ms");
        System.out.println("Speedup: " + String.format("%.2f", seqDuration / duration) + "x");
        
        pool.shutdown();
    }
    
    private static void demonstrateParallelMergeSort() {
        printSeparator();
        System.out.println("  FORK-JOIN: PARALLEL MERGE SORT");
        printSeparator();
        
        // Create array to sort
        int size = 50;
        int[] array = new int[size];
        Random random = new Random();
        
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(1000);
        }
        
        System.out.println("Array size: " + size + " elements");
        System.out.println("Threshold for sequential: 10 elements\n");
        
        System.out.println("Original array (first 10 elements): " + 
                          Arrays.toString(Arrays.copyOf(array, 10)));
        
        // Create ForkJoinPool
        ForkJoinPool pool = new ForkJoinPool();
        
        System.out.println("\nStarting parallel merge sort...\n");
        
        // Create and execute task
        MergeSortTask task = new MergeSortTask(array, 0, array.length);
        pool.invoke(task);
        
        System.out.println("\nSorted array (first 10 elements): " + 
                          Arrays.toString(Arrays.copyOf(array, 10)));
        
        // Verify sorting
        boolean isSorted = true;
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                isSorted = false;
                break;
            }
        }
        
        System.out.println("Array is correctly sorted: " + isSorted);
        
        pool.shutdown();
    }
    
    private static void explainForkJoin() {
        printSeparator();
        System.out.println("  FORK-JOIN FRAMEWORK EXPLANATION");
        printSeparator();
        
        System.out.println("\nKey Concepts:");
        System.out.println("1. Fork: Split task into smaller subtasks (divide)");
        System.out.println("2. Join: Wait for subtask results and combine (conquer)");
        System.out.println("3. Work-Stealing: Idle threads steal tasks from busy threads");
        
        System.out.println("\nTask Types:");
        System.out.println("• RecursiveTask<V>: Returns a result (like sum calculation)");
        System.out.println("• RecursiveAction: No result (like sorting in-place)");
        
        System.out.println("\nWhen to Use:");
        System.out.println("✓ Divide-and-conquer algorithms");
        System.out.println("✓ Recursive parallel problems");
        System.out.println("✓ Tasks that can be split into independent subtasks");
        System.out.println("✓ CPU-intensive computations");
        
        System.out.println("\nAdvantages:");
        System.out.println("✓ Efficient work-stealing algorithm");
        System.out.println("✓ Automatic load balancing");
        System.out.println("✓ Better CPU utilization");
        System.out.println("✓ Scales with available processors");
    }
    
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("     JAVA FORK-JOIN FRAMEWORK DEMONSTRATION");
        System.out.println("=".repeat(70));
        
        System.out.println("\nAvailable processors: " + 
                          Runtime.getRuntime().availableProcessors());
        
        try {
            // Demonstrate parallel sum
            demonstrateParallelSum();
            
            Thread.sleep(1000);
            
            // Demonstrate parallel merge sort
            demonstrateParallelMergeSort();
            
            // Explain concepts
            explainForkJoin();
            
            printSeparator();
            System.out.println("  FORK-JOIN DEMONSTRATION COMPLETED!");
            printSeparator();
            
        } catch (InterruptedException e) {
            System.err.println("Interrupted: " + e.getMessage());
        }
    }
}
