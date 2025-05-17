package shodrone.categoryManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DuplicateKeyException;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.domain.CategoryBuilder;
import shodrone.categoryManagement.repositories.CategoryRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

public class EditCategoryController {
    private final AuthorizationService authz;
    private final CategoryManagementService categoryManagementSvc;

    /**
     * Constructs the controller by initializing dependencies.
     * Uses the {@link AuthzRegistry} and {@link PersistenceContext} to obtain required services.
     */
    public EditCategoryController() {
        CategoryRepository categoryRepository = PersistenceContext.repositories().categories();
        this.authz = AuthzRegistry.authorizationService();
        this.categoryManagementSvc = new CategoryManagementService(new CategoryBuilder(), categoryRepository);
    }

    public Iterable<Category> getCategoryCatalogue() {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.POWER_USER);

        return categoryManagementSvc.getCategoryCatalogue();
    }

    public boolean editCategory(Category category, String name, String description) {

        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.SHOW_DESIGNER, ShodroneRoles.POWER_USER);

        try {
            // Delegate to the service layer for category alteration logic
            categoryManagementSvc.editCategory(category, name, description);
            return true;
        } catch (IllegalArgumentException | DuplicateKeyException | ConstraintViolationException e){
            System.out.println("Error editing the category: " + e.getMessage());
            return false;
        }
    }
}
