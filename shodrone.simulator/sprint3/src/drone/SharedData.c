#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <sys/mman.h>
#include <sys/stat.h>
#include <semaphore.h>

#include "../../include/console_handler.h"

#include "../../include/SharedData.h"

/**
 * @brief Creates and initializes a shared memory segment for multiple drone slots.
 *
 * Allocates shared memory sized for the `SharedDrones` struct plus
 * the requested number of `DroneSlot`s. Initializes each drone slot's ID
 * and semaphore names and ensures no existing semaphores with those names remain.
 *
 * @param drone_count Number of drone slots to allocate.
 * @param shm_fd_out Pointer to an int where the shared memory file descriptor will be stored.
 * @param shm_name Name of the shared memory object.
 * 
 * @return Pointer to the mapped and initialized `SharedDrones` structure, or NULL on failure.
 */
SharedDrones* create_shared_drones(int drone_count, int* shm_fd_out, char* shm_name) {
    size_t total_size = sizeof(SharedDrones) + sizeof(DroneSlot) * drone_count;

    // Create the shared memory
    int shm_fd = shm_open(shm_name, O_CREAT|O_RDWR, S_IRUSR|S_IWUSR);
    if(shm_fd == -1){
        print_error("Error: Failed to create the shared memory.");
        return NULL;
    }

    // Define the size of the shared memory
    if(ftruncate(shm_fd, total_size) == -1) {
        print_error("Error: Failed to size the shared memory.");
        close(shm_fd);
        return NULL;
    }

    // Map the shared memory into a memory address
    SharedDrones *shared = mmap(NULL, total_size, PROT_READ|PROT_WRITE, MAP_SHARED, shm_fd, 0);
    if(shared == MAP_FAILED) {
        print_error("Error: Failed to map the shared memory.");
        close(shm_fd);
        return NULL;
    }

    // Iterate through all drone slots
    for(int i = 0; i < drone_count; i++) {
        shared->slots[i].status = 0; // Initiate default status

        // Make the names of the semaphores
        snprintf(shared->slots[i].sem_ready_name, MAX_SEM_NAME, "/sem_ready_%d", i);
        snprintf(shared->slots[i].sem_done_name, MAX_SEM_NAME, "/sem_done_%d", i);

        // Ensures that no semaphores with the same name exists
        sem_unlink(shared->slots[i].sem_ready_name);
        sem_unlink(shared->slots[i].sem_done_name);
    }

    shared->drone_count = drone_count;
    *shm_fd_out = shm_fd;
    return shared;
}

/**
 * @brief Opens the "ready" and "done" semaphores for all drone slots.
 *
 * @param shared Pointer to the initialized `SharedDrones` structure.
 * @param sem_ready_arr Array to store pointers to "ready" semaphores.
 * @param sem_done_arr Array to store pointers to "done" semaphores.
 *
 * @return 0 on success, -1 if any semaphore fails to open.
 */
int open_semaphores(SharedDrones* shared, sem_t** sem_ready_arr, sem_t** sem_done_arr) {
    for(int i = 0; i < shared->drone_count; i++) {

        // Create the ready semaphore 
        sem_ready_arr[i] = sem_open(
            shared->slots[i].sem_ready_name, O_CREAT, S_IRUSR|S_IWUSR, 0
        );
        // Check if semaphore creation failed
        if(sem_ready_arr[i] == SEM_FAILED) {
            char s[16];
            snprintf(s, sizeof(s), "%d", i);
            print_error_value("Error: Failed to create the ready semaphore for drone:", s);
            return -1;
        }

        // Create the done semaphore 
        sem_done_arr[i] = sem_open(
            shared->slots[i].sem_done_name, O_CREAT, S_IRUSR|S_IWUSR, 1
        );
        // Check if semaphore creation failed
        if(sem_done_arr[i] == SEM_FAILED) {
            char s[16];
            snprintf(s, sizeof(s), "%d", i);
            print_error_value("Error: Failed to create the done semaphore for drone:", s);
            return -1;
        }
    }
    return 0;
}

/**
 * @brief Cleans up and frees the shared drones structure and associated resources.
 *
 * Unlinks all named semaphores, unmaps the shared memory, closes the file descriptor,
 * and unlinks the shared memory object.
 *
 * @param shared Pointer to the `SharedDrones` structure to free.
 * @param shm_fd File descriptor of the shared memory.
 * @param shm_name Name of the shared memory object.
 */
void free_shared_drones(SharedDrones* shared, int shm_fd, char* shm_name) {
    
    // Mark the semaphore file for removal
    for (int i = 0; i < shared->drone_count; i++) {
        sem_unlink(shared->slots[i].sem_ready_name);
        sem_unlink(shared->slots[i].sem_done_name);
    }
    
    size_t total_size = sizeof(SharedDrones) + sizeof(DroneSlot) * shared->drone_count;

    // Disconnect the shared memory area from the process address
    if(munmap(shared, total_size) == -1) {
        print_error("Error: Failed to unmap the shared memory.");
        return;
    }

    // Close the file descriptor of the shared memory
    if(close(shm_fd) == -1) {
        print_error("Error: Failed to close the shared memory.");
        return;
    }

    // Remove the shared memory object from the system
    if(shm_unlink(shm_name) == -1) {
        print_error("Error: Failed to remove the shared memory.");
    }
}

/**
 * @brief Retrieves a pointer to a specific drone slot by its ID.
 *
 * @param shared Pointer to the SharedDrones structure.
 * @param position The position of the drone to retrieve.
 *
 * @return Pointer to the corresponding DroneSlot, or NULL if the ID is invalid.
 */
DroneSlot *get_drone_slot(SharedDrones *shared, int position) {
    if (position < 0 || position >= shared->drone_count) return NULL;
    return &shared->slots[position];
}