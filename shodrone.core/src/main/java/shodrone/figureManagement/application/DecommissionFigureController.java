package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.Set;

public class DecommissionFigureController {

    private final AuthorizationService authz;
    private final FigureRepository figureRepository;
    private final FigureManagerService figureManagerService;

    public DecommissionFigureController() {
        this.figureRepository = PersistenceContext.repositories().figures();
        this.authz = AuthzRegistry.authorizationService();
        this.figureManagerService = new FigureManagerService(null, this.figureRepository, null);
    }

    public boolean decommissionFigure(Set<Figure> figures) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return figureManagerService.decommissionFigure(figures);
    }

}
