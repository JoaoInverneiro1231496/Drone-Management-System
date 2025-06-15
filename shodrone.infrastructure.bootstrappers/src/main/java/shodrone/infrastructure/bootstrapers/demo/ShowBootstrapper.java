package shodrone.infrastructure.bootstrapers.demo;

import eapli.framework.actions.Action;
import eapli.framework.domain.model.DomainEntity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.util.Pair;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.figureManagement.application.CatalogController;
import shodrone.figureManagement.domain.Figure;
import shodrone.infrastructure.bootstrapers.util.BootstrapperHelper;
import shodrone.showProposalManagement.application.AddDronesController;
import shodrone.showProposalManagement.application.AddFigureToProposalController;
import shodrone.showProposalManagement.application.AddVideoController;
import shodrone.showProposalManagement.application.RegisterProposalController;
import shodrone.showProposalManagement.domain.FigureEntry;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showRequestManagement.application.ListShowRequestController;
import shodrone.showRequestManagement.application.RegisterShowRequestController;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static shodrone.infrastructure.bootstrapers.util.BootstrapperHelper.getElementByIdentity;

public class ShowBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(ShowBootstrapper.class);

    private static final RegisterShowRequestController requestController = new RegisterShowRequestController();
    private static final RegisterProposalController proposalController = new RegisterProposalController();
    private static final ListShowRequestController listController = new ListShowRequestController();
    private static final AddVideoController addVideoController = new AddVideoController();
    private static final AddDronesController addDronesController = new AddDronesController();
    private static final AddFigureToProposalController addFigureController = new AddFigureToProposalController();
    private static final CatalogController catalogController = new CatalogController();

    @Override
    public boolean execute() {
        Iterable<ShowProposalTemplate> templates = proposalController.templates();

        ShowProposalTemplate template1 = BootstrapperHelper.getElementByIdentity(templates, 1L);
        ShowProposalTemplate template2 = BootstrapperHelper.getElementByIdentity(templates, 2L);
        ShowProposalTemplate template3 = BootstrapperHelper.getElementByIdentity(templates, 3L);

        Iterable<Customer> customers = listController.getAllCustomers();

        register(getElementByIdentity(customers, VATNumber.valueOf("PT54830354393672")),
                "Jefferey Valley 2232, 1150-084", 20, "41°9'38.9\"N 8°36'38.7\"W", 50,
                "10/05/2030", "21:30", 1000, "fileExample.pdf",
                CustomerMembership.REGULAR, template1
        );

        register(getElementByIdentity(customers, VATNumber.valueOf("PT50987654321098")),
                "Rua Verde 10, 1000-001 Lisboa", 25, "41°9'38.9\"N 8°36'38.7\"W", 45,
                "15/06/2030", "20:00", 1200, "greenEvent.pdf",
                CustomerMembership.VIP, template2
        );

        register(getElementByIdentity(customers, VATNumber.valueOf("PT50765432109876")),
                "Avenida Central 55, 1200-500 Lisboa", 30, "41°9'38.9\"N 8°36'38.7\"W", 60,
                "20/07/2030", "22:00", 1500, "freshRootsShow.pdf",
                CustomerMembership.REGULAR, template3
        );

        registerWithVideo(getElementByIdentity(customers, VATNumber.valueOf("PT50765432109876")),
                "Rua da Saúde 77, 1300-333 Lisboa", 18, "41°9'38.9\"N 8°36'38.7\"W", 40,
                "01/08/2030", "19:30", 800, "bioShow.pdf",
                CustomerMembership.VIP, template1, "www.shodrone.com/simulation-video/bioShowIntro"
        );

        Iterable<DroneModel> models = addDronesController.getDroneModels();
        DroneModel model1 = BootstrapperHelper.getElementByIdentity(models, 1L);

        Iterable<Figure> figures = catalogController.getPublicCatalog();
        Figure figure1 = BootstrapperHelper.getElementByIdentity(figures, 1L);
        Figure figure2 = BootstrapperHelper.getElementByIdentity(figures, 2L);
        Figure figure3 = BootstrapperHelper.getElementByIdentity(figures, 3L);

        registerFinalProposal(getElementByIdentity(customers, VATNumber.valueOf("PT50223344556677")),
                "Travessa Boa Esperança 18, 1400-444 Lisboa", 22, "41°9'38.9\"N 8°36'38.7\"W", 55,
                "12/09/2030", "21:00", 10, "nutriEvent.pdf",
                CustomerMembership.REGULAR, template2, "www.shodrone.com/simulation-video/nutriShowTeaser",
                List.of(Pair.of(model1, 5)),
                figure1, Map.of(model1.getName(), List.of("droneTypeA"))
        );

        return false;
    }

    private void register(
            Customer customer, String address, int height, String coordinates, int duration,
            String date, String time, int droneQtd, String descriptionFile,
            CustomerMembership customerMembership, ShowProposalTemplate template
    ) {

        if(!requestController.registerShowRequest(
                customer, address, height, duration, date, time, droneQtd, descriptionFile, customerMembership
        )) {
            LOGGER.warn("Assuming {} already exists", "request");
            return;
        }

        ShowRequest request = BootstrapperHelper.getLastElement(listController.getShowRequests(customer));

        if(!proposalController.registerProposal(
                request, address, height, coordinates, duration, date, time, droneQtd, template
        )) {
            LOGGER.warn("Assuming {} already exists", "proposal");
        }
    }

    private void registerWithVideo(
            Customer customer, String address, int height, String coordinates, int duration,
            String date, String time, int droneQtd, String descriptionFile,
            CustomerMembership customerMembership, ShowProposalTemplate template, String video
    ) {
        // Add the show
        register(
                customer, address, height, coordinates, duration, date, time, droneQtd, descriptionFile, customerMembership, template
        );

        // Add the video
        ShowProposal proposal = BootstrapperHelper.getLastElement(addVideoController.getProposals(customer));
        addVideoController.addVideo(proposal, video);
    }

    private void registerWithDroneModels(
            Customer customer, String address, int height, String coordinates, int duration,
            String date, String time, int droneQtd, String descriptionFile,
            CustomerMembership customerMembership, ShowProposalTemplate template, String video,
            List<Pair<DroneModel, Integer>> models
    ) {
        // Add the show
        registerWithVideo(
                customer, address, height, coordinates, duration, date, time, droneQtd, descriptionFile, customerMembership, template, video
        );

        // Add the last data
        ShowProposal proposal = BootstrapperHelper.getLastElement(addDronesController.getShowProposals(customer));
        for(Pair<DroneModel, Integer> model : models) {
            addDronesController.addDrones(proposal, model.getFirst(), model.getSecond());
        }
    }

    private void registerFinalProposal(
            Customer customer, String address, int height, String coordinates, int duration,
            String date, String time, int droneQtd, String descriptionFile,
            CustomerMembership customerMembership, ShowProposalTemplate template, String video,
            List<Pair<DroneModel, Integer>> models, Figure figure, Map<String, List<String>> modelTypeMap
    ) {
        // Add the show
        registerWithDroneModels(
                customer, address, height, coordinates, duration, date, time, droneQtd, descriptionFile, customerMembership, template, video,
                models
        );

            // Add the last data
            ShowProposal proposal = BootstrapperHelper.getLastElement(addDronesController.getShowProposals(customer));
            addFigureController.addFigureToProposal(proposal, figure, modelTypeMap);
    }

}