package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.visitor.Visitor;

/**
 * A visitor that prints a {@link SystemUser} in a formatted manner,
 * displaying the name, email/username (identity), and active status.
 */
public class SystemUserPrinter implements Visitor<SystemUser> {

    /**
     * Prints the system user's information in a structured format.
     *
     * @param visitee the {@link SystemUser} being visited/printed.
     */
    @Override
    public void visit(SystemUser visitee) {
        System.out.printf("%-30s%-25s%-12s",
                visitee.name(),
                visitee.identity(),
                visitee.isActive() ? "Active" : "Deactivated");
    }
}
