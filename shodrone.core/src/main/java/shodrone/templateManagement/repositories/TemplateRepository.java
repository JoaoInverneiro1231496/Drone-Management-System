package shodrone.templateManagement.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.showProposalPluginManagement.domain.ShowProposalPlugin;
import shodrone.templateManagement.domain.ShowProposalTemplate;

public interface TemplateRepository extends DomainRepository<Long, ShowProposalTemplate> {

    ShowProposalPlugin findShowProposalPluginByTemplateName(String templateName);
}
