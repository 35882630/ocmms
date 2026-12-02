package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.HotWorkPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HotWorkPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private String activityType;

    @NotNull
    private Boolean fireWatchRequired;

    private String fireWatchName;

    @NotNull
    private Boolean fireExtinguisherAvailable;

    @NotNull
    private Boolean combustibleMaterialsCleared;

    @NotNull
    private Boolean gasTestRequired;

    private BigDecimal gasTestResult;

    @NotNull
    private Boolean fireBlanketUsed;

    @NotNull
    private WorkPermitDTO workPermit;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public Boolean getFireWatchRequired() {
        return fireWatchRequired;
    }

    public void setFireWatchRequired(Boolean fireWatchRequired) {
        this.fireWatchRequired = fireWatchRequired;
    }

    public String getFireWatchName() {
        return fireWatchName;
    }

    public void setFireWatchName(String fireWatchName) {
        this.fireWatchName = fireWatchName;
    }

    public Boolean getFireExtinguisherAvailable() {
        return fireExtinguisherAvailable;
    }

    public void setFireExtinguisherAvailable(Boolean fireExtinguisherAvailable) {
        this.fireExtinguisherAvailable = fireExtinguisherAvailable;
    }

    public Boolean getCombustibleMaterialsCleared() {
        return combustibleMaterialsCleared;
    }

    public void setCombustibleMaterialsCleared(Boolean combustibleMaterialsCleared) {
        this.combustibleMaterialsCleared = combustibleMaterialsCleared;
    }

    public Boolean getGasTestRequired() {
        return gasTestRequired;
    }

    public void setGasTestRequired(Boolean gasTestRequired) {
        this.gasTestRequired = gasTestRequired;
    }

    public BigDecimal getGasTestResult() {
        return gasTestResult;
    }

    public void setGasTestResult(BigDecimal gasTestResult) {
        this.gasTestResult = gasTestResult;
    }

    public Boolean getFireBlanketUsed() {
        return fireBlanketUsed;
    }

    public void setFireBlanketUsed(Boolean fireBlanketUsed) {
        this.fireBlanketUsed = fireBlanketUsed;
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
        if (!(o instanceof HotWorkPermitDTO)) {
            return false;
        }

        HotWorkPermitDTO hotWorkPermitDTO = (HotWorkPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, hotWorkPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HotWorkPermitDTO{" +
            "id=" + getId() +
            ", activityType='" + getActivityType() + "'" +
            ", fireWatchRequired='" + getFireWatchRequired() + "'" +
            ", fireWatchName='" + getFireWatchName() + "'" +
            ", fireExtinguisherAvailable='" + getFireExtinguisherAvailable() + "'" +
            ", combustibleMaterialsCleared='" + getCombustibleMaterialsCleared() + "'" +
            ", gasTestRequired='" + getGasTestRequired() + "'" +
            ", gasTestResult=" + getGasTestResult() +
            ", fireBlanketUsed='" + getFireBlanketUsed() + "'" +
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
