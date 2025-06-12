package shodrone.pluginManagement.application;

import org.antlr.v4.runtime.*;
import org.apache.commons.io.FilenameUtils;
import shodrone.pluginManagement.domain.PluginFactory;

import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PluginService {

    private final PluginFactory factory;

    private final String pluginType;

    private final String grammar;
    private final File grammarPath;

    private final Path fileToBeTestedPath;

    private final Path outputDirPath;

    public PluginService(String pluginType, String inputFile) {
        this.factory = new PluginFactory();


        this.pluginType = pluginType;
        this.grammar = FilenameUtils.getBaseName(inputFile);
        this.grammarPath = Path.of("shodrone.core/src/main/resources/plugin",
                pluginType + "Plugin", inputFile).toFile();

        this.outputDirPath = Path.of("shodrone.core/src/main/java/shodrone/pluginManagement/domain", pluginType + "Plugin");

        this.fileToBeTestedPath = Path.of("shodrone.core/src/main/resources/txtFiles", pluginType + "Files");
    }



    public boolean runDSLPlugin(String fileToBeTested) {

        try {

            System.out.println("\nTesting if the given DSL File is correct according to the chosen version plugin...\n");

            // Automatic generation with ANTLR
            generateParsers();

            // Compile the generated parsers
            compileGeneratedSources(outputDirPath);

            // Run parsers
            boolean success = runParser(fileToBeTested);

            // Clean all created classes
            cleanupParsers();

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



    public boolean runParser(String fileToBeTested) {


        try {
            Path inputPath = Paths.get(fileToBeTestedPath.toString(), fileToBeTested);
            CharStream input = CharStreams.fromPath(inputPath);

            System.out.println("\nTesting if the given file is correct according to the chosen plugin...");


            // To load the already compiled files
            URL[] urls = { outputDirPath.toUri().toURL() };
            URLClassLoader classLoader = new URLClassLoader(urls);

            // Path to the classes with the expected name according to grammar name
            String packagePath = "shodrone.pluginManagement.domain." + pluginType + "Plugin.";
            String lexerClassName = packagePath + grammar + "Lexer";
            String parserClassName = packagePath + grammar + "Parser";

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

            if(!errorListener.hasErrors()) {
                System.out.println("\nThe given file pass the plugin as expected!");
            } else {
                System.out.println("\nThe given file didn't pass the plugin as expected!");
            }

            return !errorListener.hasErrors();

        } catch (Exception e) {
            System.out.println("\nFile not found!");
        }

        return false;
    }

    public void generateParsers() throws IOException, InterruptedException {
        factory.generateParsers(pluginType, grammarPath, outputDirPath);
    }

    public void cleanupParsers() {
        factory.cleanup(outputDirPath);
    }


    public void compileGeneratedSources(Path outputDir) throws Exception {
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

    public List<String> getDroneTypes(String pluginType, String inputFile, String fileToBeTested) {
        System.out.println("\nExtracting drone types from DSL file...\n");

        try {
            File grammar = Path.of("shodrone.app.backoffice.console/src/main/resources/plugin",
                    pluginType + "Plugin", inputFile + ".g4").toFile();

            Path outputDir = Path.of("shodrone.core/src/main/java/shodrone/pluginManagement/domain", pluginType + "Plugin");

            factory.generateParsers(pluginType, grammar, outputDir);
            compileGeneratedSources(outputDir);

            List<String> droneTypes = extractDroneTypesWithVisitor(pluginType, inputFile, fileToBeTested, outputDir);

            factory.cleanup(outputDir);

            System.out.println("Found " + droneTypes.size() + " drone type(s): " + droneTypes + "\n");
            return droneTypes;

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private List<String> extractDroneTypesWithVisitor(String pluginType, String grammarName, String fileToBeTested, Path outputDir) throws Exception {
        Path inputPath = Paths.get("shodrone.core/src/main/resources/" + pluginType + "Files/", fileToBeTested);
        CharStream input = CharStreams.fromPath(inputPath);

        URL[] urls = { outputDir.toUri().toURL() };
        URLClassLoader classLoader = new URLClassLoader(urls);

        String packagePath = "shodrone.pluginManagement.domain." + pluginType + "Plugin.";
        String lexerClassName = packagePath + grammarName + "Lexer";
        String parserClassName = packagePath + grammarName + "Parser";

        // Load lexer and parser
        Class<?> lexerClass = classLoader.loadClass(lexerClassName);
        Constructor<?> lexerConstructor = lexerClass.getConstructor(CharStream.class);
        Lexer lexer = (Lexer) lexerConstructor.newInstance(input);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        Class<?> parserClass = classLoader.loadClass(parserClassName);
        Constructor<?> parserConstructor = parserClass.getConstructor(TokenStream.class);
        Parser parser = (Parser) parserConstructor.newInstance(tokens);

        // Parse to get the parse tree
        Method startRuleMethod = parserClass.getMethod("start");
        Object parseTree = startRuleMethod.invoke(parser);

        // Create and use our custom visitor
        DroneTypeVisitor visitor = new DroneTypeVisitor();
        return visitor.extractDroneTypes(parseTree);
    }

    // Custom visitor class to extract drone types
    private static class DroneTypeVisitor {

        public List<String> extractDroneTypes(Object parseTree) {
            List<String> droneTypes = new ArrayList<>();
            visitNode(parseTree, droneTypes);
            return droneTypes;
        }

        private void visitNode(Object node, List<String> droneTypes) {
            try {
                // Get the class name to identify the node type
                String className = node.getClass().getSimpleName();

                // Check if this is a DroneTypeDeclContext
                if (className.equals("DroneTypeDeclContext")) {
                    String droneType = extractDroneTypeFromContext(node);
                    if (droneType != null && !droneType.isEmpty()) {
                        droneTypes.add(droneType);
                    }
                }

                // Visit all children
                Method getChildCountMethod = node.getClass().getMethod("getChildCount");
                int childCount = (Integer) getChildCountMethod.invoke(node);

                for (int i = 0; i < childCount; i++) {
                    Method getChildMethod = node.getClass().getMethod("getChild", int.class);
                    Object child = getChildMethod.invoke(node, i);
                    if (child != null) {
                        visitNode(child, droneTypes);
                    }
                }

            } catch (Exception e) {
                // Ignore reflection errors and continue traversing
            }
        }

        private String extractDroneTypeFromContext(Object droneTypeDeclContext) {
            try {
                // Based on your grammar, the structure might be: "DroneType" IDENTIFIER ";"
                // So the IDENTIFIER should be at child index 1
                Method getChildMethod = droneTypeDeclContext.getClass().getMethod("getChild", int.class);
                Object identifierNode = getChildMethod.invoke(droneTypeDeclContext, 1);

                Method getTextMethod = identifierNode.getClass().getMethod("getText");
                return (String) getTextMethod.invoke(identifierNode);

            } catch (Exception e) {
                return null;
            }
        }
    }
}
