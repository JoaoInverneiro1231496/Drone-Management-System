package shodrone.DSLVersionManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.DSLVersionManagement.domain.DSLVersion;

/**
 * A {@link Visitor} implementation for printing {@link DSLVersion} objects.
 */
public class DSLVersionPrinter implements Visitor<DSLVersion> {

    /**
     * Prints the version string of the given {@link DSLVersion} to the standard output.
     *
     * @param visitee the DSL version to print
     */
    @Override
    public void visit(DSLVersion visitee) {
        System.out.printf("%s",
                visitee.version()
        );
    }
}
