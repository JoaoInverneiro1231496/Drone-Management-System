package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

@Embeddable
public class FigureKeyword implements ValueObject {


    private String keyword;

    /**
     * Constructs a {@code FigureKeyword} with a validated keyword.
     *
     * @param keyword the keyword of the Figure
     * @throws IllegalArgumentException if the keyword is null or empty
     */
    protected FigureKeyword(String keyword) {
        Preconditions.nonEmpty(keyword, "Keyword should neither be null nor empty");
        this.keyword = keyword;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected FigureKeyword() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code FigureKeyword} instance.
     *
     * @param keyword the keyword of the Figure
     * @return a new {@code FigureKeyword} instance
     */
    public static FigureKeyword valueOf(String keyword) {
        return new FigureKeyword(keyword);
    }

    /**
     * Returns the keyword as a string.
     *
     * @return the keyword
     */
    @Override
    public String toString() {
        return keyword;
    }

    /**
     * Determines equality based on the keyword string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same name value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FigureKeyword)) return false;
        FigureKeyword that = (FigureKeyword) o;
        return this.keyword.equals(that.keyword);
    }

    /**
     * Returns a hash code based on the keyword string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.keyword.hashCode();
    }
}
