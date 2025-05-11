#include <stdio.h>
#include <stdlib.h>

#include "../include/string_handler_test.h"
#include "../include/file_handler_test.h"

int main(int argc, char *argv[]) {
    (void) argc;
    (void) argv;
    // Call test file

    string_handler_tester();
    file_handler_tester();

}