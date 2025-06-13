package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.categoryManagement.application.AddCategoryController;

public class CategoryBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(CategoryBootstrapper.class);
    private static final AddCategoryController controller = new AddCategoryController();

    @Override
    public boolean execute() {
        register("Science", "Figures showing science ideas or experiments.");
        register("Choreography", "Figures with dance or group movement patterns.");
        register("Physics", "Figures that show how things move or interact.");
        register("Demo", "Figures made to show how something works.");
        register("Visual", "Figures that focus on patterns or cool looks.");
        register("Nature", "Figures based on animals, plants, or nature.");
        register("Health", "Figures about the body, health, or medicine.");
        register("Art", "Figures made to be creative or expressive.");
        register("Technology", "Figures showing machines or digital stuff.");
        register("Cinema", "Figures that look like movie scenes or effects.");

        return false;
    }

    private void register(String name, String description) {
        if(!controller.addCategory(
                name, description
        )){
            LOGGER.warn("Assuming {} already exists", "category");
        }
    }
}
