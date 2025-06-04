package shodrone.figureManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.DSLVersionManagement.domain.DSLVersion;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.userManagement.domain.ShodroneUser;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "T_FIGURE"
)
public class Figure implements AggregateRoot<Long> {

    /**
     * The figure's unique code number (serves as the primary key).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;

    /**
     * The name of the figure. Cannot be null.
     */
    @Embedded
    private FigureName name;

    /**
     * The description of the figure. Cannot be null.
     */
    @Embedded
    private FigureDescription description;

    /**
     * The exclusivity status represented by start and end date of the
     * private exclusivity period. If both are null, the figure was
     * created as public.
     */
    @Embedded
    private FigureExclusivityStatus exclusivityStatus;

    /**
     * The current status of the figure (e.g., ACTIVE, DECOMMISSIONED).
     */
    @Enumerated(EnumType.STRING)
    private FigureStatus status;


    /**
     * The set of keywords associated to the figure.
     * <p>
     * Mapped by the {@code Figure} field in the {@link FigureKeyword} entity.
     */
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "figure_code", nullable = false)
    private Set<FigureKeyword> keywords = new HashSet<>();


    @OneToMany(mappedBy = "figure", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<FigureCategory> categories = new HashSet<>();


    /**
     * Identifies the customer associated with the show request.
     */
    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "customer_vat_number", referencedColumnName = "vat_number")
    })
    private Customer customer;

    /**
     * Identifies the Show Designer who creates the Figure.
     */
    @ManyToOne
    private ShodroneUser showDesigner;

    /**
     * The high-level description of the Figure (DSL). Cannot be null.
     */
    @Embedded
    private FigureDSL dsl;

    /**
     * DSL Version. Cannot be null.
     */
    @ManyToOne
    private DSLVersion dslVersion;


    /**
     * Constructs a new {@code Figure} with the provided details.
     *
     * @param name       the figure's name
     * @param description    the figure's description
     * @param exclusivityStatus  the figure's exclusivity status
     * @param keywords the figure's keywords
     * @throws IllegalArgumentException if any parameter is null
     */
    protected Figure(FigureName name, FigureDescription description, FigureExclusivityStatus exclusivityStatus, Set<FigureKeyword> keywords, Customer customer, ShodroneUser showDesigner, FigureDSL dsl, DSLVersion dslVersion) {
        Preconditions.noneNull(name, description, exclusivityStatus, showDesigner, dsl, dslVersion);
        Preconditions.nonEmpty(keywords);
        /* costumer can be null so a show designer can create a figure without being
        specifically asked by a costumer */

        this.name = name;
        this.description = description;
        this.exclusivityStatus = exclusivityStatus;
        this.keywords = keywords;
        this.customer = customer;
        this.showDesigner = showDesigner;

        this.dsl = dsl;
        this.dslVersion = dslVersion;

        this.status = FigureStatus.ACTIVE;
    }

    protected Figure() {
        // For ORM only
    }

    /**
     * Retrieves the name of this Figure.
     *
     * @return the {@link FigureName} instance
     */
    public FigureName name() {
        return this.name;
    }

    /**
     * Retrieves the description of this Figure.
     *
     * @return the {@link FigureDescription} instance
     */
    public FigureDescription description() {
        return this.description;
    }

    /**
     * Retrieves the exclusivity status of this Figure.
     *
     * @return the {@link FigureExclusivityStatus} instance
     */

    public FigureExclusivityStatus exclusivityStatus() {
        return exclusivityStatus != null ? exclusivityStatus : new FigureExclusivityStatus(null, null);
    }

    /**
     * Retrieves the status of this Figure.
     *
     * @return the {@link FigureStatus} instance
     */
    public FigureStatus status() {
        return this.status;
    }

    /**
     * Retrieves the keywords of this Figure.
     *
     * @return the set of FigureKeyword
     */
    public Set<FigureKeyword> keywords() {
        return Set.copyOf(this.keywords);
    }

    /**
     * Retrieves the categories of this Figure.
     *
     * @return the set of Category
     */
    public  Set<FigureCategory> categories() {
        return Set.copyOf(this.categories);
    }

    /**
     * Retrieves the customer of this Figure.
     *
     * @return the {@link Customer} instance
     */
    public Customer customer() {
        return this.customer;
    }

    /**
     * Retrieves the show designer of this Figure.
     *
     * @return the {@link ShodroneUser} instance
     */
    public ShodroneUser showDesigner() {
        return this.showDesigner;
    }

    /**
     * Retrieves the DSL of this Figure.
     *
     * @return the {@link FigureDSL} instance
     */
    public FigureDSL dsl() {
        return this.dsl;
    }

    /**
     * Retrieves the DSL Version of this Figure.
     *
     * @return the {@link DSLVersion} instance
     */
    public DSLVersion dslVersion() {
        return this.dslVersion;
    }

    public boolean addCategories(Set<Category> categories) {
        Preconditions.nonEmpty(categories);

        boolean bool = true;

        for (Category category : categories) {
            bool = this.categories.add(new FigureCategory(this, category));

            if (!bool) {
                throw new IllegalStateException("Error adding category to this figure: " + category);
            }

        }

        return bool;
    }


    public void decommission() {
        this.status = FigureStatus.DECOMMISSIONED;
    }

    @Override
    public String toString() {
        return name.toString();
    }

    /**
     * Compares this Figure to another object to determine if they represent the same entity.
     *
     * @param other the object to compare with
     * @return {@code true} if the other object is a {@code Figure} with the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity of the Figure as an {@code Long}.
     *
     * @return the Long representation of the figure's unique identifier - figure code
     */
    @Override
    public Long identity() {
        return this.code;
    }
}
