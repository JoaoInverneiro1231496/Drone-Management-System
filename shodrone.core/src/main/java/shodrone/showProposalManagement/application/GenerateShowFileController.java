package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.dslManagement.application.DSLVersionService;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

public class GenerateShowFileController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final CustomerManagementService customerSvc;
    private final DSLVersionService dslVersionSvc;

    public GenerateShowFileController(){
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        DSLVersionRepository dslVersionRepository = PersistenceContext.repositories().dslVersions();

        this.authz = AuthzRegistry.authorizationService();
        this.showProposalSvc = new ShowProposalManagementService(new ShowProposalBuilder(), showProposalRepository);
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.dslVersionSvc = new DSLVersionService(dslVersionRepository);

    }
}
