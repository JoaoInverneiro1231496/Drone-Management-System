package shodrone.DSLPluginManagement.domain;

import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.common.domain.PluginFileName;

/**
 * Factory class for creating {@link DSLPlugin} instances.
 */
public class DSLPluginFactory {

    /**
     * Creates a new {@link DSLPlugin} from a given {@link DSLVersion} and a plugin filename string.
     *
     * @param version the DSL version
     * @param pluginName the plugin filename string
     *
     * @return a new {@link DSLPlugin} instance.
     * @throws IllegalArgumentException if the plugin filename is invalid
     */
    public static DSLPlugin makeDLSPlugin(DSLVersion version, String pluginName) {
        PluginFileName fileName = PluginFileName.valueOf(pluginName);
        return new DSLPlugin(version, fileName);
    }
}
