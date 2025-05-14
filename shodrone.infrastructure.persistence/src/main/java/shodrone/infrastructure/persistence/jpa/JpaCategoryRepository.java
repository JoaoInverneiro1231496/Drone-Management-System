package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.categoryManagement.repositories.CategoryRepository;
import shodrone.infrastructure.Application;

public class JpaCategoryRepository extends JpaAutoTxRepository<Category, Long, Long> implements CategoryRepository {
    public JpaCategoryRepository(final TransactionalContext autoTx) {super(autoTx, "id");}

    public JpaCategoryRepository(final String puName){
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }
}
