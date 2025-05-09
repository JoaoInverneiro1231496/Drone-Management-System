#include <stdio.h>
#include <stdlib.h>

#include "../../include/LinkedList.h"

/**
 * @brief Initializes a HashSetList to be empty.
 *
 * Sets both head and tail to NULL.
 *
 * @param list Pointer to the HashSetList to initialize.
 */
void init_hashset_list(HashSetList* list) {
    list->head = NULL;
    list->tail = NULL;
}


/**
 * @brief Appends a new HashSet to the end of the list.
 *
 * The new node is allocated and initialized with the given capacity.
 *
 * @param list Pointer to the HashSetList.
 * @param capacity Minimum capacity for the new HashSet.
 */
void append_hashset(HashSetList* list, int capacity) {
    // Allocate new node
    HashSetNode* node = malloc(sizeof(HashSetNode));
    init_set(&node->set, capacity); // Initialize internal HashSet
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
 * @brief Frees all memory associated with a HashSetList.
 *
 * Recursively frees all nodes and their internal HashSets.
 *
 * @param list Pointer to the HashSetList to free.
 */
void free_hashset_list(HashSetList* list) {
    HashSetNode* current = list->head;
    while (current) {
        HashSetNode* next = current->next;
        free_set(&current->set); // Free internal HashSet
        free(current);
        current = next;
    }
    list->head = NULL;
    list->tail = NULL;
}