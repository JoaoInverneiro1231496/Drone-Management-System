package shodrone.app.common.console.util;

import eapli.framework.io.util.Console;

import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Utility class for handling input validation in console-based applications.
 *
 * This class provides methods for reading user input from the console and validating it.
 */
public class InputValidation {

    /**
     * Reads a string input from the user, continuously prompting until a valid input
     * is provided according to the given validation rules.
     *
     * @param prompt The message to display to the user asking for input.
     * @param validator A {@link Predicate} that tests whether the input is valid.
     *                  If the input does not meet the criteria, the prompt will be shown again.
     * @param errorMessage A {@link Supplier} that provides the error message to display
     *                     when the input fails validation.
     * @return The valid input provided by the user.
     */
    public static String getValidStringInput(String prompt, Predicate<String> validator, Supplier<String> errorMessage) {
        String input;
        // Keep prompting until a valid input is provided
        do {
            input = Console.readLine(prompt);
            if (!validator.test(input)) {
                // If input is invalid, show the error message
                System.out.println(errorMessage.get());
                input = null; // Trigger retry
            }
        } while (input == null);
        return input;
    }

    public static int getValidIntInput(String prompt, Predicate<Integer> validator, Supplier<String> errorMessage) {
        Integer input = null;

        do {
            try{
                input = Integer.parseInt(Console.readLine(prompt));
                if (!validator.test(input)) {
                    System.out.println(errorMessage.get());
                    input = null;
                }
            }catch (NumberFormatException e){
                System.out.println("Invalid integer format. Please enter a valid integer.");
            }
        }while (input == null);

        return input;
    }

}
