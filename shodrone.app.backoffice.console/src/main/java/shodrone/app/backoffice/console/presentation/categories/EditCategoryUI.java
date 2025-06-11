package shodrone.app.backoffice.console.presentation.categories;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.categoryManagement.application.CategoryPrinter;
import shodrone.categoryManagement.application.EditCategoryController;
import shodrone.categoryManagement.domain.Category;
import shodrone.app.common.console.util.FieldEditMenu;

import java.util.regex.Pattern;

public class EditCategoryUI extends AbstractUI {

    private final EditCategoryController controller = new EditCategoryController();

    private static final Pattern VALID_NAME = Pattern.compile("^[a-zA-ZÀ-ÿ0-9 ,\\-]+");

    /**
     * Executes the UI flow for editing a Category.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {
        String name = null;
        String description = null;

        //Displays selectable list of Categories
        final Category selectedCategory;
        if((selectedCategory = displayCategories()) == null) return false;

        FieldEditMenu editMenu = new FieldEditMenu(0);
        editMenu.addOption(1, "Name");
        editMenu.addOption(2, "Description");
        editMenu.addOption(0, "Finish");

        boolean editing = true;
        while (editing) {

            final int option = editMenu.showAndChooseOption();

            switch (option) {
                case 1:
                    do {
                        name = Console.readLine("Type a new Name: ");
                    } while (!VALID_NAME.matcher(name).matches());
                    break;
                case 2:
                    description = Console.readLine("Type a new description: ");
                    break;
                case 0:
                    editing = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
        if(name == null && description == null) {
            System.out.println("Category editing cancelled");
            return false;
        }

        //Shows the Category's data
        System.out.println("\nEditing details:");
        displayEditingDetails(name, description);

        //Asks for confirmation
        boolean confirm = Console.readBoolean("Confirm category alteration? (y/n): ");

        //Submit data if confirmed
        if(confirm){
            boolean registeredCategory = controller.editCategory(selectedCategory, name, description);

            if (!registeredCategory) {
                return false;
            }

            System.out.println("Category successfully edited!");
        }

        return false;
    }

    /**
     * Displays a list of all categories and prompts the user to select one.
     *
     * @return the selected {@link Category}
     */
    private Category displayCategories(){
        SelectWidget<Category> selectWidget = new SelectWidget<>(String.format("Select a Category:\n#  %-30s%-40s%-12s", "Name", "Description", "Status"), controller.getCategoryCatalogue(), new CategoryPrinter());
        Category selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null && selectWidget.selectedOption() != 0) System.out.println("Please select a category.");
        }while(selected == null && selectWidget.selectedOption() != 0);

        return selected;
    }

    /**
     * Displays the category's details collected from the user.
     *
     * @param name         the name of the category
     * @param description  the description of the category
     */
    private void displayEditingDetails(String name, String description) {
        if (name != null) {
            System.out.println("New Name: " + name);
        }
        if (description != null) {
            System.out.println("New Description: " + description);
        }
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Edit Category";
    }
}
