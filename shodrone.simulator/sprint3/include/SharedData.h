// Header guard to avoid multiple inclusion 
#ifndef SHAREDDATA_H
#define SHAREDDATA_H 

#define MAX_SEM_NAME 64

#include <semaphore.h>
#include "Point3D.h"

/**
 * @brief Represents a slot in shared memory for a single drone.
 *
 * Each drone has a unique ID, two named semaphores for synchronization:
 * one indicating "ready" and another indicating "done"
 */
typedef struct {
    Point3D point;                      /**< Current 3D position of the drone. >*/
    char sem_ready_name[MAX_SEM_NAME];  /**< Name of the "ready" semaphore. >*/
    char sem_done_name[MAX_SEM_NAME];   /**< Name of the "done" semaphore. >*/
    int status;                         /**< Indicates if a drone has finished (e.g. 0 when active, -1 when done) >*/
} DroneSlot;

/**
 * @brief Represents a shared memory structure containing multiple drone slots.
 *
 * This structure holds an array of `DroneSlot` entries and the total number
 * of drones being managed in shared memory.
 */
typedef struct {
    int drone_count;    /**< Number of drone slots (i.e., drones) in the structure. >*/
    DroneSlot slots[];  /**< Flexible array of drone slots in shared memory. >*/
} SharedDrones;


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
SharedDrones* create_shared_drones(int drone_count, int* shm_fd_out, char* shm_name);

/**
 * @brief Opens the "ready" and "done" semaphores for all drone slots.
 *
 * @param shared Pointer to the initialized `SharedDrones` structure.
 * @param sem_ready_arr Array to store pointers to "ready" semaphores.
 * @param sem_done_arr Array to store pointers to "done" semaphores.
 *
 * @return 0 on success, -1 if any semaphore fails to open.
 */
int open_semaphores(SharedDrones* shared, sem_t** sem_ready_arr, sem_t** sem_done_arr);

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
void free_shared_drones(SharedDrones* shared, int shm_fd, char* shm_name);

/**
 * @brief Retrieves a pointer to a specific drone slot by its ID.
 *
 * @param shared Pointer to the SharedDrones structure.
 * @param position The position of the drone to retrieve.
 *
 * @return Pointer to the corresponding DroneSlot, or NULL if the ID is invalid.
 */
DroneSlot *get_drone_slot(SharedDrones *shared, int position);


#endif 