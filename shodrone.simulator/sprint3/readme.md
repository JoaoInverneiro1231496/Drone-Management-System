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

### US361 - Initialize hybrid simulation environment with shared memory
The development of the hybrid simulation environment began by integrating the previous simulation implementation as a foundational base.

To transition from a pipe-based communication model to a shared memory model, the coordinator and each drone process were updated to communicate through shared memory segments.

To ensure safe concurrent access to shared memory, semaphore-based synchronization was introduced between the coordinator and each drone. This mechanism guarantees proper coordination and avoids race conditions during read/write operations.

### US362 - Implement function-specific threads in the parent process
To improve modularity and performance, key functionalities within the coordinator were decoupled into dedicated threads. Specifically, collision detection and report generation were moved into their own threads.

While the core utility functions remained unchanged, the surrounding logic was refactored to support multithreading. Shared access to global variables between threads is now synchronized using mutexes and thread state flags, ensuring data integrity and preventing concurrency issues.

### US363 - Notify report thread via condition variables upon collision
The collision detection thread is responsible for notifying the report generation thread whenever a collision is identified. This is accomplished using condition variables.

Upon receiving a signal, the report thread logs the collision and updates the internal report data structures accordingly. When the simulation ends, the collision thread sends a final notification, prompting the report thread to check a shared state variable and complete the generation of the final report.

### US364 - Enforce step-by-step simulation synchronization
To ensure all drone processes and the collision detection thread advance in sync, a reusable double-barrier synchronization mechanism was implemented.

Each time step in the simulation is processed only when all participating entities—drones and the coordinator—reach the synchronization barrier. This approach enforces strict time-step alignment.

### US365 - Generate and store final simulation report
Throughout the simulation, the report step accumulates data relevant to each time step, drone movement, and collision event into a structured report object.

Upon completion of the simulation, the report thread uses this data to generate a comprehensive simulation report, summarizing the behavior and incidents encountered during execution.

## Group contribution percentages:

| Elements of the group: | 1231493 | 1231496 | 1222065 | 1230975 |
|------------------------|---------|---------|---------|---------|
| Contribution (%):      | 25      | 35      | 25      | 15      |





