package shodrone.app.backoffice.console.presentation.showRequests;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.application.RegisterShowRequestController;

/**
 * User Interface class responsible for handling the interactive process of registering a new show request.
 * <p>
 * This UI prompts the user for all required data to create a show request, including customer selection,
 * show place details, duration, date and time, number of drones, and a description file. After collecting
 * all inputs, the system confirms with the user and then delegates the creation of the show request to the
 * {@link RegisterShowRequestController}.
 */
public class RegisterShowRequestUI extends AbstractUI {

    private final RegisterShowRequestController controller = new RegisterShowRequestController();

    /**
     * Executes the UI flow for registering a show request.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {
        System.out.println("Insert data for show request.");

        //Choose the customer to associate with the request
        final Customer customer = showCustomers();

        //Data for ShowPlace
        final String address = Console.readLine("Enter address: ");
        final int height = Integer.parseInt(Console.readLine("Enter height: "));

        //Data for ShowDuration
        final int duration = Integer.parseInt(Console.readLine("Enter duration: "));

        //Data for ShowDate
        final String date = Console.readLine("Enter date: ");
        final String time = Console.readLine("Enter time: ");

        //Data for ShowDroneQtd
        final int droneQuantity = Integer.parseInt(Console.readLine("Enter drone quantity: "));

        //Data for ShowRequestDescriptionFile
        final String descriptionFile = Console.readLine("Enter description file: ");

        //Presents the show data
        System.out.println("\nShow Request's details:");
        showShowRequestData(customer, address, height, duration, date, time, droneQuantity, descriptionFile);

        //Asks for confirmation
        boolean confirm = Console.readBoolean("Confirm show request? (y/n): ");

        //Submit data if confirmed
        if (confirm) {
            boolean registeredShowRequest = controller.registerShowRequest(customer, address, height, duration, date, time, droneQuantity, descriptionFile, customer.membership());

            if (!registeredShowRequest) {
                System.out.println("Error registering show request!");
                return false;
            }

            System.out.println("Show Request successfully registered!");
        }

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

    /**
     * Displays the show request details collected from the user.
     *
     * @param customer         the customer requesting the show
     * @param address          the address of the show
     * @param height           the height at which the show will be performed
     * @param duration         the duration of the show
     * @param date             the date of the show
     * @param time             the time of the show
     * @param droneQuantity    the number of drones to be used
     * @param descriptionFile  the description file name
     */
    private void showShowRequestData(Customer customer, String address, int height, int duration, String date, String time, int droneQuantity, String descriptionFile){
        System.out.println("Customer: " + customer.name().toString());
        System.out.println("Address: " + address);
        System.out.println("Height: " + height);
        System.out.println("Duration: " + duration);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("DroneQuantity: " + droneQuantity);
        System.out.println("Description: " + descriptionFile);
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Register Show Request";
    }
}
