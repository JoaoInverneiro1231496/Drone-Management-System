package shodrone.app.backoffice.console.presentation.figures;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

import shodrone.figureManagement.application.DecommissionFigureController;
import shodrone.figureManagement.domain.Figure;

import java.util.Set;

public class DecommissionFigureUI extends AbstractUI {

    private final DecommissionFigureController controller = new DecommissionFigureController();

    private final CatalogUI catalogUI = new CatalogUI();

    @Override
    protected boolean doShow() {

        Set<Figure> figures = catalogUI.selectFromFigureCatalog("\nFigures to Decommission:\n");

        catalogUI.showSelectedFigures(figures);

        boolean confirm = Console.readBoolean("Do you want to decommission this figure(s)? (y/n)");

        if(confirm) {
            controller.decommissionFigure(figures);
        }

        return false;
    }

    @Override
    public String headline() {
        return "";
    }

}
