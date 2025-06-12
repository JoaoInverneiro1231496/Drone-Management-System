package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.model.DomainEntity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.showProposalManagement.application.AddVideoController;
import shodrone.showProposalManagement.application.RegisterProposalController;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showRequestManagement.application.ListShowRequestController;
import shodrone.showRequestManagement.application.RegisterShowRequestController;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

public class ShowBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowBootstrapper.class);

    private static final RegisterShowRequestController requestController = new RegisterShowRequestController();
    private static final RegisterProposalController proposalController = new RegisterProposalController();
    private static final ListShowRequestController listController = new ListShowRequestController();
    private static final AddVideoController addVideoController = new AddVideoController();

    @Override
    public boolean execute() {
        Iterable<ShowProposalTemplate> templates = proposalController.templates();

        ShowProposalTemplate template1 = getElementByIdentity(templates, 1L);
        ShowProposalTemplate template2 = getElementByIdentity(templates, 2L);
        ShowProposalTemplate template3 = getElementByIdentity(templates, 3L);

        Iterable<Customer> customers = listController.getAllCustomers();

        register(getElementByIdentity(customers, VATNumber.valueOf("PT54830354393672")),
                "Jefferey Valley 2232, 1150-084", 20, 50,
                "10/05/2030", "21:30", 1000, "fileExample.pdf",
                CustomerMembership.REGULAR, template1
        );

        register(getElementByIdentity(customers, VATNumber.valueOf("PT50987654321098")),
                "Rua Verde 10, 1000-001 Lisboa", 25, 45,
                "15/06/2030", "20:00", 1200, "greenEvent.pdf",
                CustomerMembership.VIP, template2
        );

        register(getElementByIdentity(customers, VATNumber.valueOf("PT50765432109876")),
                "Avenida Central 55, 1200-500 Lisboa", 30, 60,
                "20/07/2030", "22:00", 1500, "freshRootsShow.pdf",
                CustomerMembership.REGULAR, template3
        );

        registerWithVideo(getElementByIdentity(customers, VATNumber.valueOf("PT50765432109876")),
                "Rua da Saúde 77, 1300-333 Lisboa", 18, 40,
                "01/08/2030", "19:30", 800, "bioShow.pdf",
                CustomerMembership.VIP, template1, "www.shodrone.com/simulation-video/bioShowIntro"
        );

        registerWithVideo(getElementByIdentity(customers, VATNumber.valueOf("PT50223344556677")),
                "Travessa Boa Esperança 18, 1400-444 Lisboa", 22, 55,
                "12/09/2030", "21:00", 950, "nutriEvent.pdf",
                CustomerMembership.REGULAR, template2, "www.shodrone.com/simulation-video/nutriShowTeaser"
        );

        return false;
    }

    private void register(
            Customer customer, String address, int height, int duration,
            String date, String time, int droneQtd, String descriptionFile,
            CustomerMembership customerMembership, ShowProposalTemplate template
    ) {

        if(!requestController.registerShowRequest(
                customer, address, height, duration, date, time, droneQtd, descriptionFile, customerMembership
        )) {
            LOGGER.warn("Assuming {} already exists", "request");
            return;
        }

        ShowRequest request = getLastElement(listController.getShowRequests(customer));

        if(!proposalController.registerProposal(
                request, address, height, duration, date, time, droneQtd, template
        )) {
            LOGGER.warn("Assuming {} already exists", "proposal");
        }
    }

    private void registerWithVideo(
            Customer customer, String address, int height, int duration,
            String date, String time, int droneQtd, String descriptionFile,
            CustomerMembership customerMembership, ShowProposalTemplate template, String video
    ) {
        // Add the show
        register(
                customer, address, height, duration, date, time, droneQtd, descriptionFile, customerMembership, template
        );

        // Add the video
        ShowProposal proposal = getLastElement(addVideoController.getProposals(customer));
        addVideoController.addVideo(proposal, video);
    }

    private static <T> T getLastElement(final Iterable<T> elements) {
        T lastElement = null;

        for (T element : elements) {
            lastElement = element;
        }

        return lastElement;
    }

    private static <T extends DomainEntity<I>, I extends Comparable<I>> T getElementByIdentity(final Iterable<T> elements, final I identity) {
        for (T element : elements) {
            if (element.identity().compareTo(identity) == 0) {
                return element;
            }
        }

        return null;
    }

}
