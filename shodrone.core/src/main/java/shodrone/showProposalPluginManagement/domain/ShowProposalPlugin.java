package shodrone.showProposalPluginManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.common.domain.PluginFileName;
import shodrone.common.domain.PluginName;

@Entity
@Table(
        name = "T_SHOWPROPOSALPLUGIN"
)
public class ShowProposalPlugin implements AggregateRoot<Long> {

    /**
     * The unique identifier for the show proposal plugin (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name of the plugin. Must be unique and not null.
     */
    @Embedded
    @Column(nullable = false, unique = true)
    private PluginName name;

    /**
     * The file format of the template (e.g., filename with .g4 extension).
     */
    @Embedded
    private PluginFileName pluginFile;

    /**
     * Constructs a new {@code ShowProposalPlugin} with the specified plugin file name.
     *
     * @param name  the plugin name
     * @param pluginFile  the plugin file name
     * @throws IllegalArgumentException if  the plugin file name is {@code null}
     */
    public ShowProposalPlugin(PluginName name, PluginFileName pluginFile) {
        Preconditions.noneNull(name, pluginFile);
        this.name = name;
        this.pluginFile = pluginFile;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected ShowProposalPlugin() {
        // for ORM only
    }

    public String pluginFile() {
        return this.pluginFile.toString();
    }

    public String pluginName() {
        return this.name.toString();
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
