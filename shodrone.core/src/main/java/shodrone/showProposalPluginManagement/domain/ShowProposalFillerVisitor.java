package shodrone.showProposalPluginManagement.domain;


import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalBaseVisitor;
import shodrone.pluginManagement.domain.showProposalPlugin.ShowProposalParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class ShowProposalFillerVisitor extends ShowProposalBaseVisitor<String> {

    private final Map<String, Object> values;
    private final Path outFile;

    public ShowProposalFillerVisitor(Map<String, Object> values, Path outFile) {
        this.values = values;
        this.outFile = outFile;
    }

    @Override
    public String visitStart(ShowProposalParser.StartContext ctx) {
        String result = visit(ctx.getChild(0));
        writeToFile(result);
        return result;
    }

    @Override
    public String visitChildren(org.antlr.v4.runtime.tree.RuleNode node) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < node.getChildCount(); i++) {
            String childText = node.getChild(i).accept(this);
            if (childText != null && !childText.trim().equals("...")) {
                sb.append(childText);
            }
        }
        return sb.toString();
    }

    //Special Cases: Dynamic List, Drone List and Figure List
    @Override
    public String visitDroneLine(ShowProposalParser.DroneLineContext ctx) {
        System.out.println("PtDroneLine: " + ctx.getText());
        String template = ctx.getText();

        StringBuilder sb = new StringBuilder();

        List<Map<String, String>> dronesList = (List<Map<String, String>>) values.get("list.drones");

        for (Map<String, String> drone : dronesList) {
            String line = template;
            for (Map.Entry<String, String> entry : drone.entrySet()) {
                line = line.replace(entry.getKey(), entry.getValue());
            }
            sb.append(line);
        }

        return sb.toString();
    }

    @Override
    public String visitFigureLine(ShowProposalParser.FigureLineContext ctx) {
        System.out.println("PtFigureLine: " + ctx.getText());
        String template = ctx.getText();

        StringBuilder sb = new StringBuilder();

        List<Map<String, String>> dronesList = (List<Map<String, String>>) values.get("list.figures");

        for (Map<String, String> drone : dronesList) {
            String line = template;
            for (Map.Entry<String, String> entry : drone.entrySet()) {
                line = line.replace(entry.getKey(), entry.getValue());
            }
            sb.append(line);
        }

        return sb.toString();
    }

    @Override
    public String visitTerminal(org.antlr.v4.runtime.tree.TerminalNode node) {
        String text = node.getText();
        for (Map.Entry<String, Object> e : values.entrySet()) {
            text = text.replace(e.getKey(), e.getValue().toString());
        }
        return text;
    }

    @Override
    public String visitErrorNode(org.antlr.v4.runtime.tree.ErrorNode node) {
        return node.getText();
    }

    private void writeToFile(String content) {
        try {
            Files.writeString(outFile, content);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write to file: " + outFile, e);
        }
    }
}