package shodrone.figureManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(
        name = "T_FIGUREKEYWORD"
)
public class FigureKeyword implements AggregateRoot<String> {

    @Id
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

    /**
     * Compares this Keyword to another object to determine if they represent the same entity.
     *
     * @param other the object to compare with
     * @return {@code true} if the other object is a {@code FigureKeyword} with the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the keyword of the Figure as an {@code String}.
     *
     * @return the String representation of the figure's keyword
     */
    @Override
    public String identity() {
        return this.keyword;
    }
}
