package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.LiftingWorkPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LiftingWorkPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private String liftingPlanNumber;

    @NotNull
    private String loadDescription;

    @NotNull
    private BigDecimal loadWeightTons;

    @NotNull
    private String liftingEquipment;

    @NotNull
    private Boolean equipmentInspectionValid;

    @NotNull
    private Boolean operatorQualified;

    @NotNull
    private Boolean riggingInspected;

    @NotNull
    private Boolean groundBearingChecked;

    @NotNull
    private Boolean exclusionZoneEstablished;

    @NotNull
    private String signalPersonName;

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

    public String getLiftingPlanNumber() {
        return liftingPlanNumber;
    }

    public void setLiftingPlanNumber(String liftingPlanNumber) {
        this.liftingPlanNumber = liftingPlanNumber;
    }

    public String getLoadDescription() {
        return loadDescription;
    }

    public void setLoadDescription(String loadDescription) {
        this.loadDescription = loadDescription;
    }

    public BigDecimal getLoadWeightTons() {
        return loadWeightTons;
    }

    public void setLoadWeightTons(BigDecimal loadWeightTons) {
        this.loadWeightTons = loadWeightTons;
    }

    public String getLiftingEquipment() {
        return liftingEquipment;
    }

    public void setLiftingEquipment(String liftingEquipment) {
        this.liftingEquipment = liftingEquipment;
    }

    public Boolean getEquipmentInspectionValid() {
        return equipmentInspectionValid;
    }

    public void setEquipmentInspectionValid(Boolean equipmentInspectionValid) {
        this.equipmentInspectionValid = equipmentInspectionValid;
    }

    public Boolean getOperatorQualified() {
        return operatorQualified;
    }

    public void setOperatorQualified(Boolean operatorQualified) {
        this.operatorQualified = operatorQualified;
    }

    public Boolean getRiggingInspected() {
        return riggingInspected;
    }

    public void setRiggingInspected(Boolean riggingInspected) {
        this.riggingInspected = riggingInspected;
    }

    public Boolean getGroundBearingChecked() {
        return groundBearingChecked;
    }

    public void setGroundBearingChecked(Boolean groundBearingChecked) {
        this.groundBearingChecked = groundBearingChecked;
    }

    public Boolean getExclusionZoneEstablished() {
        return exclusionZoneEstablished;
    }

    public void setExclusionZoneEstablished(Boolean exclusionZoneEstablished) {
        this.exclusionZoneEstablished = exclusionZoneEstablished;
    }

    public String getSignalPersonName() {
        return signalPersonName;
    }

    public void setSignalPersonName(String signalPersonName) {
        this.signalPersonName = signalPersonName;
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
        if (!(o instanceof LiftingWorkPermitDTO)) {
            return false;
        }

        LiftingWorkPermitDTO liftingWorkPermitDTO = (LiftingWorkPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, liftingWorkPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LiftingWorkPermitDTO{" +
            "id=" + getId() +
            ", liftingPlanNumber='" + getLiftingPlanNumber() + "'" +
            ", loadDescription='" + getLoadDescription() + "'" +
            ", loadWeightTons=" + getLoadWeightTons() +
            ", liftingEquipment='" + getLiftingEquipment() + "'" +
            ", equipmentInspectionValid='" + getEquipmentInspectionValid() + "'" +
            ", operatorQualified='" + getOperatorQualified() + "'" +
            ", riggingInspected='" + getRiggingInspected() + "'" +
            ", groundBearingChecked='" + getGroundBearingChecked() + "'" +
            ", exclusionZoneEstablished='" + getExclusionZoneEstablished() + "'" +
            ", signalPersonName='" + getSignalPersonName() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
