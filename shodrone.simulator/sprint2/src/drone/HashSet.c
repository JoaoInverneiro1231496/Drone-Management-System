#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#include "../../include/console_handler.h"

#include "../../include/HashSet.h"

/**
 * @brief Finds the next prime number greater than or equal to n.
 *
 * Used to determine an appropriate size for the hash table to reduce collisions.
 *
 * @param n The minimum number to start checking from.
 * @return The next prime number ≥ n.
 */
int prime(int n) {
    // If n is less than or equal to 2, the smallest prime is 2
    if (n <= 2) return 2;

    // Start with an odd number (even numbers > 2 aren't prime)
    if (n % 2 == 0) n++;

    while (1) {
        int isPrime = 1;
        for (int j = 2; j <= sqrt(n); j++) {
            if (n % j == 0) {
                isPrime = 0;
                break;
            }
        }
        if (isPrime) return n; // If prime, return 

        n += 2; // Only check odd numbers
    }
}

/**
 * @brief Hash function for a 3D point.
 *
 * Combines the x, y, and z coordinates using large prime multipliers and XOR.
 *
 * @param p The Point3D to hash.
 * @param table_size The size of the hash table.
 * @return A hash value in the range [0, table_size - 1].
 */
int hash_point(Point3D p, int table_size) {
    return abs((p.x * 73856093) ^ (p.y * 19349663) ^ (p.z * 83492791)) % table_size;
}

/**
 * @brief Initializes a HashSet with a size based on the minimum capacity.
 *
 * The actual size will be the next prime number after twice the requested capacity.
 *
 * @param set Pointer to the HashSet to initialize.
 * @param min_capacity Minimum number of expected entries.
 */
void init_set(HashSet* set, int min_capacity) {
    set->table_size = prime(min_capacity * 2);
    set->table = malloc(set->table_size * sizeof(Entry));
    for (int i = 0; i < set->table_size; ++i) {
        set->table[i].state = EMPTY;
    }
}


/**
 * @brief Checks if a 3D point is present in the hash set.
 *
 * Uses linear probing to search for the point.
 *
 * @param set The hash set to search.
 * @param key The 3D point to look for.
 * @return 1 if the point is found, 0 otherwise.
 */
int contains(HashSet* set, Point3D key) {
    int index = hash_point(key, set->table_size);
    for (int i = 0; i < set->table_size; ++i) {
        int probe = (index + i) % set->table_size;
        if (set->table[probe].state == EMPTY) return 0;
        if (set->table[probe].state == OCCUPIED &&
            points_equal(set->table[probe].point, key)) return 1;
    }
    return 0;
}


/**
 * @brief Adds a 3D point to the hash set if not already present.
 *
 * Performs linear probing to find a suitable slot.
 *
 * @param set The hash set to add to.
 * @param key The point to add.
 * @return 1 if the point was successfully added, 0 if it was already present or the set is full.
 */
int add(HashSet* set, Point3D key) {
    if (contains(set, key)) return 0;

    int index = hash_point(key, set->table_size);
    for (int i = 0; i < set->table_size; ++i) {
        int probe = (index + i) % set->table_size;
        if (set->table[probe].state != OCCUPIED) {
            set->table[probe].point = key;
            set->table[probe].state = OCCUPIED;
            return 1;
        }
    }

    // Hashset set full
    print_error("Error: The HashSet is full");
    return 0;
}

/**
 * @brief Removes a 3D point from the hash set if present.
 *
 * Marks the slot as DELETED so probing chains remain valid.
 *
 * @param set The hash set to remove from.
 * @param key The point to remove.
 */
void remove_point(HashSet* set, Point3D key) {
    int index = hash_point(key, set->table_size);
    for (int i = 0; i < set->table_size; ++i) {
        int probe = (index + i) % set->table_size;
        if (set->table[probe].state == EMPTY) return;
        if (set->table[probe].state == OCCUPIED &&
            points_equal(set->table[probe].point, key)) {
            set->table[probe].state = DELETED;
            return;
        }
    }
}

/**
 * @brief Frees the memory used by the hash set.
 *
 * @param set The hash set to clean up.
 */
void free_set(HashSet* set) {
    free(set->table);
}