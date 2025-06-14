package shodrone.showProposalPluginManagement.application;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
//import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalLexer;
//import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalParser;
import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalLexer;
import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalParser;
import shodrone.showProposalManagement.domain.ShowProposal;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class DocumentGenerator {

    private final Path outputDir;

    public DocumentGenerator() {
        this.outputDir = Paths.get("shodrone.core/src/main/resources/txtFiles/showProposalFiles");
    }


    public String generate(ShowProposal showProposal, String currentCRMManager) {

        String template = showProposal.templateFileName();

        try {

            // Read template
            String inputFile = "shodrone.core/src/main/resources/txtFiles/showProposalFiles/templateFiles/" + template;
            String content = Files.readString(Paths.get(inputFile));

            // Parse template
            CharStream charStream = CharStreams.fromString(content);
            ShowProposalLexer lexer = new ShowProposalLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            ShowProposalParser parser = new ShowProposalParser(tokens);
            ParseTree tree = parser.start();

            // Build example placeholders map
            Map<String, Object> values = ProposalFiller.getPlaceholders(showProposal, currentCRMManager);

            String filename = "ShowProposal_" + showProposal.identity().toString() + ".txt";

            // Calculate output file path
            Path outputFilePath = Paths.get(outputDir.toString(), filename);

            // Visitor writes filled document
            ShowProposalFillerVisitor visitor = new ShowProposalFillerVisitor(values, outputFilePath);
            visitor.visit(tree);

            System.out.println("File generated: " + outputFilePath);

            return filename;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
