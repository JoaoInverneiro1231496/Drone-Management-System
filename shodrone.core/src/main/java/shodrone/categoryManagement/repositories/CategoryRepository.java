package shodrone.categoryManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.figureManagement.domain.Figure;

import java.util.List;

public interface CategoryRepository extends DomainRepository<Long, Category> {

    List<Category> getActiveCategoryCatalogue();
}
