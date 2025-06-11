package shodrone.app.backoffice.console.presentation.drones;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.app.common.console.util.InputValidation;
import shodrone.droneManagement.application.RegisterDroneController;
import shodrone.droneModelManagement.application.DroneModelPrinter;
import shodrone.droneModelManagement.domain.DroneModel;

import java.util.regex.Pattern;

public class RegisterDroneUI extends AbstractUI {

    private final RegisterDroneController controller = new RegisterDroneController();

    private static final Pattern SERIAL_NUMBER_REGEX = Pattern.compile("^[A-Z]{2,3}-\\d{4,8}$");

    @Override
    protected boolean doShow() {

        Iterable<DroneModel> models = controller.getDroneModels();

        if(models.iterator().hasNext()) {

            final DroneModel droneModel = showDroneModels(models);

            final String serialNumber = InputValidation.getValidStringInput("Enter serial number: ",
                    inputNumber -> SERIAL_NUMBER_REGEX.matcher(inputNumber).matches(),
                    () -> "Invalid serial number. Format must be 2 or 3 uppercase letters, a dash, and 4 to 8 digits. \nExample: AB-1234 or ABC-98765432");


            boolean confirm = Console.readBoolean("Confirm drone? (y/n): ");
            if (confirm) {
                boolean registeredDrone = controller.registerDrone(serialNumber, droneModel);

                if (!registeredDrone) {
                    System.out.println("Error registering drone!");
                    return false;
                }

                System.out.println("Drone registered successfully!");
            }
        }else {
            System.out.println("No drone models registered!");
            return false;
        }

        return false;
    }

    private DroneModel showDroneModels(Iterable<DroneModel> droneModels) {
        SelectWidget<DroneModel> selectWidget = new SelectWidget<>(String.format("Select a Drone Model:\n#  %-20s", "Model"), droneModels, new DroneModelPrinter());
        DroneModel selected;

        if(droneModels.iterator().hasNext()) {
            do {
                selectWidget.show();
                selected = selectWidget.selectedElement();

                if (selected == null) System.out.println("Select a drone model first.");
            }while(selected == null);

            return selected;
        }else {
            System.out.println("There is no drone models registered in the system.");
        }
        return null;
    }

    @Override
    public String headline() {
        return "Register Drone";
    }
}
