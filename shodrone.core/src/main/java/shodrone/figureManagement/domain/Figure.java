package shodrone.figureManagement.domain;

import jakarta.persistence.*;

@Entity
@Table(
        name = "T_FIGURE"
)
public class Figure {

    /**
     * The figure's unique code number (serves as the primary key).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;

    /**
     * The name of the figure. Cannot be null.
     */
    @Embedded
    private FigureName name;

    /**
     * The description of the figure. Cannot be null.
     */
    @Embedded
    private FigureDescription description;

    /**
     * The exclusivity status represented by start and end date of the
     * private exclusivity period. If both are null, the figure was
     * created as public.
     */
    @Embedded
    private FigureExclusivityStatus exclusivityStatus;

    /**
     * The current status of the figure (e.g., ACTIVE, DECOMMISSIONED).
     */
    @Enumerated(EnumType.STRING)
    private FigureStatus status;


    /**
     * Situação a resolver: FIGURE one to many FIGUREKEYWORDS (not an entity)
     */

}
