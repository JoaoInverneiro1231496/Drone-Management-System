package shodrone.app.backoffice.console.presentation.showRequests;

import eapli.framework.presentation.console.AbstractListUI;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.visitor.Visitor;
import shodrone.customerManagement.application.CustomerPrinter;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.application.ListShowRequestController;
import shodrone.showRequestManagement.application.ShowRequestPrinter;
import shodrone.showRequestManagement.domain.ShowRequest;

public class ListShowRequestUI extends AbstractUI {
    private final ListShowRequestController controller = new ListShowRequestController();

    @Override
    protected boolean doShow() {

        final Customer customer = showCustomers();

        ListWidget<ShowRequest> showRequestListWidget = new ListWidget<>(String.format("Show Requests:\n#  %-20s%-25s%-12s%-30s", "Status", "Date", "Duration", "History"), controller.getShowRequests(customer), new ShowRequestPrinter());
        showRequestListWidget.show();

        return false;
    }

    private Customer showCustomers(){
        SelectWidget<Customer> selectWidget = new SelectWidget<>(String.format("Select a Customer:\n#  %-30s%-25s%-12s", "Name", "VAT Number", "Membership"), controller.getAllCustomers(), new CustomerPrinter());

        selectWidget.show();

        return selectWidget.selectedElement();
    }

    @Override
    public String headline() {
        return "List of Show Requests";
    }
}
