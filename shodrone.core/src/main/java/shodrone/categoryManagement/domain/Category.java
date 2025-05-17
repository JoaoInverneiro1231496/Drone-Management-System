package shodrone.categoryManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.Address;
import shodrone.figureManagement.domain.FigureCategory;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.Calendar;
import java.util.regex.Pattern;
import java.util.HashSet;
import java.util.Set;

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
    @AttributeOverride(name = "value", column = @Column(name = "name", nullable = false, unique = true))
    private CategoryName name;

    /**
     * The description of the category. Cannot be null.
     */
    @Embedded
    private CategoryDescription description;

    /**
     * The current status of the category (ACTIVE/INACTIVE).
     */
    @Enumerated(EnumType.STRING)
    private CategoryStatus status;

    @Temporal(TemporalType.DATE)
    private Calendar creationDate;

    @Temporal(TemporalType.DATE)
    private Calendar alterationDate;

    /**
     * Identifies the Show Designer who creates the Category.
     */
    @ManyToOne
    private ShodroneUser showDesigner;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<FigureCategory> figureCategories = new HashSet<>();

    private static final Pattern VALID_NAME = Pattern.compile("^[a-zA-ZÀ-ÿ0-9 ,\\-]+");

    /**
     * Constructs a new {@code Category} with the provided details.
     *
     * @param name         the category's name
     * @param description  the category's description
     * @param creationDate the category's creation date
     * @throws IllegalArgumentException if any parameter is null
     */
    public Category(CategoryName name, CategoryDescription description, Calendar creationDate) {
        Preconditions.noneNull(name, description, creationDate);
        if(!VALID_NAME.matcher(name.toString()).matches()) {
            throw new IllegalArgumentException("Invalid name format");
        }
        this.name = name;
        this.description = description;
        this.status = CategoryStatus.ACTIVE;
        this.creationDate = creationDate;
    }

    protected Category() {
        // For ORM only
    }

    public void editName(CategoryName newName) {
        Preconditions.noneNull(newName);
        if(!VALID_NAME.matcher(newName.toString()).matches()) {
            throw new IllegalArgumentException("Invalid name format");
        }
        this.name = newName;
    }

    public void editDescription(CategoryDescription newDescription) {
        Preconditions.noneNull(newDescription);
        this.description = newDescription;
    }

    public void toggleStatus(Calendar alterationDate) {
        Preconditions.noneNull(alterationDate);
        this.alterationDate = alterationDate;
        if (this.status.isActive()) {
            this.status = CategoryStatus.INACTIVE;
        } else {
            this.status = CategoryStatus.ACTIVE;
        }
    }

    /**
     * Retrieves the name of this Category.
     *
     * @return the {@link Address} instance
     */
    public CategoryName name() {
        return this.name;
    }

    /**
     * Retrieves the description of this Category.
     *
     * @return the {@link CategoryDescription} instance
     */
    public CategoryDescription description() {
        return this.description;
    }

    /**
     * Retrieves the status of this Category.
     *
     * @return the {@link CategoryStatus} instance
     */
    public CategoryStatus status() {
        return this.status;
    }

    /**
     * Retrieves the creation date of this Category.
     *
     * @return the {@link Calendar} instance
     */
    public Calendar creationDate() {
        return this.creationDate;
    }

    /**
     * Retrieves the status alteration date of this Category.
     *
     * @return the {@link Calendar} instance
     */
    public Calendar alterationDate() {
        return this.alterationDate;
    }

    @Override
    public String toString() {
        return name.toString();
    }

    /**
     * Compares this category to another domain object by identity.
     *
     * @param other the object to compare
     * @return {@code true} if the objects have the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        Category otherCategory = (Category) other;
        return this.name.equals(otherCategory.name);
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
