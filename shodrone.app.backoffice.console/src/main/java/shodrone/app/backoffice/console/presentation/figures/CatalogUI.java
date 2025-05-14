package shodrone.app.backoffice.console.presentation.figures;

import eapli.framework.actions.menu.Menu;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ExitWithMessageAction;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.presentation.console.menu.HorizontalMenuRenderer;
import eapli.framework.presentation.console.menu.MenuItemRenderer;
import eapli.framework.presentation.console.menu.MenuRenderer;
import eapli.framework.presentation.console.menu.VerticalMenuRenderer;

import shodrone.figureManagement.application.CatalogController;
import shodrone.figureManagement.application.FigurePrinter;
import shodrone.figureManagement.domain.Figure;
import shodrone.infrastructure.Application;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CatalogUI extends AbstractUI {

    // The menu options
    private static final int EXIT_OPTION = 0;

    private final CatalogController controller = new CatalogController();

    @Override
    protected boolean doShow() {

        final Menu menu = buildMainMenu();
        final MenuRenderer renderer;

        if (Application.settings().isMenuLayoutHorizontal()) {
            renderer = new HorizontalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        } else {
            renderer = new VerticalMenuRenderer(menu, MenuItemRenderer.DEFAULT);
        }
        return renderer.render();
    }

    protected Menu buildMainMenu() {

        Menu menu = new Menu();

        // Attributes the option values for the main menu
        int menuOption = 1;

        menu.addItem(menuOption++, "Figure Catalog", this::showFigureCatalog);
        menu.addItem(menuOption++, "Search by Keyword", this::showFigureCatalogByKeyword);
        menu.addItem(menuOption, "Search by Category", this::showFigureCatalogByCategory);
        menu.addItem(EXIT_OPTION, "Exit", new ExitWithMessageAction("Leaving Catalog Menu..."));


        return menu;
    }

    public boolean showFigureCatalog() {

        showSelectedFigures(selectFromFigureCatalog("\nFigures:\n"));

        return false;
    }

    public Set<Figure> selectFromFigureCatalog(String str) {

        List<Figure> list =  controller.getPublicCatalog();

        SelectWidget<Figure> selectWidget = new SelectWidget<>(str, list, new FigurePrinter());
        Set<Figure> selected = new HashSet<>();

        Figure select;

        do{
            selectWidget.show();
            select = selectWidget.selectedElement();
            if(select != null){
                selected.add(select);
                list.remove(select);
            }

        }while(select != null && !list.isEmpty());

        return selected;
    }

    public void showSelectedFigures(Set<Figure> selected) {
        String str = "";

        for (Figure selectedFigure : selected) {
            str += "\n" + selectedFigure.toString();
        }

        System.out.println("Selected Figures:" + str);
    }

    public boolean showFigureCatalogByKeyword() {
        System.out.println("Keyword");
        return false;
    }

    public boolean showFigureCatalogByCategory() {
        System.out.println("Category");
        return false;
    }


    @Override
    public String headline() {
        return "Figure Catalog";
    }
}
