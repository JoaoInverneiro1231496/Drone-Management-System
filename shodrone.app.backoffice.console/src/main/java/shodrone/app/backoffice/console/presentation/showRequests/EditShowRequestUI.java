package shodrone.app.backoffice.console.presentation.showRequests;

import eapli.framework.actions.menu.Menu;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.common.UI.FieldEditMenu;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.application.EditShowRequestController;
import shodrone.showRequestManagement.application.ShowRequestPrinter;
import shodrone.showRequestManagement.domain.ShowRequest;

public class EditShowRequestUI extends AbstractUI {
    private final EditShowRequestController controller = new EditShowRequestController();



    @Override
    protected boolean doShow() {

        String address = null;
        int height = -1;
        int duration = -1;
        String date = null;
        String time = null;
        int droneQtd = -1;
        String descriptionFile = null;


        final Customer customer = showCustomers();

        final ShowRequest showRequest = showRequestSelect(customer);

        FieldEditMenu editMenu = new FieldEditMenu(0);
        editMenu.addOption(1, "Place (address and height");
        editMenu.addOption(2, "Duration");
        editMenu.addOption(3, "Date and Time");
        editMenu.addOption(4, "Drone Quantity");
        editMenu.addOption(5, "Description File");
        editMenu.addOption(0, "Done editing");
        boolean editing = true;

        while (editing) {


            final int option = editMenu.showAndChooseOption();

            switch (option) {
                case 1:
                    address = Console.readLine("Enter address: ");
                    height = Console.readInteger("Enter height: ");
                    break;
                case 2:
                    duration = Console.readInteger("Enter duration: ");
                    break;
                case 3:
                    date = Console.readLine("Enter date (dd/MM/yyyy): ");
                    time = Console.readLine("Enter time (HH:mm): ");
                    break;
                case 4:
                    droneQtd = Console.readInteger("Enter drone quantity: ");
                    break;
                case 5:
                    descriptionFile = Console.readLine("Enter description file: ");
                    break;
                case 0:
                    editing = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }

        boolean editedShowRequest = controller.editShowRequest(showRequest, address, height, duration, date, time, droneQtd, descriptionFile);

        if (!editedShowRequest) {
            System.out.println("Error editing show request!");
            return false;
        }

        System.out.println("Show request edited successfully!");

        return false;
    }

    /**
     * Displays a list of available customers and prompts the user to select one.
     *
     * @return the selected {@link Customer}
     */
    private Customer showCustomers(){
        SelectWidget<Customer> selectWidget = new SelectWidget<>("Select a Customer", controller.getListOfCustomers(), new CustomerPrinter());
        Customer selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null) System.out.println("Select a Customer first.");
        }while(selected == null);

        return selected;
    }

    private ShowRequest showRequestSelect(Customer selected){
        SelectWidget<ShowRequest> selectWidget = new SelectWidget<>("Select a ShowRequest", controller.getShowRequests(selected), new ShowRequestPrinter());
        ShowRequest selectedShowRequest;

        do{
            selectWidget.show();
            selectedShowRequest = selectWidget.selectedElement();

            if(selectedShowRequest == null) System.out.println("Select a ShowRequest first.");
        }while(selectedShowRequest == null);

        return selectedShowRequest;
    }


    @Override
    public String headline() {
        return "Edit Show Request";
    }
}
