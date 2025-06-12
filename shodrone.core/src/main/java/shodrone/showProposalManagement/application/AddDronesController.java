package shodrone.showProposalManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerBuilder;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.droneManagement.application.DroneManagementService;
import shodrone.droneManagement.domain.DroneBuilder;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.application.DroneModelManagementService;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.DroneModelBuilder;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalBuilder;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

/**
 * Controller responsible for managing the addition of drones to customer show proposals.
 * <p>
 * It provides access to registered customers, their proposals, and available drone models, while ensuring
 * appropriate authorization for each operation. The controller delegates operations to the underlying application
 * services and repositories.
 * </p>
 */
public class AddDronesController {
    private final AuthorizationService authz;
    private final ShowProposalManagementService showProposalSvc;
    private final DroneModelManagementService droneModelSvc;
    private final DroneManagementService droneSvc;
    private final CustomerManagementService customerSvc;

    /**
     * Constructs a new {@code AddDronesController}, initializing all services with their corresponding repositories and builders.
     * This includes customer, drone, drone model, and show proposal services.
     */
    public AddDronesController(){
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        ShowProposalRepository showProposalRepository = PersistenceContext.repositories().showProposals();
        DroneModelRepository droneModelRepository = PersistenceContext.repositories().droneModels();
        DroneRepository droneRepository = PersistenceContext.repositories().drones();

        this.authz = AuthzRegistry.authorizationService();
        this.customerSvc = new CustomerManagementService(new CustomerBuilder(), customerRepository);
        this.showProposalSvc = new ShowProposalManagementService(new ShowProposalBuilder(), showProposalRepository, null);
        this.droneModelSvc = new DroneModelManagementService(new DroneModelBuilder(), droneModelRepository);
        this.droneSvc = new DroneManagementService(new DroneBuilder(), droneRepository);
    }

    /**
     * Retrieves all registered customers.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @return an {@code Iterable} of all {@link Customer} entities
     */
    public Iterable<Customer> getAllCustomers(){
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return customerSvc.allCustomers();
    }

    /**
     * Retrieves all show proposals associated with a given customer.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @param customer the customer whose show proposals are to be retrieved
     * @return an {@code Iterable} of {@link ShowProposal} entities
     */
    public Iterable<ShowProposal> getShowProposals(Customer customer){
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return showProposalSvc.proposalsByCustomerAndStatus(customer, "OPEN");
    }

    /**
     * Retrieves all available drone models in the system.
     * <p>
     * Requires the authenticated user to have either {@code POWER_USER} or {@code CRM_COLLABORATOR} roles.
     * </p>
     *
     * @return an {@code Iterable} of {@link DroneModel} entities
     */
    public Iterable<DroneModel> getDroneModels(){
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        return droneModelSvc.allDroneModels();
    }

    /**
     * Adds a specified quantity of a given drone model to a show proposal.
     * <p>
     * This method first checks if the requested quantity of drones is available in the system.
     * Then, it attempts to add the drone model to the proposal. If the addition fails due to an invalid state,
     * {@code false} is returned.
     * </p>
     *
     * @param proposal   the show proposal to which drones will be added
     * @param droneModel the drone model to add
     * @param quantity   the number of drones to add
     * @return {@code true} if the drones were successfully added; {@code false} otherwise
     */
    public boolean addDrones(ShowProposal proposal, DroneModel droneModel, int quantity){
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CRM_COLLABORATOR);

        if (droneSvc.validateDroneQuantityByModel(droneModel, quantity)){
            try{
                showProposalSvc.addDroneToProposal(proposal, droneModel, quantity);
                return true;
            }catch (IllegalArgumentException e){
                return false;
            }
        }else{
            return false;
        }
    }
}
