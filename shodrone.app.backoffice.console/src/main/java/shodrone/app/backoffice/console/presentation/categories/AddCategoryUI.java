package shodrone.app.backoffice.console.presentation.categories;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.categoryManagement.application.AddCategoryController;

import java.util.regex.Pattern;

public class AddCategoryUI extends AbstractUI {

    private final AddCategoryController controller = new AddCategoryController();

    private static final Pattern VALID_NAME = Pattern.compile("^[a-zA-ZÀ-ÿ0-9 ,\\-]+");

    /**
     * Executes the UI flow for adding a new Category.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {
        //Requests Data

        //Data for CategoryName
        String name;
        do {
            name = Console.readLine("Enter Name: ");
        } while (!VALID_NAME.matcher(name).matches());


        //Data for CategoryDescription
        final String description = Console.readLine("Enter description: ");

        //Shows the Category's data
        System.out.println("\nCategory details:");
        displayCategoryDetails(name, description);

        //Asks for confirmation
        boolean confirm = Console.readBoolean("Confirm category registration? (y/n): ");

        //Submit data if confirmed
        if(confirm){
            boolean registeredCategory = controller.addCategory(name, description);

            if (!registeredCategory) {
                return false;
            }

            System.out.println("Category successfully registered!");
        }

        return false;
    }

    /**
     * Displays the category's details collected from the user.
     *
     * @param name         the name of the category
     * @param description  the description of the category
     */
    private void displayCategoryDetails(String name, String description){
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Add Category";
    }
}
