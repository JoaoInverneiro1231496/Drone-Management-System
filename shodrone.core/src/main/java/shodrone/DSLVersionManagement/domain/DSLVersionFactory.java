package shodrone.DSLVersionManagement.domain;

/**
 * Factory class for creating {@link DSLVersion} instances.
 */
public class DSLVersionFactory {

    /**
     * Creates a new {@link DSLVersion} from a given version string.
     *
     * @param version the version string
     * @return a new {@link DSLVersion} instance.
     * @throws IllegalArgumentException if the version is invalid
     */
    public static DSLVersion makeDSLVersion(String version) {
        Version versionObj = Version.valueOf(version);
        return new DSLVersion(versionObj);
    }
}
