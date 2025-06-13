package shodrone.showProposalPluginManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;

public class ShowProposalPluginPrinter implements Visitor<ShowProposalPlugin> {

    /**
     * Visits a {@link ShowProposalPlugin} object and prints its details in a formatted layout.
     *
     * @param visitee the {@code ShowProposalPlugin} object to be visited and printed
     */
    @Override
    public void visit(ShowProposalPlugin visitee) {
        System.out.printf("%-30s%-25s",
                visitee.pluginName(),
                visitee.pluginFile());
    }
}
