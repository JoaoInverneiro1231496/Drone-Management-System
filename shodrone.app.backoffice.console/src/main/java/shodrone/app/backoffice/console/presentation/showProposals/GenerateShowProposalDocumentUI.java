package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.showProposalManagement.application.GenerateShowProposalDocumentController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

public class GenerateShowProposalDocumentUI extends AbstractUI {

    private final GenerateShowProposalDocumentController controller = new GenerateShowProposalDocumentController();


    @Override
    protected boolean doShow() {

        ShowProposal showProposal = getShowProposal();
        if(showProposal == null) return false;

        try{
            controller.addDocument(showProposal);
        } catch (Exception e) {
            System.out.println("An error occurred while generating the Show Proposal Document");
        }

        return false;
    }

    @Override
    public String headline() {
        return "Generate Show Proposal Document";
    }

    private ShowProposal getShowProposal() {
        Iterable<ShowProposal> showProposals = controller.getShowProposals();

        if (!showProposals.iterator().hasNext()) {
            System.out.println("No Show Proposal with status \"tested\" was found!\n");
            return null;
        }

        // Select the ShowProposal
        SelectWidget<ShowProposal> showProposalSelectWidget = new SelectWidget<>("Select a Show Proposal", showProposals, new ShowProposalPrinter());
        showProposalSelectWidget.show();
        ShowProposal selected = showProposalSelectWidget.selectedElement();

        // Check if a ShowProposal was selected
        if(selected == null) {
            System.out.println("\nNo Show Proposal has been selected.");
            return null;
        }

        return selected;

    }
}
