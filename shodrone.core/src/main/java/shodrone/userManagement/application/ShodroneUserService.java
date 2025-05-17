package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.time.util.CurrentTimeCalendars;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.domain.ShodroneUserFactory;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.Set;

/**
 * Service class responsible for handling the registration and management of Shodrone users.
 *
 * This class delegates the creation of the underlying system user to the {@link UserManagementService},
 * and then creates and persists a Shodrone user using the provided details.
 */
public class ShodroneUserService {
    private final UserManagementService userSvc;
    private final ShodroneUserRepository userRepository;

    /**
     * Constructs the ShodroneUserService with the necessary dependencies.
     *
     * @param userSvc The service used for user management (e.g., creating system users).
     * @param userRepository The repository responsible for saving and retrieving Shodrone users.
     */
    public ShodroneUserService(final UserManagementService userSvc, final ShodroneUserRepository userRepository) {
        this.userSvc = userSvc;
        this.userRepository = userRepository;
    }

    /**
     * Registers a new Shodrone user with the provided details.
     *
     * @param firstName The first name of the new user.
     * @param lastName The last name of the new user.
     * @param email The email address of the new user.
     * @param password The password for the new user account.
     * @param phoneNumber The phone number of the new user (in international format).
     * @param roles The roles to assign to the new user.
     * @return The persisted ShodroneUser object.
     * @throws IllegalArgumentException If user registration or Shodrone user creation fails due to invalid parameters.
     */
    public ShodroneUser registerShodroneUser(String firstName, String lastName, String email, String password, String phoneNumber, Set<Role> roles) {
        SystemUser systemUser = userSvc.registerNewUser(email, password, firstName, lastName, roles,CurrentTimeCalendars.now());
        ShodroneUser shodroneUser = ShodroneUserFactory.makeUser(systemUser, phoneNumber);
        return userRepository.save(shodroneUser);
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return this.userRepository.findBySystemUser(systemUser);
    }

}
