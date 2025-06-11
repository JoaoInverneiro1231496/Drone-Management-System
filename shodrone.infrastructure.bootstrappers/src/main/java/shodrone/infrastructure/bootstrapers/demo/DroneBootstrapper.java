package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.droneManagement.application.RegisterDroneController;
import shodrone.droneModelManagement.application.RegisterDroneModelController;
import shodrone.droneModelManagement.domain.DroneModel;

public class DroneBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(DroneBootstrapper.class);

    private static final RegisterDroneModelController droneModelController = new RegisterDroneModelController();
    private static final RegisterDroneController droneController = new RegisterDroneController();

    @Override
    public boolean execute() {
        //Add the DroneModel
        registerDroneModel("Alpha-One");
        registerDroneModel("X5 Eagle");
        registerDroneModel("Falcon-X1");
        registerDroneModel("Sky_3000");

        //Add drones for the DroneModel "Alpha-One"
        registerDrone("AO-0001", getDroneModelByName("Alpha-One"));
        registerDrone("AO-0002", getDroneModelByName("Alpha-One"));
        registerDrone("AO-0003", getDroneModelByName("Alpha-One"));
        registerDrone("AO-0004", getDroneModelByName("Alpha-One"));
        registerDrone("AO-0005", getDroneModelByName("Alpha-One"));
        registerDrone("AO-0006", getDroneModelByName("Alpha-One"));

        //Add drones for the DroneModel "X5 Eagle"
        registerDrone("XE-123456", getDroneModelByName("X5 Eagle"));
        registerDrone("XE-1234561", getDroneModelByName("X5 Eagle"));
        registerDrone("XE-1234562", getDroneModelByName("X5 Eagle"));
        registerDrone("XE-1234563", getDroneModelByName("X5 Eagle"));
        registerDrone("XE-123457", getDroneModelByName("X5 Eagle"));
        registerDrone("XE-1234571", getDroneModelByName("X5 Eagle"));
        registerDrone("XE-1234572", getDroneModelByName("X5 Eagle"));

        //Add drones for the DroneModel "Falcon-X1"
        registerDrone("FX-1001", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1002", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1003", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1004", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1005", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1006", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1007", getDroneModelByName("Falcon-X1"));
        registerDrone("FX-1008", getDroneModelByName("Falcon-X1"));

        //Add drones for the DroneModel "Sky_3000"
        registerDrone("SKY-30001231", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001232", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001233", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001234", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001235", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001236", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001237", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001238", getDroneModelByName("Sky_3000"));
        registerDrone("SKY-30001239", getDroneModelByName("Sky_3000"));

        return false;
    }

    private void registerDroneModel(String modelName) {
        if(!droneModelController.registerDroneModel(modelName)) {
            LOGGER.warn("Assuming Drone Model {} already exists", "modelName");
        }
    }

    private void registerDrone(String serialNumber, DroneModel droneModel) {
        if(!droneController.registerDrone(serialNumber, droneModel)) {
            LOGGER.warn("Assuming Drone {} already exists", "serialNumber");
        }
    }

    private DroneModel getDroneModelByName(String modelName) {
        for(DroneModel model : droneController.getDroneModels()){
            if(model.getName().equals(modelName)){
                return model;
            }
        }
        return null;
    }
}
