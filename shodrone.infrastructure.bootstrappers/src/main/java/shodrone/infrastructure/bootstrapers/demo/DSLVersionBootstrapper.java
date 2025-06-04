package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.DSLVersionManagement.application.RegisterDSLVersionController;

public class DSLVersionBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(DSLVersionBootstrapper.class);
    private static final RegisterDSLVersionController controller = new RegisterDSLVersionController();

    @Override
    public boolean execute() {
        register("1.1.23");

        return true;
    }

    private void register(String version) {
        if(!controller.registerVersion(version)) {
            LOGGER.warn("Assuming {} already exists", "version");
        }
    }
}
