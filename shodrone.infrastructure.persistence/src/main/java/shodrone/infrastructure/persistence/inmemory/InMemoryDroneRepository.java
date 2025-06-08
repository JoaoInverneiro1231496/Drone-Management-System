package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneSerialNumber;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.domain.DroneModel;

public class InMemoryDroneRepository extends InMemoryDomainRepository<Drone, DroneSerialNumber> implements DroneRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public int getDroneModelQuantity(DroneModel droneModel) {
        int quantity = 0;

        for(Drone drone : findAll()) {
            if(drone.getDroneModel().equals(droneModel.getName()) && drone.getStatus().equals("ACTIVE")) {
                quantity++;
            }
        }

        return quantity;
    }
}
