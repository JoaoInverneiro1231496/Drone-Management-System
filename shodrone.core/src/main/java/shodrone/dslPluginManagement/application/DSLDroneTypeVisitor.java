package shodrone.dslPluginManagement.application;

import shodrone.pluginManagement.domain.dslPlugin.FigureDSLBaseVisitor;
import shodrone.pluginManagement.domain.dslPlugin.FigureDSLParser;

import java.util.ArrayList;
import java.util.List;

public class DSLDroneTypeVisitor extends FigureDSLBaseVisitor<Void> {

    private final List<String> droneTypes = new ArrayList<>();

    public List<String> getDroneTypes() {
        return droneTypes;
    }

    @Override
    public Void visitDroneTypeDecl(FigureDSLParser.DroneTypeDeclContext ctx) {
        String droneTypeName = ctx.IDENTIFIER().getText();
        droneTypes.add(droneTypeName);
        return null;
    }
}
