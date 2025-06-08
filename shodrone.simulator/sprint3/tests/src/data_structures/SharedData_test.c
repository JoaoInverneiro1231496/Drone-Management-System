#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <semaphore.h>
#include <sys/mman.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/Barrier.h"
#include "../../../include/SharedData.h"

#include "../../include/SharedData_test.h"

#define SHM_NAME_TEST "/test_shared_drones"
#define SEM_BASE_NAME_TEST "/test_sem_ready_"
#define BARRIER_SHM_NAME_TEST "/test_barrier"

int test_create_shared_drones_initializes_status_and_names() {
    int shm_fd;
    SharedDrones* shared = create_shared_drones(3, &shm_fd, SHM_NAME_TEST, SEM_BASE_NAME_TEST);
    int ok = shared && shared->drone_count == 3;

    for (int i = 0; i < 3 && ok; i++) {
        ok &= (shared->slots[i].status == 0);
        char expected[BUFFER_SIZE];
        snprintf(expected, BUFFER_SIZE, "%s%d", SEM_BASE_NAME_TEST, i);
        ok &= (strcmp(shared->slots[i].sem_ready_name, expected) == 0);
    }

    free_shared_drones(shared, shm_fd, SHM_NAME_TEST);
    return assert_true("test_create_shared_drones_initializes_status_and_names", ok);
}

int test_open_semaphores_opens_all_ready_sems() {
    int shm_fd;
    SharedDrones* shared = create_shared_drones(2, &shm_fd, SHM_NAME_TEST, SEM_BASE_NAME_TEST);
    sem_t* sems[2] = {NULL};

    int result = open_semaphores(shared, sems);

    for (int i = 0; i < 2; i++) {
        if (sems[i] && sems[i] != SEM_FAILED) sem_close(sems[i]);
    }
    int ok = (result == 0);

    free_shared_drones(shared, shm_fd, SHM_NAME_TEST);
    return assert_true("test_open_semaphores_opens_all_ready_sems", ok);
}

int test_get_drone_slot_returns_correct_pointer() {
    int shm_fd;
    SharedDrones* shared = create_shared_drones(2, &shm_fd, SHM_NAME_TEST, SEM_BASE_NAME_TEST);
    DroneSlot* slot = get_drone_slot(shared, 1);
    int ok = (slot != NULL && slot == &shared->slots[1]);

    free_shared_drones(shared, shm_fd, SHM_NAME_TEST);
    return assert_true("test_get_drone_slot_returns_correct_pointer", ok);
}

int test_get_drone_slot_rejects_invalid_index() {
    int shm_fd;
    SharedDrones* shared = create_shared_drones(2, &shm_fd, SHM_NAME_TEST, SEM_BASE_NAME_TEST);
    int ok = (get_drone_slot(shared, -1) == NULL && get_drone_slot(shared, 2) == NULL);

    free_shared_drones(shared, shm_fd, SHM_NAME_TEST);
    return assert_true("test_get_drone_slot_rejects_invalid_index", ok);
}

int test_create_shared_barrier_initializes_correctly() {
    int shm_fd;
    Barrier* b = create_shared_barrier(&shm_fd, BARRIER_SHM_NAME_TEST, 4);
    int ok = (b && b->total == 4 && b->count == 0);

    free_barrier(b, shm_fd, BARRIER_SHM_NAME_TEST);
    return assert_true("test_create_shared_barrier_initializes_correctly", ok);
}

void shared_data_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for SharedData.c %s\n", BLUE, RESET);

    passed += test_create_shared_drones_initializes_status_and_names(); total++;
    passed += test_open_semaphores_opens_all_ready_sems(); total++;
    passed += test_get_drone_slot_returns_correct_pointer(); total++;
    passed += test_get_drone_slot_rejects_invalid_index(); total++;
    passed += test_create_shared_barrier_initializes_correctly(); total++;

    print_summary(passed, total);
}