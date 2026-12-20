package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.EquipmentMaintenanceType;
import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenancePlanStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceTriggerSource;
import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.EquipmentMaintenancePlan} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EquipmentMaintenancePlanDTO implements Serializable {

    private Long id;

    @NotNull
    private String planCode;

    @NotNull
    private String title;

    @NotNull
    private EquipmentMaintenanceType planType;

    @NotNull
    private MaintenancePlanStatus status;

    @NotNull
    private MaintenanceTriggerSource triggerSource;

    @NotNull
    private ProjectPriority priority;

    @NotNull
    private ZonedDateTime plannedStart;

    private ZonedDateTime plannedFinish;

    private ZonedDateTime triggeredAt;

    @Lob
    private String triggerDescription;

    private BigDecimal triggerValue;

    private BigDecimal estimatedDurationHours;

    private Integer recurrenceValue;

    private MaintenanceIntervalUnit recurrenceUnit;

    @Lob
    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private EquipmentDTO equipment;

    private InspectionStandardDTO inspectionStandard;

    private MaintenanceStandardDTO maintenanceStandard;

    private MaintenanceConditionRuleDTO conditionRule;

    private OverhaulStandardDTO overhaulStandard;

    private OrganizationMemberDTO assignedTo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public EquipmentMaintenanceType getPlanType() {
        return planType;
    }

    public void setPlanType(EquipmentMaintenanceType planType) {
        this.planType = planType;
    }

    public MaintenancePlanStatus getStatus() {
        return status;
    }

    public void setStatus(MaintenancePlanStatus status) {
        this.status = status;
    }

    public MaintenanceTriggerSource getTriggerSource() {
        return triggerSource;
    }

    public void setTriggerSource(MaintenanceTriggerSource triggerSource) {
        this.triggerSource = triggerSource;
    }

    public ProjectPriority getPriority() {
        return priority;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
    }

    public ZonedDateTime getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedFinish() {
        return plannedFinish;
    }

    public void setPlannedFinish(ZonedDateTime plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public ZonedDateTime getTriggeredAt() {
        return triggeredAt;
    }

    public void setTriggeredAt(ZonedDateTime triggeredAt) {
        this.triggeredAt = triggeredAt;
    }

    public String getTriggerDescription() {
        return triggerDescription;
    }

    public void setTriggerDescription(String triggerDescription) {
        this.triggerDescription = triggerDescription;
    }

    public BigDecimal getTriggerValue() {
        return triggerValue;
    }

    public void setTriggerValue(BigDecimal triggerValue) {
        this.triggerValue = triggerValue;
    }

    public BigDecimal getEstimatedDurationHours() {
        return estimatedDurationHours;
    }

    public void setEstimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.estimatedDurationHours = estimatedDurationHours;
    }

    public Integer getRecurrenceValue() {
        return recurrenceValue;
    }

    public void setRecurrenceValue(Integer recurrenceValue) {
        this.recurrenceValue = recurrenceValue;
    }

    public MaintenanceIntervalUnit getRecurrenceUnit() {
        return recurrenceUnit;
    }

    public void setRecurrenceUnit(MaintenanceIntervalUnit recurrenceUnit) {
        this.recurrenceUnit = recurrenceUnit;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public EquipmentDTO getEquipment() {
        return equipment;
    }

    public void setEquipment(EquipmentDTO equipment) {
        this.equipment = equipment;
    }

    public InspectionStandardDTO getInspectionStandard() {
        return inspectionStandard;
    }

    public void setInspectionStandard(InspectionStandardDTO inspectionStandard) {
        this.inspectionStandard = inspectionStandard;
    }

    public MaintenanceStandardDTO getMaintenanceStandard() {
        return maintenanceStandard;
    }

    public void setMaintenanceStandard(MaintenanceStandardDTO maintenanceStandard) {
        this.maintenanceStandard = maintenanceStandard;
    }

    public MaintenanceConditionRuleDTO getConditionRule() {
        return conditionRule;
    }

    public void setConditionRule(MaintenanceConditionRuleDTO conditionRule) {
        this.conditionRule = conditionRule;
    }

    public OverhaulStandardDTO getOverhaulStandard() {
        return overhaulStandard;
    }

    public void setOverhaulStandard(OverhaulStandardDTO overhaulStandard) {
        this.overhaulStandard = overhaulStandard;
    }

    public OrganizationMemberDTO getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(OrganizationMemberDTO assignedTo) {
        this.assignedTo = assignedTo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EquipmentMaintenancePlanDTO)) {
            return false;
        }

        EquipmentMaintenancePlanDTO equipmentMaintenancePlanDTO = (EquipmentMaintenancePlanDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, equipmentMaintenancePlanDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EquipmentMaintenancePlanDTO{" +
            "id=" + getId() +
            ", planCode='" + getPlanCode() + "'" +
            ", title='" + getTitle() + "'" +
            ", planType='" + getPlanType() + "'" +
            ", status='" + getStatus() + "'" +
            ", triggerSource='" + getTriggerSource() + "'" +
            ", priority='" + getPriority() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedFinish='" + getPlannedFinish() + "'" +
            ", triggeredAt='" + getTriggeredAt() + "'" +
            ", triggerDescription='" + getTriggerDescription() + "'" +
            ", triggerValue=" + getTriggerValue() +
            ", estimatedDurationHours=" + getEstimatedDurationHours() +
            ", recurrenceValue=" + getRecurrenceValue() +
            ", recurrenceUnit='" + getRecurrenceUnit() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", equipment=" + getEquipment() +
            ", inspectionStandard=" + getInspectionStandard() +
            ", maintenanceStandard=" + getMaintenanceStandard() +
            ", conditionRule=" + getConditionRule() +
            ", overhaulStandard=" + getOverhaulStandard() +
            ", assignedTo=" + getAssignedTo() +
            "}";
    }
}
