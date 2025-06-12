package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.figureManagement.application.FigurePrinter;
import shodrone.figureManagement.domain.Figure;
import shodrone.showProposalManagement.application.AddFigureToProposalController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

import javax.xml.bind.SchemaOutputResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * User interface for adding a {@link Figure} to a {@link ShowProposal} in the backoffice console.
 * <p>
 * This UI allows authenticated users to:
 * <ul>
 *     <li>Select a show proposal from the list of available proposals</li>
 *     <li>Browse and select figures available for the selected proposal</li>
 *     <li>Confirm and add selected figures to the show proposal</li>
 * </ul>
 * </p>
 */
public class AddFigureToProposalUI extends AbstractUI {

    private final AddFigureToProposalController controller = new AddFigureToProposalController();

    /**
     * Executes the user interface flow for adding figures to a show proposal.
     *
     * @return {@code false} always, as this UI flow does not repeat
     */
    @Override
    protected boolean doShow() {
        ShowProposal showProposal = displayShowProposals();
        if(showProposal == null) {return false;}

        Figure figure = displayExclusiveFigures(showProposal);
        if (figure == null) {
            return false;
        }        System.out.println("Show Proposal: ");
        new ShowProposalPrinter().visit(showProposal);
        System.out.println("\nFigure: ");
        new FigurePrinter().visit(figure);

        List<String> droneTypes = controller.getFigureDroneTypes(figure);

        if (!controller.validateFigureCompatibility(showProposal, figure)) {
            System.out.printf("Error: The Figure has %d drone type(s), which are insufficient to utilize all %d drone models in the Proposal.", droneTypes.size(), showProposal.modelsWithQuantities().size());
            return false;
        }

        Map<String, String> modelTypeMap;

        do {
             modelTypeMap = mapModelsToTypes(showProposal, droneTypes);

            if (modelTypeMap == null) {
                System.out.println("Mapping cancelled by user.");
                return false;
            }

        } while (!verifyMapping(showProposal.models(), modelTypeMap));

        System.out.println("----- SUMMARY -----");
        System.out.println("Show Proposal: ");
        new ShowProposalPrinter().visit(showProposal);
        System.out.println("\nFigure: ");
        new FigurePrinter().visit(figure);
        System.out.println("\nDrone model to type mapping:");
        modelTypeMap.forEach((model, type) -> System.out.println(model + " -> " + type));

        boolean confirm = Console.readBoolean("\nConfirm figure addition? (y/n): ");
        if (confirm) {
            boolean addedFigure = controller.addFigureToProposal(showProposal, figure, modelTypeMap);
            if (!addedFigure) {
                return false;
            }
            System.out.println("Figure added successfully with drone mappings!");
        }

        return false;

//        List<Figure> figures = new ArrayList<>();
//
//        do {
//            Figure figure = displayExclusiveFigures(showProposal);
//            if (figure == null) {
//                return false;
//            }
//
//            System.out.println("Show Proposal: ");
//            new ShowProposalPrinter().visit(showProposal);
//            System.out.println("\nFigure: ");
//            new FigurePrinter().visit(figure);
//
//            boolean confirm = Console.readBoolean("\nConfirm figure addition? (y/n): ");
//            if (confirm) {
//                figures.add(figure);
//                System.out.println("Figure added successfully!");
//            }
//
//        } while(Console.readBoolean("Do you wish to add another figure? (y/n): "));
//
//        boolean addedFigures = controller.addFigureToProposal(showProposal, figures);
//        if (!addedFigures) {
//            return false;
//        }
//        System.out.println("Figure(s) successfully added to the Show Proposal");
//        return false;
    }

    /**
     * Displays a list of available show proposals and allows the user to select one.
     *
     * @return the selected {@link ShowProposal}, or {@code null} if no selection is made
     */
    public ShowProposal displayShowProposals() {
        Iterable<ShowProposal> showProposals = controller.getAllProposals();
        if(!showProposals.iterator().hasNext()) {
            System.out.println("No proposals found in the system.\nRegister a Show Proposal first!");
            return null;
        }

        SelectWidget<ShowProposal> selectWidget = new SelectWidget<>(String.format("Select a Show Proposal:\n#  %-8s%-10s%-5s%-12s", "Status", "Date", "Time", "Duration"), showProposals, new ShowProposalPrinter());
        ShowProposal selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null && selectWidget.selectedOption() != 0) System.out.println("Please select a proposal.");
        }while(selected == null && selectWidget.selectedOption() != 0);

        return selected;
    }

    /**
     * Displays a list of exclusive figures for the selected show proposal and allows the user to select one.
     *
     * @param showProposal the selected {@link ShowProposal}
     * @return the selected {@link Figure}, or {@code null} if no selection is made
     */
    public Figure displayExclusiveFigures(ShowProposal showProposal) {
        List<Figure> figures = controller.getExclusiveCatalogue(showProposal);
        if(!figures.iterator().hasNext()) {
            System.out.println("No figures found in the system.\nRegister a Figure first!");
            return null;
        }

        SelectWidget<Figure> selectWidget = new SelectWidget<>(String.format("Select a Figure:\n#  %-20s%-25s%-40s%-30s%-30s", "Code", "Name", "Description", "Keywords", "Categories"), figures, new FigurePrinter());
        Figure selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null && selectWidget.selectedOption() != 0) System.out.println("Please select a figure.");
        }while(selected == null && selectWidget.selectedOption() != 0);

        return selected;
    }

    /**
     * Creates a mapping between drone models and drone types interactively.
     *
     * @param showProposal the proposal containing drone models
     * @param droneTypes the list of drone types from the figure
     * @return a map of drone model names to drone type names, or null if cancelled
     */
    private Map<String, String> mapModelsToTypes(ShowProposal showProposal, List<String> droneTypes) {
        Map<String, String> mapping = new HashMap<>();

        System.out.println("\n----- DRONE MODEL TO TYPE MAPPING -----");
        System.out.println("All drone models must be mapped to at least one drone type.");

        SelectWidget<String> modelWidget = new SelectWidget<>("Select a drone model", showProposal.models());

        for (String type : droneTypes) {

            System.out.println("For drone type '" + type + "':");

            String selectedModel;

            do{
                modelWidget.show();
                selectedModel = modelWidget.selectedElement();

                if(modelWidget.selectedOption() != 0) System.out.println("Please select a drone model.");
            }while(modelWidget.selectedOption() != 0);

            if(selectedModel == null) {
                return null;
            }


            mapping.put(selectedModel, type);
            System.out.printf("Mapped: %s -> %s", selectedModel, type);
        }

        return mapping;
    }

    public boolean verifyMapping(List<String> models, Map<String, String> mapping) {
        if(!models.stream().allMatch(mapping::containsKey)) {
            System.out.println("Error: Drone model exclusion. All drone models must be mapped to at least one drone type.");
            System.out.println("Restarting mapping procedure...");
            return false;
        }
        return true;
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