package shodrone.categoryManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.categoryManagement.domain.Category;

/**
 * A {@link Visitor} implementation for printing category details in a formatted output.
 * <p>
 * This class defines how a {@link Category} object should be printed when visited.
 * It prints the category's name, description and status in a fixed-width column format.
 * </p>
 */
public class CategoryPrinter implements Visitor<Category> {
    /**
     * Visits a {@link Category} object and prints its details in a formatted layout.
     *
     * @param visitee the {@code Category} object to be visited and printed
     */
    @Override
    public void visit(Category visitee) {
        System.out.printf("%-30s%-40s%-12s",
                visitee.name(),
                visitee.description(),
                visitee.status());
    }
}
