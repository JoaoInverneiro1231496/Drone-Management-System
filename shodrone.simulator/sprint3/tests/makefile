# COLOURS
DEF_COLOR = \033[0;39m
GREEN = \033[0;92m
YELLOW = \033[0;93m
BLUE = \033[0;94m

# PROJECT STRUCTURE
NAME        = test
CC          = gcc
TEST_SRC_DIR = src
TEST_OBJ_DIR = obj
TEST_INC_DIR = include

# External project paths
SRC_DIR     = ../src
INC_DIR     = ../include

RM          = rm -rf

# COMPILATION FLAGS
CFLAGS      = -Wall -Wextra -Werror -I$(TEST_INC_DIR) -I$(INC_DIR)

# FILES
TEST_SRCS   = $(shell find $(TEST_SRC_DIR) -name "*.c")
TEST_OBJS   = $(patsubst $(TEST_SRC_DIR)/%.c, $(TEST_OBJ_DIR)/%.o, $(TEST_SRCS))

# Include and compile external source files (not in your test src)
PROJECT_SRCS = $(filter-out $(SRC_DIR)/main.c, $(shell find $(SRC_DIR) -name "*.c"))
PROJECT_OBJS = $(patsubst $(SRC_DIR)/%.c, $(TEST_OBJ_DIR)/project/%.o, $(PROJECT_SRCS))

OBJS = $(TEST_OBJS) $(PROJECT_OBJS)

# COMPILATION
all: $(NAME)

$(NAME): $(OBJS)
	@$(CC) $(CFLAGS) $(OBJS) -o $(NAME) -lm
	@echo "$(GREEN)Compilation finished!$(DEF_COLOR)"

$(TEST_OBJ_DIR)/%.o: $(TEST_SRC_DIR)/%.c
	@mkdir -p $(dir $@)
	@echo "$(YELLOW)Compiling test: $<$(DEF_COLOR)"
	@$(CC) $(CFLAGS) -c $< -o $@

$(TEST_OBJ_DIR)/project/%.o: $(SRC_DIR)/%.c
	@mkdir -p $(dir $@)
	@echo "$(YELLOW)Compiling project src: $<$(DEF_COLOR)"
	@$(CC) $(CFLAGS) -c $< -o $@

# CLEANING
clean:
	@$(RM) $(TEST_OBJ_DIR)
	@echo "$(BLUE)Cleaned test object files.$(DEF_COLOR)"

fclean: clean
	@$(RM) $(NAME)
	@echo "$(BLUE)Removed test binary.$(DEF_COLOR)"

re: fclean all

# RUNNING
run: all
	@./$(NAME)

.PHONY: all clean fclean re run
