package shodrone.showProposalManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.showProposalManagement.domain.ShowProposal;

/**
 * A visitor implementation used to print formatted information about {@link ShowProposal} instances.
 */
public class ShowProposalPrinter implements Visitor<ShowProposal> {

    /**
     * Prints a formatted summary of the given {@link ShowProposal}.
     * <p>
     * The output includes:
     * <ul>
     *     <li>Status of the show proposal</li>
     *     <li>Date the proposal is scheduled for</li>
     *     <li>Duration of the show</li>
     * </ul>
     * </p>
     *
     * @param visitee the {@code ShowRequest} instance to display
     */
    @Override
    public void visit(ShowProposal visitee) {
        System.out.printf("%-10s%-12s%-7s%-14s",
                visitee.status(),
                visitee.date(),
                visitee.time(),
                visitee.duration() + " minutes"
        );
    }
}
