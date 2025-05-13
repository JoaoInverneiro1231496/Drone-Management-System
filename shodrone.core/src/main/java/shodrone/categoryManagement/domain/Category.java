package shodrone.categoryManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

import java.util.Calendar;

@Entity
@Table(
        name = "T_CATEGORY"
)
public class Category implements AggregateRoot<Long> {
    /**
     * The category's unique code number (serves as the primary key).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name of the category. Cannot be null.
     */
    @Embedded
    private CategoryName name;

    /**
     * The description of the category. Cannot be null.
     */
    @Embedded
    private CategoryDescription description;

    /**
     * The current status of the figure (ACTIVE/INACTIVE).
     */
    @Enumerated(EnumType.STRING)
    private CategoryStatus status;

    @Temporal(TemporalType.DATE)
    private Calendar creationDate;

    @Temporal(TemporalType.DATE)
    private Calendar alterationDate;

    /**
     * Constructs a new {@code Category} with the provided details.
     *
     * @param name       the category's name
     * @param description    the category's description
     * @param creationDate    the category's creation date
     * @throws IllegalArgumentException if any parameter is null
     */
    protected Category(CategoryName name, CategoryDescription description, Calendar creationDate) {
        Preconditions.noneNull(name, creationDate);
        this.name = name;
        this.description = description;
        this.status = CategoryStatus.ACTIVE;
        this.creationDate = creationDate;
    }

    protected Category() {
        // For ORM only
    }

    public Category editName(CategoryName newName) {
        this.name = newName;
        return this;
    }

    public Category editDescription(CategoryDescription newDescription) {
        this.description = newDescription;
        return this;
    }

    public Category edit(CategoryName newName, CategoryDescription newDescription) {
        this.name = newName;
        this.description = newDescription;
        return this;
    }

    public String toggleStatus(Calendar alterationDate) {
        this.alterationDate = alterationDate;
        if(this.status.isActive()) {
            this.status = CategoryStatus.INACTIVE;
        } else {
            this.status = CategoryStatus.ACTIVE;
        }
        return status.getDescription();
    }

    @Override
    public String toString() {
        return name.toString() + "\n" + description.toString() + "\n" + status.toString();
    }

    /**
     * Compares this category to another domain object by identity.
     *
     * @param other the object to compare
     * @return {@code true} if the objects have the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of the Category as an {@code Long}.
     *
     * @return the Long representation of the category's ID code
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
