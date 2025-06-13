package shodrone.infrastructure.bootstrapers;

import eapli.framework.actions.Action;
import eapli.framework.domain.model.DomainEntity;
import eapli.framework.domain.repositories.IntegrityViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import shodrone.showProposalPluginManagement.application.RegisterShowProposalPluginController;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.templateManagement.application.RegisterTemplateController;

public class TemplateBootstrapper implements Action {
    private static final Logger LOGGER = LoggerFactory.getLogger(TemplateBootstrapper.class);
    private static final RegisterTemplateController controller = new RegisterTemplateController();
    private static final RegisterShowProposalPluginController showProposalPluginController = new RegisterShowProposalPluginController();


    @Override
    public boolean execute() {
        registerPlugin("Show Proposal Plugin: PT EN ENVIP","ShowProposal.g4");

        Iterable<ShowProposalPlugin> plugins = controller.getPlugins();
        ShowProposalPlugin plugin = getElementByIdentity(plugins, 1L);

        registerTemplate("Regular Customer PT", "Proposal_model01.txt", plugin);
        registerTemplate("Regular Customer EN", "Proposal_model02.txt", plugin);
        registerTemplate("VIP Customer EN", "Proposal_model03.txt", plugin);

        return true;
    }

    private void registerTemplate(final String name, final String fileName, final ShowProposalPlugin showProposalPlugin) {
        try {
            controller.registerTemplate(name, fileName, showProposalPlugin);
            LOGGER.info("Registered template {}", name);
        } catch (final IntegrityViolationException e) {
            LOGGER.warn("Assuming {} already exists (activate trace log for details)", name);
            LOGGER.trace("Assuming existing record", e);
        }
    }

    private void registerPlugin(final String name, final String fileName) {

        try {
            showProposalPluginController.registerPlugin(name, fileName);
            LOGGER.info("Registered plugin {}", name);
        } catch (final IntegrityViolationException e) {
            LOGGER.warn("Assuming {} already exists (activate trace log for details)", name);
            LOGGER.trace("Assuming existing record", e);
        }
    }

    private static <T extends DomainEntity<I>, I extends Comparable<I>> T getElementByIdentity(final Iterable<T> elements, final I identity) {
        for (T element : elements) {
            if (element.identity().compareTo(identity) == 0) {
                return element;
            }
        }

        return null;
    }

}
