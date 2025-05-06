package shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.strings.util.StringPredicates;
import shodrone.app.common.console.util.InputValidation;
import shodrone.userManagement.application.RegisterUserController;
import shodrone.userManagement.domain.ShodronePasswordPolicy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/**
 * User interface for registering a new user in the system.
 * This class handles input validation, user interaction, and submission
 * of registration data to the {@link RegisterUserController}.
 */
public class RegisterUserUI extends AbstractUI {

    private final RegisterUserController controller = new RegisterUserController();

    private static final Pattern VALID_NAME = Pattern.compile("^[\\pL\\pM\\p{Nl}][\\pL\\pM\\p{Nl} ',.\\-]*$");
    private static final String ALLOWED_DOMAIN = "@shodrone.com";

    /**
     * Executes the UI logic for user registration.
     *
     * @return always returns false to indicate the UI should terminate after execution.
     */
    @Override
    protected boolean doShow() {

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
                mail -> StringPredicates.isEmail(mail) && mail.toLowerCase().endsWith(ALLOWED_DOMAIN),
                () -> "Email must be valid and end with '@shodrone.com'.");

        PasswordPolicy policy = new ShodronePasswordPolicy();
        final String password = InputValidation.getValidStringInput("Password:",
                policy::isSatisfiedBy,
                () -> "Password must be at least 8 characters and include an uppercase letter, a lowercase letter, and a digit.");
        /*final String confirmPassword = Console.readLine("Confirm Password");*/

        // Stores the selected roles
        Set<Role> selectedRole = showRoles(controller.getRoleTypes());

        // Confirm and register user
        showData(firstName, lastName, email, phoneNumber, selectedRole);
        boolean confirm = Console.readBoolean("Do you want to register the user? (y/n)");

        // Register the user
        if(confirm) submitData(firstName, lastName, email, password, phoneNumber, selectedRole);

        return false;
    }

    /**
     * Displays available roles and allows user to select at least one.
     *
     * @param roleTypes an array of available role types.
     * @return a set of selected roles.
     */
    private Set<Role> showRoles(Role[] roleTypes) {
        // Stores the selected roles
        Set<Role> selectedRoles = new HashSet<>();

        // Makes the menu to select the roles
        SelectWidget<Role> selectWidget = new SelectWidget<>("Select user role", List.of(roleTypes));
        Role selected;

        // TODO: Uncomment the code if the user is able to select multiple roles
        do {
            selectWidget.show();
            selected = selectWidget.selectedElement();

            if (selected != null) {
                /*if (selectedRoles.contains(selected)) System.out.println("Role already selected.");*/
                /*else*/ selectedRoles.add(selected); // Add the selected role to the set
            } else /*if(selectedRoles.isEmpty())*/{
                System.out.println("No role selected, please try again!");
            }

        } while (selectedRoles.isEmpty() /*&& selected == null*/);

        return selectedRoles;
    }

    /**
     * Displays the data entered by the user before final confirmation.
     *
     * @param firstName user's first name.
     * @param lastName user's last name.
     * @param email user's email.
     * @param roles selected roles.
     */
    private void showData(String firstName, String lastName, String email, String phoneNumber, Set<Role> roles){
        System.out.println("\nFirst name: " + firstName);
        System.out.println("Last name: " + lastName);
        System.out.println("E-Mail: " + email);
        System.out.println("Phone number: " + phoneNumber);

        // TODO: If needed update it to be able to show multiple roles
        System.out.print("Role: ");
        for (Role role : roles) {
            System.out.print(role + " ");
        }
        System.out.println();
    }

    /**
     * Submits the registration data to the controller.
     *
     * @param firstName user's first name.
     * @param lastName user's last name.
     * @param email user's email.
     * @param password user's password.
     * @param roles selected roles.
     */
    private void submitData(String firstName, String lastName, String email, String password, String phoneNumber, Set<Role> roles){
        boolean wasRegistered;

        try {
            wasRegistered = controller.registerUser(firstName, lastName, email, password, phoneNumber, roles);

            if(wasRegistered) System.out.println("User successfully registered!");
            else System.out.println("User could not be registered!");

        } catch (@SuppressWarnings("unused") final IntegrityViolationException e) {
            System.out.println("That email is already in use.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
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
        return "Register User";
    }
}
