package shodrone.showRequestManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;
import shodrone.common.domain.Address;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.common.domain.ShowDuration;
import shodrone.common.domain.ShowPlace;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.domain.CustomerMembership;
import shodrone.userManagement.domain.ShodroneUser;

/**
 * Builder class for constructing {@link ShowRequest} instances.
 */
public class ShowRequestBuilder implements DomainFactory<ShowRequest>{
    private Customer customer;
    private ShowPlace place;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowRequestDescriptionFile descriptionFile;
    private CustomerMembership customerMembership;
    private ShodroneUser shodroneUser;

    /**
     * Sets the customer who made the show request.
     *
     * @param customer the customer
     * @return the current builder instance
     */
    public ShowRequestBuilder withCustomer(Customer customer) {
        Preconditions.nonNull(customer);
        this.customer = customer;
        return this;
    }

    /**
     * Sets the show place using a {@link ShowPlace} instance.
     *
     * @param place the show place
     * @return the current builder instance
     */
    public ShowRequestBuilder withPlace(ShowPlace place) {
        Preconditions.nonNull(place);
        this.place = place;
        return this;
    }

    /**
     * Sets the show place using an address and height.
     *
     * @param address the address of the show
     * @param height the height of the show location
     * @return the current builder instance
     */
    public ShowRequestBuilder withPlace(String address, int height) {
        this.place = ShowPlace.valueOf(Address.valueOf(address), height);
        return this;
    }

    /**
     * Sets the duration using a {@link ShowDuration} instance.
     *
     * @param duration the duration of the show
     * @return the current builder instance
     */
    public ShowRequestBuilder withDuration(ShowDuration duration) {
        Preconditions.nonNull(duration);
        this.duration = duration;
        return this;
    }

    /**
     * Sets the duration using the number of minutes.
     *
     * @param minutes duration in minutes
     * @return the current builder instance
     */
    public ShowRequestBuilder withDuration(int minutes) {
        this.duration = ShowDuration.valueOf(minutes);
        return this;
    }

    /**
     * Sets the show date using a {@link ShowDate} instance.
     *
     * @param date the show date
     * @return the current builder instance
     */
    public ShowRequestBuilder withDate(ShowDate date) {
        Preconditions.nonNull(date);
        this.date = date;
        return this;
    }

    /**
     * Sets the show date using string representations of the date and time.
     *
     * @param date date string in format dd/MM/yyyy
     * @param time time string in format HH:mm
     * @return the current builder instance
     */
    public ShowRequestBuilder withDate(String date, String time) {
        this.date = ShowDate.valueOf(date, time);
        return this;
    }

    /**
     * Sets the number of drones using a {@link ShowDroneQtd} instance.
     *
     * @param droneQtd the number of drones
     * @return the current builder instance
     */
    public ShowRequestBuilder withDroneQtd(ShowDroneQtd droneQtd) {
        Preconditions.nonNull(droneQtd);
        this.droneQtd = droneQtd;
        return this;
    }

    /**
     * Sets the number of drones using an integer.
     *
     * @param qtd the number of drones
     * @return the current builder instance
     */
    public ShowRequestBuilder withDroneQtd(int qtd){
        this.droneQtd = ShowDroneQtd.valueOf(qtd);
        return this;
    }

    /**
     * Sets the description file using a {@link ShowRequestDescriptionFile} instance.
     *
     * @param descriptionFile the description file
     * @return the current builder instance
     */
    public ShowRequestBuilder withDescriptionFile(ShowRequestDescriptionFile descriptionFile) {
        Preconditions.nonNull(descriptionFile);
        this.descriptionFile = descriptionFile;
        return this;
    }

    /**
     * Sets the description file using the filename.
     *
     * @param descriptionFile filename of the description document
     * @return the current builder instance
     */
    public ShowRequestBuilder withDescriptionFile(String descriptionFile) {
        this.descriptionFile = ShowRequestDescriptionFile.valueOf(descriptionFile);
        return this;
    }

    /**
     * Sets the customer's membership status.
     *
     * @param customerMembership the customer's membership
     * @return the current builder instance
     */
    public ShowRequestBuilder withCustomerMembership(CustomerMembership customerMembership) {
        Preconditions.nonNull(customerMembership);
        this.customerMembership = customerMembership;
        return this;
    }

    /**
     * Sets the {@link ShodroneUser} associated with the show request being built.
     * <p>
     *
     * @param shodroneUser the user responsible for creating or managing the show request
     * @return this {@code ShowRequestBuilder} instance for method chaining
     * @throws NullPointerException if {@code shodroneUser} is {@code null}
     */
    public ShowRequestBuilder withShodroneUser(ShodroneUser shodroneUser) {
        Preconditions.nonNull(shodroneUser);
        this.shodroneUser = shodroneUser;
        return this;
    }

    /**
     * Builds and returns the configured {@link ShowRequest} instance.
     *
     * @return a fully initialized {@code ShowRequest}
     * @throws NullPointerException if any required field is missing
     */
    @Override
    public ShowRequest build() {
        return new ShowRequest(this.customer,this.place,this.duration,this.date,this.droneQtd,this.descriptionFile,this.customerMembership,this.shodroneUser);
    }
}
