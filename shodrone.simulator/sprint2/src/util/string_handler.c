#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>

#include "../../include/string_handler.h"

/**
 * @brief Returns a duplicated string.
 * 
 * This function returns a pointer to a duplicated version of the provided string.
 * It is an alternative to the standard `strdup` function.
 *
 * @param source The string to be duplicated.
 * 
 * @return A pointer to the duplicated string.
 */
char* string_dup(const char* source) {
	// Space for length plus null
	char* desteny = malloc(strlen(source) + 1);
	
	// Check if it has memory
	if (desteny == NULL) return NULL;		

	// Copy the characters
	strcpy(desteny, source);   

	// Return the new string
	return desteny;
}

/**
 * @brief Splits a string by a given delimiter.
 *
 * @param string The string to be split.
 * @param split_string The array where the split strings will be stored.
 * @param delim The delimiter used to split the string.
 *
 * @return The size of the array containing the split strings.
 * 
 * @see string_dup
 */
int str_split(char* string, char*** split_string, const char* delim) {
    int array_size = 0;
    char* token;
    char* rest = string;

    while ((token = strtok_r(rest, delim, &rest))) {
        array_size++;
        *split_string = realloc(*split_string, array_size * sizeof(char*));
        (*split_string)[array_size - 1] = string_dup(token);
    }

    return array_size;
}

/**
 * @brief Appends a string to an existing dynamically allocated string.
 *
 * This function appends the content of `addition` to `original`, reallocating memory
 * as needed. If `original` is NULL, a new string is created. The caller is responsible
 * for freeing the returned string.
 *
 * @param original The original dynamically allocated string (can be NULL).
 * @param addition The string to append (must not be NULL).
 * @return A pointer to the new concatenated string, or NULL on failure.
 */
char* append_string(char* original, const char* addition) {
    if (!addition) return original;  // Nothing to append

    size_t original_len = original ? strlen(original) : 0;
    size_t addition_len = strlen(addition);

    // Allocate new memory
    char* new_str = realloc(original, original_len + addition_len + 1);
    if (!new_str) {
        free(original);  // Free old memory to prevent leaks
        return NULL;
    }

    // If original was NULL, initialize the new string
    if (original == NULL) {
        new_str[0] = '\0';
    }

    // Append the new content
    strcat(new_str, addition);

    return new_str;
}

/**
 * @brief Appends a formatted string to an existing dynamically allocated string.
 *
 * This function formats a string using printf-style formatting and appends it
 * to the end of an existing string. Memory for the result is dynamically reallocated
 * inside `append_string`. The original string can be NULL.
 *
 * @param original The original string to append to. Can be NULL.
 * @param format The format string (like printf).
 * @param ... The values to format into the string.
 * @return A newly allocated string with the formatted text appended.
 *         The caller is responsible for freeing the result.
 */
char* append_formatted(char* original, const char* format, ...) {
    va_list args;
    va_start(args, format);

    // Get size needed
    va_list args_copy;
    va_copy(args_copy, args);
    int needed = vsnprintf(NULL, 0, format, args_copy);
    va_end(args_copy);

    if (needed < 0) {
        va_end(args);
        return original;
    }

    // Allocate temp buffer
    char *temp = malloc(needed + 1);
    if (!temp) {
        va_end(args);
        return original;
    }

    vsnprintf(temp, needed + 1, format, args);
    va_end(args);

    // Append the string
    char *result = append_string(original, temp);
    free(temp);
    return result;
}