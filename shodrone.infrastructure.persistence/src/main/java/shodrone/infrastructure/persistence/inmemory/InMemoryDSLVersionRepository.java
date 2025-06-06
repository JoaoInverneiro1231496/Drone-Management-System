package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.DSLVersionManagement.repositories.DSLVersionRepository;

public class InMemoryDSLVersionRepository extends InMemoryDomainRepository<DSLVersion, Long>
    implements DSLVersionRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public Iterable<DSLVersion> findWithoutPlugin() {
        // TODO: Implement this function
        throw new UnsupportedOperationException("NOT IMPLEMENTED YET");
    }

    @Override
    public Iterable<DSLVersion> findWithPlugin() {
        // TODO: Implement this function
        throw new UnsupportedOperationException("NOT IMPLEMENTED YET");
    }
}
