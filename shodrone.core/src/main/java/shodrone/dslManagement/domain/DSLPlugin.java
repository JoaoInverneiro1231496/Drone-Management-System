package shodrone.dslManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.domain.model.DomainEntity;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.PluginFileName;

/**
 * Represents a DSL Plugin associated with a specific {@link DSLVersion}.
 * <p>
 * This aggregate encapsulates the plugin file name and the DSL version it supports.
 * </p>
 */
@Entity
@Table(
        name = "T_DSLPLUGIN"
)
public class DSLPlugin implements DomainEntity<Long> {

    /**
     * The unique identifier for the DSL plugin (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The file name of the DSL plugin.
     */
    @Embedded
    private PluginFileName fileName;

    /**
     * Version field for optimistic concurrency control.
     */
    @jakarta.persistence.Version
    private Long versionConcurrency;

    /**
     * Constructs a new {@code DSLPlugin} with the specified plugin file name.
     *
     * @param pluginFile  the plugin file name
     * @throws IllegalArgumentException if  the plugin file name is {@code null}
     */
    public DSLPlugin(PluginFileName pluginFile) {
        Preconditions.noneNull(pluginFile);
        this.fileName = pluginFile;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected DSLPlugin() {
        // for ORM only
    }

    public String fileName() {
        return this.fileName.toString();
    }

    /**
     * Compares this DSL plugin to another domain object by identity.
     *
     * @param other the object to compare
     * @return {@code true} if the objects have the same identity
     */
    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    /**
     * Returns the identity (primary key) of this DSL plugin.
     *
     * @return the ID of the DSL plugin
     */
    @Override
    public Long identity() {
        return this.id;
    }
}
