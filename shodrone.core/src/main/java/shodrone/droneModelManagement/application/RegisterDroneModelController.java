package shodrone.droneModelManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.droneModelManagement.domain.DroneModelBuilder;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for handling the registration of new drone models.
 * <p>
 * This controller enforces access control via the {@link AuthorizationService} to ensure
 * that only authorized users (e.g., POWER_USER or DRONE_TECH) can register new drone models.
 * It delegates the actual creation and persistence of drone models to the
 * {@link DroneModelManagementService}.
 * </p>
 */
public class RegisterDroneModelController {
    private final AuthorizationService authz;
    private final DroneModelManagementService service;

    /**
     * Constructs a new {@code RegisterDroneModelController} and initializes dependencies
     * from the {@link PersistenceContext}.
     */
    public RegisterDroneModelController() {
        DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();

        this.authz = AuthzRegistry.authorizationService();
        this.service = new DroneModelManagementService(new DroneModelBuilder(), droneModelRepository);
    }

    /**
     * Registers a new drone model with the provided model name.
     * <p>
     * Only users with roles {@link ShodroneRoles#POWER_USER} or {@link ShodroneRoles#DRONE_TECH}
     * are authorized to perform this operation.
     * </p>
     *
     * @param modelName the name of the drone model to register
     * @return {@code true} if the model was successfully registered;
     *         {@code false} if registration failed due to validation or authorization issues
     */
    public boolean registerDroneModel(String modelName) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        try {
            service.registerDroneModel(modelName);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}
