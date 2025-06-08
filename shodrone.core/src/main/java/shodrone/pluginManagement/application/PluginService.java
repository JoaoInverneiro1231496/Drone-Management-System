package shodrone.pluginManagement.application;

import org.antlr.v4.runtime.*;
import shodrone.pluginManagement.domain.PluginFactory;

import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class PluginService {

    private final PluginFactory factory;


    public PluginService() {
        factory = new PluginFactory();
    }



    public boolean runPlugin(String pluginType, String inputFile, String fileToBeTested) {

        System.out.println("\nTesting if the given DSL File is correct according to the chosen version plugin...\n");

        try {

            File grammar = Path.of("shodrone.app.backoffice.console/src/main/resources/plugin",
                    pluginType + "Plugin", inputFile + ".g4").toFile();

            Path outputDir = Path.of("shodrone.core/src/main/java/shodrone/pluginManagement/domain", pluginType + "Plugin");

            factory.generateParsers(pluginType, grammar, outputDir);

            // Compile the generated parsers
            compileGeneratedSources(outputDir);

            // Run parsers
            boolean hasErrors = runParser(pluginType, inputFile, fileToBeTested, outputDir);

            // Clean all created classes
            factory.cleanup(outputDir);

            if(!hasErrors) {
                System.out.println("The given DSL file pass the plugin as expected!\n");
            } else {
                System.out.println("The given DSL file didn't pass the plugin as expected!\n");
            }

            return !hasErrors;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }



    private boolean runParser(String pluginType, String grammarName, String fileToBeTested, Path outputDir) throws Exception {

        Path inputPath = Paths.get("shodrone.core/src/main/resources/" + pluginType + "Files/", fileToBeTested);
        CharStream input = CharStreams.fromPath(inputPath);

        // To load the already compiled files
        URL[] urls = { outputDir.toUri().toURL() };
        URLClassLoader classLoader = new URLClassLoader(urls);

        // Path to the classes with the expected name according to grammar name
        String packagePath = "shodrone.pluginManagement.domain." + pluginType + "Plugin.";
        String lexerClassName = packagePath + grammarName + "Lexer";
        String parserClassName = packagePath + grammarName + "Parser";

        // "Loads" classes according to the grammar name (Lexer)
        Class<?> lexerClass = classLoader.loadClass(lexerClassName);
        Constructor<?> lexerConstructor = lexerClass.getConstructor(CharStream.class);
        Lexer lexer = (Lexer) lexerConstructor.newInstance(input);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // "Loads" classes according to the grammar name (Parser)
        Class<?> parserClass = classLoader.loadClass(parserClassName);
        Constructor<?> parserConstructor = parserClass.getConstructor(TokenStream.class);
        Parser parser = (Parser) parserConstructor.newInstance(tokens);

        /* Listener to check errors existence,
        in case of error the errors won't be displayed
        since that specific information is not needed
        to show to the user
         */

        SyntaxErrorListener errorListener = new SyntaxErrorListener();

        lexer.removeErrorListeners();
        parser.removeErrorListeners();

        lexer.addErrorListener(errorListener);
        parser.addErrorListener(errorListener);



        Method startRuleMethod = parserClass.getMethod("start");
        startRuleMethod.invoke(parser);

        return errorListener.hasErrors();

    }



    private void compileGeneratedSources(Path outputDir) throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IllegalStateException("JDK not found (are you using JRE instead of JDK?)");
        }

        // List all .java files to be compiled
        File[] javaFiles = outputDir.toFile().listFiles((dir, name) -> name.endsWith(".java"));
        if (javaFiles == null || javaFiles.length == 0) {
            throw new IllegalStateException("No .java files found in: " + outputDir.toAbsolutePath());
        }

        // Compile with explicit output directory
        StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
        Iterable<? extends JavaFileObject> compilationUnits = fileManager.getJavaFileObjects(javaFiles);

        // Force output to the same directory
        List<String> options = List.of("-d", outputDir.toString());

        boolean success = compiler.getTask(null, fileManager, null, options, null, compilationUnits).call();
        fileManager.close();

        if (!success) {
            throw new RuntimeException("Compilation failed for: " + Arrays.toString(javaFiles));
        }
    }



    // Class to verify errors existence with Listener
    private static class SyntaxErrorListener extends BaseErrorListener {
        private boolean hasErrors = false;

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer,
                                Object offendingSymbol,
                                int line, int charPositionInLine,
                                String msg, RecognitionException e) {
            hasErrors = true;
        }

        public boolean hasErrors() {
            return hasErrors;
        }
    }
}
