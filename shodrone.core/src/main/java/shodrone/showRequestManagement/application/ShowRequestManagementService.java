package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.common.domain.Address;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.showRequestManagement.domain.*;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.List;

public class ShowRequestManagementService {
    private final ShowRequestBuilder showRequestBuilder;
    private final ShowRequestRepository showRequestRepository;

    private final ShodroneUserRepository shodroneUserRepository;
    private final CustomerRepository customerRepository;

    public ShowRequestManagementService(ShowRequestBuilder showRequestBuilder, ShowRequestRepository showRequestRepository, ShodroneUserRepository shodroneUserRepository, CustomerRepository customerRepository) {
        this.showRequestBuilder = showRequestBuilder;
        this.showRequestRepository = showRequestRepository;
        this.shodroneUserRepository = shodroneUserRepository;
        this.customerRepository = customerRepository;
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return this.shodroneUserRepository.findBySystemUser(systemUser);
    }

    public Iterable<Customer> getCustomers() {
        return this.customerRepository.findAll();
    }

    public ShowRequest registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership, SystemUser systemUser) {
        this.showRequestBuilder.withCustomer(customer).withPlace(address, height).withDuration(duration).withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(descriptionFile).withCustomerMembership(customerMembership).withShodroneUser(getShodroneUser(systemUser));
        ShowRequest showRequest = this.showRequestBuilder.build();
        return this.showRequestRepository.save(showRequest);
    }

    public ShowRequest changeShowRequest(ShowRequest showRequest , String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile) {

        String editedHistory = "";

        if(address != null && height != -1) {
            ShowPlace newPlace = ShowPlace.valueOf(Address.valueOf(address), height);
            showRequest.changePlace(newPlace);

            editedHistory += "Changed Show Place; ";
        }

        if(duration != -1) {
            ShowDuration newDuration = ShowDuration.valueOf(duration);
            showRequest.changeDuration(newDuration);

            editedHistory += "Changed Show Duration; ";
        }

        if(date != null && time != null) {
            ShowDate newDate = ShowDate.valueOf(date, time);
            showRequest.changeDate(newDate);

            editedHistory += "Changed Show Date; ";
        }

        if(droneQtd != -1) {
            ShowDroneQtd newDroneQtd = ShowDroneQtd.valueOf(droneQtd);
            showRequest.changeDroneQtd(newDroneQtd);

            editedHistory += "Changed Show DroneQtd; ";
        }

        if(descriptionFile != null) {
            ShowRequestDescriptionFile newDescriptionFile = ShowRequestDescriptionFile.valueOf(descriptionFile);
            showRequest.changeDescriptionFile(newDescriptionFile);

            editedHistory += "Changed Show Description File; ";
        }

        if(editedHistory != null) {
            showRequest.addHistoryEntry(editedHistory);
        }

        return this.showRequestRepository.save(showRequest);
    }
}
