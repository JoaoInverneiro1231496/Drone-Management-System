package shodrone.DSLPluginManagement.application;

import shodrone.DSLPluginManagement.domain.DSLPlugin;
import shodrone.DSLPluginManagement.domain.DSLPluginFactory;
import shodrone.DSLPluginManagement.repositories.DSLPluginRepository;
import shodrone.DSLVersionManagement.domain.DSLVersion;

/**
 * Application service responsible for managing {@link DSLPlugin} entities.
 */
public class DSLPluginService {
    private final DSLPluginRepository pluginRepository;

    /**
     * Constructs the service with the provided plugin repository.
     *
     * @param repository the repository used to manage {@code DSLPlugin} entities
     */
    public DSLPluginService(DSLPluginRepository repository) {
        this.pluginRepository = repository;
    }

    /**
     * Registers a new {@link DSLPlugin} for the given {@link DSLVersion} and plugin file name.
     *
     * @param version    the DSL version to associate with the plugin
     * @param pluginFile the plugin file name (e.g., "plugin-v1.g4")
     * @return the persisted {@code DSLPlugin} entity
     * @throws IllegalArgumentException if any parameter is null or invalid
     */
    public DSLPlugin registerDSLPlugin(DSLVersion version, String pluginFile) {
        DSLPlugin dslPlugin = DSLPluginFactory.makeDLSPlugin(version, pluginFile);
        return pluginRepository.save(dslPlugin);
    }

    public Iterable<DSLPlugin> allPlugins() {
        return pluginRepository.findAll();
    }
}