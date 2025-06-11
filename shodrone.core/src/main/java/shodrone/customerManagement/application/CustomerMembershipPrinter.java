package shodrone.customerManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;

/**
 * A {@link Visitor} implementation for printing customer membership details in a formatted output.
 * <p>
 * This class defines how a {@link CustomerMembership} object should be printed when visited.
 * </p>
 */
public class CustomerMembershipPrinter implements Visitor<CustomerMembership> {

    @Override
    public void visit(CustomerMembership visitee) {
        System.out.printf("%-8s", visitee.toString());
    }
}
