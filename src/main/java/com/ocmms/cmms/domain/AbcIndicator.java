package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AbcIndicator.
 */
@Entity
@Table(name = "abc_indicator")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AbcIndicator implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "risk_level")
    private String riskLevel;

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    private String status;

    @Column(name = "indicator")
    private String indicator;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AbcIndicator id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRiskLevel() {
        return this.riskLevel;
    }

    public AbcIndicator riskLevel(String riskLevel) {
        this.setRiskLevel(riskLevel);
        return this;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getDescription() {
        return this.description;
    }

    public AbcIndicator description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return this.status;
    }

    public AbcIndicator status(String status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIndicator() {
        return this.indicator;
    }

    public AbcIndicator indicator(String indicator) {
        this.setIndicator(indicator);
        return this;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbcIndicator)) {
            return false;
        }
        return getId() != null && getId().equals(((AbcIndicator) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AbcIndicator{" +
            "id=" + getId() +
            ", riskLevel='" + getRiskLevel() + "'" +
            ", description='" + getDescription() + "'" +
            ", status='" + getStatus() + "'" +
            ", indicator='" + getIndicator() + "'" +
            "}";
    }
}
