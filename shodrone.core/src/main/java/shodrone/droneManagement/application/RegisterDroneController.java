package shodrone.droneManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.droneManagement.domain.DroneBuilder;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for handling the registration of new drones.
 * <p>
 * This class ensures that only authorized users can register drones and delegates the
 * actual registration process to the {@link DroneManagementService}.
 * </p>
 */
public class RegisterDroneController {
    private final AuthorizationService authz;
    private final DroneManagementService service;

    /**
     * Constructs a new {@code RegisterDroneController} by initializing the authorization service
     * and the drone management service with a default {@link DroneBuilder} and {@link DroneRepository}.
     */
    public RegisterDroneController(){
        DroneRepository droneRepository = PersistenceContext.repositories().drones();

        this.authz = AuthzRegistry.authorizationService();
        this.service = new DroneManagementService(new DroneBuilder(), droneRepository);
    }

    /**
     * Registers a new drone with the given serial number and model name.
     * <p>
     * Only users with the {@code POWER_USER} or {@code DRONE_TECH} roles are authorized
     * to perform this operation.
     * </p>
     *
     * @param serialNumber the unique identifier of the drone
     * @param droneModel   the name of the drone model
     * @return {@code true} if the drone was successfully registered, {@code false} if an error occurred
     */
    public boolean registerDrone(String serialNumber, String droneModel) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        try{
            service.registerDrone(serialNumber, droneModel);
            return true;
        }catch(IllegalArgumentException e){
            return false;
        }
    }
}
