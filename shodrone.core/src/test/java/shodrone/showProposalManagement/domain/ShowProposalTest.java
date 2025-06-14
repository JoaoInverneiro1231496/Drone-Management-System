package shodrone.showProposalManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.*;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.domain.CustomerName;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.domain.ModelName;
import shodrone.figureManagement.domain.*;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.showRequestManagement.domain.ShowDate;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.showRequestManagement.domain.ShowRequestBuilder;
import shodrone.showRequestManagement.domain.ShowRequestDescriptionFile;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.domain.TemplateFactory;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.domain.ShodroneUserFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShowProposalTest {
    private ShowRequest request;
    private ShowPlace place;
    private Coordinates coordinates;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowProposalTemplate template;
    private Customer customer;
    private String customerVAT;
    private ShowProposalVideo video;
    private DroneModelEntry modelEntry;
    private FigureEntry figureEntry;
    private ShowProposalDocument document;

    @BeforeEach
    void setup() {
        place = ShowPlace.valueOf(Address.valueOf("123 Drone Street"), 15);
        duration = ShowDuration.valueOf(10);
        date = ShowDate.valueOf("10/10/2030", "10:20");
        droneQtd = ShowDroneQtd.valueOf(10);
        coordinates = Coordinates.valueOf("41°9'38.9\"N 8°36'38.7\"W");

        customerVAT = "PT123456789";
        customer = new Customer(CustomerName.valueOf("Test"),
                Address.valueOf("Address"),
                VATNumber.valueOf(customerVAT),
                CustomerMembership.REGULAR
        );

        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("email@example.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();
        final ShodroneUser user = ShodroneUserFactory.makeUser(systemUser, "+351912345678");

        request = new ShowRequestBuilder().withCustomer(customer).withPlace(place).withDuration(duration)
                .withDate(date).withDroneQtd(droneQtd).withDescriptionFile(ShowRequestDescriptionFile.valueOf("description.txt"))
                .withCustomerMembership(CustomerMembership.REGULAR).withShodroneUser(user).build();

        ShowProposalPlugin showProposalPlugin = new ShowProposalPlugin(PluginName.valueOf("Show Proposal Plugin: PT EN ENVIP"), PluginFileName.valueOf("ShowProposal.g4"));

        template = TemplateFactory.makeTemplate("Template name", "template.txt", showProposalPlugin);
        video = ShowProposalVideo.valueOf("example.com/video");

        modelEntry = new DroneModelEntry(new DroneModel(ModelName.valueOf("TestModel_A1")), ShowDroneQtd.valueOf(5));

        FigureTest figureTest = new FigureTest();
        figureTest.setUp();
        figureEntry = new FigureEntry(figureTest.createFigure(), new FigurePosition(1), List.of(new DroneTypeModel(modelEntry, DroneType.valueOf("droneTypeA"))));

        document = new ShowProposalDocument("generatedDocument.txt");
    }

    private void completeShowProposal(ShowProposal proposal){
        addModelsandFigures(proposal);
        proposal.addVideo(video);
    }

    private void addModelsandFigures(ShowProposal proposal){
        proposal.addFigureEntry(figureEntry);
        proposal.addDroneModelEntry(modelEntry);
    }


    private ShowProposal createOpenProposal() {
        return new ShowProposal(request, place, coordinates, duration, date, droneQtd, template);
    }

    @Test
    void proposalShouldContainProvidedAddress() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(place.getAddress().toString(), proposal.address());
    }

    @Test
    void proposalShouldContainProvidedHeight() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(place.getHeight(), proposal.height());
    }

    @Test
    void proposalShouldContainProvidedDuration() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(duration.value(), proposal.duration());
    }

    @Test
    void proposalShouldContainProvidedDate() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(date.dateToString(), proposal.date());
    }

    @Test
    void proposalShouldContainProvidedTime() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(date.timeToString(), proposal.time());
    }

    @Test
    void proposalShouldContainProvidedDroneQuantity() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(droneQtd.value(), proposal.droneQtd());
    }

    @Test
    void proposalShouldContainProvidedTemplateName() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(template.name().toString(), proposal.templateName());
    }

    @Test
    void proposalShouldContainProvidedTemplateFile() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(template.format().toString(), proposal.templateFileName());
    }

    @Test
    void proposalStatusShouldBeOpenOnCreation() {
        ShowProposal proposal = createOpenProposal();
        assertEquals(ShowProposalStatus.OPEN.toString(), proposal.status());
    }

    @Test
    void creatingProposalWithoutRequestShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(null, place, coordinates, duration, date, droneQtd, template)
        );
    }

    @Test
    void creatingProposalWithoutPlaceShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(request, null, coordinates, duration, date, droneQtd, template)
        );
    }

    @Test
    void creatingProposalWithoutCoordinatesShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(request, place, null, duration, date, droneQtd, template)
        );
    }

    @Test
    void creatingProposalWithoutDurationShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(request, place, coordinates, null, date, droneQtd, template)
        );
    }

    @Test
    void creatingProposalWithoutDateShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(request, place, coordinates, duration, null, droneQtd, template)
        );
    }

    @Test
    void creatingProposalWithoutDroneQtdShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(request, place, coordinates, duration, date, null, template)
        );
    }

    @Test
    void creatingProposalWithoutTemplateShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () ->
                new ShowProposal(request, place, coordinates, duration, date, droneQtd, null)
        );
    }

    @Test
    void retrievingVideoWithoutVideoShouldThrowException() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalArgumentException.class, proposal::video);
    }

    @Test
    void testShouldSetStatusToTested() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        assertEquals(ShowProposalStatus.TESTED.toString(), proposal.status());
    }

    @Test
    void testShouldThrowIfNotOpen() {
        ShowProposal proposal = createOpenProposal();
        proposal.close();
        assertThrows(IllegalStateException.class, proposal::test);
    }

    @Test
    void sendShouldSetStatusToSent() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        assertEquals(ShowProposalStatus.SENT.toString(), proposal.status());
    }

    @Test
    void isCompletedShoudBeTrueIfCompleted() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        assertTrue(proposal.isCompleted());
    }
    @Test
    void isCompletedShoudBeFalseIfNoVideoAdded() {
        ShowProposal proposal = createOpenProposal();
        proposal.addFigureEntry(figureEntry);
        proposal.addDroneModelEntry(modelEntry);
        assertFalse(proposal.isCompleted());
    }
    @Test
    void isCompletedShoudBeFalseIfNoDronesAdded() {
        ShowProposal proposal = createOpenProposal();
        proposal.addVideo(video);
        proposal.addFigureEntry(figureEntry);
        assertFalse(proposal.isCompleted());
    }
    @Test
    void isCompletedShoudBeFalseIfNoFiguresAdded() {
        ShowProposal proposal = createOpenProposal();
        proposal.addVideo(video);
        proposal.addDroneModelEntry(modelEntry);
        assertFalse(proposal.isCompleted());
    }

    @Test
    void sendShouldThrowIfNotTested() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalStateException.class, proposal::send);
    }

    @Test
    void sendShouldThrowIfDoesntHaveDocument() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        assertThrows(IllegalStateException.class, proposal::send);
    }

    @Test
    void acceptShouldSetStatusToAccepted() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        proposal.accept();
        assertEquals(ShowProposalStatus.ACCEPTED.toString(), proposal.status());
    }

    @Test
    void acceptShouldThrowIfNotSent() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalStateException.class, proposal::accept);
    }

    @Test
    void scheduleShouldSetStatusToScheduled() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        proposal.accept();
        proposal.schedule();
        assertEquals(ShowProposalStatus.SCHEDULED.toString(), proposal.status());
    }

    @Test
    void scheduleShouldThrowIfNotAccepted() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalStateException.class, proposal::schedule);
    }

    @Test
    void declineShouldSetStatusToDeclined() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        proposal.decline();
        assertEquals(ShowProposalStatus.DECLINED.toString(), proposal.status());
    }

    @Test
    void declineShouldThrowIfNotSent() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalStateException.class, proposal::decline);
    }

    @Test
    void closeShouldSetStatusToClosed() {
        ShowProposal proposal = createOpenProposal();
        proposal.close();
        assertEquals(ShowProposalStatus.CLOSED.toString(), proposal.status());
    }

    @Test
    void closeShouldThrowIfSent() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        assertThrows(IllegalStateException.class, proposal::close);
    }

    @Test
    void sameAsShouldReturnTrueForSameObject() {
        ShowProposal proposal = createOpenProposal();
        assertTrue(proposal.sameAs(proposal));
    }

    @Test
    void identityReturnsNullBeforePersistence() {
        ShowProposal proposal = createOpenProposal();
        assertNull(proposal.identity());
    }

    @Test
    void addVideoShouldSetVideoWhenOpen() {
        ShowProposal proposal = createOpenProposal();
        proposal.addVideo(video);
        assertEquals(video.toString(), proposal.video());
    }

    @Test
    void addVideoShouldSetVideoWhenTested() {
        ShowProposal proposal = createOpenProposal();
        addModelsandFigures(proposal);
        proposal.test();
        proposal.addVideo(video);
        assertEquals(video.toString(), proposal.video());
    }

    @Test
    void addVideoShouldThrowIfVideoIsNull() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalArgumentException.class, () -> proposal.addVideo(null));
    }

    @Test
    void addVideoShouldThrowIfVideoAlreadyExists() {
        ShowProposal proposal = createOpenProposal();
        proposal.addVideo(video);
        assertThrows(IllegalArgumentException.class, () -> proposal.addVideo(video));
    }

    @Test
    void addVideoShouldThrowIfStatusNotOpenOrTested() {
        ShowProposal proposal = createOpenProposal();
        proposal.close();
        assertThrows(IllegalArgumentException.class, () -> proposal.addVideo(video));
    }

    @Test
    void isForCustomerReturnsTrueWhenVatMatches() {
        ShowProposal proposal = createOpenProposal();
        assertTrue(proposal.isForCustomer(customerVAT));
    }

    @Test
    void isForCustomerReturnsFalseWhenVatDoesNotMatch() {
        ShowProposal proposal = createOpenProposal();
        assertFalse(proposal.isForCustomer("NON MATCHING VAT"));
    }

    @Test
    void isForCustomerThrowsWhenVatIsNull() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalArgumentException.class, () -> proposal.isForCustomer(null));
    }

    @Test
    void isForCustomerThrowsWhenVatIsEmpty() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalArgumentException.class, () -> proposal.isForCustomer(""));
    }

    @Test
    void hasVideoReturnsFalseWhenNoVideoIsSet() {
        ShowProposal proposal = createOpenProposal();
        assertFalse(proposal.hasVideo());
    }

    @Test
    void hasVideoReturnsTrueWhenVideoIsSet() {
        ShowProposal proposal = createOpenProposal();
        proposal.addVideo(ShowProposalVideo.valueOf("example.com/video"));
        assertTrue(proposal.hasVideo());
    }

    @Test
    void isAcceptedReturnsTrueWhenAcceptedIsSet() {
        ShowProposal proposal = createOpenProposal();
        completeShowProposal(proposal);
        proposal.test();
        proposal.addDocument(document);
        proposal.send();
        proposal.accept();
        assertTrue(proposal.isAccepted());
    }

    @Test
    void isAcceptedReturnsFalseWhenAcceptedIsNotSet() {
        ShowProposal proposal = createOpenProposal();
        assertFalse(proposal.isAccepted());
    }

    @Test
    void addDroneModelEntryShouldSetWhenOpen(){
        ShowProposal proposal = createOpenProposal();
        assertTrue(proposal.addDroneModelEntry(modelEntry));

    }

    @Test
    void addDroneModelEntryShouldThrowIfEntryIsNull() {
        ShowProposal proposal = createOpenProposal();
        assertThrows(IllegalArgumentException.class, () -> proposal.addDroneModelEntry(null));
    }

    @Test
    void addDroneModelEntryShouldThrowIfStatusNotOpen() {
        ShowProposal proposal = createOpenProposal();
        proposal.close();
        assertThrows(IllegalArgumentException.class, () -> proposal.addDroneModelEntry(modelEntry));
    }

    @Test
    void addDroneModelEntryExceedingLimitShouldThrow(){
        ShowProposal proposal = createOpenProposal();
        proposal.addDroneModelEntry(modelEntry);
        assertThrows(IllegalArgumentException.class,
                () -> proposal.addDroneModelEntry(DroneModelEntry.valueOf(new DroneModel(
                        ModelName.valueOf("AnotherTestModel")), 8)));
    }

}