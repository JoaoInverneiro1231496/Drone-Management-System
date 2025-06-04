// Header guard to avoid multiple inclusion 
#ifndef STRING_HANDLER_H
#define STRING_HANDLER_H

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
char* string_dup(const char* source);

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
int str_split(char* string, char*** split_string, const char* delim);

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
char* append_string(char* original, const char* addition);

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
char* append_formatted(char* original, const char* format, ...);

#endif