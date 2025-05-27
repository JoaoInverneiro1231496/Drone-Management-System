package shodrone.droneModelManagement.application;

import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.DroneModelBuilder;
import shodrone.droneModelManagement.repositories.DroneModelRepository;

/**
 * Application service responsible for managing drone models.
 * <p>
 * Provides methods to register new drone models and retrieve existing ones.
 * It uses a {@link DroneModelBuilder} to construct domain objects and
 * persists them using a {@link DroneModelRepository}.
 * </p>
 */
public class DroneModelManagementService {

    private final DroneModelBuilder droneModelBuilder;
    private final DroneModelRepository droneModelRepository;

    /**
     * Constructs a new instance of {@code DroneModelManagementService}.
     *
     * @param droneModelBuilder    the builder used to create {@link DroneModel} instances
     * @param droneModelRepository the repository used to store and retrieve drone models
     */
    public DroneModelManagementService(DroneModelBuilder droneModelBuilder, DroneModelRepository droneModelRepository) {
        this.droneModelBuilder = droneModelBuilder;
        this.droneModelRepository = droneModelRepository;
    }

    /**
     * Registers a new drone model with the specified name.
     *
     * @param modelName the name of the drone model to register
     * @return the newly created and persisted {@link DroneModel} instance
     * @throws IllegalArgumentException if the model name is invalid
     */
    public DroneModel registerDroneModel(String modelName) {
        this.droneModelBuilder.withModelName(modelName);

        DroneModel droneModel = this.droneModelBuilder.build();
        return this.droneModelRepository.save(droneModel);
    }

    /**
     * Retrieves all registered drone models.
     *
     * @return an {@link Iterable} containing all {@link DroneModel} instances
     */
    public Iterable<DroneModel> allDroneModels() {return this.droneModelRepository.findAll();}
}
