package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.infrastructure.Application;

public class JpaDroneModelRepository extends JpaAutoTxRepository<DroneModel, Long, Long> implements DroneModelRepository {

    public JpaDroneModelRepository(final TransactionalContext autoTx) {super(autoTx, "id");}

    public JpaDroneModelRepository(String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }
}
