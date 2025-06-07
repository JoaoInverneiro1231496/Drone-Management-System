package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.droneManagement.domain.Drone;
import shodrone.droneManagement.domain.DroneSerialNumber;
import shodrone.droneManagement.domain.DroneStatus;
import shodrone.droneManagement.domain.DroneStatusEnum;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.infrastructure.Application;

public class JpaDroneRepository extends JpaAutoTxRepository<Drone, DroneSerialNumber, DroneSerialNumber> implements DroneRepository {

    public JpaDroneRepository(final TransactionalContext autoTx) {super(autoTx, "serial_number");}

    public JpaDroneRepository(String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "serial_number");
    }

    @Override
    public int getDroneModelQuantity(DroneModel droneModel) {
        final TypedQuery<Long> query = createQuery(
                "SELECT COUNT(d) FROM Drone d " +
                "WHERE d.status.status = :status AND d.droneModel = :droneModel",
                Long.class
        );
        query.setParameter("status", DroneStatusEnum.ACTIVE);
        query.setParameter("droneModel", droneModel);
        return query.getSingleResult().intValue();
    }
}
