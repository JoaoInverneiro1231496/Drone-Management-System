package shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.framework.infrastructure.authz.domain.model.PasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.strings.util.StringPredicates;
import shodrone.userManagement.application.RegisterUserController;
import shodrone.userManagement.domain.ShodronePasswordPolicy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * User interface for registering a new user in the system.
 * This class handles input validation, user interaction, and submission
 * of registration data to the {@link RegisterUserController}.
 */
public class RegisterUserUI extends AbstractUI {

    private final RegisterUserController controller = new RegisterUserController();

    /**
     * Executes the UI logic for user registration.
     *
     * @return always returns false to indicate the UI should terminate after execution.
     */
    @Override
    protected boolean doShow() {

        // Get valid first and last names
        final String firstName = getName("First name:");
        final String lastName = getName("Last Name:");

        // Get a valid email
        String email;
        boolean validEmail;
        do {
            validEmail = true;
            email = Console.readLine("E-Mail:");

            // Check if the email is in a valid format
            if(!StringPredicates.isEmail(email)){
                validEmail = false;
                System.out.println("Invalid email format!");
                continue;
            }

            // Check if the email is in the Shodrone domain
            if(!email.contains("@shodrone")){
                validEmail = false;
                System.out.println("E-Mail must be of Shodrone domain (i.e., end with @shodrone)!");
            }

        }while (!validEmail);

        // Get valid password
        String password;
        boolean validPassword;
        PasswordPolicy policy = new ShodronePasswordPolicy();
        do {
            validPassword = true;
            password = Console.readLine("Password:");

            if(!policy.isSatisfiedBy(password)){
                validPassword = false;
                System.out.println("Password must be at least 8 characters and include an uppercase letter, a lowercase letter, and a digit.");
            }
        }while (!validPassword);
        /*final String confirmPassword = Console.readLine("Confirm Password");*/

        // Stores the selected roles
        Set<Role> selectedRole = showRoles(controller.getRoleTypes());

        // Confirm and register user
        showData(firstName, lastName, email, selectedRole);
        boolean confirm = Console.readBoolean("Do you want to register the user? (y/n)");

        // Register the user
        if(confirm) submitData(firstName, lastName, email, password, selectedRole);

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
    private void showData(String firstName, String lastName, String email, Set<Role> roles){
        System.out.println("First name: " + firstName);
        System.out.println("Last name: " + lastName);
        System.out.println("E-Mail: " + email);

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
    private void submitData(String firstName, String lastName, String email, String password, Set<Role> roles){
        boolean wasRegistered;

        try {
            wasRegistered = controller.registerUser(firstName, lastName, email, password, roles);

            if(wasRegistered) System.out.println("User successfully registered!");
            else System.out.println("User could not be registered!");

        } catch (@SuppressWarnings("unused") final IntegrityViolationException e) {
            System.out.println("That email is already in use.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Prompts the user for a name and validates it using a regex.
     *
     * @param prompt the prompt to display.
     * @return a valid name entered by the user.
     */
    private String getName(String prompt){
        final Pattern nameRegex = Pattern.compile("^[\\pL\\pM\\p{Nl}][\\pL\\pM\\p{Nl} ',.\\-]*$", 2);

        String name;
        boolean validName;
        do{
            validName = true;
            name = Console.readLine(prompt);

            // Check if the name is in the correct format
            if(!nameRegex.matcher(name).find()){
                validName = false;
                System.out.println("The name cannot contain any special characters!");
            }
        }while(!validName);

        return name;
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
