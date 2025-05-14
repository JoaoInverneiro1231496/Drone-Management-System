package shodrone.showRequestManagement.application;

import eapli.framework.visitor.Visitor;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.domain.ShowRequest;

public class ShowRequestPrinter implements Visitor<ShowRequest> {
    @Override
    public void visit(ShowRequest visitee) {
        System.out.printf("%-30s%-25s%-12s%-25s",
                visitee.getStatus(),
                visitee.getRequestDate(),
                visitee.getDuration(),
                visitee.getHistory());
    }
}
