package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.showRequestManagement.domain.ShowDuration;
import shodrone.showRequestManagement.domain.ShowPlace;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.domain.ShowRequestBuilder;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

public class ShowRequestManagementService {
    private final ShowRequestBuilder showRequestBuilder;
    private final ShowRequestRepository showRequestRepository;

    private final ShodroneUserRepository shodroneUserRepository;

    public ShowRequestManagementService(ShowRequestBuilder showRequestBuilder, ShowRequestRepository showRequestRepository, ShodroneUserRepository shodroneUserRepository) {
        this.showRequestBuilder = showRequestBuilder;
        this.showRequestRepository = showRequestRepository;
        this.shodroneUserRepository = shodroneUserRepository;
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return this.shodroneUserRepository.findBySystemUser(systemUser);
    }

    public ShowRequest registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership, SystemUser systemUser) {
        this.showRequestBuilder.withCustomer(customer).withPlace(address, height).withDuration(duration).withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(descriptionFile).withCustomerMembership(customerMembership).withShodroneUser(getShodroneUser(systemUser));
        ShowRequest showRequest = this.showRequestBuilder.build();
        return this.showRequestRepository.save(showRequest);
    }
}
