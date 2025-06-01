package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneSerialNumber;
import shodrone.droneManagement.repositories.DroneRepository;

public class InMemoryDroneRepository extends InMemoryDomainRepository<Drone, DroneSerialNumber> implements DroneRepository {

    static {
        InMemoryInitializer.init();
    }
}
