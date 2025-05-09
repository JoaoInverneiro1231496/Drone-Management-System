#include "HashSet.h"

/**
 * @brief A node in a singly linked list that contains a HashSet.
 */
typedef struct HashSetNode {
    HashSet set;               /**< The hash set stored in this node >*/
    struct HashSetNode* next;  /**< Pointer to the next node in the list >*/
} HashSetNode;

/**
 * @brief A singly linked list of HashSets with head and tail pointers.
 *
 * Allows O(1) append operations via the tail pointer.
 */
typedef struct {
    HashSetNode* head;  /**< Pointer to the first node in the list >*/
    HashSetNode* tail;  /**< Pointer to the last node in the list >*/
} HashSetList;

/**
 * @brief Initializes a HashSetList to be empty.
 *
 * Sets both head and tail to NULL.
 *
 * @param list Pointer to the HashSetList to initialize.
 */
void init_hashset_list(HashSetList* list);

/**
 * @brief Appends a new HashSet to the end of the list.
 *
 * The new node is allocated and initialized with the given capacity.
 *
 * @param list Pointer to the HashSetList.
 * @param capacity Minimum capacity for the new HashSet.
 */
void append_hashset(HashSetList* list, int capacity);

/**
 * @brief Frees all memory associated with a HashSetList.
 *
 * Recursively frees all nodes and their internal HashSets.
 *
 * @param list Pointer to the HashSetList to free.
 */
void free_hashset_list(HashSetList* list);