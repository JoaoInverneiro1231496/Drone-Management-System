package shodrone.figureManagement.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import shodrone.figureManagement.domain.Figure;
import shodrone.figureManagement.domain.FigureBuilder;
import shodrone.figureManagement.repositories.FigureRepository;

import java.util.Set;

@Component
public class FigureManagerService {

    private final FigureBuilder figureBuilder;
    private final FigureRepository figureRepository;

    @Autowired
    public FigureManagerService(final FigureBuilder figureBuilder, final FigureRepository figureRepository) {
        this.figureBuilder = new FigureBuilder();
        this.figureRepository = figureRepository;
    }

    @Transactional
    public Figure registerNewFigure(final String name, final String description, final String exclusivityStatus, final String endDate, final Set<String> keywords) {
        figureBuilder.withName(name).withDescription(description).withExclusivityStatus(exclusivityStatus, endDate).withKeywords(keywords);
        Figure newFigure = figureBuilder.build();

        System.out.println("Figure created: " + newFigure);

        Figure figure = this.figureRepository.save(newFigure);

        return figure;
    }

}
