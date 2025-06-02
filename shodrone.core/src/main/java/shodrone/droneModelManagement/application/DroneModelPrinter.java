package shodrone.droneModelManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.droneModelManagement.domain.DroneModel;

public class DroneModelPrinter implements Visitor<DroneModel> {
    @Override
    public void visit(DroneModel visitee) {
        System.out.printf("%-20s", visitee.getName());
    }
}
