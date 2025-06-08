#include <stdio.h>
#include <stdlib.h>

#include "../../include/test_config.h"
#include "../../include/test_helper.h"
#include "../../../include/LinkedList.h"

#include "../../include/LinkedList_test.h"

int test_list_head_is_null_after_init() {
    HashMapList list;
    init_hashmap_list(&list);
    return assert_null("test_list_head_is_null_after_init", list.head);
}

int test_list_tail_is_null_after_init() {
    HashMapList list;
    init_hashmap_list(&list);
    return assert_null("test_list_tail_is_null_after_init", list.tail);
}

int test_append_sets_head() {
    HashMapList list;
    init_hashmap_list(&list);
    append_hashmap(&list, 5);
    int result = (list.head != NULL);
    free_hashmap_list(&list);
    return assert_true("test_append_sets_head", result);
}

int test_append_sets_tail() {
    HashMapList list;
    init_hashmap_list(&list);
    append_hashmap(&list, 5);
    int result = (list.tail != NULL);
    free_hashmap_list(&list);
    return assert_true("test_append_sets_tail", result);
}

int test_append_one_node_head_equals_tail() {
    HashMapList list;
    init_hashmap_list(&list);
    append_hashmap(&list, 5);
    int result = (list.head == list.tail);
    free_hashmap_list(&list);
    return assert_true("test_append_one_node_head_equals_tail", result);
}

int test_append_stores_data_correctly() {
    HashMapList list;
    init_hashmap_list(&list);
    append_hashmap(&list, 5);
    Point3D p = {1, 2, 3};
    int added = add(&list.head->map, p, 42);
    free_hashmap_list(&list);
    return assert_true("test_append_stores_data_correctly", added);
}

int test_append_multiple_nodes_count() {
    HashMapList list;
    init_hashmap_list(&list);
    append_hashmap(&list, 3);
    append_hashmap(&list, 3);
    append_hashmap(&list, 3);

    int count = 0;
    for (HashMapNode* n = list.head; n; n = n->next)
        count++;

    free_hashmap_list(&list);
    return assert_int_equal("test_append_multiple_nodes_count", 3, count);
}

int test_append_multiple_nodes_head_not_tail() {
    HashMapList list;
    init_hashmap_list(&list);
    append_hashmap(&list, 3);
    append_hashmap(&list, 3);
    append_hashmap(&list, 3);

    int not_equal = (list.head != list.tail);
    free_hashmap_list(&list);
    return assert_true("test_append_multiple_nodes_head_not_tail", not_equal);
}

void linkedlist_tester() {
    int total = 0;
    int passed = 0;

    printf("\n\n%sRunning tests for LinkedList.c%s\n", BLUE, RESET);

    passed += test_list_head_is_null_after_init(); total++;
    passed += test_list_tail_is_null_after_init(); total++;
    passed += test_append_sets_head(); total++;
    passed += test_append_sets_tail(); total++;
    passed += test_append_one_node_head_equals_tail(); total++;
    passed += test_append_stores_data_correctly(); total++;
    passed += test_append_multiple_nodes_count(); total++;
    passed += test_append_multiple_nodes_head_not_tail(); total++;

    print_summary(passed, total);
}