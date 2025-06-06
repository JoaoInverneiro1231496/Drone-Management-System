// Adapted from an answer by rbuch on Stack Overflow:
// https://stackoverflow.com/a/47523916
// Licensed under CC BY-SA 4.0 (https://creativecommons.org/licenses/by-sa/4.0/)

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

#include "../../include/Barrier.h"

/**
 * @brief Initializes a reusable barrier.
 *
 * Sets the total number of participants expected and initializes semaphores.
 *
 * @param barrier Pointer to the Barrier structure to initialize.
 * @param total Total number of participants that must reach the barrier.
 */
void init_barrier(Barrier *barrier, int total) {
  barrier->total = total;
  barrier->count = 0;
  sem_init(&barrier->mutex, 1, 1);
  sem_init(&barrier->turnstile, 1, 0);
  sem_init(&barrier->turnstile2, 1, 0);
}

/**
 * @brief First phase of the barrier synchronization.
 *
 * Waits until all participants have reached the barrier. Once the last participant arrives,
 * it opens the first turnstile to allow all participants to proceed.
 *
 * @param barrier Pointer to the Barrier structure.
 */
void phase1_barrier(Barrier *barrier) {
  sem_wait(&barrier->mutex);
  if (++barrier->count == barrier->total) {
    int i;
    for (i = 0; i < barrier->total; i++) {
      sem_post(&barrier->turnstile);
    }
  }
  sem_post(&barrier->mutex);
  sem_wait(&barrier->turnstile);
}

/**
 * @brief Second phase of the barrier synchronization.
 *
 * Ensures that all participants leave the barrier before it resets.
 * Once the last participant exits, the barrier is reusable.
 *
 * @param barrier Pointer to the Barrier structure.
 */
void phase2_barrier(Barrier *barrier) {
  sem_wait(&barrier->mutex);
  if (--barrier->count == 0) {
    int i;
    for (i = 0; i < barrier->total; i++) {
      sem_post(&barrier->turnstile2);
    }
  }
  sem_post(&barrier->mutex);
  sem_wait(&barrier->turnstile2);
}

/**
 * @brief Performs a full two-phase barrier synchronization.
 *
 * Participants call this to wait until all have reached the barrier,
 * then wait again until all have exited, allowing reuse of the barrier.
 *
 * @param barrier Pointer to the Barrier structure.
 */
void wait_barrier(Barrier *barrier) {
  phase1_barrier(barrier);
  phase2_barrier(barrier);
}