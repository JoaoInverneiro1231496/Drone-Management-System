package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;

import java.util.ArrayList;
import java.util.List;
public class InMemoryFigureRepository extends InMemoryDomainRepository<Figure, Long> implements FigureRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public List<Figure> publicAndActiveCatalog() {
        List<Figure> figures = (List<Figure>) findAll();
        List<Figure> filteredFigures = new ArrayList<>();

        for (Figure figure : figures) {
            System.out.println(figure.toString() + " " + figure.exclusivityStatus() + " " + figure.status());
            if(figure.exclusivityStatus().isPublic() && figure.status().isActive()) {
                filteredFigures.add(figure);
            }
        }

        return filteredFigures;
    }
}
