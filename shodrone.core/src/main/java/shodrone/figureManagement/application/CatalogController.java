package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.categoryManagement.domain.Category;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.List;

public class CatalogController {

    private final AuthorizationService authz;
    private final FigureRepository figureRepository;

    public CatalogController() {
        this.figureRepository = PersistenceContext.repositories().figures();
        this.authz = AuthzRegistry.authorizationService();
    }

    public List<Figure> getPublicCatalog(){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return figureRepository.publicAndActiveCatalog();
    }

    public List<Figure> getPublicCatalogWithKeyword(String keyword){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return figureRepository.publicAndActiveCatalogWithKeyword(keyword);
    }


    public List<Figure> getPublicCatalogWithCategory(Category category){
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return figureRepository.publicAndActiveCatalogWithCategory(category);
    }

}
