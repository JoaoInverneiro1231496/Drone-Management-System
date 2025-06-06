package shodrone.DSLVersionManagement.application;

import shodrone.DSLPluginManagement.domain.DSLPlugin;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.domain.DSLVersionFactory;
import shodrone.DSLVersionManagement.repositories.DSLVersionRepository;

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
     * Registers a new {@link DSLVersion} in the system.
     *
     * @param version the version string (e.g., "1.0.0")
     * @return the persisted {@code DSLVersion} entity
     * @throws IllegalArgumentException if the version format is invalid
     */
    public DSLVersion registerDSLVersion(String version) {
        DSLVersion dslVersion = DSLVersionFactory.makeDSLVersion(version);
        return this.versionRepository.save(dslVersion);
    }

    /**
     * Retrieves all DSL versions that do not yet have a corresponding {@link DSLPlugin}.
     *
     * @return an iterable of {@code DSLVersion} entities without plugins
     */
    public Iterable<DSLVersion> versionsWithoutPlugin() {
        return this.versionRepository.findWithoutPlugin();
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
