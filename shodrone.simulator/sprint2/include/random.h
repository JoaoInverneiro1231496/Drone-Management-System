/**
 * @brief Represents a point in 3D space.
 *
 * A simple structure containing integer coordinates for the x, y, and z axes.
 */
typedef struct {
    int x;
    int y;
    int z;
} Point3D;

/**
 * @brief Generates a random float (as int) between the given min and max values (inclusive).
 *
 * @param min The minimum value.
 * @param max The maximum value.
 * @return A random float value between min and max.
 */
float rand_between(int min, int max);

/**
 * @brief Generates a random 3D point with coordinates within the given bounds.
 *
 * @param x_min Minimum x-coordinate.
 * @param x_max Maximum x-coordinate.
 * @param y_min Minimum y-coordinate.
 * @param y_max Maximum y-coordinate.
 * @param z_min Minimum z-coordinate.
 * @param z_max Maximum z-coordinate.
 * @return A Point3D structure with random coordinates in the specified range.
 */
Point3D random_point(int x_min, int x_max, int y_min, int y_max, int z_min, int z_max);

/**
 * @brief Generates an array of random 3D points, where each point is near the previous one.
 *
 * The first point is generated within the full bounds; subsequent points are constrained
 * to be adjacent (distance of 1 unit) to the previous point, and within bounds.
 *
 * @param quantity Number of 3D points to generate.
 * @param x_max Maximum x-coordinate (0 is assumed as minimum).
 * @param y_max Maximum y-coordinate (0 is assumed as minimum).
 * @param z_max Maximum z-coordinate (0 is assumed as minimum).
 * @return A dynamically allocated array of Point3D structures, or NULL on failure.
 */
Point3D* random_points(int quantity, int x_max, int y_max, int z_max);

/**
 * @brief Generates a file containing random 3D points.
 *
 * Each line in the file will represent a point formatted as "x;y;z".
 * Points are generated using `random_points()`. If any step fails, returns an error.
 *
 * @param filename The name of the file to create.
 * @param x_max Maximum x-coordinate.
 * @param y_max Maximum y-coordinate.
 * @param z_max Maximum z-coordinate.
 * @return 0 on success, -1 on failure.
 */
int generate_random_file(char* filename, int x_max, int y_max, int z_max);

/**
 * @brief Generates multiple files containing random 3D points using child processes.
 *
 * First, the target directory is cleaned. Then, each file is generated in a separate process
 * using `generate_random_file()`. The parent process waits for all children to finish.
 *
 * @param quantity Number of random files to generate.
 * @param x_max Maximum x-coordinate.
 * @param y_max Maximum y-coordinate.
 * @param z_max Maximum z-coordinate.
 * @return 0 if all files are generated successfully, -1 on any failure.
 */
int generate_random_files(int quantity, int x_max, int y_max, int z_max);
