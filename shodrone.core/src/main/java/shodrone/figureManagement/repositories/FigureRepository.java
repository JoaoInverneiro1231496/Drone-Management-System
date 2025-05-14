package shodrone.figureManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.figureManagement.domain.Figure;

import java.util.List;

public interface FigureRepository extends DomainRepository<Long, Figure> {

    List<Figure> publicAndActiveCatalog();
}
