package shodrone.app.backoffice.console.presentation.droneModels;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.app.common.console.util.InputValidation;
import shodrone.droneModelManagement.application.RegisterDroneModelController;

import java.util.regex.Pattern;

public class RegisterDroneModelUI extends AbstractUI {

    private final RegisterDroneModelController controller = new RegisterDroneModelController();

    private static final Pattern MODEL_NAME_REGEX = Pattern.compile("^[A-Za-z][A-Za-z0-9 _-]{2,29}$");


    @Override
    protected boolean doShow() {

        //Data for the ModelName
        final String modelName = InputValidation.getValidStringInput("Enter model name: ", inputName -> MODEL_NAME_REGEX.matcher(inputName).matches(),
                () -> "Invalid model name. Must start with a letter, be 3–30 characters, and may include letters, numbers, spaces, '-', or '_'. \nExample: Falcon_X-200");

        //Asks for confirmation
        boolean confirm = Console.readBoolean("Confirm model name? (y/n): ");

        if(confirm) {
            boolean registeredDroneModel = controller.registerDroneModel(modelName);

            if(!registeredDroneModel) {
                System.out.println("Error registering drone model!");
                return false;
            }

            System.out.println("Drone model registered successfully!");
        }

        return false;
    }

    @Override
    public String headline() {
        return "Register Drone Model";
    }
}
