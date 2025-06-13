package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.InputValidation;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.droneModelManagement.application.DroneModelPrinter;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.showProposalManagement.application.AddDronesController;
import shodrone.showProposalManagement.application.ShowProposalPrinter;
import shodrone.showProposalManagement.domain.ShowProposal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AddDronesUI extends AbstractUI {

    private final AddDronesController controller = new AddDronesController();

    @Override
    protected boolean doShow() {

        ShowProposal proposal = showCustomerProposals();

        if(proposal == null) return false;

        Map<DroneModel, Integer> addedDrones = new LinkedHashMap<>();
        boolean addingMoreDrones = true;

        Iterable<DroneModel> droneModels = controller.getDroneModels();

        List<DroneModel> droneModelsToAdd = new ArrayList<>();
        droneModels.forEach(droneModelsToAdd ::add);

        while(addingMoreDrones) {
            DroneModel droneModel = showDroneModels(droneModelsToAdd);

            if (droneModel == null) return false;

            int quantity = InputValidation.getValidIntInput("Enter drone quantity: ", inputQuantity -> inputQuantity > 0,
                    () -> "Quantity must be a positive number!");


            System.out.println("\nShow Proposal information: ");
            showProposalData(proposal, droneModel, quantity);

            boolean confirm = Console.readBoolean("Do you want to add this drone? (y/n)");

            if (confirm) {
                boolean success = controller.addDrones(proposal, droneModel, quantity);

                if (!success) {
                    System.out.println("Error adding drone!");
                    return false;
                }

                //Add the chosen drone model to a list to show
                addedDrones.put(droneModel, quantity);

                //Remove the chosen drone model
                droneModelsToAdd.remove(droneModel);

                System.out.println("Successfully added drone!");
            }

            addingMoreDrones = Console.readBoolean("Would you like add another Drone Model to this proposal? (y/n)");
        }

        if(!addedDrones.isEmpty()){
            showDroneModelsAdded(addedDrones);
        }else{
            System.out.println("\nNo Drone Models were added!");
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
            Iterable<ShowProposal> showProposals = controller.getShowProposals(selectedCustomer);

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

    private DroneModel showDroneModels(List<DroneModel> droneModelsToAdd) {


        if (droneModelsToAdd.isEmpty()) {
            System.out.println("There are no drone models in the system.");
            return null;
        }

        DroneModel selectedDroneModel = null;
        SelectWidget<DroneModel> selectWidget = new SelectWidget<>(String.format("Select a Drone Model:\n#  %-20s", "Model"), droneModelsToAdd, new DroneModelPrinter());
        selectWidget.show();
        selectedDroneModel = selectWidget.selectedElement();

        if(selectedDroneModel == null) {
            System.out.println("\nNo drone model has been selected.");
            return null;
        }

        return selectedDroneModel;
    }

    /**
     * Displays detailed data of the selected show proposal and the provided model and quantity.
     *
     * @param showProposal the proposal to display
     * @param droneModel the model to display
     * @param quantity the quantity to display
     */
    private void showProposalData(ShowProposal showProposal, DroneModel droneModel, int quantity) {
        System.out.println("Location: " + showProposal.address() + ", Altitude of " + showProposal.height() + " meters");
        System.out.println("Date: " + showProposal.date() + " " + showProposal.time());
        System.out.println("Duration: " + showProposal.duration() + " minutes");
        System.out.println("Drone quantity: " + showProposal.droneQtd() + " units");
        System.out.println("Template: " + showProposal.templateName());
        System.out.println("DroneModel: " + droneModel.getName());
        System.out.println("Model Quantity: " + quantity + " units");

    }

    private void showDroneModelsAdded(Map<DroneModel, Integer> addedDroneModels) {
        System.out.println("Drone Models added: ");
        for (Map.Entry<DroneModel, Integer> entry : addedDroneModels.entrySet()) {
            DroneModel droneModel = entry.getKey();
            Integer quantity = entry.getValue();
            System.out.printf(" - %s: %d units\n", droneModel.getName(), quantity);
        }
    }

    @Override
    public String headline() {
        return "Add Drones to Proposal";
    }
}
