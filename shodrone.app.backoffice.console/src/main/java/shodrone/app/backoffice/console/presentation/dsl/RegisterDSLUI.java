package shodrone.app.backoffice.console.presentation.dsl;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.app.common.console.util.InputValidation;
import shodrone.dslManagement.application.RegisterDSLController;

import java.util.regex.Pattern;

/**
 * UI class responsible for registering a DSL file to a specific DSL version
 * that does not yet have an associated plugin.
 * <p>
 * It provides user interaction to:
 * <ul>
 *     <li>Input a valid version (e.g. 1.0.0)</li>
 *     <li>Input a valid plugin file name (must end with <code>.g4</code>)</li>
 *     <li>Confirm and persist the registration of the plugin</li>
 * </ul>
 */
public class RegisterDSLUI extends AbstractUI {
    private final RegisterDSLController controller = new RegisterDSLController();

    /**
     * Regular expression to validate that the plugin file ends with ".g4".
     */
    private static final Pattern VALID_PLUGIN_FORMAT = Pattern.compile("^[\\w,\\s-]+\\.g4$");


    private static final Pattern VALID_VERSION_REGEX = Pattern.compile("^[0-9]+\\.[0-9]+\\.[0-9]+$");

    /**
     * Executes the UI logic to register a DSL plugin.
     *
     * @return false to indicate UI flow completion
     */
    @Override
    protected boolean doShow() {
        String version = InputValidation.getValidStringInput("Enter version: ", inputFile -> VALID_VERSION_REGEX.matcher(inputFile).matches(),
                () -> "Invalid version. Use the pattern #.#.#" );

        String pluginName = InputValidation.getValidStringInput("Enter plugin file: ", inputFile -> VALID_PLUGIN_FORMAT.matcher(inputFile).matches(),
                () -> "Invalid plugin file format. It should be .g4" );

        // Get confirmation
        System.out.println("\n\nDSL information:");
        displayData(version, pluginName);
        boolean confirm = Console.readBoolean("Do you want to register the DSL? (y/n)");

        // Register the DSL
        if(confirm) {
            boolean success = controller.registerDSL(version, pluginName);

            if (!success) {
                System.out.println("Error registering DSL!");
                return false;
            }

            System.out.println("DSL successfully registered!");
        }

        return false;
    }

    /**
     * Displays the selected DSL version and plugin file information.
     *
     * @param version     the DSL version
     * @param pluginName  the name of the plugin file
     */
    private void displayData(String version, String pluginName) {
        System.out.println("Version: " + version);
        System.out.println("Plugin file: " + pluginName);
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Register DSL";
    }
}
