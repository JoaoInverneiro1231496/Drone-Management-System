package shodrone.figureManagement.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.userManagement.domain.ShodroneUser;
import shodrone.userManagement.repositories.ShodroneUserRepository;

import java.util.Set;

@Component
public class FigureManagerService {

    private final FigureBuilder figureBuilder;
    private final FigureRepository figureRepository;

    private final ShodroneUserRepository shodroneUserRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public FigureManagerService(final FigureBuilder figureBuilder, final FigureRepository figureRepository, final CustomerRepository customerRepository, final ShodroneUserRepository shodroneUserRepository) {
        this.figureBuilder = figureBuilder;
        this.figureRepository = figureRepository;
        this.customerRepository = customerRepository;
        this.shodroneUserRepository = shodroneUserRepository;
    }

    public Iterable<Customer> getCustomers() {
        return this.customerRepository.findAll();
    }

    public ShodroneUser getShodroneUser(SystemUser systemUser) {
        return this.shodroneUserRepository.findBySystemUser(systemUser);
    }

    @Transactional
    public Figure registerNewFigure(final String name, final String description, final String exclusivityStatus, final String endDate, final Set<String> keywords, Set<Category> categories, Customer customer, SystemUser systemUser) {
        figureBuilder.withName(name).withDescription(description).withExclusivityStatus(exclusivityStatus, endDate).withKeywords(keywords).withCustomer(customer).withShodroneUser(getShodroneUser(systemUser));
        Figure newFigure = figureBuilder.build();

        newFigure.addCategories(categories);

        return this.figureRepository.save(newFigure);
    }

}
