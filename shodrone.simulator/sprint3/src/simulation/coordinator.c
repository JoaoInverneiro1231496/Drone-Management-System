#define _GNU_SOURCE

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <dirent.h>
#include <unistd.h>
#include <signal.h>
#include <sys/wait.h>
#include <pthread.h>

#include "../../include/config.h"
#include "../../include/console_handler.h"
#include "../../include/LinkedList.h"
#include "../../include/drone.h"
#include "../../include/logger.h"
#include "../../include/report.h"
#include "../../include/SharedData.h"
#include "../../include/Barrier.h"

#include "../../include/coordinator.h"

// Global variables shared between the threads
typedef struct {
    int log_type;
    int simulation_phase;
    int drones[2];
    Point3D point;
    int timestep;
} CollisionData;
CollisionData collision_data;

int collision_threshold;
int drone_quantity;
pid_t *drone_ids;

// Mutex and conditional variables for the thread sync
int updated = 0;
pthread_mutex_t mutex;
pthread_cond_t cond_updated;
pthread_cond_t cond_read;

/**
 * @brief Filters out non-regular files during directory scanning.
 *
 * @param name Pointer to dirent structure.
 * @return 1 if the entry is a regular file, 0 otherwise.
 */
int filter(const struct dirent *name) {
  return name->d_type == DT_REG;
}

/**
 * @brief Terminates child processes and waits for them to prevent zombies.
 *
 * @param processes Array of child process PIDs.
 * @param quantity Number of child processes.
 */
void kill_processes(pid_t *processes, int quantity) {
    // Kill any already-forked child processes
    for (int i = 0; i < quantity; i++) {
        kill(processes[i], SIGTERM);
    }

    // Wait for the terminated children to avoid zombies
    for (int i = 0; i < quantity; i++) {
        waitpid(processes[i], NULL, 0);
    }
}

/**
 * @brief Frees memory allocated by scandir for script file entries.
 *
 * @param scripts Array of dirent pointers.
 * @param count Number of entries to free.
 */
void free_scripts(struct dirent **scripts, int count) {
    for (int i = 0; i < count; i++) {
        free(scripts[i]);
    }
    free(scripts);
}

/**
 * @brief Scans the script directory and returns an array of script files.
 *
 * Filters only regular files using filter().
 *
 * @param scripts_out Output parameter to hold array of script dirent pointers.
 * @return Number of scripts found or -1 on failure.
 */
int scan_scripts(struct dirent ***scripts_out) {
    int count = scandir(DIRECTORY_NAME, scripts_out, filter, alphasort);
    if (count == -1) print_error("Error: Failed to scan script directory.");
    else if(count == 0) print_error("Error: No script files found");
    return count;
}

/**
 * @brief Creates child processes for each drone and starts their execution.
 *
 * This function forks one child process per drone script. Each child process
 * calls `drone_process()` to simulate a drone's behavior.
 *
 * @param scripts List of directory entries representing drone script filenames.
 * @param shared Pointer to shared memory for drone slots.
 * @param pids Array to store the PIDs of the created child processes.
 * @param barrier Shared synchronization barrier for coordinating drone steps.
 * @return the number of drones successfully forked. If a fork fails, returns the number of drones created before the failure.
 */
int make_drones(struct dirent **scripts, SharedDrones* shared, pid_t *pids, Barrier* barrier) {
    for (int i = 0; i < shared->drone_count; i++) {
        pids[i] = fork();

        if (pids[i] < 0) {
            print_error("Error: Fork failed.");
            return i;
        }

        if (pids[i] == 0) {
            // Drone update positions 
            int process_success = drone_process(scripts[i]->d_name, get_drone_slot(shared, i), barrier);
            exit(!process_success);
        }
    }
    return shared->drone_count;
}

/**
 * @brief Coordinates drone execution, detects collisions, and communicates with the report thread.
 *
 * Waits for each drone to report its position via semaphores, tracks drone positions using
 * a hashmap to detect collisions, and signals the report thread with collision data.
 * Also manages a reusable barrier to ensure all drones advance in lockstep.
 *
 * @param shared Pointer to shared memory containing drone slots.
 * @param barrier Pointer to a reusable barrier used to synchronize drone and coordinator.
 * @param sem_ready Array of semaphores used to wait for each drone’s position update.
 * @param collision The maximum allowed number of collisions before simulation is aborted.
 * @param child_pids Array of PIDs of all drone processes.
 */
void coordinate_drones(SharedDrones* shared, Barrier* barrier, sem_t** sem_ready, int collision, int child_pids[]) {
    // Create the HashMap list
    HashMapList list;
    init_hashmap_list(&list);

    // Indicates what drones have ended
    int finished_ids[shared->drone_count];
    memset(finished_ids, 0, sizeof(finished_ids));
    int finished_reads = 0; // Counts the quantity of drones that ended

    // Stores the current timestep and collision quantity
    int timestep = 0;
    int collision_count = 0;

    // Loops through all timesteps
    while(finished_reads < shared->drone_count){

        // Add an HashMap to the list
        append_hashmap(&list, shared->drone_count);

        // Go through each drone
        for(int i = 0; i < shared->drone_count; i++) {

            // Skip if this drone has already finished
            if(finished_ids[i]) continue;

            // Wait until drone writes its point
            sem_wait(sem_ready[i]);

            // Check if we are in the last iteration of the drone
            if(shared->slots[i].status == -1) {
                finished_ids[i] = 1;
                finished_reads++;
            }

            // Add the point to the hash map
            Point3D point = shared->slots[i].point;
            int added = add(&list.tail->map, point, child_pids[i]);

            // Skip to the next iteration if no collision occurred
            if(added) continue;


            // =========== Collision ocurred ===========
            collision_count++;

            // Get the PID of the drone that have colided
            int drone_pid;
            get(&list.tail->map, point, &drone_pid);

            // Notify drones of collision
            if (kill(child_pids[i], SIGUSR1) == -1 || kill(drone_pid, SIGUSR1) == -1) {
                print_error("Error: Failed to send collision message to drone");
            }


            // ======= Notify the report thread =======
            pthread_mutex_lock(&mutex);

            // Wait untill the report has read all data
            while(updated) pthread_cond_wait(&cond_read, &mutex);

            // Update collision data
            collision_data.timestep = timestep;
            collision_data.point = point;
            collision_data.drones[0] = drone_pid;
            collision_data.drones[1] = child_pids[i];

            if(collision_count < collision) collision_data.log_type = 1;
            else {
                collision_data.log_type = 2;
                collision_data.simulation_phase = 2;
            }

            updated = 1;
            pthread_cond_broadcast(&cond_updated); // Wake up the report thread
            pthread_mutex_unlock(&mutex);

            // Check if collisions exceed the threshold
            if(collision_count >= collision) {
                // Kill drone processes
                kill_processes(child_pids, shared->drone_count);

                // Notify user that the threshold has been exceeded
                char msg[64];
                snprintf(msg, sizeof(msg),
                    "Collision threshold exceeded: %d collisions detected!", collision_count);
                print_error(msg);

                // Finish the drone coordination
                finished_reads = shared->drone_count;
                break;
            }
        }

        // Wait for all drones to reach the barrier
        if(finished_reads < shared->drone_count) wait_barrier(barrier);

        timestep++; // Advance the time step
    }

    // ======= Notify the of simulation end =======
    pthread_mutex_lock(&mutex);

    // Wait untill the report has read all data
    while(updated && collision_data.simulation_phase == 1) pthread_cond_wait(&cond_read, &mutex);
    collision_data.simulation_phase = 2;

    updated = 1;
    pthread_cond_broadcast(&cond_updated); // Wake up the report thread
    pthread_mutex_unlock(&mutex);

    free_hashmap_list(&list);
}

/**
 * @brief Thread that initializes and runs the entire drone simulation, including shared memory setup.
 *
 * This thread:
 * - Scans for drone scripts,
 * - Allocates shared memory and semaphores,
 * - Creates child processes for drones,
 * - Starts coordination of the simulation.
 *
 * If an error occurs at any step, it performs necessary cleanup and returns a failure code.
 *
 * @return pointer to dynamically allocated integer (0 on success, -1 on failure).
 */
void* collision_thread() {
    // Stores the return value
    int* return_value = malloc(sizeof(int));
    *return_value = -1;

    struct dirent **scripts = NULL;
    int script_count = scan_scripts(&scripts);
    if (script_count <= 0) pthread_exit((void*) return_value);

    // Make the shared memory for all child processes
    int shm_fd_drones;
    SharedDrones *shared = create_shared_drones(script_count, &shm_fd_drones, DRONE_SHM_NAME, DRONE_SEM_READY);
    if(!shared){
        free_scripts(scripts, script_count);
        pthread_exit((void*) return_value);
    }

    // Make the semaphores
    sem_t* sem_ready[script_count];
    if(open_semaphores(shared, sem_ready) != 0){
        free_scripts(scripts, script_count);
        free_shared_drones(shared, shm_fd_drones, DRONE_SHM_NAME);
        pthread_exit((void*) return_value);
    }

    // Make the shared memory for the barrier
    int shm_fd_barrier;
    Barrier *barrier = create_shared_barrier(&shm_fd_barrier, BARRIER_SHM_NAME, script_count + 1); // Drone processes + coordinator
    if(!barrier){
        free_scripts(scripts, script_count);
        free_shared_drones(shared, shm_fd_drones, DRONE_SHM_NAME);
        pthread_exit((void*) return_value);
    }

    // Stores the process id of each drone
    pid_t child_pids[script_count];

    // Make the child processes and run their code
    int forked_count = make_drones(scripts, shared, child_pids, barrier);
    if (forked_count < script_count) {
        kill_processes(child_pids, forked_count); // Only kill forked children
        free_shared_drones(shared, shm_fd_drones, DRONE_SHM_NAME);
        free_barrier(barrier, shm_fd_barrier, BARRIER_SHM_NAME);
        free_scripts(scripts, script_count);
        pthread_exit((void*) return_value);
    }

    free_scripts(scripts, script_count);

    // Set the initial global values
    pthread_mutex_lock(&mutex);
    drone_ids = child_pids;
    drone_quantity = script_count;
    collision_data.simulation_phase = 1;

    // Awake report thread
    pthread_cond_broadcast(&cond_updated);
    pthread_mutex_unlock(&mutex);

    // Start the drone coordination
    coordinate_drones(shared, barrier, sem_ready, collision_threshold, child_pids);

    // Free the shared memory
    free_shared_drones(shared, shm_fd_drones, DRONE_SHM_NAME);
    free_barrier(barrier, shm_fd_barrier, BARRIER_SHM_NAME);

    // Return success
    *return_value = 0;
    pthread_exit((void*) return_value);
}

/**
 * @brief Thread responsible for logging collisions and generating the final simulation report.
 *
 * This thread waits for collision updates signaled by the coordinator thread. For each collision,
 * it logs messages and accumulates data for a final report. It terminates once the simulation ends.
 */
void* report_thread() {
    
    // Wait for the initial values to be set
    pthread_mutex_lock(&mutex);
    while(collision_data.simulation_phase == 0) pthread_cond_wait(&cond_updated, &mutex);
    pthread_mutex_unlock(&mutex);

    // Create the report struct
    SimulationReport report;
    init_report(&report, drone_quantity, collision_threshold, drone_ids);

    // Loop while simulation is reporting collisions
    pthread_mutex_lock(&mutex);
    while(collision_data.simulation_phase == 1 || collision_data.log_type > 0) {
        while(!updated) pthread_cond_wait(&cond_updated, &mutex); // Wait for collision notification

        // Get the type of logging to be done
        if(collision_data.log_type > 0) {

            // Add collision to report
            add_collision(&report, collision_data.timestep, collision_data.point, collision_data.drones[0], collision_data.drones[1]);

            // Make the collision warning log
            char msg[256];
            snprintf(msg, sizeof(msg),
                "Timestep %3d: Collision detected at (%d, %d, %d) between drone \"%d\" and drone \"%d\"",
                collision_data.timestep, collision_data.point.x, collision_data.point.y, collision_data.point.z, 
                collision_data.drones[0], collision_data.drones[1]);
            log_message(msg, LOG_WARNING);
            
            // Make collision error log
            if(collision_data.log_type == 2) {
                snprintf(msg, sizeof(msg),
                    "Collision threshold exceeded: %d collisions detected", report.collision_count);
                log_message(msg, LOG_ERROR);
                break;
            }
            collision_data.log_type = 0;
        }

        updated = 0;
        pthread_cond_signal(&cond_read);
    }
    pthread_mutex_unlock(&mutex);

    // Write the simulation report
    write_simulation_report(&report);
    free_report(&report);

    pthread_exit(NULL);
}

/**
 * @brief Entry point to launch the drone simulation.
 *
 * Initializes synchronization primitives, launches both the collision detection and
 * report threads, and waits for them to complete. Ensures proper cleanup afterward.
 *
 * @param collision Maximum allowed number of collisions before aborting the simulation.
 * @return 0 if the simulation completes successfully, -1 if it fails to start.
 */
int start_simulation(int collision) {
    // Stores the thread ids
    pthread_t collision_id, report_id;

    // Initializes the global variables
    collision_threshold = collision;
    collision_data.simulation_phase = 0;

    // Initialize mutex for thread synchronization
    pthread_mutex_init(&mutex, NULL);
    
    // Initialize a condition variables for thread synchronization
    pthread_cond_init(&cond_updated, NULL);
    pthread_cond_init(&cond_read, NULL);

    // Create thread for the collision detection function
    pthread_create(&collision_id, NULL, collision_thread, NULL);

    // Create thread for report function
    pthread_create(&report_id, NULL, report_thread, NULL);

    // Wait for collision detection thread to finish
    int* return_value;
    pthread_join(collision_id, (void**) &return_value);
    if(*return_value == -1){
        pthread_cancel(report_id); // Kill report thread (SCOMP2425-TP11.pdf pag.19)
        free(return_value);
        return -1;
    }
    free(return_value);

    // Wait for report thread to finish
    pthread_join(report_id, NULL);

    // Remove the mutex and conditional variables
    pthread_mutex_destroy(&mutex);
    pthread_cond_destroy(&cond_updated);
    pthread_cond_destroy(&cond_read);
    
    return 0;
}