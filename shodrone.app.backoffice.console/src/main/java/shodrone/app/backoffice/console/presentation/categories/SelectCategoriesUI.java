package shodrone.app.backoffice.console.presentation.categories;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.categoryManagement.application.CategoryPrinter;
import shodrone.categoryManagement.application.ListCategoriesController;
import shodrone.categoryManagement.domain.Category;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SelectCategoriesUI extends AbstractUI {

    private final ListCategoriesController categoryController = new ListCategoriesController();

    @Override
    protected boolean doShow() {
        selectFromCategoryCatalog();

        return false;
    }

    public Category selectFromCategoryCatalog() {

        List<Category> categories = categoryController.getActiveCategoryCatalogue();

        SelectWidget<Category> selectWidget = new SelectWidget<>("\nCategories:\n", categories, new CategoryPrinter());
        Category selected;

        selectWidget.show();
        selected = selectWidget.selectedElement();

        return selected;
    }

    public Set<Category> selectMoreThanOneFromCategoryCatalog() {

        List<Category> categories = categoryController.getActiveCategoryCatalogue();

        boolean bool = false;

        if (categories.isEmpty()) {
            createCategory(true);
            bool = true;
        }


        Category select;

        if(!bool){
            createCategory(false);
        }

        categories = categoryController.getActiveCategoryCatalogue();

        SelectWidget<Category> selectWidget = new SelectWidget<>("\nCategories:\n", categories, new CategoryPrinter());
        Set<Category> selected = new HashSet<>();

        do{
            selectWidget.show();
            select = selectWidget.selectedElement();
            if(select != null){
                selected.add(select);
                categories.remove(select);
            }

        } while(select != null && !categories.isEmpty());

        return selected;


    }

    private void createCategory(boolean bool){

        boolean confirm = true;

        do{

            if (bool) {
                System.out.println("\nThere are no active categories registered in the system! Please create a new one!");

                AddCategoryUI addCategoryUI = new AddCategoryUI();
                addCategoryUI.show();

                if (!categoryController.getActiveCategoryCatalogue().isEmpty()) {
                    bool = false;
                }

            } else {

                ListWidget<Category> categoryListWidget = new ListWidget<>(String.format("Figure Categories:\n#  %-30s%-40s%-12s", "Name", "Description", "Status"), categoryController.getActiveCategoryCatalogue(), new CategoryPrinter());
                categoryListWidget.show();

                confirm = Console.readBoolean("\nDo you want to create more category(ies) to associate with this figure? (y/n)");

                if(confirm) {
                    AddCategoryUI addCategoryUI = new AddCategoryUI();
                    addCategoryUI.show();
                }

            }

        } while (confirm);
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "";
    }
}
