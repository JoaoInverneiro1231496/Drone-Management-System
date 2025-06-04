package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import shodrone.droneModelManagement.domain.DroneModel;

@Entity
@Table(
        name = "T_DRONEMODELENTRY"
)
public class DroneModelEntry implements AggregateRoot<Long> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private DroneModel model;

    @Column
    private int quantity;



    public DroneModelEntry(DroneModel model, int quantity) {
        Preconditions.nonNull(model);
        if(quantity <= 0) throw new IllegalArgumentException("Quantity must be greater than zero!");

        this.model = model;
        this.quantity = quantity;
    }

    protected DroneModelEntry() {}

    public String droneModel() {
        return model.getName();
    }

    public int quantity() {
        return quantity;
    }

    public DroneModel getModel() {
        return model;
    }

    public void setModel(DroneModel model) {
        this.model = model;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Drone Model: " + droneModel() + "\nQuantity: " + quantity;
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
