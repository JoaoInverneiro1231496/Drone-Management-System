package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.InputValidation;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showProposalManagement.application.AddVideoController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

import java.util.regex.Pattern;

/**
 * UI class responsible for facilitating the registration of a simulation video link
 * to a {@link ShowProposal}. This interface allows a user to:
 * <ul>
 *     <li>Select a customer</li>
 *     <li>Choose a show proposal without an existing video</li>
 *     <li>Input and validate a video link</li>
 *     <li>Confirm and register the video</li>
 * </ul>
 */
public class AddVideoUI extends AbstractUI {
    private final AddVideoController controller = new AddVideoController();

    private static final Pattern VALID_LINK_REGEX = Pattern.compile("^(https?://)?[\\w.-]+(?:\\.[\\w.-]+)+(?:[/?][\\w\\-._~:?#@!$&'()*+,;=/]*)?$");

    /**
     * Displays the UI flow for associating a video link to a show proposal.
     *
     * @return {@code false} always, as this UI flow does not repeat
     */
    @Override
    protected boolean doShow() {

        // Get the show proposal of a customer
        ShowProposal showProposal = showCustomerProposals();
        if(showProposal == null) return false;

        // Get simulation video link
        String videoLink = InputValidation.getValidStringInput("Enter simulation video link: ", inputLink -> VALID_LINK_REGEX.matcher(inputLink).matches(),
                () -> "Invalid simulation video link" );

        System.out.println("\n\nShow Proposal information:");
        showProposalData(showProposal, videoLink);
        boolean confirm = Console.readBoolean("Do you want to register the video link? (y/n)");

        // Register video link
        if(confirm) {
            boolean success = controller.addVideo(showProposal, videoLink);

            if (!success) {
                System.out.println("Error registering the video link!");
                return false;
            }

            System.out.println("Simulation video successfully registered!");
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
            SelectWidget<Customer> customerSelectWidget = new SelectWidget<>("Select a Customer", customers, new CustomerPrinter());
            customerSelectWidget.show();
            Customer selectedCustomer = customerSelectWidget.selectedElement();

            // Check if a customer was selected
            if(selectedCustomer == null) {
                System.out.println("\nNo customer has been selected.");
                return null;
            }

            // Get the customers show proposals without videos
            Iterable<ShowProposal> showProposals = controller.getProposals(selectedCustomer);

            // Check if a customer has show proposals without videos
            if(!showProposals.iterator().hasNext()) {
                System.out.println("\nCurrently, all show proposals for that customer include a video.");
                continue;
            }

            // Select the show proposal
            SelectWidget<ShowProposal> proposalSelectWidget = new SelectWidget<>("", showProposals, new ShowProposalPrinter());
            System.out.printf("%s\n%-8s%-10s%-5s%-12s", "Select a Show Proposal:", "Status", "Date", "Time", "Duration");
            proposalSelectWidget.show();
            showProposal = proposalSelectWidget.selectedElement();

            if(showProposal == null) {
                System.out.println("\nNo show proposal has been selected.");
            }

        }while(showProposal == null);

        return showProposal;
    }

    /**
     * Displays detailed data of the selected show proposal and the provided video link.
     *
     * @param showProposal the proposal to display
     * @param videoLink    the simulation video link to be associated
     */
    private void showProposalData(ShowProposal showProposal, String videoLink) {
        System.out.println("Video link: " + videoLink);
        System.out.println("Location: " + showProposal.address() + ", Altitude of " + showProposal.height() + " meters");
        System.out.println("Date: " + showProposal.date() + " " + showProposal.time());
        System.out.println("Duration: " + showProposal.duration() + " minutes");
        System.out.println("Drone quantity: " + showProposal.droneQtd() + " units");
        System.out.println("Template: " + showProposal.templateName());
    }

    /**
     * Returns the UI title for this screen.
     *
     * @return a string representing the screen's headline
     */
    @Override
    public String headline() {
        return "Add video to Show Proposal";
    }
}
