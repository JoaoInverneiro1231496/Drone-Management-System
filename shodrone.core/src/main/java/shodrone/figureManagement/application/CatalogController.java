package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import shodrone.userManagement.domain.ShodroneRoles;

public class CatalogController {

    private final AuthorizationService authz;

    public CatalogController() {
        UserManagementService userSvc = AuthzRegistry.userService();
        //FigureRepository figureRepository = PersistenceContext.repositories().figures();
        this.authz = AuthzRegistry.authorizationService();
    }

    public void getPublicCatalog(){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        //IMPLEMENT FUNCTION HERE

    }

}
