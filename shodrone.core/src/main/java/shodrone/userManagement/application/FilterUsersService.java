package shodrone.userManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.userManagement.domain.ShodroneRoles;

import java.util.ArrayList;
import java.util.List;

/**
 * Service responsible for filtering system users based on specific criteria,
 * such as excluding customer-facing roles.
 */
public class FilterUsersService {

    /**
     * Filters out users who have the {@link ShodroneRoles#CUSTOMER} role,
     * returning only backoffice users.
     *
     * @param users the full list of system users to filter.
     * @return an iterable containing only users without the CUSTOMER role.
     */
    public static Iterable<SystemUser> filterBackofficeUsers(Iterable<SystemUser> users) {
        List<SystemUser> filteredUsers = new ArrayList<>();

        for(SystemUser user : users){
            if(!user.hasAny(ShodroneRoles.CUSTOMER)){
                filteredUsers.add(user);
            }
        }

        return filteredUsers;
    }
}
