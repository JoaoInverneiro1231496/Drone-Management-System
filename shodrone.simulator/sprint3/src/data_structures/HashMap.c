#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#include "../../include/console_handler.h"

#include "../../include/HashMap.h"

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
 * @brief Initializes a hash map with a size at least twice the given minimum capacity.
 *
 * Allocates the internal table and sets all entries to EMPTY.
 *
 * @param map Pointer to the HashMap to initialize.
 * @param min_capacity The minimum number of entries expected to be stored.
 */
void init_map(HashMap* map, int min_capacity) {
    map->table_size = prime(min_capacity * 2);
    map->table = malloc(map->table_size * sizeof(Entry));
    for (int i = 0; i < map->table_size; ++i) {
        map->table[i].state = EMPTY;
    }
}

/**
 * @brief Retrieves the value associated with a given key.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to search for.
 * @param out_value Pointer to store the found value.
 * @return 1 if the key was found and the value was set, 0 otherwise.
 */
int get(HashMap* map, Point3D key, int* out_value) {
    int index = hash_point(key, map->table_size);
    for (int i = 0; i < map->table_size; ++i) {
        int probe = (index + i) % map->table_size;
        
        if (map->table[probe].state == EMPTY) return 0;
        if (map->table[probe].state == OCCUPIED && points_equal(map->table[probe].key, key)){
            *out_value = map->table[probe].value;
            return 1;
        } 
    }
    return 0;
}

/**
 * @brief Checks if the given key exists in the hash map.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to search for.
 * @return 1 if the key exists, 0 otherwise.
 */
int contains(HashMap* map, Point3D key) {
    int dummy;
    return get(map, key, &dummy);
}

/**
 * @brief Adds a key-value pair to the hash map.
 *
 * If the key already exists, it does not overwrite the value.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to insert.
 * @param value The value to associate with the key.
 * @return 1 if the key-value pair was successfully added, 0 if the key already exists or the table is full.
 */
int add(HashMap* map, Point3D key, int value) {
    if (contains(map, key)) return 0;

    int index = hash_point(key, map->table_size);
    for (int i = 0; i < map->table_size; ++i) {
        int probe = (index + i) % map->table_size;
        if (map->table[probe].state != OCCUPIED) {
            map->table[probe].key = key;
            map->table[probe].value = value;
            map->table[probe].state = OCCUPIED;
            return 1;
        }
    }

    // HashMap set full
    print_error("Error: The HashMap is full");
    return 0;
}

/**
 * @brief Removes a key (and its associated value) from the hash map.
 *
 * Marks the slot as DELETED to support open addressing.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to remove.
 * @return 1 if the key was found and removed, 0 otherwise.
 */
int remove_key(HashMap* map, Point3D key) {
    int index = hash_point(key, map->table_size);

    for (int i = 0; i < map->table_size; ++i) {
        int probe = (index + i) % map->table_size;

        if (map->table[probe].state == EMPTY) return 0;
        if (map->table[probe].state == OCCUPIED && points_equal(map->table[probe].key, key)) {
            map->table[probe].state = DELETED;
            return 1;
        }
    }

    return 0;
}

/**
 * @brief Frees the memory used by the hash map.
 *
 * @param map The hash map to clean up.
 */
void free_map(HashMap* map) {
    free(map->table);
}