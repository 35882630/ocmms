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
 * A ElectricalWorkPermit.
 */
@Entity
@Table(name = "electrical_work_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ElectricalWorkPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "equipment_or_circuit", nullable = false)
    private String equipmentOrCircuit;

    @NotNull
    @Column(name = "voltage", precision = 21, scale = 2, nullable = false)
    private BigDecimal voltage;

    @NotNull
    @Column(name = "isolation_verified", nullable = false)
    private Boolean isolationVerified;

    @NotNull
    @Column(name = "loto_applied", nullable = false)
    private Boolean lotoApplied;

    @NotNull
    @Column(name = "absence_of_voltage_verified", nullable = false)
    private Boolean absenceOfVoltageVerified;

    @NotNull
    @Column(name = "grounding_applied", nullable = false)
    private Boolean groundingApplied;

    @NotNull
    @Column(name = "arc_flash_ppe_available", nullable = false)
    private Boolean arcFlashPpeAvailable;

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

    public ElectricalWorkPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEquipmentOrCircuit() {
        return this.equipmentOrCircuit;
    }

    public ElectricalWorkPermit equipmentOrCircuit(String equipmentOrCircuit) {
        this.setEquipmentOrCircuit(equipmentOrCircuit);
        return this;
    }

    public void setEquipmentOrCircuit(String equipmentOrCircuit) {
        this.equipmentOrCircuit = equipmentOrCircuit;
    }

    public BigDecimal getVoltage() {
        return this.voltage;
    }

    public ElectricalWorkPermit voltage(BigDecimal voltage) {
        this.setVoltage(voltage);
        return this;
    }

    public void setVoltage(BigDecimal voltage) {
        this.voltage = voltage;
    }

    public Boolean getIsolationVerified() {
        return this.isolationVerified;
    }

    public ElectricalWorkPermit isolationVerified(Boolean isolationVerified) {
        this.setIsolationVerified(isolationVerified);
        return this;
    }

    public void setIsolationVerified(Boolean isolationVerified) {
        this.isolationVerified = isolationVerified;
    }

    public Boolean getLotoApplied() {
        return this.lotoApplied;
    }

    public ElectricalWorkPermit lotoApplied(Boolean lotoApplied) {
        this.setLotoApplied(lotoApplied);
        return this;
    }

    public void setLotoApplied(Boolean lotoApplied) {
        this.lotoApplied = lotoApplied;
    }

    public Boolean getAbsenceOfVoltageVerified() {
        return this.absenceOfVoltageVerified;
    }

    public ElectricalWorkPermit absenceOfVoltageVerified(Boolean absenceOfVoltageVerified) {
        this.setAbsenceOfVoltageVerified(absenceOfVoltageVerified);
        return this;
    }

    public void setAbsenceOfVoltageVerified(Boolean absenceOfVoltageVerified) {
        this.absenceOfVoltageVerified = absenceOfVoltageVerified;
    }

    public Boolean getGroundingApplied() {
        return this.groundingApplied;
    }

    public ElectricalWorkPermit groundingApplied(Boolean groundingApplied) {
        this.setGroundingApplied(groundingApplied);
        return this;
    }

    public void setGroundingApplied(Boolean groundingApplied) {
        this.groundingApplied = groundingApplied;
    }

    public Boolean getArcFlashPpeAvailable() {
        return this.arcFlashPpeAvailable;
    }

    public ElectricalWorkPermit arcFlashPpeAvailable(Boolean arcFlashPpeAvailable) {
        this.setArcFlashPpeAvailable(arcFlashPpeAvailable);
        return this;
    }

    public void setArcFlashPpeAvailable(Boolean arcFlashPpeAvailable) {
        this.arcFlashPpeAvailable = arcFlashPpeAvailable;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ElectricalWorkPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ElectricalWorkPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ElectricalWorkPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ElectricalWorkPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public ElectricalWorkPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public ElectricalWorkPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ElectricalWorkPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((ElectricalWorkPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ElectricalWorkPermit{" +
            "id=" + getId() +
            ", equipmentOrCircuit='" + getEquipmentOrCircuit() + "'" +
            ", voltage=" + getVoltage() +
            ", isolationVerified='" + getIsolationVerified() + "'" +
            ", lotoApplied='" + getLotoApplied() + "'" +
            ", absenceOfVoltageVerified='" + getAbsenceOfVoltageVerified() + "'" +
            ", groundingApplied='" + getGroundingApplied() + "'" +
            ", arcFlashPpeAvailable='" + getArcFlashPpeAvailable() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
