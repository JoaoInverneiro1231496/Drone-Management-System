package shodrone.droneManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneSerialNumber;
import shodrone.droneModelManagement.domain.DroneModel;

public interface DroneRepository extends DomainRepository<DroneSerialNumber, Drone> {

    int getDroneModelQuantity(DroneModel droneModel);
}
