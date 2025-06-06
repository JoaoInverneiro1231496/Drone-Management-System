#include <stdio.h>
#include <stdlib.h>

#include "../../include/LinkedList.h"

/**
 * @brief Initializes a HashMapList to be empty.
 *
 * Sets both head and tail to NULL.
 *
 * @param list Pointer to the HashMapList to initialize.
 */
void init_hashmap_list(HashMapList* list) {
    list->head = NULL;
    list->tail = NULL;
}

/**
 * @brief Appends a new HashMap to the end of the list.
 *
 * The new node is allocated and initialized with the given capacity.
 *
 * @param list Pointer to the HashMapList.
 * @param capacity Minimum capacity for the new HashMap.
 */
void append_hashmap(HashMapList* list, int capacity) {
    // Allocate new node
    HashMapNode* node = malloc(sizeof(HashMapNode));
    init_map(&node->map, capacity); // Initialize internal HashMap
    node->next = NULL;

    // If list isn't empty, add after current tail
    if (list->tail) {
        list->tail->next = node;
    } else {
        list->head = node; // First node becomes head
    }

    list->tail = node; // Always update tail to new node
}

/**
 * @brief Frees all memory associated with a HashMapList.
 *
 * Recursively frees all nodes and their internal HashMaps.
 *
 * @param list Pointer to the HashMapList to free.
 */
void free_hashmap_list(HashMapList* list) {
    HashMapNode* current = list->head;
    while (current) {
        HashMapNode* next = current->next;
        free_map(&current->map); // Free internal HashMap
        free(current);
        current = next;
    }
    list->head = NULL;
    list->tail = NULL;
}