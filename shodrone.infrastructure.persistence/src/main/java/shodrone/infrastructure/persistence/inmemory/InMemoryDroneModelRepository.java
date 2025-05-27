package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.repositories.DroneModelRepository;

public class InMemoryDroneModelRepository extends InMemoryDomainRepository<DroneModel, Long> implements DroneModelRepository {

    static {
        InMemoryInitializer.init();
    }
}
