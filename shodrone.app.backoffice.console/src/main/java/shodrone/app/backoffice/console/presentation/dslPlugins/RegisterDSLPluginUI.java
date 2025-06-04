package shodrone.app.backoffice.console.presentation.dslPlugins;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.DSLPluginManagement.application.RegisterDSLPluginController;
import shodrone.DSLVersionManagement.application.DSLVersionPrinter;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.app.common.console.util.InputValidation;

import java.util.regex.Pattern;

/**
 * UI class responsible for registering a DSL plugin file to a specific DSL version
 * that does not yet have an associated plugin.
 * <p>
 * It provides user interaction to:
 * <ul>
 *     <li>Select a {@link DSLVersion} without an associated plugin</li>
 *     <li>Input a valid plugin file name (must end with <code>.g4</code>)</li>
 *     <li>Confirm and persist the registration of the plugin</li>
 * </ul>
 */
public class RegisterDSLPluginUI extends AbstractUI {
    private final RegisterDSLPluginController controller = new RegisterDSLPluginController();

    /**
     * Regular expression to validate that the plugin file ends with ".g4".
     */
    private static final Pattern VALID_PLUGIN_FORMAT = Pattern.compile("^[\\w,\\s-]+\\.g4$");

    /**
     * Executes the UI logic to register a DSL plugin.
     *
     * @return false to indicate UI flow completion
     */
    @Override
    protected boolean doShow() {

        DSLVersion version = showVersions();
        if(version == null) return false;

        String pluginName = InputValidation.getValidStringInput("Enter plugin file: ", inputFile -> VALID_PLUGIN_FORMAT.matcher(inputFile).matches(),
                () -> "Invalid plugin file format. It should be .g4" );

        // Get confirmation
        System.out.println("\n\nDSL Plugin information:");
        displayData(version, pluginName);
        boolean confirm = Console.readBoolean("Do you want to register the DSL plugin? (y/n)");

        // Register the plugin
        if(confirm) {
            boolean success = controller.registerPlugin(version, pluginName);

            if (!success) {
                System.out.println("Error registering DSL plugin!");
                return false;
            }

            System.out.println("DSL plugin successfully registered!");
        }

        return false;
    }

    /**
     * Displays a list of DSL versions without plugins for user selection.
     *
     * @return the selected {@link DSLVersion}, or null if none selected
     */
    private DSLVersion showVersions() {
        Iterable<DSLVersion> dslVersions = controller.getVersions();

        // Check if there are versions
        if(!dslVersions.iterator().hasNext()) {
            System.out.println("There are currently no version in the system without a plugin.");
            return null;
        }

        SelectWidget<DSLVersion> selectWidget = new SelectWidget<>("", dslVersions, new DSLVersionPrinter());
        System.out.printf("%s\n%s", "Select a DSL Version:", "#  Version");
        selectWidget.show();

        DSLVersion version = selectWidget.selectedElement();

        if(version == null) {
            System.out.println("\nNo version has been selected.");
        }

        return version;
    }

    /**
     * Displays the selected DSL version and plugin file information.
     *
     * @param version     the DSL version
     * @param pluginName  the name of the plugin file
     */
    private void displayData(DSLVersion version, String pluginName) {
        System.out.println("Version: " + version.version());
        System.out.println("Plugin file: " + pluginName);
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Register DSL Plugin";
    }
}
