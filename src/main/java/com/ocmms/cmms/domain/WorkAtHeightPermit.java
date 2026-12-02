package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A WorkAtHeightPermit.
 */
@Entity
@Table(name = "work_at_height_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkAtHeightPermit implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "work_height_meters", precision = 21, scale = 2, nullable = false)
    private BigDecimal workHeightMeters;

    @NotNull
    @Column(name = "fall_protection_required", nullable = false)
    private Boolean fallProtectionRequired;

    @NotNull
    @Column(name = "fall_protection_inspected", nullable = false)
    private Boolean fallProtectionInspected;

    @NotNull
    @Column(name = "scaffold_used", nullable = false)
    private Boolean scaffoldUsed;

    @NotNull
    @Column(name = "scaffold_inspection_valid", nullable = false)
    private Boolean scaffoldInspectionValid;

    @NotNull
    @Column(name = "rescue_plan", nullable = false)
    private String rescuePlan;

    @JsonIgnoreProperties(
        value = {
            "requester",
            "functionalLocation",
            "equipment",
            "supportingDocumentses",
            "hotWorkPermit",
            "confinedSpacePermit",
            "workAtHeightPermit",
            "electricalWorkPermit",
            "excavationPermit",
            "lowTemperatureWorkPermit",
            "radiationWorkPermit",
            "liftingWorkPermit",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private WorkPermit workPermit;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkAtHeightPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getWorkHeightMeters() {
        return this.workHeightMeters;
    }

    public WorkAtHeightPermit workHeightMeters(BigDecimal workHeightMeters) {
        this.setWorkHeightMeters(workHeightMeters);
        return this;
    }

    public void setWorkHeightMeters(BigDecimal workHeightMeters) {
        this.workHeightMeters = workHeightMeters;
    }

    public Boolean getFallProtectionRequired() {
        return this.fallProtectionRequired;
    }

    public WorkAtHeightPermit fallProtectionRequired(Boolean fallProtectionRequired) {
        this.setFallProtectionRequired(fallProtectionRequired);
        return this;
    }

    public void setFallProtectionRequired(Boolean fallProtectionRequired) {
        this.fallProtectionRequired = fallProtectionRequired;
    }

    public Boolean getFallProtectionInspected() {
        return this.fallProtectionInspected;
    }

    public WorkAtHeightPermit fallProtectionInspected(Boolean fallProtectionInspected) {
        this.setFallProtectionInspected(fallProtectionInspected);
        return this;
    }

    public void setFallProtectionInspected(Boolean fallProtectionInspected) {
        this.fallProtectionInspected = fallProtectionInspected;
    }

    public Boolean getScaffoldUsed() {
        return this.scaffoldUsed;
    }

    public WorkAtHeightPermit scaffoldUsed(Boolean scaffoldUsed) {
        this.setScaffoldUsed(scaffoldUsed);
        return this;
    }

    public void setScaffoldUsed(Boolean scaffoldUsed) {
        this.scaffoldUsed = scaffoldUsed;
    }

    public Boolean getScaffoldInspectionValid() {
        return this.scaffoldInspectionValid;
    }

    public WorkAtHeightPermit scaffoldInspectionValid(Boolean scaffoldInspectionValid) {
        this.setScaffoldInspectionValid(scaffoldInspectionValid);
        return this;
    }

    public void setScaffoldInspectionValid(Boolean scaffoldInspectionValid) {
        this.scaffoldInspectionValid = scaffoldInspectionValid;
    }

    public String getRescuePlan() {
        return this.rescuePlan;
    }

    public WorkAtHeightPermit rescuePlan(String rescuePlan) {
        this.setRescuePlan(rescuePlan);
        return this;
    }

    public void setRescuePlan(String rescuePlan) {
        this.rescuePlan = rescuePlan;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public WorkAtHeightPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkAtHeightPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkAtHeightPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkAtHeightPermit{" +
            "id=" + getId() +
            ", workHeightMeters=" + getWorkHeightMeters() +
            ", fallProtectionRequired='" + getFallProtectionRequired() + "'" +
            ", fallProtectionInspected='" + getFallProtectionInspected() + "'" +
            ", scaffoldUsed='" + getScaffoldUsed() + "'" +
            ", scaffoldInspectionValid='" + getScaffoldInspectionValid() + "'" +
            ", rescuePlan='" + getRescuePlan() + "'" +
            "}";
    }
}
