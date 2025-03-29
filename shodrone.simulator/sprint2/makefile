# COLOURS
DEF_COLOR = \033[0;39m
GREEN = \033[0;92m
YELLOW = \033[0;93m
BLUE = \033[0;94m

# PROJECT STRUCTURE
NAME        = simulator
CC          = gcc
SRC_DIR     = src/
OBJ_DIR     = obj/
INC_DIR     = include/
INPUT_DIR   = resourcers/input
OUTPUT_DIR  = resourcers/output
RM          = rm -rf

# COMPILATION FLAGS
CFLAGS      = -Wall -Wextra -Werror -I$(INC_DIR)

# FILES
SRCS        = $(wildcard $(SRC_DIR)*.c)
OBJS        = $(patsubst $(SRC_DIR)%.c, $(OBJ_DIR)%.o, $(SRCS))

# COMPILATION
all: $(NAME)

$(NAME): $(OBJS)
	@$(CC) $(CFLAGS) $(OBJS) -o $(NAME)
	@echo "$(GREEN)Compilation finished!$(DEF_COLOR)"

$(OBJ_DIR)%.o: $(SRC_DIR)%.c | $(OBJ_DIR)
	@echo "$(YELLOW)Compiling: $<$(DEF_COLOR)"
	@$(CC) $(CFLAGS) -c $< -o $@

$(OBJ_DIR):
	@mkdir -p $(OBJ_DIR)

# CLEANING
clean:
	@$(RM) $(OBJ_DIR)
	@echo "$(BLUE)Cleaned object files.$(DEF_COLOR)"

fclean: clean
	@$(RM) $(NAME)
	@echo "$(BLUE)Removed binary file.$(DEF_COLOR)"

re: fclean all

# RUNNING
run: all
	@./$(NAME) $(INPUT_DIR) $(OUTPUT_DIR)

.PHONY: all clean fclean re run
