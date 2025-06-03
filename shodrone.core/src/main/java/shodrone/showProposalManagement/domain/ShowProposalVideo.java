package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * Represents a simulation video link associated with a show proposal.
 * <p>
 * This class ensures that the video link is valid according to a predefined pattern
 * and is never null or empty.
 * </p>
 */
@Embeddable
public class ShowProposalVideo implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * Regular expression to validate a basic URL or domain-based video link.
     */
    private static final Pattern VALID_LINK_REGEX = Pattern.compile("^(https?://)?[\\w.-]+(?:\\.[\\w.-]+)+(?:[/?][\\w\\-._~:?#@!$&'()*+,;=/]*)?$");

    @Column(name = "video")
    private String link;

    /**
     * Constructs a {@code ShowProposalVideo} with a validated video link.
     *
     * @param link the link of the video
     * @throws IllegalArgumentException if the link is null, empty, or does not match the expected format
     */
    protected ShowProposalVideo(String link) {
        Preconditions.nonEmpty(link, "Video link cannot be null nor empty");
        Preconditions.matches(VALID_LINK_REGEX, link, "Invalid video link: " + link);
        this.link = link;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected ShowProposalVideo() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code ShowProposalVideo} instance.
     *
     * @param link the link of the simulation video
     * @return a new {@code ShowProposalVideo} instance
     */
    public static ShowProposalVideo valueOf(String link) {
        return new ShowProposalVideo(link);
    }

    /**
     * Returns the simulation video link as a string.
     *
     * @return the link
     */
    @Override
    public String toString() {
        return link;
    }

    /**
     * Determines equality based on the link string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same video link value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShowProposalVideo)) return false;
        ShowProposalVideo that = (ShowProposalVideo) o;
        return this.link.equals(that.link);
    }

    /**
     * Returns a hash code based on the video link string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.link.hashCode();
    }
}