package shodrone.dslManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.dslManagement.domain.DSLVersion;

public interface DSLVersionRepository extends DomainRepository<Long, DSLVersion> {
    Iterable<DSLVersion> findWithPlugin();
}
