// Header guard to avoid multiple inclusion 
#ifndef HASHMAP_H
#define HASHMAP_H

#include "Point3D.h"

/**
 * @brief Represents the state of a hash table slot.
 */
typedef enum { 
    EMPTY,      /**< Slot is empty and has never been used >*/
    OCCUPIED,   /**< Slot currently holds a valid entry >*/
    DELETED     /**< Slot previously held a value but has been deleted >*/
} SlotState;

/**
 * @brief Represents a single entry in the hash map.
 */
typedef struct {
    Point3D key;        /**< The 3D point key >*/
    int value;          /**< The integer value associated with the key >*/
    SlotState state;    /**< The state of this slot >*/
} Entry;

/**
 * @brief Hash map structure using open addressing with linear probing.
 */
typedef struct {
    Entry* table;       /**< Array of hash table entries >*/
    int table_size;     /**< Size of the hash table >*/
} HashMap;

/**
 * @brief Hash function for a 3D point.
 *
 * Combines the x, y, and z coordinates using large prime multipliers and XOR.
 *
 * @param p The Point3D to hash.
 * @param table_size The size of the hash table.
 * @return A hash value in the range [0, table_size - 1].
 */
int hash_point(Point3D p, int table_size);

/**
 * @brief Initializes a hash map with a size at least twice the given minimum capacity.
 *
 * Allocates the internal table and sets all entries to EMPTY.
 *
 * @param map Pointer to the HashMap to initialize.
 * @param min_capacity The minimum number of entries expected to be stored.
 */
void init_map(HashMap* map, int min_capacity);

/**
 * @brief Retrieves the value associated with a given key.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to search for.
 * @param out_value Pointer to store the found value.
 * @return 1 if the key was found and the value was set, 0 otherwise.
 */
int get(HashMap* map, Point3D key, int* out_value);

/**
 * @brief Checks if the given key exists in the hash map.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to search for.
 * @return 1 if the key exists, 0 otherwise.
 */
int contains(HashMap* map, Point3D key);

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
int add(HashMap* map, Point3D key, int value);

/**
 * @brief Removes a key (and its associated value) from the hash map.
 *
 * Marks the slot as DELETED to support open addressing.
 *
 * @param map Pointer to the HashMap.
 * @param key The Point3D key to remove.
 * @return 1 if the key was found and removed, 0 otherwise.
 */
int remove_key(HashMap* map, Point3D key);

/**
 * @brief Frees the memory used by the hash map.
 *
 * @param map The hash map to clean up.
 */
void free_map(HashMap* map);

#endif 