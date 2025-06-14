package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.DomainFactory;
import eapli.framework.validations.Preconditions;
import shodrone.common.domain.Address;
import shodrone.common.domain.ShowDroneQtd;
import shodrone.common.domain.ShowDuration;
import shodrone.common.domain.ShowPlace;
import shodrone.showRequestManagement.domain.ShowDate;
import shodrone.showRequestManagement.domain.ShowRequest;
import shodrone.templateManagement.domain.ShowProposalTemplate;

/**
 * A builder for constructing instances of {@link ShowProposal}.
 */
public class ShowProposalBuilder implements DomainFactory<ShowProposal> {
    private ShowPlace place;
    private Coordinates coordinates;
    private ShowDuration duration;
    private ShowDate date;
    private ShowDroneQtd droneQtd;
    private ShowProposalTemplate template;
    private ShowRequest showRequest;

    /**
     * Sets the place of the show using an address string and height.
     *
     * @param address the string address
     * @param height  the height in meters
     * @return the current builder instance
     */
    public ShowProposalBuilder withPlace(String address, int height) {
        return this.withPlace(Address.valueOf(address), height);
    }

    /**
     * Sets the place of the show using an {@link Address} object and height.
     *
     * @param address the address
     * @param height  the height in meters
     * @return the current builder instance
     */
    public ShowProposalBuilder withPlace(Address address, int height) {
        this.place = ShowPlace.valueOf(address, height);
        return this;
    }

    /**
     * Sets the place of the show using a {@link ShowPlace} instance.
     *
     * @param place the place for the show
     * @return the current builder instance
     */
    public ShowProposalBuilder withPlace(ShowPlace place) {
        Preconditions.nonNull(place);
        this.place = place;
        return this;
    }

    /**
     * Sets the gps coordinates of the show
     *
     * @param coordinates the string gps coordinates
     * @return the current builder instance
     */
    public ShowProposalBuilder withCoordinates(String coordinates) {
        this.coordinates = Coordinates.valueOf(coordinates);
        return this;
    }

    /**
     * Sets the gps coordinates of the show using an {@link Coordinates} object
     *
     * @param coordinates the gps coordinates
     * @return the current builder instance
     */
    public ShowProposalBuilder withCoordinates(Coordinates coordinates) {
        Preconditions.nonNull(coordinates);
        this.coordinates = coordinates;
        return this;
    }

    /**
     * Sets the duration of the show in minutes.
     *
     * @param minutes the duration in minutes
     * @return the current builder instance
     */
    public ShowProposalBuilder withDuration(int minutes) {
        this.duration = ShowDuration.valueOf(minutes);
        return this;
    }

    /**
     * Sets the duration of the show using a {@link ShowDuration} instance.
     *
     * @param duration the show duration
     * @return the current builder instance
     */
    public ShowProposalBuilder withDuration(ShowDuration duration) {
        Preconditions.nonNull(duration);
        this.duration = duration;
        return this;
    }

    /**
     * Sets the date and time of the show using strings.
     *
     * @param date the date string (e.g., "01/06/2025")
     * @param time the time string (e.g., "20:30")
     * @return the current builder instance
     */
    public ShowProposalBuilder withDate(String date, String time) {
        this.date = ShowDate.valueOf(date, time);
        return this;
    }

    /**
     * Sets the date and time of the show using a {@link ShowDate} instance.
     *
     * @param date the show date
     * @return the current builder instance
     */
    public ShowProposalBuilder withDate(ShowDate date) {
        Preconditions.nonNull(date);
        this.date = date;
        return this;
    }

    /**
     * Sets the number of drones for the show.
     *
     * @param droneQtd the number of drones
     * @return the current builder instance
     */
    public ShowProposalBuilder withDroneQtd(int droneQtd) {
        this.droneQtd = ShowDroneQtd.valueOf(droneQtd);
        return this;
    }

    /**
     * Sets the number of drones for the show using a {@link ShowDroneQtd} instance.
     *
     * @param droneQtd the drone quantity
     * @return the current builder instance
     */
    public ShowProposalBuilder withDroneQtd(ShowDroneQtd droneQtd) {
        Preconditions.nonNull(droneQtd);
        this.droneQtd = droneQtd;
        return this;
    }

    /**
     * Sets the template used for the proposal.
     *
     * @param template the show proposal template
     * @return the current builder instance
     */
    public ShowProposalBuilder withTemplate(ShowProposalTemplate template) {
        Preconditions.nonNull(template);
        this.template = template;
        return this;
    }

    /**
     * Sets the show request from which this proposal originates.
     *
     * @param showRequest the associated show request
     * @return the current builder instance
     */
    public ShowProposalBuilder withShowRequest(ShowRequest showRequest) {
        Preconditions.nonNull(showRequest);
        this.showRequest = showRequest;
        return this;
    }

    /**
     * Constructs a new {@link ShowProposal} instance using the values provided to the builder.
     *
     * @return a fully initialized {@code ShowProposal}
     * @throws IllegalArgumentException if any required field is missing
     */
    @Override
    public ShowProposal build() {
        return new ShowProposal(this.showRequest, this.place, this.coordinates, this.duration, this.date, this.droneQtd, this.template);
    }
}
