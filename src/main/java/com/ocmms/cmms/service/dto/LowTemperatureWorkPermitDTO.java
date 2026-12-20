package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.LowTemperatureWorkPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LowTemperatureWorkPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private BigDecimal workTemperatureCelsius;

    @NotNull
    private Integer exposureDurationMinutes;

    @NotNull
    private Boolean thermalProtectionAvailable;

    @NotNull
    private String warmUpBreakPlan;

    @NotNull
    private String emergencyWarmingPlan;

    @NotNull
    private Boolean buddySystemRequired;

    @NotNull
    private Boolean buddyAssigned;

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

    public BigDecimal getWorkTemperatureCelsius() {
        return workTemperatureCelsius;
    }

    public void setWorkTemperatureCelsius(BigDecimal workTemperatureCelsius) {
        this.workTemperatureCelsius = workTemperatureCelsius;
    }

    public Integer getExposureDurationMinutes() {
        return exposureDurationMinutes;
    }

    public void setExposureDurationMinutes(Integer exposureDurationMinutes) {
        this.exposureDurationMinutes = exposureDurationMinutes;
    }

    public Boolean getThermalProtectionAvailable() {
        return thermalProtectionAvailable;
    }

    public void setThermalProtectionAvailable(Boolean thermalProtectionAvailable) {
        this.thermalProtectionAvailable = thermalProtectionAvailable;
    }

    public String getWarmUpBreakPlan() {
        return warmUpBreakPlan;
    }

    public void setWarmUpBreakPlan(String warmUpBreakPlan) {
        this.warmUpBreakPlan = warmUpBreakPlan;
    }

    public String getEmergencyWarmingPlan() {
        return emergencyWarmingPlan;
    }

    public void setEmergencyWarmingPlan(String emergencyWarmingPlan) {
        this.emergencyWarmingPlan = emergencyWarmingPlan;
    }

    public Boolean getBuddySystemRequired() {
        return buddySystemRequired;
    }

    public void setBuddySystemRequired(Boolean buddySystemRequired) {
        this.buddySystemRequired = buddySystemRequired;
    }

    public Boolean getBuddyAssigned() {
        return buddyAssigned;
    }

    public void setBuddyAssigned(Boolean buddyAssigned) {
        this.buddyAssigned = buddyAssigned;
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
        if (!(o instanceof LowTemperatureWorkPermitDTO)) {
            return false;
        }

        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = (LowTemperatureWorkPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lowTemperatureWorkPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LowTemperatureWorkPermitDTO{" +
            "id=" + getId() +
            ", workTemperatureCelsius=" + getWorkTemperatureCelsius() +
            ", exposureDurationMinutes=" + getExposureDurationMinutes() +
            ", thermalProtectionAvailable='" + getThermalProtectionAvailable() + "'" +
            ", warmUpBreakPlan='" + getWarmUpBreakPlan() + "'" +
            ", emergencyWarmingPlan='" + getEmergencyWarmingPlan() + "'" +
            ", buddySystemRequired='" + getBuddySystemRequired() + "'" +
            ", buddyAssigned='" + getBuddyAssigned() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
