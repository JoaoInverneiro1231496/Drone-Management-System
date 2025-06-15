package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import org.springframework.data.util.Pair;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.dslManagement.application.DSLVersionService;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.dslPluginManagement.application.DslPluginService;
import shodrone.figureManagement.application.FigureManagerService;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GenerateShowFileController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final CustomerManagementService customerSvc;
    private final DslPluginService dslPluginService;
    private final FigureManagerService figureManagerService;

    public GenerateShowFileController(){
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        FigureRepository figureRepository = PersistenceContext.repositories().figures();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();

        this.authz = AuthzRegistry.authorizationService();
        this.showProposalSvc = new ShowProposalManagementService(new ShowProposalBuilder(), showProposalRepository);
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.dslPluginService = new DslPluginService();
        this.figureManagerService = new FigureManagerService(new FigureBuilder(), figureRepository, shodroneUserRepository);

    }

    public Iterable<Customer> getAllCustomers() {
        return customerSvc.allCustomers();
    }

    public Iterable<ShowProposal> getScheduledProposals(Customer customer) {
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.DRONE_TECH);

        return showProposalSvc.scheduledShows(customer);
    }

    public boolean generateShowFile(ShowProposal showProposal){
        Set<String> figuresFiles = new HashSet<>();

        List<Pair<Integer, String>> showFigures = showProposalSvc.getShowFigures(showProposal);

        List<Figure> figures = new ArrayList<>();
        for(Pair<Integer, String> figure : showFigures){
            figures.add(figureManagerService.getFigureByName(figure.getSecond()));
        }

        for(Figure figure : figures){
            figuresFiles.add(figure.dsl().toString());
        }

        try{
            dslPluginService.generateShowDocument(showProposal, figuresFiles, showProposal.identity().toString());
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
