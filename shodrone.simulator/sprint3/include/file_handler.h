// Header guard to avoid multiple inclusion 
#ifndef FILE_HANDLER_H
#define FILE_HANDLER_H 

/**
 * @brief Writes a null-terminated string to a specified file.
 *
 * Opens the file in write mode, writes the provided text, and closes the file.
 * If the file cannot be opened, an error message is printed.
 *
 * @param filename The path to the file to write.
 * @param text The text content to write into the file.
 * @return 0 on success, -1 on failure.
 */
int write_file(const char *filename, const char *text);

/**
 * @brief Reads the entire contents of a text file into a dynamically allocated buffer.
 *
 * The caller is responsible for freeing the returned buffer.
 * On failure, prints an error and returns NULL.
 *
 * @param filename The path to the file to read.
 * @return A pointer to a null-terminated buffer containing the file contents,
 *         or NULL on failure.
 */
char* read_file(const char *filename);

/**
 * @brief Recursively deletes a file or directory and all its contents.
 *
 * If the path is a directory, its contents are removed recursively
 * before the directory itself is deleted. Handles files and symbolic links as well.
 *
 * @param path The path to the file or directory to remove.
 * @return 0 on success, -1 on failure.
 */
int remove_all(const char *path);

/**
 * @brief Deletes all contents inside a directory without deleting the directory itself.
 *
 * This function opens the specified directory, iterates through its contents,
 * and recursively deletes each item using `remove_all()`.
 *
 * @param dir_path The path to the directory whose contents should be removed.
 * @return 0 on success, -1 on failure.
 */
int clean_dir(const char *dir_path);

/**
 * @brief Creates a directory if it does not already exist.
 *
 * This function checks whether a directory at the specified path exists.
 * If it does not exist, it attempts to create the directory with permissions 0777.
 *
 * @param dir_path The path of the directory to check or create.
 * @return int Returns 0 if the directory already exists or was created successfully,
 *             and -1 if the directory creation failed.
 */
int create_dir(const char *dir_path);

#endif 