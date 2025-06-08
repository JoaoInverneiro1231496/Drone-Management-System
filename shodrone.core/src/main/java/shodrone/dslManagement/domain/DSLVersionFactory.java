package shodrone.dslManagement.domain;

import shodrone.common.domain.PluginFileName;

/**
 * Factory class responsible for creating instances of {@link DSLVersion} with an associated {@link DSLPlugin}.
 */
public class DSLVersionFactory {

    /**
     * Creates a new {@link DSLVersion} with the given version string and plugin file name.
     *
     * @param version the DSL version string (must follow the pattern x.y.z)
     * @param plugin  the plugin file name (typically ending in ".g4")
     * @return a fully constructed {@link DSLVersion} with the plugin attached
     * @throws IllegalArgumentException if the version or plugin format is invalid
     */
    public static DSLVersion makeDSLVersion(String version, String plugin) {
        Version versionObj = Version.valueOf(version);
        PluginFileName pluginFileName = PluginFileName.valueOf(plugin);

        DSLPlugin dslPlugin = new DSLPlugin(pluginFileName);
        return new DSLVersion(versionObj, dslPlugin);
    }
}
