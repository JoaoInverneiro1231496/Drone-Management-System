package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneSerialNumber;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.infrastructure.Application;

public class JpaDroneRepository extends JpaAutoTxRepository<Drone, DroneSerialNumber, DroneSerialNumber> implements DroneRepository {

    public JpaDroneRepository(final TransactionalContext autoTx) {super(autoTx, "serial_number");}

    public JpaDroneRepository(String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "serial_number");
    }
}
