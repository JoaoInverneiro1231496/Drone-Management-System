package shodrone.showRequestManagement.application;

import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.showRequestManagement.domain.ShowDuration;
import shodrone.showRequestManagement.domain.ShowPlace;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.domain.ShowRequestBuilder;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;

public class ShowRequestManagementService {
    private final ShowRequestBuilder showRequestBuilder;
    private final ShowRequestRepository showRequestRepository;

    public ShowRequestManagementService(ShowRequestBuilder showRequestBuilder, ShowRequestRepository showRequestRepository) {
        this.showRequestBuilder = showRequestBuilder;
        this.showRequestRepository = showRequestRepository;
    }

    public ShowRequest registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership) {
        this.showRequestBuilder.withCustomer(customer).withPlace(address, height).withDuration(duration).withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(descriptionFile).withCustomerMembership(customerMembership);
        ShowRequest showRequest = this.showRequestBuilder.build();
        return this.showRequestRepository.save(showRequest);
    }
}
