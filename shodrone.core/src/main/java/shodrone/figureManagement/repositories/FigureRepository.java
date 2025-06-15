package shodrone.figureManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.figureManagement.domain.Figure;

import java.util.List;

public interface FigureRepository extends DomainRepository<Long, Figure> {

    List<Figure> publicAndActiveCatalog();

    List<Figure> publicAndActiveCatalogWithKeyword(String keyword);

    List<Figure> publicAndActiveCatalogWithCategory(Category category);

    List<Figure> exclusiveCatalogue(Customer customer);

   Figure findByName(String name);
}
