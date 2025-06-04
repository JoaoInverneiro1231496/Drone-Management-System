#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <dirent.h>
#include <sys/stat.h>

#include "../../include/file_handler.h"
#include "../../include/console_handler.h"

/**
 * @brief Writes a null-terminated string to a specified file.
 *
 * Opens the file in append mode, writes the provided text, and closes the file.
 * If the file cannot be opened, an error message is printed.
 *
 * @param filename The path to the file to write.
 * @param text The text content to write into the file.
 * @return 0 on success, -1 on failure.
 */
int write_file(const char *filename, const char *text) {
    FILE *fp = fopen(filename, "a");
    if(fp == NULL){
        print_error_value("Failed to open file for writing", filename);
        return -1;
    }

    fprintf(fp, "%s", text);
    fflush(fp); // Ensure content is writen immediatly
    fclose(fp);
    
    return 0;
}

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
char* read_file(const char *filename) {
    FILE *fp = fopen(filename, "r");
    if(fp == NULL){
        print_error_value("Failed to open file for reading", filename);
        return NULL;
    }

    // Seek end to determine file length
    fseek(fp, 0, SEEK_END);
    long length = ftell(fp); // Get file size
    rewind(fp);              // Reset pointer to beginning

    // Allocate memory for the file contents
    char *buffer = (char *)malloc(length + 1);
    if (buffer == NULL) {
        print_error("Failed to allocate buffer");
        fclose(fp);
        return NULL;
    }

    // Read file contents into buffer
    fread(buffer, 1, length, fp);
    buffer[length] = '\0';  // Null-terminate the string

    fclose(fp);
    return buffer;
}

/**
 * @brief Recursively deletes a file or directory and all its contents.
 *
 * If the path is a directory, its contents are removed recursively
 * before the directory itself is deleted. Handles files and symbolic links as well.
 *
 * @param path The path to the file or directory to remove.
 * @return 0 on success, -1 on failure.
 */
int remove_all(const char *path) {
    struct stat statbuf;

    // Get information about the path
    if (lstat(path, &statbuf) != 0) {
        print_error_value("Error: lstat failed on", path);
        return -1;
    }

    if (S_ISDIR(statbuf.st_mode)) {
        // Path is a directory, open it and process contents
        DIR *dir = opendir(path);
        if (!dir) {
            print_error_value("Error: Cannot open subdirectory", path);
            return -1;
        }

        struct dirent *entry;
        char child_path[4096];

        while ((entry = readdir(dir)) != NULL) {
            // Skip "." and ".."
            if (strcmp(entry->d_name, ".") == 0 || strcmp(entry->d_name, "..") == 0)
                continue;

            snprintf(child_path, sizeof(child_path), "%s/%s", path, entry->d_name);

            if (remove_all(child_path) != 0) {
                print_error_value("Warning: Failed to remove", child_path);
                closedir(dir);
                return -1;
            }
        }

        closedir(dir);

        // After removing contents, remove the empty directory
        if (rmdir(path) != 0) {
            print_error_value("Error: Failed to remove directory", path);
            return -1;
        }
    } else {
        // It's a file or symlink, remove it
        if (unlink(path) != 0) {
            print_error_value("Error: Failed to remove file", path);
            return -1;
        }
    }

    return 0;
}

/**
 * @brief Deletes all contents inside a directory without deleting the directory itself.
 *
 * This function opens the specified directory, iterates through its contents,
 * and recursively deletes each item using `remove_all()`.
 *
 * @param dir_path The path to the directory whose contents should be removed.
 * @return 0 on success, -1 on failure.
 */
int clean_dir(const char *dir_path) {
    DIR *dir = opendir(dir_path);
    if (!dir) {
        print_error_value("Error: Cannot open directory", dir_path);
        return -1;
    }

    struct dirent *entry;
    char full_path[4096];  // Buffer for building full path to each item

    // Loop through all entries in the directory
    while ((entry = readdir(dir)) != NULL) {
        // Skip "." and ".." to prevent infinite loops
        if (strcmp(entry->d_name, ".") == 0 || strcmp(entry->d_name, "..") == 0)
            continue;

        // Construct the full path of the entry
        snprintf(full_path, sizeof(full_path), "%s/%s", dir_path, entry->d_name);

        // Recursively delete the entry (file or directory)
        if (remove_all(full_path) != 0) {
            print_error_value("Warning: Failed to remove", full_path);
            return -1;
        }
    }

    closedir(dir);  // Close the directory stream
    return 0;
}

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
int create_dir(const char *dir_path) {
    struct stat st;
    
    // Check if directory exists
    if(stat(dir_path, &st) == 0 && S_ISDIR(st.st_mode)){
        // Directory exists
        return 0;
    }

    // Creates diretory 
    if(mkdir(dir_path, 0777) == 0) {
        return 0;
    }else{
        // Failed to create directory
        return -1;
    }
}