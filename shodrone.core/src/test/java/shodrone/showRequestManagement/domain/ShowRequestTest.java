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

class ShowRequestTest {

    private Customer customer;
    private ShowPlace place;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowRequestDescriptionFile descriptionFile;
    private CustomerMembership membership;
    private ShodroneUser user;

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
        membership = CustomerMembership.REGULAR;

        final SystemUserBuilder userBuilder = new SystemUserBuilder(new NilPasswordPolicy(), new PlainTextEncoder());
        final SystemUser systemUser = userBuilder.withEmailAsUsername("email@example.com").withName("FirstName", "LastName")
                .withPassword("Password1").withRoles(ShodroneRoles.CUSTOMER).build();

        user = ShodroneUserFactory.makeUser(systemUser, "+351912345678");
    }

    @Test
    void showRequestShouldBeCreatedSuccessfully() {
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

        assertEquals(customer, showRequest.getCustomer());
        assertEquals(place, showRequest.getPlace());
        assertEquals(duration, showRequest.getDuration());
        assertEquals(date, showRequest.getRequestDate());
        assertEquals(ShowRequestStatus.PENDING, showRequest.getStatus());
        assertNotNull(showRequest.getHistory());
    }

    @Test
    void showRequestShouldThrowWhenChangingAfterAccepted(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

        showRequest.changeStatusToAccepted();

        assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDate(ShowDate.valueOf("25/11/2025", "21:00")));
        assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDuration(ShowDuration.valueOf(20)));
        assertThrows(IllegalArgumentException.class, ()-> showRequest.changePlace(ShowPlace.valueOf(Address.valueOf("newLoc"), 80)));
        assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDroneQtd(ShowDroneQtd.valueOf(40)));
        assertThrows(IllegalArgumentException.class, ()-> showRequest.changeDescriptionFile(ShowRequestDescriptionFile.valueOf("newDescription.txt")));
    }

    @Test
    void shouldAllowChangingDetailsWhenPending(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

        ShowDate newDate = ShowDate.valueOf("25/11/2025", "21:00");
        ShowDuration newDuration = ShowDuration.valueOf(40);
        ShowPlace newPlace = ShowPlace.valueOf(Address.valueOf("New Location"), 120);
        ShowDroneQtd newQtd = ShowDroneQtd.valueOf(25);
        ShowRequestDescriptionFile newFile = ShowRequestDescriptionFile.valueOf("updated.txt");

        showRequest.changeDate(newDate);
        showRequest.changeDuration(newDuration);
        showRequest.changePlace(newPlace);
        showRequest.changeDroneQtd(newQtd);
        showRequest.changeDescriptionFile(newFile);

        assertEquals(newDate, showRequest.getRequestDate());
        assertEquals(newDuration, showRequest.getDuration());
        assertEquals(newPlace, showRequest.getPlace());
    }

    @Test
    void shouldRecordHistoryEntries(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);
        int initialSize = showRequest.getHistoryList().size();

        showRequest.addHistoryEntry("Changed location ");
        showRequest.addHistoryEntry("Changed duration ");

        assertEquals(initialSize + 2, showRequest.getHistoryList().size());
        assertTrue(showRequest.getHistory().getDescription().contains("Changed duration"));
    }

    @Test
    void sameAsShouldReturnTrueForSameObject(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

        assertTrue(showRequest.sameAs(showRequest));
    }

    @Test
    void sameAsShouldReturnFalseForDifferentObject(){
        ShowRequest showRequest = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);
        ShowRequest showRequest2 = new ShowRequest(customer, place, duration, date, droneQtd, descriptionFile, membership, user);

        assertFalse(showRequest.sameAs(showRequest2.identity())); //different identity
    }
}
