package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ElectricalWorkPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ElectricalWorkPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private String equipmentOrCircuit;

    @NotNull
    private BigDecimal voltage;

    @NotNull
    private Boolean isolationVerified;

    @NotNull
    private Boolean lotoApplied;

    @NotNull
    private Boolean absenceOfVoltageVerified;

    @NotNull
    private Boolean groundingApplied;

    @NotNull
    private Boolean arcFlashPpeAvailable;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkPermitDTO workPermit;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEquipmentOrCircuit() {
        return equipmentOrCircuit;
    }

    public void setEquipmentOrCircuit(String equipmentOrCircuit) {
        this.equipmentOrCircuit = equipmentOrCircuit;
    }

    public BigDecimal getVoltage() {
        return voltage;
    }

    public void setVoltage(BigDecimal voltage) {
        this.voltage = voltage;
    }

    public Boolean getIsolationVerified() {
        return isolationVerified;
    }

    public void setIsolationVerified(Boolean isolationVerified) {
        this.isolationVerified = isolationVerified;
    }

    public Boolean getLotoApplied() {
        return lotoApplied;
    }

    public void setLotoApplied(Boolean lotoApplied) {
        this.lotoApplied = lotoApplied;
    }

    public Boolean getAbsenceOfVoltageVerified() {
        return absenceOfVoltageVerified;
    }

    public void setAbsenceOfVoltageVerified(Boolean absenceOfVoltageVerified) {
        this.absenceOfVoltageVerified = absenceOfVoltageVerified;
    }

    public Boolean getGroundingApplied() {
        return groundingApplied;
    }

    public void setGroundingApplied(Boolean groundingApplied) {
        this.groundingApplied = groundingApplied;
    }

    public Boolean getArcFlashPpeAvailable() {
        return arcFlashPpeAvailable;
    }

    public void setArcFlashPpeAvailable(Boolean arcFlashPpeAvailable) {
        this.arcFlashPpeAvailable = arcFlashPpeAvailable;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public WorkPermitDTO getWorkPermit() {
        return workPermit;
    }

    public void setWorkPermit(WorkPermitDTO workPermit) {
        this.workPermit = workPermit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ElectricalWorkPermitDTO)) {
            return false;
        }

        ElectricalWorkPermitDTO electricalWorkPermitDTO = (ElectricalWorkPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, electricalWorkPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ElectricalWorkPermitDTO{" +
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
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
