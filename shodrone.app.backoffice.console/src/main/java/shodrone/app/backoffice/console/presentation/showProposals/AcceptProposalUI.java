package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showProposalManagement.application.AcceptProposalController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

/**
 * User interface for accepting a {@link ShowProposal} in the backoffice console.
 * <p>
 * This UI allows authenticated users to:
 * <ul>
 *     <li>Select a customer from the list of registered customers</li>
 *     <li>Select one of that customer's show proposals (with SENT status)</li>
 *     <li>View the details of the selected show proposal</li>
 *     <li>Confirm whether to accept the selected proposal</li>
 * </ul>
 * </p>
 */
public class AcceptProposalUI extends AbstractUI {

    private final AcceptProposalController controller = new AcceptProposalController();

    /**
     * Executes the user interface flow for accepting a show proposal.
     *
     * @return {@code false} always, as this UI flow does not repeat
     */
    @Override
    protected boolean doShow() {

        ShowProposal proposal = showCustomerProposals();
        if(proposal == null) return false;

        System.out.println("Show Proposal information: ");
        showProposalData(proposal);

        boolean confirm = Console.readBoolean("Do you want to accept this proposal? (y/n): ");
        if(confirm) {
            boolean success = controller.acceptProposal(proposal);

            if(!success) {
                System.out.println("Error accepting this proposal");
                return false;
            }

            System.out.println("Successfully accepted this proposal");
        }

        return false;
    }

    /**
     * Handles the selection of a customer and one of their show proposals that lacks a video.
     *
     * @return the selected {@link ShowProposal} without a video, or {@code null} if no selection is made
     */
    private ShowProposal showCustomerProposals() {
        Iterable<Customer> customers = controller.getAllCustomers();

        // Check if there are customers
        if(!customers.iterator().hasNext()) {
            System.out.println("There are currently no customers in the system to select a show proposal for.");
            return null;
        }

        // Get the show proposal of a customer
        ShowProposal showProposal = null;
        do{
            // Select the customer
            SelectWidget<Customer> customerSelectWidget = new SelectWidget<>(String.format("Select a Customer:\n#  %-30s%-25s%-12s", "Name", "VAT Number", "Membership"), customers, new CustomerPrinter());
            customerSelectWidget.show();
            Customer selectedCustomer = customerSelectWidget.selectedElement();

            // Check if a customer was selected
            if(selectedCustomer == null) {
                System.out.println("\nNo customer has been selected.");
                return null;
            }

            // Get the customers show proposals
            Iterable<ShowProposal> showProposals = controller.getSentShowProposals(selectedCustomer);

            // Check if a customer has show proposals without videos
            if(!showProposals.iterator().hasNext()) {
                System.out.println("\nCurrently, there are no show proposals associated with the customer.");
                continue;
            }

            // Select the show proposal
            SelectWidget<ShowProposal> proposalSelectWidget = new SelectWidget<>(String.format("Select a Show Proposal:\n#  %-8s%-10s%-5s%-12s", "Status", "Date", "Time", "Duration"), showProposals, new ShowProposalPrinter());

            proposalSelectWidget.show();
            showProposal = proposalSelectWidget.selectedElement();

            if(showProposal == null) {
                System.out.println("\nNo show proposal has been selected.");
            }

        }while(showProposal == null);

        return showProposal;
    }

    /**
     * Displays detailed data of the selected show proposal and the provided model and quantity.
     *
     * @param showProposal the proposal to display
     */
    private void showProposalData(ShowProposal showProposal) {
        System.out.println("Location: " + showProposal.address() + ", Altitude of " + showProposal.height() + " meters");
        System.out.println("Date: " + showProposal.date() + " " + showProposal.time());
        System.out.println("Duration: " + showProposal.duration() + " minutes");
        System.out.println("Drone quantity: " + showProposal.droneQtd() + " units");
        System.out.println("Template: " + showProposal.templateName());

    }

    /**
     * Provides the headline text for this UI when displayed in the console menu.
     *
     * @return a short description of this UI's functionality
     */
    @Override
    public String headline() {
        return "Accept a proposal";
    }
}
