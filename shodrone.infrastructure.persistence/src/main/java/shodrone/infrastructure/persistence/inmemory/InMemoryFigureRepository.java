package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;

public class InMemoryFigureRepository extends InMemoryDomainRepository<Figure, Long> implements FigureRepository {

    static {
        InMemoryInitializer.init();
    }

}
