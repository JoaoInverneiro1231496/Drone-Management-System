package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.Application;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class JpaFigureRepository extends JpaAutoTxRepository<Figure, Long, Long> implements FigureRepository {

    public JpaFigureRepository(final TransactionalContext autoTx) {super(autoTx, "id");}

    public JpaFigureRepository(final String puName){
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public List<Figure> publicAndActiveCatalog() {
        List<Figure> figures = (List<Figure>) findAll();
        List<Figure> filteredFigures = new ArrayList<>();

        for (Figure figure : figures) {
            if(figure.exclusivityStatus().isPublic() && figure.status().isActive()) {
                filteredFigures.add(figure);
            }
        }

        return filteredFigures;
    }
}