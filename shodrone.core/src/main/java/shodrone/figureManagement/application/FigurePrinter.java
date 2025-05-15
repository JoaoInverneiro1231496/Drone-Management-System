package shodrone.figureManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.figureManagement.domain.Figure;

/**
 * A {@link Figure} implementation for printing customer details in a formatted output.
 * <p>
 * This class defines how a {@link Figure} object should be printed when visited.
 * It prints the figure's code, name, and description in a fixed-width column format.
 * </p>
 */
public class FigurePrinter implements Visitor<Figure> {

    /**
     * Visits a {@link Figure} object and prints its details in a formatted layout.
     *
     * @param visitee the {@code Figure} object to be visited and printed
     */
    @Override
    public void visit(Figure visitee) {
        System.out.printf("%-20s%-25s%-40s",
                visitee.identity(),
                visitee.name(),
                visitee.description());
    }
}
