package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.showProposalManagement.application.SendShowProposalController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

public class SendShowProposalUI extends AbstractUI {

    private final SendShowProposalController controller = new SendShowProposalController();


    @Override
    protected boolean doShow() {

        ShowProposal showProposal = getShowProposal();
        if(showProposal == null) return false;

        try{
            controller.send(showProposal);

            System.out.println("The Show Proposal Document was sent successfully.");
        } catch (Exception e) {
            System.out.println("An error occurred while sending the Show Proposal Document");
        }

        return false;
    }

    @Override
    public String headline() {
        return "Send Show Proposal Document";
    }

    private ShowProposal getShowProposal() {
        Iterable<ShowProposal> showProposals = controller.getShowProposals();

        if (!showProposals.iterator().hasNext()) {
            System.out.println("No Show Proposal with status \"tested\" and document (already generated) was found!\n");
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
