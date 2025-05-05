package shodrone.customerManagement.domain;

import shodrone.userManagement.domain.ShodroneUser;

/**
 * Factory class for creating {@link Representative} instances.
 */
public class RepresentativeFactory {

    /**
     * Creates a new {@link Representative} from a given {@link ShodroneUser}
     * and a representative position string.
     *
     * @param user the {@link ShodroneUser} to associate with the representative.
     * @param representativePosition the textual representation of the representative's position.
     *                               It must be a valid, non-empty string conforming to domain rules.
     * @return a new {@link Representative} instance.
     * @throws IllegalArgumentException if the position is invalid or the user is null.
     */
    public static Representative makeRepresentative(ShodroneUser user, String representativePosition) {
        RepresentativePosition position = RepresentativePosition.valueOf(representativePosition);
        return new Representative(user, position);
    }
}
