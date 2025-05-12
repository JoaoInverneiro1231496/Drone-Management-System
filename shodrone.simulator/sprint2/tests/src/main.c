#include <stdio.h>
#include <stdlib.h>

#include "../include/string_handler_test.h"
#include "../include/file_handler_test.h"
#include "../include/random_test.h"
#include "../include/report_test.h"

int main(int argc, char *argv[]) {
    (void) argc;
    (void) argv;

    // Util
    string_handler_tester();
    file_handler_tester();

    // File generation
    random_tester();
    report_tester();

}