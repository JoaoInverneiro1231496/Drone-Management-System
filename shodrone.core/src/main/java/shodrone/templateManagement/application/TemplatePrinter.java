package shodrone.templateManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.templateManagement.domain.ShowProposalTemplate;

/**
 * A {@link Visitor} implementation for printing show proposal template details in a formatted output.
 * <p>
 * This class defines how a {@link ShowProposalTemplate} object should be printed when visited.
 * It prints the template's name and format in a fixed-width column format.
 * </p>
 */
public class TemplatePrinter implements Visitor<ShowProposalTemplate> {

    /**
     * Visits a {@link ShowProposalTemplate} object and prints its details in a formatted layout.
     *
     * @param visitee the {@code ShowProposalTemplate} object to be visited and printed
     */
    @Override
    public void visit(ShowProposalTemplate visitee) {
        System.out.printf("%-30s%-25s",
                visitee.name(),
                visitee.format());
    }
}
