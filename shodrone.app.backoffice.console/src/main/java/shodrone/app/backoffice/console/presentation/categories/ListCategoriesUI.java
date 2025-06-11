package shodrone.app.backoffice.console.presentation.categories;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import shodrone.categoryManagement.application.CategoryPrinter;
import shodrone.categoryManagement.application.ListCategoriesController;
import shodrone.categoryManagement.domain.Category;

public class ListCategoriesUI extends AbstractUI {

    private final ListCategoriesController controller = new ListCategoriesController();

    /**
     * Executes the UI flow for listing all categories.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {
        //Displays a list of all categories
        ListWidget<Category> categoryListWidget = new ListWidget<>(String.format("Figure Categories:\n#  %-30s%-40s%-12s", "Name", "Description", "Status"), controller.getCategoryCatalogue(), new CategoryPrinter());
        categoryListWidget.show();
        return false;
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "List Categories";
    }
}
