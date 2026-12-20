package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ConfinedSpacePermit.
 */
@Entity
@Table(name = "confined_space_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ConfinedSpacePermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "space_description", nullable = false)
    private String spaceDescription;

    @NotNull
    @Column(name = "oxygen_percent", precision = 21, scale = 2, nullable = false)
    private BigDecimal oxygenPercent;

    @NotNull
    @Column(name = "combustible_gas_percent_lel", precision = 21, scale = 2, nullable = false)
    private BigDecimal combustibleGasPercentLEL;

    @NotNull
    @Column(name = "toxic_gas_ppm", precision = 21, scale = 2, nullable = false)
    private BigDecimal toxicGasPpm;

    @NotNull
    @Column(name = "ventilation_provided", nullable = false)
    private Boolean ventilationProvided;

    @NotNull
    @Column(name = "attendant_name", nullable = false)
    private String attendantName;

    @NotNull
    @Column(name = "rescue_plan", nullable = false)
    private String rescuePlan;

    @NotNull
    @Column(name = "isolation_verified", nullable = false)
    private Boolean isolationVerified;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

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

    public ConfinedSpacePermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpaceDescription() {
        return this.spaceDescription;
    }

    public ConfinedSpacePermit spaceDescription(String spaceDescription) {
        this.setSpaceDescription(spaceDescription);
        return this;
    }

    public void setSpaceDescription(String spaceDescription) {
        this.spaceDescription = spaceDescription;
    }

    public BigDecimal getOxygenPercent() {
        return this.oxygenPercent;
    }

    public ConfinedSpacePermit oxygenPercent(BigDecimal oxygenPercent) {
        this.setOxygenPercent(oxygenPercent);
        return this;
    }

    public void setOxygenPercent(BigDecimal oxygenPercent) {
        this.oxygenPercent = oxygenPercent;
    }

    public BigDecimal getCombustibleGasPercentLEL() {
        return this.combustibleGasPercentLEL;
    }

    public ConfinedSpacePermit combustibleGasPercentLEL(BigDecimal combustibleGasPercentLEL) {
        this.setCombustibleGasPercentLEL(combustibleGasPercentLEL);
        return this;
    }

    public void setCombustibleGasPercentLEL(BigDecimal combustibleGasPercentLEL) {
        this.combustibleGasPercentLEL = combustibleGasPercentLEL;
    }

    public BigDecimal getToxicGasPpm() {
        return this.toxicGasPpm;
    }

    public ConfinedSpacePermit toxicGasPpm(BigDecimal toxicGasPpm) {
        this.setToxicGasPpm(toxicGasPpm);
        return this;
    }

    public void setToxicGasPpm(BigDecimal toxicGasPpm) {
        this.toxicGasPpm = toxicGasPpm;
    }

    public Boolean getVentilationProvided() {
        return this.ventilationProvided;
    }

    public ConfinedSpacePermit ventilationProvided(Boolean ventilationProvided) {
        this.setVentilationProvided(ventilationProvided);
        return this;
    }

    public void setVentilationProvided(Boolean ventilationProvided) {
        this.ventilationProvided = ventilationProvided;
    }

    public String getAttendantName() {
        return this.attendantName;
    }

    public ConfinedSpacePermit attendantName(String attendantName) {
        this.setAttendantName(attendantName);
        return this;
    }

    public void setAttendantName(String attendantName) {
        this.attendantName = attendantName;
    }

    public String getRescuePlan() {
        return this.rescuePlan;
    }

    public ConfinedSpacePermit rescuePlan(String rescuePlan) {
        this.setRescuePlan(rescuePlan);
        return this;
    }

    public void setRescuePlan(String rescuePlan) {
        this.rescuePlan = rescuePlan;
    }

    public Boolean getIsolationVerified() {
        return this.isolationVerified;
    }

    public ConfinedSpacePermit isolationVerified(Boolean isolationVerified) {
        this.setIsolationVerified(isolationVerified);
        return this;
    }

    public void setIsolationVerified(Boolean isolationVerified) {
        this.isolationVerified = isolationVerified;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ConfinedSpacePermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ConfinedSpacePermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ConfinedSpacePermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ConfinedSpacePermit lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public ConfinedSpacePermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public ConfinedSpacePermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConfinedSpacePermit)) {
            return false;
        }
        return getId() != null && getId().equals(((ConfinedSpacePermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ConfinedSpacePermit{" +
            "id=" + getId() +
            ", spaceDescription='" + getSpaceDescription() + "'" +
            ", oxygenPercent=" + getOxygenPercent() +
            ", combustibleGasPercentLEL=" + getCombustibleGasPercentLEL() +
            ", toxicGasPpm=" + getToxicGasPpm() +
            ", ventilationProvided='" + getVentilationProvided() + "'" +
            ", attendantName='" + getAttendantName() + "'" +
            ", rescuePlan='" + getRescuePlan() + "'" +
            ", isolationVerified='" + getIsolationVerified() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
