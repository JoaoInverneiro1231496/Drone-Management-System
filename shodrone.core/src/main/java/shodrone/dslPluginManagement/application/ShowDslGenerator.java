package shodrone.dslPluginManagement.application;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import shodrone.pluginManagement.domain.dslPlugin.FigureDSLLexer;
import shodrone.pluginManagement.domain.dslPlugin.FigureDSLParser;
import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalLexer;
import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;

public class ShowDslGenerator {

    private final Path outputDir;
    private StringBuilder sb;

    public ShowDslGenerator() {
        this.outputDir = Paths.get("shodrone.core/src/main/resources/txtFiles/showDSLFiles");
        this.sb = new StringBuilder();
    }

    public void generateCompleteShowDSL(Set<String> dslFiles, String id) {

        String filename = "ShowProposalDSL_" + id + ".txt";

        // Calculate output file path
        Path outputFilePath = Paths.get(outputDir.toString(), filename);
        int i = 0;

        for (String dslFile : dslFiles) {
            i++;
            sb.append("figure Figure" + (i));
            generate(dslFile); // Assuming generate() returns String content of that DSL file
            sb.append("\n\nendfigure\n\n");
        }

        StringBuilder finale = new StringBuilder();

        finale.append("main\n\n");

        for (int j = 1; j <= i; j++) {
            finale.append("\tFigure" + j +";\n");
        }

        finale.append("\nendmain\n\n");

        finale.append(sb);

        try {
            Files.writeString(outputFilePath, finale.toString());
        } catch (IOException e) {
            throw new RuntimeException("Failed to write show DSL file", e);
        }

        System.out.println("File generated: " + outputFilePath);

    }


    public Boolean generate(String dslFiles) {

        try {

            // Read template
            String inputFile = "shodrone.core/src/main/resources/txtFiles/dslFiles/" + dslFiles;
            String content = Files.readString(Paths.get(inputFile));

            // Parse template
            CharStream charStream = CharStreams.fromString(content);
            FigureDSLLexer lexer = new FigureDSLLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            FigureDSLParser parser = new FigureDSLParser(tokens);
            ParseTree tree = parser.start();

            // Visitor writes filled document
            ShowDSLFillerVisitor visitor = new ShowDSLFillerVisitor(sb);
            visitor.visit(tree);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
