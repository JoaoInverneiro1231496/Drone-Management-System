package shodrone.showProposalPlugin.application;

import shodrone.common.domain.PluginFileName;
import shodrone.common.domain.PluginName;
import shodrone.pluginManagement.application.PluginService;
import shodrone.showProposalPlugin.domain.ShowProposalPlugin;
import shodrone.showProposalPlugin.repositories.ShowProposalPluginRepository;

import java.io.IOException;

public class ShowProposalPluginService {

    private final ShowProposalPluginRepository showProposalPluginRepository;

    /**
     * Constructs the service with the given repository.
     *
     * @param showProposalPluginRepository the repository used for persistence operations
     */
    public ShowProposalPluginService(ShowProposalPluginRepository showProposalPluginRepository) {
        this.showProposalPluginRepository = showProposalPluginRepository;
    }

    /**
     * Registers a new show proposal template with the given name and file name.
     *
     * @param pluginName the name of the plugin (must be valid and non-empty)
     * @param fileName     the name of the file (must be a valid .g4 file name)
     * @return the newly registered {@link ShowProposalPluginService}
     * @throws IllegalArgumentException if validation fails within the factory
     */
    public ShowProposalPlugin registerPlugin(String pluginName, String fileName) {
        ShowProposalPlugin plugin = new ShowProposalPlugin(PluginName.valueOf(pluginName), PluginFileName.valueOf(fileName));

        return this.showProposalPluginRepository.save(plugin);
    }

    /**
     * Retrieves all existing show proposal templates.
     *
     * @return an {@link Iterable} collection of {@link ShowProposalPluginService} instances
     */
    public Iterable<ShowProposalPlugin> allplugins() {
        return this.showProposalPluginRepository.findAll();
    }


}
