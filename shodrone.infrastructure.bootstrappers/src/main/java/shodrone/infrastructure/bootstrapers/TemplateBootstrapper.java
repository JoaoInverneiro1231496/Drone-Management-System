package shodrone.infrastructure.bootstrapers;

import eapli.framework.actions.Action;
import eapli.framework.domain.repositories.IntegrityViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import shodrone.templateManagement.application.RegisterTemplateController;

public class TemplateBootstrapper implements Action {
    private static final Logger LOGGER = LoggerFactory.getLogger(TemplateBootstrapper.class);
    private static final RegisterTemplateController controller = new RegisterTemplateController();

    @Override
    public boolean execute() {
        registerTemplate("Regular Customer PT", "Proposal_model01.txt");
        registerTemplate("Regular Customer EN", "Proposal_model02.txt");
        registerTemplate("VIP Customer EN", "Proposal_model03.txt");

        return true;
    }

    private void registerTemplate(final String name, final String fileName) {
        try {
            controller.registerTemplate(name, fileName);
            LOGGER.info("Registered template {}", name);
        } catch (final IntegrityViolationException e) {
            LOGGER.warn("Assuming {} already exists (activate trace log for details)", name);
            LOGGER.trace("Assuming existing record", e);
        }
    }
}
