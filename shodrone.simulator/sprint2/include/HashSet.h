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
 * @brief Represents an entry in the hash set.
 *
 * Contains a 3D point and its current slot state.
 */
typedef struct {
    Point3D point;      /**< The point stored in this slot >*/
    SlotState state;    /**< The state of this slot >*/
} Entry;

/**
 * @brief Represents a hash set for storing 3D points.
 *
 * Uses open addressing for collision resolution.
 */
typedef struct {
    Entry* table;       /**< Array of hash table entries >*/
    int table_size;     /**< Size of the hash table >*/
} HashSet;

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
 * @brief Initializes a HashSet with a size based on the minimum capacity.
 *
 * The actual size will be the next prime number after twice the requested capacity.
 *
 * @param set Pointer to the HashSet to initialize.
 * @param min_capacity Minimum number of expected entries.
 */
void init_set(HashSet* set, int initial_capacity);


/**
 * @brief Checks if a 3D point is present in the hash set.
 *
 * Uses linear probing to search for the point.
 *
 * @param set The hash set to search.
 * @param key The 3D point to look for.
 * @return 1 if the point is found, 0 otherwise.
 */
int contains(HashSet* set, Point3D key);


/**
 * @brief Adds a 3D point to the hash set if not already present.
 *
 * Performs linear probing to find a suitable slot.
 *
 * @param set The hash set to add to.
 * @param key The point to add.
 * @return 1 if the point was successfully added, 0 if it was already present or the set is full.
 */
int add(HashSet* set, Point3D key);

/**
 * @brief Removes a 3D point from the hash set if present.
 *
 * Marks the slot as DELETED so probing chains remain valid.
 *
 * @param set The hash set to remove from.
 * @param key The point to remove.
 */
void remove_point(HashSet* set, Point3D key);

/**
 * @brief Frees the memory used by the hash set.
 *
 * @param set The hash set to clean up.
 */
void free_set(HashSet* set);