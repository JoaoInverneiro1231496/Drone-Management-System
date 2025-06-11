package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.visitor.Visitor;

/**
 * A {@link Visitor} implementation for printing role details in a formatted output.
 * <p>
 * This class defines how a {@link Role} object should be printed when visited.
 * </p>
 */
public class RolePrinter implements Visitor<Role> {

    /**
     * Visits a {@link Role} object and prints its details in a formatted layout.
     *
     * @param visitee the {@code Role} object to be visited and printed
     */
    @Override
    public void visit(Role visitee) {
        System.out.printf("%-17s", visitee.toString());
    }
}
