package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.dslManagement.domain.DSLVersion;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.List;
import java.util.Set;

@Component
public class FigureManagerService {

    private final FigureBuilder figureBuilder;
    private final FigureRepository figureRepository;
    private final ShodroneUserRepository shodroneUserRepository;
    @Autowired
    public FigureManagerService(final FigureBuilder figureBuilder, final FigureRepository figureRepository, final ShodroneUserRepository shodroneUserRepository) {
        this.figureBuilder = figureBuilder;
        this.figureRepository = figureRepository;
        this.shodroneUserRepository = shodroneUserRepository;
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return this.shodroneUserRepository.findBySystemUser(systemUser);
    }

    @Transactional
    public Figure registerNewFigure(final String name, final String description, final String exclusivityStatus, final String endDate, final Set<String> keywords, Set<Category> categories, Customer customer, SystemUser systemUser, String dsl, DSLVersion version) {
        figureBuilder.withName(name).withDescription(description).withExclusivityStatus(exclusivityStatus, endDate).withKeywords(keywords).withCustomer(customer).withShodroneUser(getShodroneUser(systemUser)).withDSL(dsl).withDSLVersion(version);
        Figure newFigure = figureBuilder.build();

        newFigure.addCategories(categories);

        return this.figureRepository.save(newFigure);
    }

    public List<Figure> publicAndActiveCatalog() {
        return figureRepository.publicAndActiveCatalog();
    }

    public List<Figure> publicAndActiveCatalogWithKeyword(String keyword) {
        return figureRepository.publicAndActiveCatalogWithKeyword(keyword);
    }

    public List<Figure> publicAndActiveCatalogWithCategory(Category category) {
        return figureRepository.publicAndActiveCatalogWithCategory(category);
    }

    public List<Figure> exclusiveCatalogue(ShowProposal proposal) {
        return figureRepository.exclusiveCatalogue(proposal.showRequest().getCustomer());
    }

    public boolean decommissionFigure(Set<Figure> figures) {
        for (Figure figure : figures) {
            figure.decommission();
            figureRepository.save(figure);
        }

        return true;
    }

    public Figure getFigureByName(String name) {
        return figureRepository.findByName(name);
    }
}
