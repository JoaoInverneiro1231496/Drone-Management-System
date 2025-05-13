package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.customerManagement.application.RegisterCustomerController;
import shodrone.customerManagement.domain.CustomerMembership;

public class CustomerBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(CustomerBootstrapper.class);
    private static final RegisterCustomerController controller = new RegisterCustomerController();

    @Override
    public boolean execute() {
        register("Jay", "Michael", "JM2004@caremeal.com",
                "Password1", "+351958431576",
                "Director", "Care Meal", "Jefferey Valley 2232, 1150-084",
                "PT54830354393672", CustomerMembership.REGULAR
                );

        // Add more customers in the future if needed

        return true;
    }

    private void register(
            String firstName, String lastName, String email, String password, String phoneNumber, String position,
            String customerName, String address, String vat, CustomerMembership membership
    ) {
        if(!controller.makeRepresentative(
                firstName, lastName, email, password, phoneNumber, position
        )){
            LOGGER.warn("Assuming {} already exists", "representative");
            return;
        }

        if(!controller.registerCustomer(
                customerName, address, vat, CustomerMembership.REGULAR
        )){
            LOGGER.warn("Assuming {} already exists", "customer");
        }
    }


}
