package shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.userManagement.application.SystemUserPrinter;
import shodrone.userManagement.application.UpdateUserStatusController;

import java.util.ArrayList;
import java.util.List;

/**
 * UI class for updating the status of system users (activating or deactivating).
 * Allows administrators to choose an action and apply it to existing users.
 */
public class UpdateUserStatusUI extends AbstractUI {
    UpdateUserStatusController controller = new UpdateUserStatusController();

    /**
     * Displays the UI to select between activating or deactivating users.
     *
     * @return always returns false to indicate the UI should terminate after execution.
     */
    @Override
    protected boolean doShow() {

        // Select an action to perform
        List<String> actions = List.of("Activate user", "Deactivate user");
        SelectWidget<String> selectWidget = new SelectWidget<>("Select the action to perform", actions);
        selectWidget.show();

        // Get selected option
        int selectedOption = selectWidget.selectedOption();

        // Check what option was selected
        switch (selectedOption) {
            case 1:
                activateAction();
                break;
            case 2:
                deactivateAction();
        }

        return false;
    }

    /**
     * Activates users by allowing the administrator to select from a list
     * of currently deactivated users.
     */
    private void activateAction(){
        List<SystemUser> users = new ArrayList<>();
        controller.deactivatedUsers().forEach(users::add);

        int selectedUser;
        do{
            // Select the user to activate
            selectedUser = showUsers(users, "activate");

            if(selectedUser != 0){
                boolean updated = controller.activateUser(users.get(selectedUser - 1));

                if(updated){
                    users.remove(selectedUser - 1);
                    System.out.println("User was successfully activated!");
                }else System.out.println("Something went wrong when trying to activate the user!");
            }
        }while(selectedUser != 0 && !users.isEmpty());
    }

    /**
     * Deactivates users by allowing the administrator to select from a list
     * of currently active users.
     */
    private void deactivateAction(){
        List<SystemUser> users = new ArrayList<>();
        controller.activeUsers().forEach(users::add);

        int selectedUser;
        do{
            // Select the user to activate
            selectedUser = showUsers(users, "deactivate");

            if(selectedUser != 0){
                boolean updated = controller.deactivateUser(users.get(selectedUser - 1));

                if(updated){
                    users.remove(selectedUser - 1);
                    System.out.println("User was successfully deactivated!");
                }else System.out.println("Something went wrong when trying to deactivate the user!");
            }
        }while(selectedUser != 0 && !users.isEmpty());
    }

    /**
     * Displays a selection menu of users and returns the selected option.
     *
     * @param users  the list of users to show.
     * @param action the action being performed ("activate" or "deactivate").
     * @return the index (1-based) of the selected user, or 0 if none selected.
     */
    private int showUsers(Iterable<SystemUser> users, String action){
        SelectWidget<SystemUser> selectWidget = new SelectWidget<>("Select the user to " + action, users, new SystemUserPrinter());
        selectWidget.show();
        return selectWidget.selectedOption();
    }

    /**
     * Returns the headline text for this UI screen.
     *
     * @return the headline.
     */
    @Override
    public String headline() {
        return "Update user status";
    }
}
