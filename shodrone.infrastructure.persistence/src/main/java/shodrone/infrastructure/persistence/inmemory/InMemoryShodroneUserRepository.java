package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

public class InMemoryShodroneUserRepository extends InMemoryDomainRepository<ShodroneUser, Long>
    implements ShodroneUserRepository {

    static {
        InMemoryInitializer.init();
    }

}
