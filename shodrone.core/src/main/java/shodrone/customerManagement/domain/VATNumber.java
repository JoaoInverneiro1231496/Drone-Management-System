package shodrone.customerManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.regex.Pattern;

/**
 * A value object representing a VAT (Value-Added Tax) number.
 * <p>
 * This object is immutable and embeddable in JPA entities.
 * It enforces a basic validation rule: a 2-letter country code followed by alphanumeric characters.
 */
@Embeddable
public class VATNumber implements ValueObject, Comparable<VATNumber>{
    private static final long serialVersionUID = 1L;

    /**
     * Basic VAT format: 2 uppercase letters (country code) followed by 2-30 alphanumeric characters.
     */
    private static final Pattern VALID_VAT_REGEX = Pattern.compile("^[A-Z]{2}[A-Z0-9]{2,30}$", Pattern.CASE_INSENSITIVE);

    @Column(name = "vat_number")
    private String value;

    /**
     * Constructs a VAT number after validating its format.
     *
     * @param vatNumber the VAT number string.
     * @throws IllegalArgumentException if the input is null, empty, or does not match the expected pattern.
     */
    protected VATNumber(String vatNumber) {
        Preconditions.nonEmpty(vatNumber, "VAT number must not be null nor empty");
        Preconditions.matches(VALID_VAT_REGEX, vatNumber, "Invalid VAT number");
        this.value = vatNumber.toUpperCase();
    }

    /**
     * Protected no-args constructor for JPA.
     */
    protected VATNumber() {
        // for ORM only
    }

    /**
     * Factory method to create a new VATNumber instance.
     *
     * @param vatNumber the VAT number string.
     * @return a new {@code VATNumber} object.
     */
    public static VATNumber valueOf(final String vatNumber) {
        return new VATNumber(vatNumber);
    }

    /**
     * Returns the VAT number string.
     *
     * @return the VAT number.
     */
    @Override
    public String toString() {
        return this.value;
    }

    /**
     * Compares this VAT number to another based on their string value.
     *
     * @param o the other VAT number.
     * @return a negative integer, zero, or a positive integer as this VAT number
     *         is less than, equal to, or greater than the specified VAT number.
     */
    @Override
    public int compareTo(final VATNumber o) {
        return this.value.compareTo(o.value);
    }

    /**
     * Checks if this VAT number equals another object.
     *
     * @param o the object to compare.
     * @return {@code true} if both objects are VATNumbers with the same value.
     */
    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof VATNumber)) return false;
        VATNumber other = (VATNumber) o;
        return this.value.equals(other.value);
    }

    /**
     * Returns the hash code for this VAT number.
     *
     * @return the hash code.
     */
    @Override
    public int hashCode() {
        return this.value.hashCode();
    }
}
