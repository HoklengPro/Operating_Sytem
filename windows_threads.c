/*
 * Windows Threading Example
 * Demonstrates creating multiple threads using Windows API
 * Creates 10 threads to visualize in Process Explorer
 * Each thread performs concurrent operations
 */

#include <windows.h>
#include <stdio.h>
#include <process.h>

#define NUM_THREADS 10

// Structure to pass data to threads
typedef struct {
    int thread_id;
    char task_name[100];
} ThreadData;

// Thread function (Windows calling convention)
DWORD WINAPI thread_function(LPVOID lpParam) {
    ThreadData* data = (ThreadData*)lpParam;
    
    printf("\n=== Thread %d Started ===\n", data->thread_id);
    printf("Thread ID: %lu\n", GetCurrentThreadId());
    printf("Task: %s\n", data->task_name);
    
    // Simulate some work
    for (int i = 1; i <= 5; i++) {
        printf("Thread %d: Processing... Step %d/5\n", data->thread_id, i);
        Sleep(1000);  // Sleep for 1 second (in milliseconds)
    }
    
    printf("Thread %d: Task completed!\n", data->thread_id);
    
    return data->thread_id * 100;
}

int main() {
    HANDLE threads[NUM_THREADS];
    ThreadData thread_data[NUM_THREADS];
    DWORD thread_ids[NUM_THREADS];
    
    printf("==============================================\n");
    printf("    Windows Threading Demonstration\n");
    printf("==============================================\n");
    printf("Process ID: %lu\n", GetCurrentProcessId());
    printf("Main Thread ID: %lu\n", GetCurrentThreadId());
    printf("\n*** INSTRUCTIONS ***\n");
    printf("1. Open Process Explorer (procexp.exe)\n");
    printf("2. Find this process (PID: %lu)\n", GetCurrentProcessId());
    printf("3. Double-click the process\n");
    printf("4. Go to 'Threads' tab to see all %d threads\n", NUM_THREADS);
    printf("5. Observe thread creation and activity\n");
    printf("==============================================\n\n");
    
    printf("Creating %d threads...\n\n", NUM_THREADS);
    
    // Create threads
    for (int i = 0; i < NUM_THREADS; i++) {
        thread_data[i].thread_id = i + 1;
        snprintf(thread_data[i].task_name, 100, 
                "Processing Task #%d - Data Analysis", i + 1);
        
        threads[i] = CreateThread(
            NULL,                           // Default security attributes
            0,                              // Default stack size
            thread_function,                // Thread function
            (LPVOID)&thread_data[i],       // Parameter to thread function
            0,                              // Default creation flags
            &thread_ids[i]                  // Returns thread identifier
        );
        
        if (threads[i] == NULL) {
            printf("ERROR: CreateThread() failed for thread %d\n", i + 1);
            return 1;
        }
        
        printf("Created thread %d (TID: %lu)\n", i + 1, thread_ids[i]);
    }
    
    printf("\nAll threads created successfully!\n");
    printf("Main thread waiting for all threads to complete...\n");
    printf("\n*** Check Process Explorer NOW to see threads! ***\n\n");
    
    // Wait for all threads to complete
    DWORD wait_result = WaitForMultipleObjects(
        NUM_THREADS,    // Number of handles
        threads,        // Array of handles
        TRUE,           // Wait for all threads
        INFINITE        // Wait indefinitely
    );
    
    if (wait_result == WAIT_FAILED) {
        printf("ERROR: WaitForMultipleObjects() failed\n");
        return 1;
    }
    
    // Get exit codes and close handles
    printf("\n=== Thread Results ===\n");
    for (int i = 0; i < NUM_THREADS; i++) {
        DWORD exit_code;
        if (GetExitCodeThread(threads[i], &exit_code)) {
            printf("Thread %d (TID: %lu) - Exit Code: %lu\n", 
                   i + 1, thread_ids[i], exit_code);
        }
        CloseHandle(threads[i]);
    }
    
    printf("\n==============================================\n");
    printf("All threads completed successfully!\n");
    printf("==============================================\n");
    
    return 0;
}
