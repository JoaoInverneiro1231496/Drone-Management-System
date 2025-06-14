package shodrone.app.backoffice.console.presentation.showProposals;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.FieldEditMenu;
import shodrone.app.common.console.util.InputValidation;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showProposalManagement.application.RegisterProposalController;
import shodrone.showRequestManagement.application.ListShowRequestController;
import shodrone.showRequestManagement.application.ShowRequestPrinter;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.application.TemplatePrinter;
import shodrone.templateManagement.domain.ShowProposalTemplate;

import java.util.regex.Pattern;

/**
 * UI class for registering a show proposal based on a customer’s existing show request.
 * <p>
 * This UI allows a user to:
 * <ul>
 *     <li>Select a customer and their show request</li>
 *     <li>Optionally edit the show request fields (e.g., location, duration, date)</li>
 *     <li>Select a show proposal template</li>
 *     <li>Confirm and register the proposal</li>
 * </ul>
 * </p>
 */
public class RegisterProposalUI extends AbstractUI {
    private final RegisterProposalController controller = new RegisterProposalController();
    private final ListShowRequestController listController = new ListShowRequestController();

    private static final Pattern DATE_PATTERN = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01][0-9]|2[0-3]):[0-5][0-9]$");
    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.(pdf|txt|docx)$");
    private static final Pattern GPS_COORDINATES_PATTERN = Pattern.compile(
            "(\\d+)°(\\d+)'(\\d+(?:\\.\\d+)?)\"([NSEW])\\s+(\\d+)°(\\d+)'(\\d+(?:\\.\\d+)?)\"([NSEW])"
    );
    /**
     * Main logic for displaying the UI and capturing user input to register a show proposal.
     *
     * @return always {@code false} to indicate the UI does not loop
     */
    @Override
    protected boolean doShow() {

        // Get the show request of a customer
        ShowRequest showRequest = showCustomerRequests();
        if(showRequest == null) return false;

        // Display show request data
        showRequest(showRequest);

        // Store all the different editable data
        String address = showRequest.getPlace().getAddress().toString();
        int height = showRequest.getPlace().getHeight();
        int duration = showRequest.getDuration().value();
        String date = showRequest.getRequestDate().dateToString();
        String time = showRequest.getRequestDate().timeToString();
        int droneQtd = showRequest.getDroneQtd().value();
        String descriptionFile = showRequest.getDescriptionFile().getFileName();

        // Make the edit menu
        FieldEditMenu editMenu = new FieldEditMenu(0);
        editMenu.addOption(1, "Location");
        editMenu.addOption(2, "Duration");
        editMenu.addOption(3, "Date and Time");
        editMenu.addOption(4, "Drone Quantity");
        editMenu.addOption(5, "Description File");
        editMenu.addOption(0, "Done editing");
        boolean editing = true;

        while(editing) {
            int option = editMenu.showAndChooseOption();

            switch (option) {
                case 1:
                    address = Console.readLine("Enter address: ");
                    height = InputValidation.getValidIntInput("Enter height: ", inputHeight -> inputHeight > 0,
                            () -> "Height must be a positive number");
                    break;
                case 2:
                    duration = InputValidation.getValidIntInput("Enter duration: ", inputDuration -> inputDuration > 0,
                            () -> "Duration must be a positive number");
                    break;
                case 3:
                    date = InputValidation.getValidStringInput("Enter date: ", inputDate -> DATE_PATTERN.matcher(inputDate).matches(),
                            () -> "Invalid date format. It should be dd/MM/yyyy" );
                    time = InputValidation.getValidStringInput("Enter time: ", inputTime -> TIME_PATTERN.matcher(inputTime).matches(),
                            () -> "Invalid time format. It should be HH:mm" );
                    break;
                case 4:
                    droneQtd = InputValidation.getValidIntInput("Enter drone quantity: ", inputQuantity -> inputQuantity > 0,
                            () -> "Drone quantity must be a positive number" );
                    break;
                case 5:
                    descriptionFile = InputValidation.getValidStringInput("Enter description file: ", inputFile -> VALID_FILE_NAME_PATTERN.matcher(inputFile).matches(),
                            () -> "Invalid description file format. It should be .pdf or .txt or .docx" );
                    break;
                case 0:
                    editing = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }

        ShowProposalTemplate template = showProposalTemplate();
        if(template == null) return false;

        String coordinates = InputValidation.getValidStringInput("Enter GPS coordinates: ", inputGPS -> GPS_COORDINATES_PATTERN.matcher(inputGPS).matches(),
                () -> "Coordinates should be: 11°1'11.1\"N 1°11'11.1\"W");

        // Get confirmation
        System.out.println("\n\nShow Proposal information:");
        showProposalData(showRequest.getCustomer(), address, coordinates, height, duration, date, time, droneQtd, descriptionFile, template);
        boolean confirm = Console.readBoolean("Do you want to register the show proposal? (y/n)");

        // Register the show proposal
        if(confirm) {
            boolean success = controller.registerProposal(showRequest, address, height, coordinates, duration, date, time, droneQtd, template);

            if (!success) {
                System.out.println("Error registering show proposal!");
                return false;
            }

            System.out.println("Show proposal successfully registered!");
        }

        return false;
    }

    /**
     * Displays customers and lets the user select a show request.
     *
     * @return the selected {@link ShowRequest} or {@code null} if none selected
     */
    private ShowRequest showCustomerRequests() {
        Iterable<Customer> customers = listController.getAllCustomers();

        // Check if there are customers
        if(!customers.iterator().hasNext()) {
            System.out.println("There are currently no customers in the system to submit a show proposal for.");
            return null;
        }

        // Get the show request of a customer
        ShowRequest showRequest = null;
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

            // Get the customers show requests
            Iterable<ShowRequest> showRequests = listController.getShowRequests(selectedCustomer);

            // Check if a customer has show requests
            if(!showRequests.iterator().hasNext()) {
                System.out.println("\nThere are currently no show requests for that customer.");
                continue;
            }

            // Select the show request
            SelectWidget<ShowRequest> requestSelectWidget = new SelectWidget<>(String.format("Select a Show Request:\n#  %-20s%-25s%-12s%-30s", "Status", "Date", "Duration", "History"), showRequests, new ShowRequestPrinter());
            requestSelectWidget.show();
            showRequest = requestSelectWidget.selectedElement();

            if(showRequest == null) {
                System.out.println("\nNo show request has been selected.");
            }

        }while(showRequest == null);

        return showRequest;
    }

    /**
     * Displays basic details of a show request to the user.
     *
     * @param showRequest the {@link ShowRequest} to display
     */
    private void showRequest(ShowRequest showRequest) {
        System.out.println("\n--- Show Request Information ---");
        System.out.println("Customer: " + showRequest.getCustomer().name().toString());
        System.out.println("Location: " + showRequest.getPlace());
        System.out.println("Date: " + showRequest.getRequestDate());
        System.out.println("Duration: " + showRequest.getDuration());
        System.out.println("Status: " + showRequest.getStatus());
        System.out.println("Drone quantity: " + showRequest.getDroneQtd().toString());
        System.out.println("Description: " + showRequest.getDescriptionFile().getFileName());
        System.out.println();
    }

    /**
     * Displays available show proposal templates for selection.
     *
     * @return the selected {@link ShowProposalTemplate} or {@code null} if none selected
     */
    private ShowProposalTemplate showProposalTemplate() {
        Iterable<ShowProposalTemplate> templates = controller.templates();

        if(!templates.iterator().hasNext()) {
            System.out.println("There are currently no templates in the system.");
            return null;
        }

        ShowProposalTemplate showProposalTemplate;
        do {
            // Select the template
            SelectWidget<ShowProposalTemplate> selectWidget = new SelectWidget<>(String.format("Select a Template:\n#  %-30s%-25s", "Name", "File"), templates, new TemplatePrinter());
            selectWidget.show();
            showProposalTemplate = selectWidget.selectedElement();

            if(showProposalTemplate == null) {
                System.out.println("A show proposal must be selected.");
            }

        }while(showProposalTemplate == null);

        return showProposalTemplate;
    }

    /**
     * Displays all proposal data before confirmation.
     *
     * @param customer         the customer
     * @param address          the location address
     * @param height           the altitude
     * @param duration         show duration in minutes
     * @param date             date string
     * @param time             time string
     * @param droneQuantity    number of drones
     * @param descriptionFile  file name of the show description
     * @param template         selected proposal template
     */
    private void showProposalData(Customer customer, String address, String coordinates, int height, int duration, String date, String time, int droneQuantity, String descriptionFile, ShowProposalTemplate template) {
        System.out.println("Customer: " + customer.name().toString());
        System.out.println("Location: " + address + ", Altitude of " + height + " meters");
        System.out.println("GPS Coordinates: " + coordinates);
        System.out.println("Date: " + date + " " + time);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Drone quantity: " + droneQuantity + " units");
        System.out.println("Description: " + descriptionFile);
        System.out.println("Template: " + template.name());
    }

    /**
     * Returns the title or headline of this UI screen.
     *
     * @return a {@code String} representing the headline
     */
    @Override
    public String headline() {
        return "Create Show Proposal";
    }
}
