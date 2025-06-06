// Header guard to avoid multiple inclusion 
#ifndef DRONE_H
#define DRONE_H 

#include "SharedData.h"
#include "Barrier.h"

int drone_process(char* filename, DroneSlot* slot, Barrier* barrier);

#endif