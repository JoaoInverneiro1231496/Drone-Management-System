// Header guard to avoid multiple inclusion 
#ifndef CONFIG_H 
#define CONFIG_H 

#define BUFFER_SIZE 128

#define DIRECTORY_NAME "resources"
#define FILE_NAME_BASE "drone_script_"
#define FILE_NAME_LENGTH 64

#define REPORT_DIRECTORY "reports"

#define LOG_DIRECTORY "logs"

#define DRONE_SHM_NAME "/drone_shared_mem"
#define BARRIER_SHM_NAME "/barrier_shared_mem"

#define DRONE_SEM_READY "/sem_ready_"

#endif 