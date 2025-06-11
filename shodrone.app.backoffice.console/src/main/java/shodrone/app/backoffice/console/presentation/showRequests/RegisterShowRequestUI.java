package shodrone.app.backoffice.console.presentation.showRequests;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.InputValidation;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.application.RegisterShowRequestController;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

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

    private static final Pattern DATE_PATTERN = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01][0-9]|2[0-3]):[0-5][0-9]$");
    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.(pdf|txt|docx)$");

    /**
     * Executes the UI flow for registering a show request.
     *
     * @return {@code false} as the UI terminates after completion of the request process.
     */
    @Override
    protected boolean doShow() {

        Iterable<Customer> customers = controller.getListOfCustomers();

        //Checks if exists any customer in the system to proceed with the show request registration
        if(customers.iterator().hasNext()) {

            System.out.println("Insert data for show request.");

            //Choose the customer to associate with the request
            final Customer customer = showCustomers(customers);

            //Data for ShowPlace
            final String address = Console.readLine("Enter address: ");
            final int height = InputValidation.getValidIntInput("Enter height: ", inputHeight -> inputHeight > 0,
                    () -> "Height must be a positive number");

            //Data for ShowDuration
            final int duration = InputValidation.getValidIntInput("Enter duration: ", inputDuration -> inputDuration > 0,
                    () -> "Duration must be a positive number");

            //Data for ShowDate
            final String date = InputValidation.getValidStringInput("Enter date: ", inputDate -> DATE_PATTERN.matcher(inputDate).matches(),
                    () -> "Invalid date format. It should be dd/MM/yyyy" );

            final String time = InputValidation.getValidStringInput("Enter time: ", inputTime -> TIME_PATTERN.matcher(inputTime).matches(),
                    () -> "Invalid time format. It should be HH:mm" );

            //Data for ShowDroneQtd
            final int droneQuantity = InputValidation.getValidIntInput("Enter drone quantity: ", inputQuantity -> inputQuantity > 0,
                    () -> "Drone quantity must be a positive number" );

            //Data for ShowRequestDescriptionFile
            final String descriptionFile = InputValidation.getValidStringInput("Enter description file: ", inputFile -> VALID_FILE_NAME_PATTERN.matcher(inputFile).matches(),
                    () -> "Invalid description file format. It should be .pdf or .txt or .docx" );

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

        } else {
            System.out.println("There is no customers registered in the system. Is not possible to register a show request!");
        }

        return false;
    }

    /**
     * Displays a list of available customers and prompts the user to select one.
     *
     * @return the selected {@link Customer}
     */
    private Customer showCustomers(Iterable<Customer> customers){
        SelectWidget<Customer> selectWidget = new SelectWidget<>(String.format("Select a Customer:\n#  %-30s%-25s%-12s", "Name", "VAT Number", "Membership"), customers, new CustomerPrinter());
        Customer selected;

        if(customers.iterator().hasNext()) {
            do{
                selectWidget.show();
                selected = selectWidget.selectedElement();

                if(selected == null) System.out.println("Select a Customer first.");
            }while(selected == null);

            return selected;
        } else {
            System.out.println("There is no customers registered in the system. Is not possible to register a show request!");
        }

        return null;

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
