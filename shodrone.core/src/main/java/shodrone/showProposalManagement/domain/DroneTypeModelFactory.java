package shodrone.showProposalManagement.domain;

import java.util.List;
import java.util.Map;

/**
 * Factory class for creating instances of {@link DroneTypeModel}
 *
 * This class provides methods to create and return a new {@link DroneTypeModel} object
                                                 or a list of new {@link DroneTypeModel} objects.
 * ensuring that all necessary components (figure entry and position) are properly instantiated.
 */
public class DroneTypeModelFactory {

    /**
     * Creates a new instance of {@link DroneTypeModel} using the provided system user and phone number.
     *
     * @param model The drone model entry associated to the drone type model.
     * @param type The type associated to the drone type model.
     * @return A new {@link DroneTypeModel} instance with the provided figure and position.
     */
    public static DroneTypeModel makeDroneTypeModel(DroneModelEntry model, String type) {
        DroneType droneType = DroneType.valueOf(type);
        return new DroneTypeModel(model, droneType);
    }
}
