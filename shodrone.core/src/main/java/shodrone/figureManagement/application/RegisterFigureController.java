package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.application.ShodroneUserService;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.Set;

public class RegisterFigureController {

    private final AuthorizationService authz;
    private final ShodroneUserService shodroneUserSvc;
    private final FigureManagerService figureSvc;

    /**
     * Constructs a new {@code RegisterFigureController}, initializing required services.
     */
    public RegisterFigureController() {
        UserManagementService userSvc = AuthzRegistry.userService();
        ShodroneUserRepository userRepository = PersistenceContext.repositories().shodroneUsers();
        FigureRepository figureRepository = PersistenceContext.repositories().figures();
        this.authz = AuthzRegistry.authorizationService();
        this.shodroneUserSvc = new ShodroneUserService(userSvc, userRepository);
        this.figureSvc = new FigureManagerService(new FigureBuilder(), figureRepository);
    }

    /**
     * Creates a new Figure with the provided details.
     *
     * @param name       the figure's name
     * @param description    the figure's description
     * @param exclusivityStatus  the figure's exclusivity status
     * @param endDate the figure's exclusivity period endDate
     * @param keywords the figure's keywords
     *
     * @return {@code true} if the figure was successfully created and registered, {@code false} otherwise
     */

    public boolean registerFigure(final String name, final String description, final String exclusivityStatus, final String endDate, final Set<String> keywords) {
        // Ensure the user performing the action has the proper privileges
        authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.SHOW_DESIGNER);

        System.out.println("Passou confirmação de show designer");
        try{
            // Register the figure
            figureSvc.registerNewFigure(name, description, exclusivityStatus, endDate, keywords);
            return true;
        }catch (IllegalArgumentException e){
            return false;
        }
    }
}