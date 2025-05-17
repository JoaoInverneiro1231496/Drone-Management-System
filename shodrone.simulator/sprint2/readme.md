# SCOMP - Sprint 2

## How to Build
```bash
make
```

## How to Run
````bash
./simulator
````

The program also supports the use of multiple flags:

- `-help` or `-h` to display usage instructions of the program; 
- `-random` or `-r` to generate random drone scripts; 
- `-collision-threshold` or `-c` to define the drone collision threshold, that is 1 by default.

## How to Build Tests
In tests directory:
```bash
tests/make
```

## How to Execute Tests
In tests directory:
````bash
./test
````

## Example of a drone script:
```
11;4;16
12;4;15
12;4;15
11;5;15
11;6;16
12;7;15
12;7;16
13;6;17
13;6;18
14;7;17
```

## Component diagram:
![Component Diagram](docs/component-diagram.svg)

## Implementation approach by User Story

### US261 - Initiate simulation for a figure
The implementation began with the development of utility functions for file handling and string manipulation.
These foundational utilities were designed for reuse across the entire system.
To facilitate testing, a random drone script generator was implemented early on.

To manage the tracking of drone positions over time, a custom data structure was implemented using a linked list. 
Each node in this list represents a discrete time step and contains a hash map that associates drone identifiers with their respective coordinates.
This structure was selected for its simplicity, scalability, and its ability to support efficient real-time collision detection.

### US262 - Capture and process drone movements
In the simulation, a central coordinator process is responsible for managing drone execution.
For each drone script, the coordinator spawns a corresponding child process. 
Each drone process communicates with the coordinator through a dedicated pipe.

During execution, drones read their scripts and transmit coordinates one step at a time to the coordinator. 
The coordinator receives these coordinates and stores them in the hash map associated with the current time step, effectively building the full simulation timeline.

### US263 - Detect drone collisions in real time
Collision detection is integrated into the implemented data structure.
When the coordinator attempts to insert a drone’s position into the hash map and detects a conflict (i.e., the position is already occupied), a collision is registered.

Upon detecting a collision, the coordinator sends a signal to the affected drones, which then notify the system user.
All collision events are logged using a dedicated logging utility.

If the total number of collisions surpasses a defined threshold, the coordinator initiates a child process termination by sending termination signals to all drones. 
Each drone process then closes its pipe and finishes its process.

### US264 - Synchronize drone execution with a time step
To maintain synchronized execution across all drones, the coordinator processes each drone’s pipe sequentially for every time step. 
This ensures that all coordinate updates for a given time step are collected before proceeding.

After transmitting their coordinates, drone processes enter a waiting state. 
They resume execution only after receiving a signal from the coordinator, either allowing continuation or indicating a collision.

### US265 - Generate a simulation report
Throughout the simulation, the coordinator accumulates data relevant to each time step, drone movement, and collision event into a structured report object.

Upon completion of the simulation, the coordinator uses this data to generate a comprehensive simulation report, summarizing the behavior and incidents encountered during execution.

## Group contribution percentages:

| Elements of the group: | 1231493 | 1231496 | 1222065 | 1230975 |
|------------------------|---------|---------|---------|---------|
| Contribution (%):      | 15      | 55      | 15      | 15      |





