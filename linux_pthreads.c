/*
 * Linux Pthreads Example
 * Demonstrates creating multiple threads using POSIX threads (Pthreads)
 * Each thread performs a simple task and displays thread information
 */

#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <unistd.h>
#include <sys/syscall.h>

#define NUM_THREADS 5

// Structure to pass data to threads
typedef struct {
    int thread_id;
    char task_name[50];
} ThreadData;

// Thread function that each thread will execute
void* thread_function(void* arg) {
    ThreadData* data = (ThreadData*)arg;
    
    // Get thread ID (Linux-specific)
    pid_t tid = syscall(SYS_gettid);
    
    printf("\n=== Thread %d Started ===\n", data->thread_id);
    printf("Thread ID (pthread): %lu\n", pthread_self());
    printf("Thread ID (Linux TID): %d\n", tid);
    printf("Task: %s\n", data->task_name);
    
    // Simulate some work
    for (int i = 1; i <= 3; i++) {
        printf("Thread %d: Working... Step %d/3\n", data->thread_id, i);
        sleep(1);  // Sleep for 1 second
    }
    
    printf("Thread %d: Task completed!\n", data->thread_id);
    
    // Return a result
    int* result = malloc(sizeof(int));
    *result = data->thread_id * 100;
    
    pthread_exit((void*)result);
}

int main() {
    pthread_t threads[NUM_THREADS];
    ThreadData thread_data[NUM_THREADS];
    int rc;
    
    printf("==============================================\n");
    printf("    Linux Pthreads Demonstration\n");
    printf("==============================================\n");
    printf("Main thread PID: %d\n", getpid());
    printf("Creating %d threads...\n\n", NUM_THREADS);
    
    // Create threads
    for (int i = 0; i < NUM_THREADS; i++) {
        thread_data[i].thread_id = i + 1;
        snprintf(thread_data[i].task_name, 50, "Processing Data Chunk %d", i + 1);
        
        rc = pthread_create(&threads[i], NULL, thread_function, (void*)&thread_data[i]);
        
        if (rc) {
            printf("ERROR: pthread_create() returned %d\n", rc);
            exit(EXIT_FAILURE);
        }
        
        printf("Created thread %d\n", i + 1);
    }
    
    printf("\nAll threads created. Main thread waiting for completion...\n");
    
    // Join threads and collect results
    for (int i = 0; i < NUM_THREADS; i++) {
        void* status;
        rc = pthread_join(threads[i], &status);
        
        if (rc) {
            printf("ERROR: pthread_join() returned %d\n", rc);
            exit(EXIT_FAILURE);
        }
        
        int* result = (int*)status;
        printf("Thread %d joined. Return value: %d\n", i + 1, *result);
        free(result);
    }
    
    printf("\n==============================================\n");
    printf("All threads completed successfully!\n");
    printf("==============================================\n");
    
    return 0;
}
