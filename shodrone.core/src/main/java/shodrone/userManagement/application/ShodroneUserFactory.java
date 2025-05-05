package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.common.domain.PhoneNumber;
import shodrone.userManagement.domain.ShodroneUser;

/**
 * Factory class for creating instances of {@link ShodroneUser}.
 *
 * This class provides a method to create and return a new {@link ShodroneUser} object,
 * ensuring that all necessary components (like the system user and phone number) are properly instantiated.
 */
public class ShodroneUserFactory {

    /**
     * Creates a new instance of {@link ShodroneUser} using the provided system user and phone number.
     *
     * @param systemUser The system user associated with the Shodrone user.
     * @param phoneNumber The phone number for the Shodrone user.
     * @return A new {@link ShodroneUser} instance with the provided system user and phone number.
     */
    public static ShodroneUser makeUser(SystemUser systemUser, String phoneNumber) {
        PhoneNumber number = PhoneNumber.valueOf(phoneNumber);
        return new ShodroneUser(systemUser, number);
    }
}
