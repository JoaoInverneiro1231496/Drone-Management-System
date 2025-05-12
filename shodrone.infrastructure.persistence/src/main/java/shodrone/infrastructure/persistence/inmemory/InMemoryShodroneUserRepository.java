package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.List;

public class InMemoryShodroneUserRepository extends InMemoryDomainRepository<ShodroneUser, Long>
    implements ShodroneUserRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public ShodroneUser findBySystemUser(SystemUser systemUser) {
        List<ShodroneUser> users = (List<ShodroneUser>) findAll();

        for (ShodroneUser user : users) {
            if(user.systemUser().sameAs(systemUser)) {return user;}
        }
        return null;
    }
}
