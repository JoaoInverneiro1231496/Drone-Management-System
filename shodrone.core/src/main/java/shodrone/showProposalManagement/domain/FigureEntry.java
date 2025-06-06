package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.figureManagement.domain.Figure;

@Entity
@Table(
        name = "T_FIGURE_ENTRY"
)
public class FigureEntry implements AggregateRoot<Long> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "figure_id")
    private Figure figure;

    @Embedded
    private FigurePosition figurePosition;

    public FigureEntry(Figure figure) {
        Preconditions.nonNull(figure);
        this.figure = figure;
    }

    protected FigureEntry() {}

    public void changePosition(FigurePosition position) {
        Preconditions.nonNull(position);
        this.figurePosition = position;
    }

    public String figure() {
        return this.figure.name().toString();
    }

    public String figurePosition() {
        return this.figurePosition.toString();
    }

    @Override
    public String toString() {
        return "FigureEntry: " + figure();
    }

    @Override
    public boolean sameAs(Object other) {
        return DomainEntities.areEqual(this, other);
    }

    @Override
    public Long identity() {
        return this.id;
    }
}
