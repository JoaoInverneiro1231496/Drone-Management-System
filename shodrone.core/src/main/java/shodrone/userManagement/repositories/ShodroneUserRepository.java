package shodrone.userManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.userManagement.domain.ShodroneUser;

public interface ShodroneUserRepository extends DomainRepository<Long, ShodroneUser> {
    public ShodroneUser findBySystemUser(SystemUser systemUser);
}
