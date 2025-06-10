package shodrone.pluginManagement.domain;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;

public class PluginFactory {

    private static final String ANTLR_LIB = "libs/antlr-4.13.0-complete.jar";

    public void generateParsers(String pluginType, File grammarFile, Path outputDir) throws IOException, InterruptedException {

        ProcessBuilder pb = new ProcessBuilder(
                "java", "-jar", ANTLR_LIB,
                "-o", outputDir.toString(),
                "-Dlanguage=Java",
                "-listener", "-visitor",
                "-package", "shodrone.pluginManagement.domain." + pluginType + "Plugin",
                grammarFile.getAbsolutePath()
        );

        pb.inheritIO();
        Process process = pb.start();

        if (process.waitFor() != 0) {
            throw new RuntimeException("Error creating plugin parsers.");
        }
    }

    public void cleanup(Path outputDir) {
        try {
            Files.walk(outputDir)
                    .sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(File::delete);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
