package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.dslManagement.application.DSLVersionService;
import shodrone.dslManagement.domain.DSLPlugin;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.dslPluginManagement.application.DslPluginService;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.pluginManagement.application.PluginService;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.Set;

public class RegisterFigureController {

    private final AuthorizationService authz;
    private final FigureManagerService figureSvc;
    private final CustomerManagementService customerSvc;
    private final DSLVersionService dslVersionSvc;
    private final DslPluginService dslPluginSvc;

    /**
     * Constructs a new {@code RegisterFigureController}, initializing required services.
     */
    public RegisterFigureController() {
        FigureRepository figureRepository = PersistenceContext.repositories().figures();
        ShodroneUserRepository shodroneUserRepository = PersistenceContext.repositories().shodroneUsers();
        CustomerRepository customerRepository = PersistenceContext.repositories().customers();
        DSLVersionRepository dslVersionRepository = PersistenceContext.repositories().dslVersions();

        this.authz = AuthzRegistry.authorizationService();
        this.figureSvc = new FigureManagerService(new FigureBuilder(), figureRepository, shodroneUserRepository);
        this.customerSvc = new CustomerManagementService(null, customerRepository);
        this.dslVersionSvc = new DSLVersionService(dslVersionRepository);
        this.dslPluginSvc = new DslPluginService();
    }

    public Iterable<Customer> getListOfCustomers(){
        return customerSvc.allCustomers();
    }

    public SystemUser getCurrentSystemUser() {
        return authz.session().get().authenticatedUser();
    }

    /**
     * Retrieves all {@link DSLVersion}s with an associated plugin.
     *
     * @return an iterable collection of DSL versions
     */
    public Iterable<DSLVersion> getVersions() {
        return this.dslVersionSvc.getVersions();
    }


    /**
     * Creates a new Figure with the provided details.
     *
     * @param name       the figure's name
     * @param description    the figure's description
     * @param exclusivityStatus  the figure's exclusivity status
     * @param endDate the figure's exclusivity period endDate
     * @param keywords the figure's keywords
     * @param customer the costumer who asked for the figure, can be null
     * @param systemUser the current user, show designer, who's creating the current figure
     *
     * @return {@code true} if the figure was successfully created and registered, {@code false} otherwise
     */

    public boolean registerFigure(final String name, final String description, final String exclusivityStatus, final String endDate, final Set<String> keywords, Set<Category> categories, Customer customer, SystemUser systemUser, String dsl, DSLVersion version) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.SHOW_DESIGNER);

        if(runPlugin(dsl, version.pluginFile())){
            try{
                // Register the figure
                figureSvc.registerNewFigure(name, description, exclusivityStatus, endDate, keywords, categories, customer, systemUser, dsl, version);
                return true;
            }catch (IllegalArgumentException e){
                return false;
            }
        } else {
            return false;
        }

    }

    private boolean runPlugin(String dslToBeTested, String grammar){
        return dslPluginSvc.runPluginValidation(dslToBeTested, grammar);
    }
}