package shodrone.dslPluginManagement.application;

import shodrone.pluginManagement.application.PluginService;
import shodrone.pluginManagement.application.RunPluginValidation;

public class DslPluginService implements RunPluginValidation {

    private final String pluginType = "dsl";

    public DslPluginService() {

    }

    @Override
    public boolean runPluginValidation(String fileToBeTested, String pluginGrammar) {

        PluginService pluginService = new PluginService(pluginType, pluginGrammar);

        try {

            System.out.println("\nTesting if the given DSL File is correct according to the chosen version plugin...\n");

            // Automatic generation and compilation with ANTLR
            pluginService.generateParsers();

            // Run parsers
            boolean success = pluginService.runPlugin(fileToBeTested);

            // Clean all created classes
            pluginService.cleanupParsers();

            if(success) {
                System.out.println("The given DSL file pass the plugin as expected!\n");
            } else {
                System.out.println("The given DSL file didn't pass the plugin as expected!\n");
            }

            return success;

        } catch (Exception e) {
            return false;
        }
    }



}
