package shodrone.droneModelManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;

/**
 * Builder class for constructing instances of {@link DroneModel}.
 * <p>
 * This builder simplifies the creation of {@code DroneModel} objects
 * by allowing the model name to be set in a step-by-step manner.
 * It implements the {@link DomainFactory} interface.
 */
public class DroneModelBuilder implements DomainFactory<DroneModel> {

    /**
     * The name of the drone model to be built.
     */
    private ModelName modelName;

    /**
     * Sets the model name using a {@link ModelName} value object.
     *
     * @param modelName the {@code ModelName} to assign to the drone model
     * @return the current instance of {@code DroneModelBuilder}
     * @throws IllegalArgumentException if {@code modelName} is {@code null}
     */
    public DroneModelBuilder withModelName(ModelName modelName) {
        Preconditions.nonNull(modelName);
        this.modelName = modelName;
        return this;
    }

    /**
     * Sets the model name using a {@code String}, which is converted
     * into a {@link ModelName} value object.
     *
     * @param modelName the name string to assign to the drone model
     * @return the current instance of {@code DroneModelBuilder}
     * @throws IllegalArgumentException if the string is empty or does not match validation rules
     */
    public DroneModelBuilder withModelName(String modelName) {
        this.modelName = ModelName.valueOf(modelName);
        return this;
    }

    /**
     * Builds and returns a new instance of {@link DroneModel} with the specified model name.
     *
     * @return a new {@code DroneModel} instance
     */
    @Override
    public DroneModel build() {
        return new DroneModel(modelName);
    }
}
