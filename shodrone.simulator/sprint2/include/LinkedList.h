// Header guard to avoid multiple inclusion 
#ifndef LINKEDLIST_H
#define LINKEDLIST_H

#include "HashMap.h"

/**
 * @brief A node in a singly linked list that contains a HashMap.
 */
typedef struct HashMapNode {
    HashMap map;               /**< The hash map stored in this node >*/
    struct HashMapNode* next;  /**< Pointer to the next node in the list >*/
} HashMapNode;

/**
 * @brief A singly linked list of HashMaps with head and tail pointers.
 *
 * Allows O(1) append operations via the tail pointer.
 */
typedef struct {
    HashMapNode* head;  /**< Pointer to the first node in the list >*/
    HashMapNode* tail;  /**< Pointer to the last node in the list >*/
} HashMapList;

/**
 * @brief Initializes a HashMapList to be empty.
 *
 * Sets both head and tail to NULL.
 *
 * @param list Pointer to the HashMapList to initialize.
 */
void init_hashmap_list(HashMapList* list);

/**
 * @brief Appends a new HashMap to the end of the list.
 *
 * The new node is allocated and initialized with the given capacity.
 *
 * @param list Pointer to the HashMapList.
 * @param capacity Minimum capacity for the new HashMap.
 */
void append_hashmap(HashMapList* list, int capacity);

/**
 * @brief Frees all memory associated with a HashMapList.
 *
 * Recursively frees all nodes and their internal HashMaps.
 *
 * @param list Pointer to the HashMapList to free.
 */
void free_hashmap_list(HashMapList* list);

#endif 