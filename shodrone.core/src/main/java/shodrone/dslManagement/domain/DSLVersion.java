package shodrone.dslManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

/**
 * Represents a DSL version in the system, functioning as an aggregate root.
 */
@Entity
@Table(
        name = "T_DSLVERSION"
)
public class DSLVersion implements AggregateRoot<Long> {

    /**
     * The unique identifier for the DSL version (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The semantic version wrapped in a {@link Version} value object.
     */
    @Embedded
    private Version version;

    /**
     * The DSL plugin this version is associated with.
     */
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, optional = false)
    private DSLPlugin plugin;

    /**
     * Version field for optimistic concurrency control.
     */
    @jakarta.persistence.Version
    private Long versionConcurrency;

    /**
     * Constructs a new {@code DSLVersion} with the given {@link Version} and {@link DSLPlugin}.
     *
     * @param version the DSL version to assign
     * @param plugin the DSL plugin to assign
     * @throws IllegalArgumentException if {@code version} or {@code plugin} is {@code null}
     */
    public DSLVersion(Version version, DSLPlugin plugin) {
        Preconditions.noneNull(version, plugin);
        this.version = version;
        this.plugin = plugin;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected DSLVersion() {
        // for ORM only
    }

    /**
     * Retrieves the string representation of the DSL version.
     *
     * @return the version string (e.g., "1.0.0")
     */
    public String version() {
        return this.version.toString();
    }

    /**
     * Retrieves the string representation of the DSL plugin file.
     *
     * @return the plugin's file name
     */
    public String pluginFile() {
        return this.plugin.fileName();
    }

    /**
     * Compares this DSL version to another domain object by identity.
     *
     * @param other the object to compare
     * @return {@code true} if the objects have the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity (primary key) of this DSL version.
     *
     * @return the ID of the DSL version
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
