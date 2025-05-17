package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.domain.CategoryStatus;
import shodrone.categoryManagement.repositories.CategoryRepository;

import java.util.Optional;

import java.util.ArrayList;
import java.util.List;

public class InMemoryCategoryRepository extends InMemoryDomainRepository<Category, Long> implements CategoryRepository {

    static {
        InMemoryInitializer.init();
    }

    public List<Category> getActiveCategoryCatalogue() {
        List<Category> filteredCategories = new ArrayList<>();

        for (Category category : findAll()) {
            if (category.status() == CategoryStatus.ACTIVE) {
                filteredCategories.add(category);
            }
        }

        return filteredCategories;
    }

    @Override
    public Optional<Category> findById(Long id) {
        return super.findById(id);
    }
}
