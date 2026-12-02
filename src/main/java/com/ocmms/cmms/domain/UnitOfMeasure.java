package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A UnitOfMeasure.
 */
@Entity
@Table(name = "unit_of_measure")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UnitOfMeasure implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "symbol")
    private String symbol;

    @Column(name = "unit")
    private String unit;

    @Column(name = "jhi_system")
    private String system;

    @Column(name = "type")
    private String type;

    @Column(name = "description")
    private String description;

    @Column(name = "measurement")
    private String measurement;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public UnitOfMeasure id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public UnitOfMeasure symbol(String symbol) {
        this.setSymbol(symbol);
        return this;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getUnit() {
        return this.unit;
    }

    public UnitOfMeasure unit(String unit) {
        this.setUnit(unit);
        return this;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSystem() {
        return this.system;
    }

    public UnitOfMeasure system(String system) {
        this.setSystem(system);
        return this;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public String getType() {
        return this.type;
    }

    public UnitOfMeasure type(String type) {
        this.setType(type);
        return this;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return this.description;
    }

    public UnitOfMeasure description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMeasurement() {
        return this.measurement;
    }

    public UnitOfMeasure measurement(String measurement) {
        this.setMeasurement(measurement);
        return this;
    }

    public void setMeasurement(String measurement) {
        this.measurement = measurement;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UnitOfMeasure)) {
            return false;
        }
        return getId() != null && getId().equals(((UnitOfMeasure) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UnitOfMeasure{" +
            "id=" + getId() +
            ", symbol='" + getSymbol() + "'" +
            ", unit='" + getUnit() + "'" +
            ", system='" + getSystem() + "'" +
            ", type='" + getType() + "'" +
            ", description='" + getDescription() + "'" +
            ", measurement='" + getMeasurement() + "'" +
            "}";
    }
}
