package shodrone.customerManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.customerManagement.domain.Customer;

/**
 * A {@link Visitor} implementation for printing customer details in a formatted output.
 * <p>
 * This class defines how a {@link Customer} object should be printed when visited.
 * It prints the customer's name, identity, and membership in a fixed-width column format.
 * </p>
 */
public class CustomerPrinter implements Visitor<Customer> {

    /**
     * Visits a {@link Customer} object and prints its details in a formatted layout.
     *
     * @param visitee the {@code Customer} object to be visited and printed
     */
    @Override
    public void visit(Customer visitee) {
        System.out.printf("%-30s%-25s%-12s",
                visitee.name(),
                visitee.identity(),
                visitee.membership());
    }
}
