package shodrone.app.backoffice.console.presentation.customers;

import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.strings.util.StringPredicates;
import shodrone.app.common.console.util.InputValidation;
import shodrone.customerManagement.application.CustomerMembershipPrinter;
import shodrone.customerManagement.application.RegisterCustomerController;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.userManagement.domain.ShodronePasswordPolicy;

import java.util.List;
import java.util.regex.Pattern;

/**
 * UI class responsible for interacting with the user to register a new customer and their representative.
 * <p>
 * This UI collects and validates input, confirms registration, and then delegates the creation
 * of domain entities to the {@link RegisterCustomerController}.
 */
public class RegisterCustomerUI extends AbstractUI {
    private final RegisterCustomerController controller = new RegisterCustomerController();

    private static final Pattern VALID_VAT_REGEX = Pattern.compile("^[A-Z]{2}[A-Z0-9]{2,30}$", Pattern.CASE_INSENSITIVE);
    private static final Pattern VALID_NAME = Pattern.compile("^[\\pL\\pM\\p{Nl}][\\pL\\pM\\p{Nl} ',.\\-]*$");

    /**
     * Shows the customer registration flow, including representative assignment.
     *
     * @return {@code false} to return to the previous menu
     */
    @Override
    protected boolean doShow() {

        // Step 1: Collect customer information
        System.out.println("Please provide the customer's information.");

        final String customerName = Console.readLine("Name:");
        final String address = Console.readLine("Address:");

        final String vatNumber = InputValidation.getValidStringInput("VAT number:",
                number -> VALID_VAT_REGEX.matcher(number).matches(),
                () -> "Invalid VAT number");

        final CustomerMembership membership = showCustomerMembership();

        // Step 2: Collect representative information
        System.out.println("Please provide the representative's information.");

        final String firstName = InputValidation.getValidStringInput("First name:",
                name -> VALID_NAME.matcher(name).matches(),
                () -> "The name cannot contain any special characters!");

        final String lastName = InputValidation.getValidStringInput("Last name:",
                name -> VALID_NAME.matcher(name).matches(),
                () -> "The name cannot contain any special characters!");

        final String phoneNumber = InputValidation.getValidStringInput("Phone number:",
                number -> Pattern.matches("^\\+[1-9]\\d{1,14}$", normalize(number)),
                () -> "Phone number must follow the international standard! (e.g., +351912345678)");

        final String email = InputValidation.getValidStringInput("E-Mail:",
                StringPredicates::isEmail,
                () -> "Email must be valid.");

        PasswordPolicy policy = new ShodronePasswordPolicy();
        final String password = InputValidation.getValidStringInput("Password:",
                policy::isSatisfiedBy,
                () -> "Password must be at least 8 characters and include an uppercase letter, a lowercase letter, and a digit.");

        final String position = InputValidation.getValidStringInput("Position:",
                name -> VALID_NAME.matcher(name).matches(),
                () -> "The position cannot contain any special characters!");

        // Step 3: Review and confirmation
        System.out.println("\n\nCustomer's information:");
        showCustomerData(customerName, address, vatNumber, membership);

        System.out.println("\nRepresentative's information:");
        showRepresentativeData(firstName, lastName, email, phoneNumber, position);

        boolean confirm = Console.readBoolean("Do you want to register the customer? (y/n)");

        // Step 4: Submit data if confirmed
        if(confirm) {
            boolean madeRepresentative = controller.makeRepresentative(firstName, lastName, email, password, phoneNumber, position);
            if(!madeRepresentative) {
                System.out.println("Something went wrong while registering the representative!");
                return false;
            }

            boolean registeredCostumer = controller.registerCustomer(customerName, address, vatNumber, membership);
            if(!registeredCostumer) {
                System.out.println("Something went wrong while registering the costumer!");
                return false;
            }

            System.out.println("Customer was successfully registered!");
        }

        return false;
    }

    /**
     * Prompts the user to select a customer membership from a predefined list.
     *
     * @return the selected {@link CustomerMembership}
     */
    private CustomerMembership showCustomerMembership() {
        // Makes the menu to select the membership
        SelectWidget<CustomerMembership> selectWidget = new SelectWidget<>(String.format("Select a Membership:\n#  %-8s", "Membership"), List.of(CustomerMembership.values()), new CustomerMembershipPrinter());
        CustomerMembership selected;

        do {
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if(selected == null) System.out.println("No membership selected, please try again!");
        } while (selected == null);

        return selected;
    }

    /**
     * Displays the given customer's details.
     */
    private void showCustomerData(String customerName, String address, String vatNumber, CustomerMembership membership) {
        System.out.println("Name: " + customerName);
        System.out.println("VAT number: " + vatNumber);
        System.out.println("Address: " + address);
        System.out.println("Membership: " + membership);
    }

    /**
     * Displays the representative's details.
     */
    private void showRepresentativeData(String firstName, String lastName, String email, String phoneNumber, String position){
        System.out.println("First name: " + firstName);
        System.out.println("Last name: " + lastName);
        System.out.println("E-Mail: " + email);
        System.out.println("Phone number: " + phoneNumber);
        System.out.println("Position: " + position);
    }

    /**
     * Normalized phone number string.
     */
    private String normalize(String input) {
        return input.replaceAll("[\\s\\-()]", "");
    }

    /**
     * Returns the headline to be displayed in the UI.
     *
     * @return the headline string.
     */
    @Override
    public String headline() {
        return "Register Customer";
    }
}
