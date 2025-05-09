package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;

public class InMemoryShowRequestRepository extends InMemoryDomainRepository<ShowRequest, Long> implements ShowRequestRepository {

    static {
        InMemoryInitializer.init();
    }
}
