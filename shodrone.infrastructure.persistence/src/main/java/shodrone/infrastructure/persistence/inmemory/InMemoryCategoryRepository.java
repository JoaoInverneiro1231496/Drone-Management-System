package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.repositories.CategoryRepository;

import java.util.Optional;

public class InMemoryCategoryRepository extends InMemoryDomainRepository<Category, Long> implements CategoryRepository {

    static {
        InMemoryInitializer.init();
    }

    @Override
    public Optional<Category> findById(Long id) {
        return super.findById(id);
    }
}
