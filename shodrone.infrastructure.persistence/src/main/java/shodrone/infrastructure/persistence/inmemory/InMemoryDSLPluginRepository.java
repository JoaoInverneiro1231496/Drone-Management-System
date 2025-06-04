package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.DSLPluginManagement.domain.DSLPlugin;
import shodrone.DSLPluginManagement.repositories.DSLPluginRepository;

public class InMemoryDSLPluginRepository extends InMemoryDomainRepository<DSLPlugin, Long>
    implements DSLPluginRepository {

    static {
        InMemoryInitializer.init();
    }

}
