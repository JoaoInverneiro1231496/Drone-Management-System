package shodrone.DSLVersionManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.DSLVersionManagement.domain.DSLVersion;

public interface DSLVersionRepository extends DomainRepository<Long, DSLVersion> {
    Iterable<DSLVersion> findWithoutPlugin();

    Iterable<DSLVersion> findWithPlugin();
}
