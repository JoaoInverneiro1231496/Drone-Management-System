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

/**
 * Application service that handles the creation and modification of {@link ShowRequest} entities.
 * <p>
 * This service coordinates the building of new show requests and the updating of existing ones.
 * It ensures that changes are persisted and that any modifications to a request are properly
 * tracked via history records.
 * </p>
 */
public class ShowRequestManagementService {
    private final ShowRequestBuilder showRequestBuilder;
    private final ShowRequestRepository showRequestRepository;

    /**
     * Constructs the service with required dependencies.
     *
     * @param showRequestBuilder     the builder used to construct new {@code ShowRequest} instances
     * @param showRequestRepository  the repository for persisting show requests
     */
    public ShowRequestManagementService(ShowRequestBuilder showRequestBuilder, ShowRequestRepository showRequestRepository) {
        this.showRequestBuilder = showRequestBuilder;
        this.showRequestRepository = showRequestRepository;
    }

    /**
     * Registers a new show request for a customer.
     *
     * @param customer             the customer making the request
     * @param address              the address where the show will take place
     * @param height               the height at which the show will occur
     * @param duration             the duration of the show in minutes
     * @param date                 the date of the show (format: yyyy-MM-dd)
     * @param time                 the time of the show (format: HH:mm)
     * @param droneQtd             the number of drones requested
     * @param descriptionFile      the name/path of the file describing the show
     * @param customerMembership   the customer's membership level
     * @param shodroneUser         the user initiating the request
     * @return the newly registered {@code ShowRequest}
     */
    public ShowRequest registerShowRequest(Customer customer, String address, int height, int duration, String date, String time, int droneQtd, String descriptionFile, CustomerMembership customerMembership, ShodroneUser shodroneUser) {
        this.showRequestBuilder.withCustomer(customer).withPlace(address, height).withDuration(duration).withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(descriptionFile).withCustomerMembership(customerMembership).withShodroneUser(shodroneUser);
        ShowRequest showRequest = this.showRequestBuilder.build();
        return this.showRequestRepository.save(showRequest);
    }

    /**
     * Updates an existing show request with new parameters.
     * Only non-null or non-negative fields are applied.
     * If any field is changed, a corresponding entry is added to the request history.
     *
     * @param showRequest      the original {@code ShowRequest} to modify
     * @param address          new address for the show (nullable)
     * @param height           new height (set -1 if unchanged)
     * @param duration         new duration (set -1 if unchanged)
     * @param date             new date (nullable)
     * @param time             new time (nullable)
     * @param droneQtd         new drone quantity (set -1 if unchanged)
     * @param descriptionFile  new description file name (nullable)
     * @return the updated {@code ShowRequest}
     */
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
