package shodrone.showRequestManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.domain.ShowRequest;

/**
 * A visitor implementation used to print formatted information about {@link ShowRequest} instances.
 * <p>
 * This class is typically used in UI components that list show requests in a table-like format.
 * The {@code visit} method prints key details of the show request including status, request date,
 * duration, and history.
 * </p>
 */
public class ShowRequestPrinter implements Visitor<ShowRequest> {

    /**
     * Prints a formatted summary of the given {@link ShowRequest}.
     * <p>
     * The output includes:
     * <ul>
     *     <li>Status of the show request</li>
     *     <li>Date the request is scheduled for</li>
     *     <li>Duration of the show</li>
     *     <li>Most recent history entry</li>
     * </ul>
     * </p>
     *
     * @param visitee the {@code ShowRequest} instance to display
     */
    @Override
    public void visit(ShowRequest visitee) {
        System.out.printf("%-30s%-25s%-12s%-25s",
                visitee.getStatus(),
                visitee.getRequestDate(),
                visitee.getDuration(),
                visitee.getHistory());
    }
}
