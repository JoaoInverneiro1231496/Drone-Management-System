package shodrone.common.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * A value object representing a phone number, stored in international E.164 format.
 * Ensures basic validation and normalization upon instantiation.
 */
@Embeddable
public class PhoneNumber implements ValueObject {
    private static final long serialVersionUID = 1L;

    /**
     * E.164 format: starts with '+' followed by 8 to 15 digits.
     */
    private static final Pattern VALID_PHONE_NUMBER = Pattern.compile("^\\+[1-9]\\d{1,14}$");

    /**
     * Normalized phone number string.
     */
    @Column(name = "phone_number", length = 20, nullable = false)
    private String number;

    /**
     * Constructs a PhoneNumber instance after validating and normalizing the input.
     *
     * @param number the raw input string representing the phone number
     * @throws IllegalArgumentException if the number is empty or does not match the E.164 format
     */
    protected PhoneNumber(final String number) {
        Preconditions.nonEmpty(number, "Phone number should neither be null nor empty");

        String normalized = normalize(number);
        Preconditions.matches(VALID_PHONE_NUMBER, normalized, "Phone number must follow the international standard");

        this.number = normalized;
    }

    /**
     * Protected no-args constructor required by JPA.
     */
    protected PhoneNumber() {
        // for ORM only
    }

    /**
     * Normalizes the phone number by removing spaces, dashes, and parentheses.
     *
     * @param input raw input phone number
     * @return normalized phone number string
     */
    private String normalize(String input) {
        // Remove spaces, dashes, parentheses
        return input.replaceAll("[\\s\\-()]", "");
    }

    /**
     * Factory method for creating an PhoneNumber instance.
     *
     * @param number the phone number string.
     * @return a new {@code PhoneNumber} instance.
     */
    public static PhoneNumber valueOf(final String number) {
        return new PhoneNumber(number);
    }

    /**
     * Returns the string representation of this phone number.
     *
     * @return the phone number string.
     */
    @Override
    public String toString() {
        return this.number;
    }

    /**
     * Determines if another object is equal to this phone number.
     *
     * @param o the object to compare with.
     * @return {@code true} if the objects are the same or contain the same phone number value.
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof PhoneNumber)) return false;
        final PhoneNumber that = (PhoneNumber) o;
        return this.number.equals(that.number);
    }

    /**
     * Computes the hash code of this phone number.
     *
     * @return the hash code.
     */
    @Override
    public int hashCode() {
        return this.number.hashCode();
    }
}
