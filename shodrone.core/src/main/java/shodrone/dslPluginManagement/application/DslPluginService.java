package shodrone.dslPluginManagement.application;

import org.antlr.v4.runtime.*;
import org.apache.commons.io.FilenameUtils;
import shodrone.figureManagement.domain.Figure;
import shodrone.pluginManagement.application.PluginService;
import shodrone.pluginManagement.application.RunPluginValidation;
import shodrone.showProposalManagement.domain.ShowProposal;

import java.util.Set;

import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

public class DslPluginService implements RunPluginValidation {

    private final String pluginType = "dsl";

    public DslPluginService() {

    }

    /**
     * Extracts drone types from a DSL file using the specified grammar plugin.
     * <p>
     * This method loads a DSL file, applies the grammar-specific lexer and parser,
     * and uses a visitor pattern to extract all drone types defined in the file.
     * The method dynamically loads the lexer and parser classes generated from the
     * specified grammar using reflection.
     * </p>
     *
     * @param figure the figure from which the list of drones will be extracted, containing
     *               the filename of the DSL file to parse, located in the
     *                       {@code shodrone.core/src/main/resources/txtFiles/dslFiles} directory and
     *               the filename of the grammar plugin to use for parsing
     *                       (the base name without extension will be used to identify the lexer and parser classes)
     * @return a list of drone type identifiers extracted from the DSL file, or an empty list if
     *         parsing fails or no drone types are found
     * @throws RuntimeException if class loading, instantiation, or parsing errors occur (wrapped in the caught exception)
     */
    public List<String> extractDroneTypes(Figure figure) {
        String fileToBeUsed = figure.dsl().toString();
        String grammar = FilenameUtils.getBaseName(figure.dslVersion().pluginFile());
        Path outputDirPath = Path.of("shodrone.core/src/main/java/shodrone/pluginManagement/domain", pluginType + "Plugin");
        Path fileToBeUsedPath = Path.of("shodrone.core/src/main/resources/txtFiles", pluginType + "Files");;

        try {
            // Load the file to be used
            Path inputPath = Paths.get(fileToBeUsedPath.toString(), fileToBeUsed);
            CharStream input = CharStreams.fromPath(inputPath);

            // Load the lexer and parser
            URL[] urls = {outputDirPath.toUri().toURL()};
            URLClassLoader classLoader = new URLClassLoader(urls);

            String packagePath = "shodrone.pluginManagement.domain." + pluginType + "Plugin.";
            String lexerClassName = packagePath + grammar + "Lexer";
            String parserClassName = packagePath + grammar + "Parser";

            Class<?> lexerClass = classLoader.loadClass(lexerClassName);
            Lexer lexer = (Lexer) lexerClass.getConstructor(CharStream.class).newInstance(input);

            CommonTokenStream tokens = new CommonTokenStream(lexer);

            Class<?> parserClass = classLoader.loadClass(parserClassName);
            Parser parser = (Parser) parserClass.getConstructor(TokenStream.class).newInstance(tokens);

            // Get the parse tree
            Method startRule = parserClass.getMethod("start");
            ParserRuleContext tree = (ParserRuleContext) startRule.invoke(parser);

            // Create and run the visitor
            DSLDroneTypeVisitor visitor = new DSLDroneTypeVisitor();
            visitor.visit(tree);

            return visitor.getDroneTypes();

        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public boolean runPluginValidation(String fileToBeTested, String pluginGrammar) {

        PluginService pluginService = new PluginService(pluginType, pluginGrammar);

        try {

            System.out.println("\nTesting if the given DSL File is correct according to the chosen version plugin...\n");

            // Run parsers
            boolean success = pluginService.runPlugin(fileToBeTested);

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

    public boolean generateShowDocument(ShowProposal proposal, Set<String> dslFiles, String id) {
        ShowDslGenerator generator = new ShowDslGenerator();

        if(proposal.isScheduled()){
            generator.generateCompleteShowDSL(dslFiles, id);
            return true;
        }else{
            System.out.println("The given show proposal is not scheduled!\n");
            return false;
        }
    }

}
