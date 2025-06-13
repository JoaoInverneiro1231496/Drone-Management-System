package shodrone.app.backoffice.console.presentation.showProposalTemplates;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.InputValidation;
import shodrone.templateManagement.application.RegisterTemplateController;
import shodrone.showProposalPluginManagement.application.ShowProposalPluginPrinter;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;

import java.util.regex.Pattern;

/**
 * User Interface class responsible for handling the interactive process of configuring a new show proposal template.
 * <p>
 * This UI prompts the user for all required data to create a show proposal template.
 */
public class RegisterShowProposalTemplateUI extends AbstractUI {

    private final RegisterTemplateController controller = new RegisterTemplateController();

    private static final Pattern VALID_NAME = Pattern.compile("^[a-zA-Z0-9 ]+$");
    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.txt$");

    /**
     * Executes the UI flow for registering a show request.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {

        if(!controller.getPlugins().iterator().hasNext()){
            System.out.println("No Show Proposal Plugins were found. Template registration cannot proceed.");
        }


        // Template's information: name
        String templateName = InputValidation.getValidStringInput("Name: ", inputFile -> VALID_NAME.matcher(inputFile).matches(),
                () -> "Only alphanumeric and space characters are allowed" );

        // Template's information: template file name
        String fileName = InputValidation.getValidStringInput("\nTemplate File Name: ", inputFile -> VALID_FILE_NAME_PATTERN.matcher(inputFile).matches(),
                () -> "Invalid template file format. It should be .txt" );

        // Template's information: plugin
        ShowProposalPlugin plugin = showPlugins();

        // Get confirmation
        displayData(templateName, fileName, plugin.pluginName());
        boolean confirm = Console.readBoolean("\nDo you want to register the Template? (y/n)");

        // Register the Template
        if(confirm) {
            boolean success = controller.registerTemplate(templateName, fileName, plugin);

            if (!success) {
                System.out.println("\u001B[31m\nError registering Template!\u001B[0m");
                return false;
            }

            System.out.println("\u001B[32m\nTemplate successfully registered!\u001B[0m");
        }

        return false;

    }


    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Register Template";
    }


    /**
     * Displays a list of available plugins and prompts the user to select one.
     *
     * @return the selected {@link ShowProposalPlugin}
     */
    private ShowProposalPlugin showPlugins(){
        Iterable<ShowProposalPlugin> plugins = controller.getPlugins();

        SelectWidget<ShowProposalPlugin> selectWidget = new SelectWidget<>("\nSelect a Show Proposal Plugin:", plugins, new ShowProposalPluginPrinter());
        ShowProposalPlugin selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null) System.out.println("Select a Show Proposal Plugin first.");
        }while(selected == null);

        return selected;
    }


    /**
     * Displays the given information to further confirmation.
     *
     * @param templateName     the name of this template
     * @param fileName  the name of the template file
     * @param plugin  the name of the plugin
     */
    private void displayData(String templateName, String fileName, String plugin) {
        System.out.println("\n\nTemplate information:\n");

        System.out.println("Name: " + templateName);
        System.out.println("Template File: " + fileName);
        System.out.println("Plugin: " + plugin);
    }
}
