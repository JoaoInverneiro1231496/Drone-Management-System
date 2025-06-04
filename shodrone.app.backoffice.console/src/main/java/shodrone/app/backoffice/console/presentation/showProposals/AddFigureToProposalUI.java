package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.figureManagement.application.FigurePrinter;
import shodrone.figureManagement.domain.Figure;
import shodrone.showProposalManagement.application.AddFigureToProposalController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

import java.util.List;

public class AddFigureToProposalUI extends AbstractUI {
    private final AddFigureToProposalController controller = new AddFigureToProposalController();

    @Override
    protected boolean doShow() {
        ShowProposal showProposal = displayShowProposals();
        if(showProposal == null) {return false;}

        do {
            Figure figure = displayExclusiveFigures(showProposal);
            if (figure == null) {
                return false;
            }

            System.out.println("Show Proposal: ");
            new ShowProposalPrinter().visit(showProposal);
            System.out.println("Figure: ");
            new FigurePrinter().visit(figure);

            boolean confirm = Console.readBoolean("Confirm category alteration? (y/n): ");

            if (confirm) {
                boolean addedFigure = controller.addFigureToProposal(showProposal, figure);

                if (!addedFigure) {
                    return false;
                }

                System.out.println("Figure added successfully!");
            }
        } while(Console.readBoolean("Do you wish to add another figure? (y/n): "));

        return false;
    }

    public ShowProposal displayShowProposals() {
        Iterable<ShowProposal> showProposals = controller.getAllProposals();
        if(!showProposals.iterator().hasNext()) {
            System.out.println("No proposals found in the system.\nRegister a Show Proposal first!");
            return null;
        }

        SelectWidget<ShowProposal> selectWidget = new SelectWidget<>("Select a Show Proposal", showProposals, new ShowProposalPrinter());
        ShowProposal selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null && selectWidget.selectedOption() != 0) System.out.println("Please select a proposal.");
        }while(selected == null && selectWidget.selectedOption() != 0);

        return selected;
    }

    public Figure displayExclusiveFigures(ShowProposal showProposal) {
        List<Figure> figures = controller.getExclusiveCatalogue(showProposal);
        if(!figures.iterator().hasNext()) {
            System.out.println("No figures found in the system.\nRegister a Figure first!");
            return null;
        }

        SelectWidget<Figure> selectWidget = new SelectWidget<>("Select a Figure", figures, new FigurePrinter());
        Figure selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null && selectWidget.selectedOption() != 0) System.out.println("Please select a figure.");
        }while(selected == null && selectWidget.selectedOption() != 0);

        return selected;
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Add a Figure to a Show Proposal";
    }
}
