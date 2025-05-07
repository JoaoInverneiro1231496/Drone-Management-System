package shodrone.infrastructure.persistence.jpa;

import eapli.framework.infrastructure.repositories.impl.jpa.JpaTransactionalRepository;
import shodrone.infrastructure.Application;

/**
 * A base class for all transactional repositories to use the same persistence
 * unit.
 *
 * @param <T>
 * @param <K>
 *
 * @author Paulo Gandra de Sousa
 */
/* package */ class ShodroneJpaRepositoryBase <T, K, I>
        extends JpaTransactionalRepository<T, K, I> {

    ShodroneJpaRepositoryBase(final String persistenceUnitName, final String identityFieldName) {
        super(persistenceUnitName, Application.settings().extendedPersistenceProperties(),
                identityFieldName);
    }

    ShodroneJpaRepositoryBase(final String identityFieldName) {
        super(Application.settings().persistenceUnitName(),
                Application.settings().extendedPersistenceProperties(), identityFieldName);
    }
}
