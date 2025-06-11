package shodrone.app.backoffice.console.presentation.categories;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.categoryManagement.application.CategoryPrinter;
import shodrone.categoryManagement.application.ToggleCategoryStatusController;
import shodrone.categoryManagement.domain.Category;

public class ToggleCategoryStatusUI extends AbstractUI {
    private final ToggleCategoryStatusController controller = new ToggleCategoryStatusController();

    /**
     * Executes the UI flow for toggling a Category's status.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {
        //Displays selectable list of Categories
        Category selectedCategory;
        if((selectedCategory = displayCategories()) == null) return false;

        //Shows the Category's data
        System.out.println("\nCategory details:");
        displayCategoryDetails(selectedCategory.name().toString(), selectedCategory.description().toString());

        //Asks for confirmation
        boolean confirm = Console.readBoolean("Confirm category registration? (y/n): ");

        //Submit data if confirmed
        if(confirm){
            String toggledStatus = controller.toggleCategoryStatus(selectedCategory);

            System.out.println("Category status toggled to " + toggledStatus + "!");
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
     * Displays the selected category's details.
     *
     * @param name         the name of the Category
     * @param description  the description of the Category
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
        return "Toggle Category Status";
    }
}
