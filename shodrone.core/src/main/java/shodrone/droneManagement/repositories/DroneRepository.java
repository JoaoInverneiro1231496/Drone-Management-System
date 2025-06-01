package shodrone.droneManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneSerialNumber;

public interface DroneRepository extends DomainRepository<DroneSerialNumber, Drone> {
}
