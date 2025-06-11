package shodrone.templateManagement.application;

import shodrone.pluginManagement.application.PluginService;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalPlugin.domain.DocumentGenerator;
import shodrone.showProposalPlugin.domain.ShowProposalPlugin;
import shodrone.templateManagement.domain.ShowProposalTemplate;
import shodrone.templateManagement.domain.TemplateFactory;
import shodrone.templateManagement.repositories.TemplateRepository;

/**
 * Service class responsible for handling {@link ShowProposalTemplate} instances.
 * <p>
 * It handles template creation and retrieval operations.
 */
public class TemplateManagementService {
    private final TemplateRepository templateRepository;

    /**
     * Constructs the service with the given repository.
     *
     * @param templateRepository the repository used for persistence operations
     */
    public TemplateManagementService(TemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }

    /**
     * Registers a new show proposal template with the given name and file name.
     *
     * @param templateName the name of the template (must be valid and non-empty)
     * @param fileName     the name of the file (must be a valid .txt file name)
     * @param plugin     the associated plugin
     * @return the newly registered {@link ShowProposalTemplate}
     * @throws IllegalArgumentException if validation fails within the factory
     */
    public boolean registerTemplate(String templateName, String fileName, ShowProposalPlugin plugin) {
        ShowProposalTemplate template = TemplateFactory.makeTemplate(templateName, fileName, plugin);

        PluginService pluginService = new PluginService("showProposal", plugin.pluginFile());

        try {
            if (pluginService.runParser("templateFiles/" + fileName)) {
                return (this.templateRepository.save(template) != null);
            }
            return false;
        } catch (Exception e) {
            return false;
        }

    }

    /*public boolean generateDocument(ShowProposal showProposal) {
        DocumentGenerator documentGenerator = new DocumentGenerator("teste.txt");
        return documentGenerator.generate(showProposal);
    }

    public boolean generateDocument(ShowProposal showProposal) {
        DocumentGenerator documentGenerator = new DocumentGenerator();
        return documentGenerator.generate(showProposal);
    }*/

    /**
     * Retrieves all existing show proposal templates.
     *
     * @return an {@link Iterable} collection of {@link ShowProposalTemplate} instances
     */
    public Iterable<ShowProposalTemplate> allTemplates() {
        return this.templateRepository.findAll();
    }
}
