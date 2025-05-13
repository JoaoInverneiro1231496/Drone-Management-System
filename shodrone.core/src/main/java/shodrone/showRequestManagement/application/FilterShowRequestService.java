package shodrone.showRequestManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.domain.Customer;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;

import java.util.ArrayList;
import java.util.List;

public class FilterShowRequestService {
    private final ShowRequestRepository showRequestRepository;

    public FilterShowRequestService(ShowRequestRepository showRequestRepository) {
        this.showRequestRepository = showRequestRepository;
    }

    public Iterable<ShowRequest> getAllShowRequests() {
        return this.showRequestRepository.findAll();
    }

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
