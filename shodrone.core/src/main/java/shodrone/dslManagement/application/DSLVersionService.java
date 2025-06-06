package shodrone.dslManagement.application;

import shodrone.dslManagement.domain.DSLPlugin;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.dslManagement.domain.DSLVersionFactory;
import shodrone.dslManagement.repositories.DSLVersionRepository;

/**
 * Application service responsible for managing {@link DSLVersion} entities.
 */
public class DSLVersionService {
    private final DSLVersionRepository versionRepository;

    /**
     * Constructs the service with the given repository dependency.
     *
     * @param repository the repository used to manage {@code DSLVersion} entities
     */
    public DSLVersionService(DSLVersionRepository repository) {
        this.versionRepository = repository;
    }

    /**
     * Registers a new {@link DSLVersion} along with its associated plugin.
     *
     * @param version the DSL version string (must follow the pattern x.y.z)
     * @param plugin the plugin file name (should end with ".g4")
     * @return the saved {@link DSLVersion} entity with the associated plugin
     * @throws IllegalArgumentException if the version or plugin format is invalid
     */
    public DSLVersion registerDSL(String version, String plugin) {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion(version, plugin);
        return this.versionRepository.save(dslVersion);
    }

    /**
     * Retrieves all DSL versions with a corresponding {@link DSLPlugin}.
     *
     * @return an iterable of {@code DSLVersion} entities with plugins
     */
    public Iterable<DSLVersion> versionsWithPlugin() {
        return this.versionRepository.findWithPlugin();
    }
}
