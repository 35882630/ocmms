package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.EquipmentMaintenanceType;
import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenancePlanStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceTriggerSource;
import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A EquipmentMaintenancePlan.
 */
@Entity
@Table(name = "equipment_maintenance_plan")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EquipmentMaintenancePlan extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "plan_code", nullable = false, unique = true)
    private String planCode;

    @NotNull
    @Column(name = "title", nullable = false)
    private String title;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "plan_type", nullable = false)
    private EquipmentMaintenanceType planType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MaintenancePlanStatus status;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "trigger_source", nullable = false)
    private MaintenanceTriggerSource triggerSource;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private ProjectPriority priority;

    @NotNull
    @Column(name = "planned_start", nullable = false)
    private ZonedDateTime plannedStart;

    @Column(name = "planned_finish")
    private ZonedDateTime plannedFinish;

    @Column(name = "triggered_at")
    private ZonedDateTime triggeredAt;

    @Lob
    @Column(name = "trigger_description")
    private String triggerDescription;

    @Column(name = "trigger_value", precision = 21, scale = 2)
    private BigDecimal triggerValue;

    @Column(name = "estimated_duration_hours", precision = 21, scale = 2)
    private BigDecimal estimatedDurationHours;

    @Column(name = "recurrence_value")
    private Integer recurrenceValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "recurrence_unit")
    private MaintenanceIntervalUnit recurrenceUnit;

    @Lob
    @Column(name = "memo")
    private String memo;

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

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = {
            "manufacturer",
            "plantSection",
            "equipmentCategory",
            "equipmentType",
            "plantLocation",
            "weightUom",
            "procurementInformation",
            "ehssCriticalType",
            "regulatoryType",
            "equipmentStatus",
            "owner",
            "fixedAsset",
            "materialInventory",
            "workTasks",
        },
        allowSetters = true
    )
    private Equipment equipment;

    @ManyToOne(fetch = FetchType.LAZY)
    private InspectionStandard inspectionStandard;

    @ManyToOne(fetch = FetchType.LAZY)
    private MaintenanceStandard maintenanceStandard;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "standard", "otTagConfiguration" }, allowSetters = true)
    private MaintenanceConditionRule conditionRule;

    @ManyToOne(fetch = FetchType.LAZY)
    private OverhaulStandard overhaulStandard;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember assignedTo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EquipmentMaintenancePlan id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlanCode() {
        return this.planCode;
    }

    public EquipmentMaintenancePlan planCode(String planCode) {
        this.setPlanCode(planCode);
        return this;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getTitle() {
        return this.title;
    }

    public EquipmentMaintenancePlan title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public EquipmentMaintenanceType getPlanType() {
        return this.planType;
    }

    public EquipmentMaintenancePlan planType(EquipmentMaintenanceType planType) {
        this.setPlanType(planType);
        return this;
    }

    public void setPlanType(EquipmentMaintenanceType planType) {
        this.planType = planType;
    }

    public MaintenancePlanStatus getStatus() {
        return this.status;
    }

    public EquipmentMaintenancePlan status(MaintenancePlanStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(MaintenancePlanStatus status) {
        this.status = status;
    }

    public MaintenanceTriggerSource getTriggerSource() {
        return this.triggerSource;
    }

    public EquipmentMaintenancePlan triggerSource(MaintenanceTriggerSource triggerSource) {
        this.setTriggerSource(triggerSource);
        return this;
    }

    public void setTriggerSource(MaintenanceTriggerSource triggerSource) {
        this.triggerSource = triggerSource;
    }

    public ProjectPriority getPriority() {
        return this.priority;
    }

    public EquipmentMaintenancePlan priority(ProjectPriority priority) {
        this.setPriority(priority);
        return this;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
    }

    public ZonedDateTime getPlannedStart() {
        return this.plannedStart;
    }

    public EquipmentMaintenancePlan plannedStart(ZonedDateTime plannedStart) {
        this.setPlannedStart(plannedStart);
        return this;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedFinish() {
        return this.plannedFinish;
    }

    public EquipmentMaintenancePlan plannedFinish(ZonedDateTime plannedFinish) {
        this.setPlannedFinish(plannedFinish);
        return this;
    }

    public void setPlannedFinish(ZonedDateTime plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public ZonedDateTime getTriggeredAt() {
        return this.triggeredAt;
    }

    public EquipmentMaintenancePlan triggeredAt(ZonedDateTime triggeredAt) {
        this.setTriggeredAt(triggeredAt);
        return this;
    }

    public void setTriggeredAt(ZonedDateTime triggeredAt) {
        this.triggeredAt = triggeredAt;
    }

    public String getTriggerDescription() {
        return this.triggerDescription;
    }

    public EquipmentMaintenancePlan triggerDescription(String triggerDescription) {
        this.setTriggerDescription(triggerDescription);
        return this;
    }

    public void setTriggerDescription(String triggerDescription) {
        this.triggerDescription = triggerDescription;
    }

    public BigDecimal getTriggerValue() {
        return this.triggerValue;
    }

    public EquipmentMaintenancePlan triggerValue(BigDecimal triggerValue) {
        this.setTriggerValue(triggerValue);
        return this;
    }

    public void setTriggerValue(BigDecimal triggerValue) {
        this.triggerValue = triggerValue;
    }

    public BigDecimal getEstimatedDurationHours() {
        return this.estimatedDurationHours;
    }

    public EquipmentMaintenancePlan estimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.setEstimatedDurationHours(estimatedDurationHours);
        return this;
    }

    public void setEstimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.estimatedDurationHours = estimatedDurationHours;
    }

    public Integer getRecurrenceValue() {
        return this.recurrenceValue;
    }

    public EquipmentMaintenancePlan recurrenceValue(Integer recurrenceValue) {
        this.setRecurrenceValue(recurrenceValue);
        return this;
    }

    public void setRecurrenceValue(Integer recurrenceValue) {
        this.recurrenceValue = recurrenceValue;
    }

    public MaintenanceIntervalUnit getRecurrenceUnit() {
        return this.recurrenceUnit;
    }

    public EquipmentMaintenancePlan recurrenceUnit(MaintenanceIntervalUnit recurrenceUnit) {
        this.setRecurrenceUnit(recurrenceUnit);
        return this;
    }

    public void setRecurrenceUnit(MaintenanceIntervalUnit recurrenceUnit) {
        this.recurrenceUnit = recurrenceUnit;
    }

    public String getMemo() {
        return this.memo;
    }

    public EquipmentMaintenancePlan memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public EquipmentMaintenancePlan createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public EquipmentMaintenancePlan createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public EquipmentMaintenancePlan lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public EquipmentMaintenancePlan lastModifiedDate(Instant lastModifiedDate) {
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

    public EquipmentMaintenancePlan setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public EquipmentMaintenancePlan equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public InspectionStandard getInspectionStandard() {
        return this.inspectionStandard;
    }

    public void setInspectionStandard(InspectionStandard inspectionStandard) {
        this.inspectionStandard = inspectionStandard;
    }

    public EquipmentMaintenancePlan inspectionStandard(InspectionStandard inspectionStandard) {
        this.setInspectionStandard(inspectionStandard);
        return this;
    }

    public MaintenanceStandard getMaintenanceStandard() {
        return this.maintenanceStandard;
    }

    public void setMaintenanceStandard(MaintenanceStandard maintenanceStandard) {
        this.maintenanceStandard = maintenanceStandard;
    }

    public EquipmentMaintenancePlan maintenanceStandard(MaintenanceStandard maintenanceStandard) {
        this.setMaintenanceStandard(maintenanceStandard);
        return this;
    }

    public MaintenanceConditionRule getConditionRule() {
        return this.conditionRule;
    }

    public void setConditionRule(MaintenanceConditionRule maintenanceConditionRule) {
        this.conditionRule = maintenanceConditionRule;
    }

    public EquipmentMaintenancePlan conditionRule(MaintenanceConditionRule maintenanceConditionRule) {
        this.setConditionRule(maintenanceConditionRule);
        return this;
    }

    public OverhaulStandard getOverhaulStandard() {
        return this.overhaulStandard;
    }

    public void setOverhaulStandard(OverhaulStandard overhaulStandard) {
        this.overhaulStandard = overhaulStandard;
    }

    public EquipmentMaintenancePlan overhaulStandard(OverhaulStandard overhaulStandard) {
        this.setOverhaulStandard(overhaulStandard);
        return this;
    }

    public OrganizationMember getAssignedTo() {
        return this.assignedTo;
    }

    public void setAssignedTo(OrganizationMember organizationMember) {
        this.assignedTo = organizationMember;
    }

    public EquipmentMaintenancePlan assignedTo(OrganizationMember organizationMember) {
        this.setAssignedTo(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EquipmentMaintenancePlan)) {
            return false;
        }
        return getId() != null && getId().equals(((EquipmentMaintenancePlan) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EquipmentMaintenancePlan{" +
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
            "}";
    }
}
