package shodrone.templateManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;

/**
 * Represents a template for a show proposal.
 * <p>
 * Each template is uniquely identified by its {@link TemplateName}, includes a specific
 * {@link TemplateFormat} and an associated plugin {@link ShowProposalPlugin}.
 * </p>
 */
@Entity
@Table(
        name = "T_SHOWPROPOSALTEMPLATE"
)
public class ShowProposalTemplate implements AggregateRoot<Long> {

    /**
     * The unique identifier for the show proposal template (auto-generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name of the template. Must be unique and not null.
     */
    @Embedded
    @Column(nullable = false, unique = true)
    private TemplateName name;

    /**
     * The file format of the template (e.g., filename with .txt extension).
     */
    @Embedded
    private TemplateFormat format;

    /**
     * The ShowProposal Plugin this version is associated with.
     */
    @ManyToOne
    private ShowProposalPlugin plugin;

    /**
     * Version field for optimistic concurrency control.
     */
    @Version
    private Long version;

    /**
     * Constructs a new {@code ShowProposalTemplate} with the given name and format.
     *
     * @param name   the template's name (must be non-null and valid)
     * @param format the template's format (must be non-null and valid)
     * @param plugin the template's plugin (must be non-null and valid)
     * @throws IllegalArgumentException if any of the arguments are null
     */
    public ShowProposalTemplate(TemplateName name, TemplateFormat format, ShowProposalPlugin plugin) {
        Preconditions.noneNull(name, format, plugin);
        this.name = name;
        this.format = format;
        this.plugin = plugin;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected ShowProposalTemplate() {
        // for ORM only
    }

    /**
     * Retrieves the template's name.
     *
     * @return the {@link TemplateName} instance
     */
    public TemplateName name() {
        return this.name;
    }

    /**
     * Retrieves the template's file name.
     *
     * @return the {@link TemplateFormat} instance
     */
    public TemplateFormat format() {return this.format;}

    /**
     * Compares this template to another object based on the template name.
     *
     * @param other the object to compare
     * @return {@code true} if the other object is a {@code ShowProposalTemplate} with the same name
     */
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ShowProposalTemplate)) return false;
        return this.name.equals(((ShowProposalTemplate) other).name);
    }

    /**
     * Returns the identity (primary key) of this template.
     *
     * @return the ID of the template
     */
    @Override
    public Long identity() {
        return this.id;
    }

    //Created to be called only in InMemoryTemplateRepository
    public ShowProposalPlugin plugin() { return this.plugin; }
}
