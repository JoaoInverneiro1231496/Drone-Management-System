package shodrone.app.backoffice.console.presentation.dsl;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showProposalManagement.application.GenerateShowFileController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

public class GenerateShowFileUI extends AbstractUI{
    private final GenerateShowFileController controller = new GenerateShowFileController();

    @Override
    protected boolean doShow() {

        ShowProposal showProposal = showCustomerProposals();
        if(showProposal == null) return false;

        boolean confirm = Console.readBoolean("Do you want to generate show file? (y/n): ");
        if(confirm) {
            boolean success = controller.generateShowFile(showProposal);

            if (!success) {
                System.out.println("Error generating show file!");
                return false;
            }

            System.out.println("Successfully generated show file!");
        }
        return false;
    }

    @Override
    public String headline() {
        return "Generate Show File";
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
            Iterable<ShowProposal> showProposals = controller.getScheduledProposals(selectedCustomer);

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
}
