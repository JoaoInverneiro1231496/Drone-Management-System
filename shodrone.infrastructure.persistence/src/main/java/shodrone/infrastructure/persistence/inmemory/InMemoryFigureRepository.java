package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.categoryManagement.domain.Category;
import shodrone.customerManagement.domain.Customer;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureCategory;
import shodrone.figureManagement.domain.FigureKeyword;
import shodrone.figureManagement.repositories.FigureRepository;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
public class InMemoryFigureRepository extends InMemoryDomainRepository<Figure, Long> implements FigureRepository {

    static {
        InMemoryInitializer.init();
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

    private String normalize(String input) {
        String normalized = Normalizer.normalize(input.toLowerCase(), Normalizer.Form.NFD);
        return normalized.replaceAll("\\p{M}", "");
    }

    @Override
    public Figure findByName(String name) {
        List<Figure> figures = (List<Figure>) findAll();

        for (Figure figure : figures) {
            if(figure.name().equals(name)) {
                return figure;
            }
        }
        return null;
    }
}
