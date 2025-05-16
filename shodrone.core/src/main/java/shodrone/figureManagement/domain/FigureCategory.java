package shodrone.figureManagement.domain;

import eapli.framework.domain.model.ValueObject;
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
        this.figure = figure;
        this.category = category;
    }

    // Getters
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
