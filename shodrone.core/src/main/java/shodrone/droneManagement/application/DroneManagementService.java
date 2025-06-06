package shodrone.droneManagement.application;

import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneBuilder;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.domain.DroneModel;

/**
 * Application service class responsible for managing drone-related operations.
 * <p>
 * This class encapsulates the logic for registering new {@link Drone} instances
 * and persists them using the {@link DroneRepository}.
 * </p>
 */
public class DroneManagementService {

    private final DroneBuilder droneBuilder;
    private final DroneRepository droneRepository;

    /**
     * Constructs a new {@code DroneManagementService} with the given dependencies.
     *
     * @param droneBuilder    a builder for constructing {@link Drone} instances
     * @param droneRepository a repository for persisting {@link Drone} entities
     */
    public DroneManagementService(DroneBuilder droneBuilder, DroneRepository droneRepository) {
        this.droneBuilder = droneBuilder;
        this.droneRepository = droneRepository;
    }

    /**
     * Registers a new drone with the given serial number and model name.
     * <p>
     * The drone is created with a default "created" status.
     * </p>
     *
     * @param serialNumber the unique serial number of the drone
     * @param droneModel   the model name of the drone
     * @return the newly created and persisted {@link Drone} instance
     * @throws IllegalArgumentException if any of the input parameters are invalid
     */
    public Drone registerDrone(String serialNumber, DroneModel droneModel) {
        this.droneBuilder.withSerialNumber(serialNumber).withModel(droneModel).withStatus();

        Drone drone = this.droneBuilder.build();
        return this.droneRepository.save(drone);
    }

    public boolean validateDroneQuantityByModel(DroneModel droneModel, int quantity) {
        int invQuantity = droneRepository.getDroneModelQuantity(droneModel);

        if(quantity > invQuantity) {
            System.out.println("There is not enough inventory for this drone model");
            return false;

        }else{
            return true;
        }
    }

}
