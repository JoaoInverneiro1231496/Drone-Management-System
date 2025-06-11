package shodrone.app.backoffice.console.presentation.showRequests;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.InputValidation;
import shodrone.app.common.console.util.FieldEditMenu;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.application.EditShowRequestController;
import shodrone.showRequestManagement.application.ShowRequestPrinter;
import shodrone.showRequestManagement.domain.ShowRequest;

import java.util.regex.Pattern;

public class EditShowRequestUI extends AbstractUI {
    private final EditShowRequestController controller = new EditShowRequestController();

    private static final Pattern DATE_PATTERN = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01][0-9]|2[0-3]):[0-5][0-9]$");
    private static final Pattern VALID_FILE_NAME_PATTERN = Pattern.compile("^[\\w,\\s-]+\\.(pdf|txt|docx)$");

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
        SelectWidget<Customer> selectWidget = new SelectWidget<>(String.format("Select a Customer:\n#  %-30s%-25s%-12s", "Name", "VAT Number", "Membership"), controller.getListOfCustomers(), new CustomerPrinter());
        Customer selected;

        do{
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null) System.out.println("Select a Customer first.");
        }while(selected == null);

        return selected;
    }

    private ShowRequest showRequestSelect(Customer selected){
        SelectWidget<ShowRequest> selectWidget = new SelectWidget<>(String.format("Select a Show Request:\n#  %-20s%-25s%-12s%-30s", "Status", "Date", "Duration", "History"), controller.getShowRequests(selected), new ShowRequestPrinter());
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
