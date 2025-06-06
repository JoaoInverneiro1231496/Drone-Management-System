#include <stdio.h>
#include <stdlib.h>

#include "../../include/Point3D.h"

/**
 * @brief Compares two 3D points for equality.
 *
 * Checks whether the x, y, and z coordinates of both points are the same.
 *
 * @param point1 The first Point3D to compare.
 * @param point2 The second Point3D to compare.
 * @return 1 if the points are equal, 0 otherwise.
 */
int points_equal(Point3D point1, Point3D point2){
    return (point1.x == point2.x) && 
           (point1.y == point2.y) && 
           (point1.z == point2.z);
}

/**
 * @brief Prints a 3D point to stdout in the format "(x, y, z)".
 *
 * Useful for debugging or displaying point coordinates.
 *
 * @param p The Point3D to print.
 */
void print_point(Point3D p) {
    printf("(%d, %d, %d)\n", p.x, p.y, p.z);
}