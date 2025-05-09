package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.infrastructure.Application;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;

public class JpaShowRequestRepository extends JpaAutoTxRepository<ShowRequest, Long, Long> implements ShowRequestRepository {

    public JpaShowRequestRepository(final TransactionalContext autoTx) {super(autoTx, "id");}

    public JpaShowRequestRepository(final String puName){
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }
}
