package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;

import java.util.Set;

public class DecommissionFigureController {

    private final AuthorizationService authz;
    private final FigureRepository figureRepository;

    public DecommissionFigureController() {
        this.figureRepository = PersistenceContext.repositories().figures();
        this.authz = AuthzRegistry.authorizationService();
    }

    public boolean decommissionFigure(Set<Figure> figures) {
        for (Figure figure : figures) {
            figure.decommission();
            figureRepository.save(figure);
        }

        return true;
    }

}
