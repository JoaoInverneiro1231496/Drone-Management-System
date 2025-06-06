package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.dslManagement.repositories.DSLVersionRepository;

public class InMemoryDSLVersionRepository extends InMemoryDomainRepository<DSLVersion, Long>
    implements DSLVersionRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public Iterable<DSLVersion> findWithPlugin() {
        // TODO: Implement this function
        throw new UnsupportedOperationException("NOT IMPLEMENTED YET");
    }
}
