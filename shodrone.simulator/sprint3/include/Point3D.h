// Header guard to avoid multiple inclusion 
#ifndef POINT3D_H
#define POINT3D_H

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
 * @brief Compares two 3D points for equality.
 *
 * Checks whether the x, y, and z coordinates of both points are the same.
 *
 * @param point1 The first Point3D to compare.
 * @param point2 The second Point3D to compare.
 * @return 1 if the points are equal, 0 otherwise.
 */
int points_equal(Point3D point1, Point3D point2);

/**
 * @brief Prints a 3D point to stdout in the format "(x, y, z)".
 *
 * Useful for debugging or displaying point coordinates.
 *
 * @param p The Point3D to print.
 */
void print_point(Point3D p);

#endif