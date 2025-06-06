// Adapted from an answer by rbuch on Stack Overflow:
// https://stackoverflow.com/a/47523916
// Licensed under CC BY-SA 4.0 (https://creativecommons.org/licenses/by-sa/4.0/)
#ifndef BARRIER_H
#define BARRIER_H 

#include <semaphore.h>

/**
 * @brief A reusable two-phase barrier synchronization primitive for multiple processes or threads.
 *
 * This barrier ensures that all participants reach a synchronization point before any proceed.
 * It uses two turnstiles to create a two-phase barrier mechanism and allows reuse after each cycle.
 */
typedef struct {
    int count;          /**< Number of participants that have reached the barrier so far. >*/
    int total;          /**< Total number of participants that must reach the barrier. >*/
    sem_t mutex;        /**< Semaphore to protect access to the counter. >*/
    sem_t turnstile;    /**< First phase semaphore for blocking participants until all arrive. >*/
    sem_t turnstile2;   /**< Second phase semaphore for blocking participants until all leave. >*/
} Barrier;

/**
 * @brief Initializes a reusable barrier.
 *
 * Sets the total number of participants expected and initializes internal semaphores.
 *
 * @param barrier Pointer to the Barrier structure to initialize.
 * @param total Total number of participants that must reach the barrier.
 */
void init_barrier(Barrier *barrier, int total);

/**
 * @brief Performs a full two-phase barrier synchronization.
 *
 * Participants call this to wait until all have reached the barrier,
 * then wait again until all have exited, allowing reuse of the barrier.
 *
 * @param barrier Pointer to the Barrier structure.
 */
void wait_barrier(Barrier *barrier);

#endif 