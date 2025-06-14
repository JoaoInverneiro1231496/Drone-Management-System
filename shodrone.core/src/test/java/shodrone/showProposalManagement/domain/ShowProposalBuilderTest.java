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

import static org.junit.jupiter.api.Assertions.*;

class ShowProposalBuilderTest {
    private ShowRequest request;
    private String address;
    private int height;
    private String coordinates;
    private int duration;
    private String date;
    private String time;
    private int droneQtd;
    private ShowProposalTemplate template;

    @BeforeEach
    void setup() {
        address = "123 Drone Street";
        height = 15;
        coordinates = "41°9'38.9\"N 8°36'38.7\"W";
        duration = 10;
        date = "10/10/2030";
        time = "10:10";
        droneQtd = 10;

        Customer customer = new Customer(CustomerName.valueOf("Test"),
                Address.valueOf("Address"),
                VATNumber.valueOf("PT123456789"),
                CustomerMembership.REGULAR
        );

        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("email@example.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();
        final ShodroneUser user = ShodroneUserFactory.makeUser(systemUser, "+351912345678");

        request = new ShowRequestBuilder().withCustomer(customer).withPlace(address, height).withDuration(duration)
                .withDate(date, time).withDroneQtd(droneQtd).withDescriptionFile(ShowRequestDescriptionFile.valueOf("description.txt"))
                .withCustomerMembership(CustomerMembership.REGULAR).withShodroneUser(user).build();

        ShowProposalPlugin showProposalPlugin = new ShowProposalPlugin(PluginName.valueOf("Show Proposal Plugin: PT EN ENVIP"), PluginFileName.valueOf("ShowProposal.g4"));

        template = TemplateFactory.makeTemplate("Template name", "template.txt", showProposalPlugin);
    }

    private ShowProposalBuilder validBuilder() {
        return new ShowProposalBuilder()
                .withShowRequest(request)
                .withPlace(address, height)
                .withCoordinates(coordinates)
                .withDuration(duration)
                .withDate(date, time)
                .withDroneQtd(droneQtd)
                .withTemplate(template);
    }

    @Test
    void buildProposalWithCorrectAddress() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(address, proposal.address());
    }

    @Test
    void buildProposalWithCorrectHeight() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(height, proposal.height());
    }

    @Test
    void buildProposalWithCorrectDuration() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(duration, proposal.duration());
    }

    @Test
    void buildProposalWithCorrectDate() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(date, proposal.date());
    }

    @Test
    void buildProposalWithCorrectTime() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(time, proposal.time());
    }

    @Test
    void buildProposalWithCorrectDroneQtd() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(droneQtd, proposal.droneQtd());
    }

    @Test
    void buildProposalWithCorrectTemplate() {
        ShowProposal proposal = validBuilder().build();
        assertEquals(template.name().toString(), proposal.templateName());
    }

    @Test
    void withPlaceObject() {
        ShowPlace place = ShowPlace.valueOf(Address.valueOf(address), height);

        ShowProposal proposal = new ShowProposalBuilder()
                .withShowRequest(request)
                .withPlace(place)
                .withCoordinates(coordinates)
                .withDuration(duration)
                .withDate(date, time)
                .withDroneQtd(droneQtd)
                .withTemplate(template)
                .build();

        assertEquals(place.getAddress().toString(), proposal.address());
    }

    @Test
    void withPlaceObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withPlace((ShowPlace) null));
    }

    @Test
    void withAddressObject() {
        Address addressObj = Address.valueOf(address);

        ShowProposal proposal = new ShowProposalBuilder()
                .withShowRequest(request)
                .withPlace(addressObj, height)
                .withCoordinates(coordinates)
                .withDuration(duration)
                .withDate(date, time)
                .withDroneQtd(droneQtd)
                .withTemplate(template)
                .build();

        assertEquals(addressObj.toString(), proposal.address());
    }

    @Test
    void withAddressObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withPlace((Address) null, height));
    }

    @Test
    void withDurationObject() {
        ShowDuration durationObj = ShowDuration.valueOf(duration);

        ShowProposal proposal = new ShowProposalBuilder()
                .withShowRequest(request)
                .withPlace(address, height)
                .withCoordinates(coordinates)
                .withDuration(durationObj)
                .withDate(date, time)
                .withDroneQtd(droneQtd)
                .withTemplate(template)
                .build();

        assertEquals(durationObj.value(), proposal.duration());
    }

    @Test
    void withDurationObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withDuration((ShowDuration) null));
    }

    @Test
    void withDateObject() {
        ShowDate dateObj = ShowDate.valueOf(date, time);

        ShowProposal proposal = new ShowProposalBuilder()
                .withShowRequest(request)
                .withPlace(address, height)
                .withCoordinates(coordinates)
                .withDuration(duration)
                .withDate(dateObj)
                .withDroneQtd(droneQtd)
                .withTemplate(template)
                .build();

        assertEquals(dateObj.dateToString(), proposal.date());
    }

    @Test
    void withDateObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withDate((ShowDate) null));
    }

    @Test
    void withDroneQtdObject() {
        ShowDroneQtd droneQtdObj = ShowDroneQtd.valueOf(droneQtd);

        ShowProposal proposal = new ShowProposalBuilder()
                .withShowRequest(request)
                .withPlace(address, height)
                .withCoordinates(coordinates)
                .withDuration(duration)
                .withDate(date, time)
                .withDroneQtd(droneQtdObj)
                .withTemplate(template)
                .build();

        assertEquals(droneQtdObj.value(), proposal.droneQtd());
    }

    @Test
    void withDroneQtdObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withDroneQtd((ShowDroneQtd) null));
    }

    @Test
    void withTemplateObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withTemplate((ShowProposalTemplate) null));
    }

    @Test
    void withRequestObjectNullShouldThrow() {
        ShowProposalBuilder builder = new ShowProposalBuilder();
        assertThrows(IllegalArgumentException.class, () -> builder.withShowRequest((ShowRequest) null));
    }
}