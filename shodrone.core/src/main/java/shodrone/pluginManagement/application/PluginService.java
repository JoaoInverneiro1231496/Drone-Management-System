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


    public boolean runPlugin(String fileToBeTested) {

        try {
            Path inputPath = Paths.get(fileToBeTestedPath.toString(), fileToBeTested);
            CharStream input = CharStreams.fromPath(inputPath);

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

            return !errorListener.hasErrors();

        } catch (Exception e) {
            System.out.println("\nFile not found!");
        }

        return false;
    }

    public void generateParsers() throws IOException, InterruptedException {
        factory.generateParsers(pluginType, grammarPath, outputDirPath);
        compileGeneratedSources();
    }

    public void cleanupParsers() {
        factory.cleanup(outputDirPath);
    }


    public boolean compileGeneratedSources() {
        try {
            JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
            if (compiler == null) {
                System.err.println("Erro: JDK não encontrado (está a usar um JRE em vez de um JDK?)");
                return false;
            }

            // List all .java files to compile
            File[] javaFiles = outputDirPath.toFile().listFiles((dir, name) -> name.endsWith(".java"));
            if (javaFiles == null || javaFiles.length == 0) {
                System.err.println("Erro: Nenhum ficheiro .java encontrado em: " + outputDirPath.toAbsolutePath());
                return false;
            }

            // Compile
            StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
            Iterable<? extends JavaFileObject> compilationUnits = fileManager.getJavaFileObjects(javaFiles);
            List<String> options = List.of("-d", outputDirPath.toString());

            boolean success = compiler.getTask(null, fileManager, null, options, null, compilationUnits).call();
            fileManager.close();

            if (!success) {
                System.err.println("Error: Compilation failed for files: " + Arrays.toString(javaFiles));
                return false;
            }

            return true;
        } catch (Exception e) {
            System.err.println("Error during compilation: " + e.getMessage());
            e.printStackTrace();
            return false;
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
