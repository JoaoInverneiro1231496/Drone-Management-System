#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <pthread.h>
#include <semaphore.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/Barrier.h"

#include "../../include/Barrier_test.h"

#define THREAD_COUNT 4

typedef struct {
    Barrier* barrier;
    int* step_tracker;
    int index;
} ThreadArgs;

void* wait_and_mark(void* arg) {
    ThreadArgs* args = (ThreadArgs*)arg;
    args->step_tracker[args->index] = 1; // mark before barrier
    wait_barrier(args->barrier);
    args->step_tracker[args->index] = 2; // mark after barrier
    return NULL;
}

int test_barrier_waits_for_all_threads() {
    Barrier barrier;
    init_barrier(&barrier, THREAD_COUNT);

    pthread_t threads[THREAD_COUNT];
    int steps[THREAD_COUNT] = {0};
    ThreadArgs args[THREAD_COUNT];

    for (int i = 0; i < THREAD_COUNT; ++i) {
        args[i] = (ThreadArgs){ .barrier = &barrier, .step_tracker = steps, .index = i };
        pthread_create(&threads[i], NULL, wait_and_mark, &args[i]);
    }

    for (int i = 0; i < THREAD_COUNT; ++i) {
        pthread_join(threads[i], NULL);
    }

    // All threads should have marked step 2 after the barrier
    for (int i = 0; i < THREAD_COUNT; ++i) {
        if (steps[i] != 2) {
            return assert_true("test_barrier_waits_for_all_threads", 0);
        }
    }
    return assert_true("test_barrier_waits_for_all_threads", 1);
}


int test_barrier_is_reusable() {
    Barrier barrier;
    init_barrier(&barrier, THREAD_COUNT);

    pthread_t threads[THREAD_COUNT];
    int steps[THREAD_COUNT] = {0};

    // Use the barrier twice
    for (int round = 0; round < 2; ++round) {
        for (int i = 0; i < THREAD_COUNT; ++i) {
            ThreadArgs* arg = malloc(sizeof(ThreadArgs));
            *arg = (ThreadArgs){ .barrier = &barrier, .step_tracker = steps, .index = i };
            pthread_create(&threads[i], NULL, wait_and_mark, arg);
        }
        for (int i = 0; i < THREAD_COUNT; ++i) {
            pthread_join(threads[i], NULL);
        }
        // Check all steps are 2
        for (int i = 0; i < THREAD_COUNT; ++i) {
            if (steps[i] != 2) {
                return assert_true("test_barrier_is_reusable", 0);
            }
            steps[i] = 0; // reset for next round
        }
    }
    return assert_true("test_barrier_is_reusable", 1);
}

void barrier_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for Barrier.c%s\n", BLUE, RESET);

    passed += test_barrier_waits_for_all_threads(); total++;
    passed += test_barrier_is_reusable(); total++;

    print_summary(passed, total);
}