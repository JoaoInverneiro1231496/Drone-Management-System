package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.categoryManagement.domain.Category;

@Entity
public class FigureCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;

    @ManyToOne
    @JoinColumn(name = "figure_id", nullable = false)
    private Figure figure;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // Construtor vazio obrigatório para JPA
    protected FigureCategory() {}

    public FigureCategory(Figure figure, Category category) {
        Preconditions.noneNull(figure, category);
        this.figure = figure;
        this.category = category;
    }

    public Long code() {
        return code;
    }

    public Figure figure() {
        return figure;
    }

    public Category category() {
        return category;
    }

}
