package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Application service for retrieving and filtering {@link ShowRequest} entities.
 * <p>
 * This service allows fetching all show requests from the repository and filtering
 * them based on a specific {@link Customer}.
 * </p>
 */
public class FilterShowRequestService {
    private final ShowRequestRepository showRequestRepository;

    /**
     * Constructs a {@code FilterShowRequestService} with the specified repository.
     *
     * @param showRequestRepository the repository to retrieve show requests from
     */
    public FilterShowRequestService(ShowRequestRepository showRequestRepository) {
        this.showRequestRepository = showRequestRepository;
    }

    /**
     * Retrieves all {@link ShowRequest} instances stored in the system.
     *
     * @return an iterable collection of all show requests
     */
    public Iterable<ShowRequest> getAllShowRequests() {
        return this.showRequestRepository.findAll();
    }

    /**
     * Filters a given iterable of show requests to return only those associated with a specific customer.
     *
     * @param showRequests the iterable collection of show requests to filter
     * @param customer     the customer used as a filter criterion
     * @return a list of show requests linked to the given customer
     */
    public static List<ShowRequest> filterShowRequests(Iterable<ShowRequest> showRequests, Customer customer) {
        List<ShowRequest> filteredShowRequests = new ArrayList<>();

        for (ShowRequest showRequest : showRequests) {
            if(showRequest.getCustomer().sameAs(customer)){
                filteredShowRequests.add(showRequest);
            }
        }
        return filteredShowRequests;
    }
}
