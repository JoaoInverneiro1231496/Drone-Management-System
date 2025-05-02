package shodrone.app.backoffice.console.presentation.authz;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.presentation.console.AbstractListUI;
import eapli.framework.visitor.Visitor;
import shodrone.userManagement.application.ListUsersController;
import shodrone.userManagement.application.SystemUserPrinter;

/**
 * UI class responsible for listing all backoffice system users
 * in a formatted, paginated table view.
 */
public class ListUsersUI extends AbstractListUI<SystemUser> {
    private final ListUsersController listUsersController = new ListUsersController();

    /**
     * Retrieves the collection of backoffice users to be listed.
     *
     * @return an iterable of {@link SystemUser} instances.
     */
    @Override
    protected Iterable<SystemUser> elements() {
        return listUsersController.backofficeUsers();
    }

    /**
     * Provides the visitor that defines how each user is printed.
     *
     * @return a {@link Visitor} for {@link SystemUser}.
     */
    @Override
    protected Visitor<SystemUser> elementPrinter() {
        return new SystemUserPrinter();
    }

    /**
     * Returns the singular name for the elements listed.
     *
     * @return the element name ("User").
     */
    @Override
    protected String elementName() {
        return "User";
    }

    /**
     * Provides the formatted header for the list.
     *
     * @return a string representing the list header.
     */
    @Override
    protected String listHeader() {
        return String.format("#  %-30s%-25s%-12s", "NAME", "EMAIL", "STATUS");
    }

    /**
     * Message shown when no users are found.
     *
     * @return a string notifying that the list is empty.
     */
    @Override
    protected String emptyMessage() {
        return "No users found";
    }

    /**
     * Returns the headline/title for this UI screen.
     *
     * @return the UI headline string.
     */
    @Override
    public String headline() {
        return "List users";
    }
}
