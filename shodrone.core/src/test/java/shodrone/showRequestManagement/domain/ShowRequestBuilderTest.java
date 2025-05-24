package shodrone.showRequestManagement.domain;

import eapli.framework.infrastructure.authz.domain.model.NilPasswordPolicy;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.SystemUserBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shodrone.common.domain.Address;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.common.domain.ShowDuration;
import shodrone.common.domain.ShowPlace;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.customerManagement.domain.CustomerName;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.userManagement.domain.ShodroneRoles;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.domain.ShodroneUserFactory;

import static org.junit.jupiter.api.Assertions.*;

class ShowRequestBuilderTest {
    private Customer customer;
    private ShodroneUser user;
    private ShowPlace place;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowRequestDescriptionFile descriptionFile;

    @BeforeEach
    void setUp() {
        customer = new Customer(CustomerName.valueOf("Test"),
                Address.valueOf("Address"),
                VATNumber.valueOf("PT123456789"),
                CustomerMembership.REGULAR
        );

        place = ShowPlace.valueOf(Address.valueOf("Loc"), 100);
        duration = ShowDuration.valueOf(30);
        date = ShowDate.valueOf("25/08/2025", "20:00");
        droneQtd = ShowDroneQtd.valueOf(20);
        descriptionFile = ShowRequestDescriptionFile.valueOf("description.txt");

        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("email@example.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        user = ShodroneUserFactory.makeUser(systemUser, "+351912345678");
    }

    @Test
    void buildWithAllValueObjectsShouldCreateShowRequest() {
        ShowRequest showRequest = new ShowRequestBuilder().
                withCustomer(customer).
                withDate(date).
                withPlace(place).
                withDuration(duration).
                withDroneQtd(droneQtd).
                withDescriptionFile(descriptionFile).
                withShodroneUser(user).
                withCustomerMembership(CustomerMembership.REGULAR).
                build();

        assertNotNull(showRequest);
        assertEquals(customer, showRequest.getCustomer());
        assertEquals(place, showRequest.getPlace());
        assertEquals(duration, showRequest.getDuration());
        assertEquals(date, showRequest.getRequestDate());
        assertEquals(droneQtd, showRequest.getDroneQtd());
        assertEquals(descriptionFile, showRequest.getDescriptionFile());
        assertEquals(user, showRequest.getShodroneUser());
    }

    @Test
    void buildUsingPrimitivesAndStringsShouldCreateShowRequest() {
        String dateStr = "25/08/2026";
        String timeStr = "20:00";

        ShowRequest showRequest = new ShowRequestBuilder().
                withCustomer(customer).
                withPlace("Loc", 50).
                withDuration(30).
                withDroneQtd(40).
                withDate(dateStr, timeStr).
                withDescriptionFile("test.txt").
                withShodroneUser(user).
                withCustomerMembership(CustomerMembership.REGULAR).
                build();

        assertNotNull(showRequest);
        assertEquals(customer, showRequest.getCustomer());
        assertEquals("Loc", showRequest.getPlace().getAddress().toString());
        assertEquals(dateStr, showRequest.getRequestDate().dateToString());
        assertEquals(timeStr, showRequest.getRequestDate().getTime().toString());
        assertEquals("30 minutes", showRequest.getDuration().toString());
        assertEquals("DroneQtd: 40", showRequest.getDroneQtd().toString());
        assertEquals("ShowRequestDescriptionFile [fileName=test.txt]", showRequest.getDescriptionFile().toString());
        assertEquals(user, showRequest.getShodroneUser());
    }

    @Test
    void buildShouldFailWhenMissingMandatoryFields() {
        ShowRequestBuilder showRequest = new ShowRequestBuilder().
                withCustomer(customer).
                withDuration(duration).
                withDroneQtd(droneQtd).
                withDate(date).
                withDescriptionFile(descriptionFile).
                withCustomerMembership(CustomerMembership.REGULAR);

        assertThrows(IllegalArgumentException.class, showRequest::build);
    }

    @Test
    void withNullCustomerShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withCustomer(null));
    }

    @Test
    void withNullPlaceShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withPlace(null));
    }

    @Test
    void withNullDurationShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withDuration(null));
    }

    @Test
    void withNullDateShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withDate(null));
    }

    @Test
    void withNullDroneQtdShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withDroneQtd(null));
    }

    @Test
    void withNullDescriptionFileShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withDescriptionFile((ShowRequestDescriptionFile) null));
    }

    @Test
    void withNullShodroneUserShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withShodroneUser(null));
    }

    @Test
    void withNullCustomerMembershipShouldThrow() {
        ShowRequestBuilder builder = new ShowRequestBuilder();

        assertThrows(IllegalArgumentException.class, () -> builder.withCustomerMembership(null));
    }
}
