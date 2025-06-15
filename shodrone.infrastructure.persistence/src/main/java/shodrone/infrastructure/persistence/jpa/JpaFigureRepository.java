package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureCategory;
import shodrone.figureManagement.domain.FigureKeyword;
import shodrone.figureManagement.domain.FigureName;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.Application;
import shodrone.userManagement.domain.ShodroneUser;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class JpaFigureRepository extends JpaAutoTxRepository<Figure, Long, Long> implements FigureRepository {

    public JpaFigureRepository(final TransactionalContext autoTx) {super(autoTx, "id");}

    public JpaFigureRepository(final String puName){
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public List<Figure> publicAndActiveCatalog() {
        List<Figure> figures = (List<Figure>) findAll();
        List<Figure> filteredFigures = new ArrayList<>();

        for (Figure figure : figures) {
            if(figure.exclusivityStatus().isPublic() && figure.status().isActive()) {
                filteredFigures.add(figure);
            }
        }

        return filteredFigures;
    }

    @Override
    public List<Figure> publicAndActiveCatalogWithKeyword(String givenKeyword) {
        List<Figure> figures = (List<Figure>) findAll();
        List<Figure> filteredFigures = new ArrayList<>();
        String normalizedInput = normalize(givenKeyword);

        for (Figure figure : figures) {
            if (figure.exclusivityStatus().isPublic() && figure.status().isActive()) {
                for (FigureKeyword figureKeyword : figure.keywords()) {
                    String normalizedKeyword = normalize(figureKeyword.toString());
                    if (normalizedKeyword.contains(normalizedInput)) {
                        filteredFigures.add(figure);
                        break;
                    }
                }
            }
        }

        return filteredFigures;
    }

    @Override
    public List<Figure> publicAndActiveCatalogWithCategory(Category category) {
        List<Figure> figures = (List<Figure>) findAll();
        List<Figure> filteredFigures = new ArrayList<>();

        for (Figure figure : figures) {
            if (figure.exclusivityStatus().isPublic() && figure.status().isActive()) {
                for (FigureCategory figureCategory : figure.categories()) {
                    if (figureCategory.category().sameAs(category)) {
                        filteredFigures.add(figure);
                        break;
                    }
                }
            }
        }

        return filteredFigures;
    }

    @Override
    public List<Figure> exclusiveCatalogue(Customer customer) {
        List<Figure> figures = (List<Figure>) findAll();
        List<Figure> filteredFigures = new ArrayList<>();

        for (Figure figure : figures) {
            if((figure.exclusivityStatus().isPublic() || figure.customer().sameAs(customer)) && figure.status().isActive()) {
                filteredFigures.add(figure);
            }
        }

        return filteredFigures;
    }

    @Override
    public Figure findByName(String name) {
        final TypedQuery<Figure> query = createQuery(
                "SELECT f FROM Figure f" +
                        " WHERE f.name = :name", Figure.class
        );
        query.setParameter("name", FigureName.valueOf(name));
        return query.getSingleResult();
    }

    private String normalize(String input) {
        String normalized = Normalizer.normalize(input.toLowerCase(), Normalizer.Form.NFD);
        return normalized.replaceAll("\\p{M}", "");
    }
}