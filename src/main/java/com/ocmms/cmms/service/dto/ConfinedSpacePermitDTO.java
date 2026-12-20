package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ConfinedSpacePermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ConfinedSpacePermitDTO implements Serializable {

    private Long id;

    @NotNull
    private String spaceDescription;

    @NotNull
    private BigDecimal oxygenPercent;

    @NotNull
    private BigDecimal combustibleGasPercentLEL;

    @NotNull
    private BigDecimal toxicGasPpm;

    @NotNull
    private Boolean ventilationProvided;

    @NotNull
    private String attendantName;

    @NotNull
    private String rescuePlan;

    @NotNull
    private Boolean isolationVerified;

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

    public String getSpaceDescription() {
        return spaceDescription;
    }

    public void setSpaceDescription(String spaceDescription) {
        this.spaceDescription = spaceDescription;
    }

    public BigDecimal getOxygenPercent() {
        return oxygenPercent;
    }

    public void setOxygenPercent(BigDecimal oxygenPercent) {
        this.oxygenPercent = oxygenPercent;
    }

    public BigDecimal getCombustibleGasPercentLEL() {
        return combustibleGasPercentLEL;
    }

    public void setCombustibleGasPercentLEL(BigDecimal combustibleGasPercentLEL) {
        this.combustibleGasPercentLEL = combustibleGasPercentLEL;
    }

    public BigDecimal getToxicGasPpm() {
        return toxicGasPpm;
    }

    public void setToxicGasPpm(BigDecimal toxicGasPpm) {
        this.toxicGasPpm = toxicGasPpm;
    }

    public Boolean getVentilationProvided() {
        return ventilationProvided;
    }

    public void setVentilationProvided(Boolean ventilationProvided) {
        this.ventilationProvided = ventilationProvided;
    }

    public String getAttendantName() {
        return attendantName;
    }

    public void setAttendantName(String attendantName) {
        this.attendantName = attendantName;
    }

    public String getRescuePlan() {
        return rescuePlan;
    }

    public void setRescuePlan(String rescuePlan) {
        this.rescuePlan = rescuePlan;
    }

    public Boolean getIsolationVerified() {
        return isolationVerified;
    }

    public void setIsolationVerified(Boolean isolationVerified) {
        this.isolationVerified = isolationVerified;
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
        if (!(o instanceof ConfinedSpacePermitDTO)) {
            return false;
        }

        ConfinedSpacePermitDTO confinedSpacePermitDTO = (ConfinedSpacePermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, confinedSpacePermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ConfinedSpacePermitDTO{" +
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
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
