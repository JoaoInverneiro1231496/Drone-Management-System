package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;

public class ShowRequestController {
    private final AuthorizationService authz;

    public ShowRequestController() {
        ShowRequestRepository showRequestRepository = PersistenceContext.repositories().showRequests();

        this.authz = AuthzRegistry.authorizationService();
    }
}
