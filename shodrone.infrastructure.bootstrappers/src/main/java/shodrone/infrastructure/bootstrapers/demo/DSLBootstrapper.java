package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.dslManagement.application.RegisterDSLController;

public class DSLBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(DSLBootstrapper.class);
    private static final RegisterDSLController controller = new RegisterDSLController();

    @Override
    public boolean execute() {
        register("1.1.1", "FigureDSL.g4");

        return true;
    }

    private void register(
        String version, String plugin
    ) {
        if(!controller.registerDSL(
            version, plugin
        )){
            LOGGER.warn("Assuming {} already exists", "DSL");
        }
    }
}
