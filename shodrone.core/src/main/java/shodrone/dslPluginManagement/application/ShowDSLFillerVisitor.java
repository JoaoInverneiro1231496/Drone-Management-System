package shodrone.dslPluginManagement.application;

import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;
import shodrone.pluginManagement.domain.dslPlugin.FigureDSLBaseVisitor;
import shodrone.pluginManagement.domain.dslPlugin.FigureDSLParser;

public class ShowDSLFillerVisitor extends FigureDSLBaseVisitor<String> {

    private final StringBuilder sb;

    public ShowDSLFillerVisitor(StringBuilder sb) {
        this.sb = sb;
    }

    @Override
    public String visitStart(FigureDSLParser.StartContext ctx) {
        visitChildren(ctx);
        return null;
    }

    @Override
    public String visitVersionDecl(FigureDSLParser.VersionDeclContext ctx) {
        return null;
    }

    @Override
    public String visitChildren(RuleNode node) {
        for (int i = 0; i < node.getChildCount(); i++) {
            node.getChild(i).accept(this);
        }
        return null;
    }

    @Override
    public String visitTerminal(TerminalNode node) {
        int tokenType = node.getSymbol().getType();

        if (tokenType == FigureDSLParser.NEWLINE) {
            sb.append(node.getText() + "\t");
        } else {
            sb.append(node.getText());
        }
        return null;
    }

    @Override
    public String visitErrorNode(ErrorNode node) {
        sb.append(node.getText());
        return null;
    }
}
