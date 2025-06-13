package shodrone.templateManagement.domain;

import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;

/**
 * Factory class for creating {@link ShowProposalTemplate} instances.
 */
public class TemplateFactory {

    /**
     * Creates a new {@link ShowProposalTemplate} using the given name and file name.
     *
     * @param name     the name of the template (must be valid and non-empty)
     * @param fileName the name of the file (must end with ".txt" and contain valid characters)
     * @param plugin     the associated plugin
     * @return a new {@code ShowProposalTemplate} instance
     * @throws IllegalArgumentException if either input is invalid
     */
    public static ShowProposalTemplate makeTemplate(String name, String fileName, ShowProposalPlugin plugin) {
        TemplateName templateName = TemplateName.valueOf(name);
        TemplateFormat format = TemplateFormat.valueOf(fileName);
        return new ShowProposalTemplate(templateName, format, plugin);
    }
}
