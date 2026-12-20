package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.MaintenanceExecutionStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceResultStatus;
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
 * A MaintenanceExecution.
 */
@Entity
@Table(name = "maintenance_execution")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceExecution extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "execution_code", nullable = false, unique = true)
    private String executionCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MaintenanceExecutionStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "result")
    private MaintenanceResultStatus result;

    @Column(name = "actual_start")
    private ZonedDateTime actualStart;

    @Column(name = "actual_finish")
    private ZonedDateTime actualFinish;

    @Lob
    @Column(name = "findings")
    private String findings;

    @Lob
    @Column(name = "work_performed")
    private String workPerformed;

    @Column(name = "downtime_minutes")
    private Integer downtimeMinutes;

    @Column(name = "labor_hours", precision = 21, scale = 2)
    private BigDecimal laborHours;

    @Column(name = "total_cost", precision = 21, scale = 2)
    private BigDecimal totalCost;

    @NotNull
    @Column(name = "follow_up_required", nullable = false)
    private Boolean followUpRequired;

    @Lob
    @Column(name = "follow_up_description")
    private String followUpDescription;

    @Lob
    @Column(name = "signoff_notes")
    private String signoffNotes;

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
        value = { "equipment", "inspectionStandard", "maintenanceStandard", "conditionRule", "overhaulStandard", "assignedTo" },
        allowSetters = true
    )
    private EquipmentMaintenancePlan plan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember executedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaintenanceExecution id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExecutionCode() {
        return this.executionCode;
    }

    public MaintenanceExecution executionCode(String executionCode) {
        this.setExecutionCode(executionCode);
        return this;
    }

    public void setExecutionCode(String executionCode) {
        this.executionCode = executionCode;
    }

    public MaintenanceExecutionStatus getStatus() {
        return this.status;
    }

    public MaintenanceExecution status(MaintenanceExecutionStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(MaintenanceExecutionStatus status) {
        this.status = status;
    }

    public MaintenanceResultStatus getResult() {
        return this.result;
    }

    public MaintenanceExecution result(MaintenanceResultStatus result) {
        this.setResult(result);
        return this;
    }

    public void setResult(MaintenanceResultStatus result) {
        this.result = result;
    }

    public ZonedDateTime getActualStart() {
        return this.actualStart;
    }

    public MaintenanceExecution actualStart(ZonedDateTime actualStart) {
        this.setActualStart(actualStart);
        return this;
    }

    public void setActualStart(ZonedDateTime actualStart) {
        this.actualStart = actualStart;
    }

    public ZonedDateTime getActualFinish() {
        return this.actualFinish;
    }

    public MaintenanceExecution actualFinish(ZonedDateTime actualFinish) {
        this.setActualFinish(actualFinish);
        return this;
    }

    public void setActualFinish(ZonedDateTime actualFinish) {
        this.actualFinish = actualFinish;
    }

    public String getFindings() {
        return this.findings;
    }

    public MaintenanceExecution findings(String findings) {
        this.setFindings(findings);
        return this;
    }

    public void setFindings(String findings) {
        this.findings = findings;
    }

    public String getWorkPerformed() {
        return this.workPerformed;
    }

    public MaintenanceExecution workPerformed(String workPerformed) {
        this.setWorkPerformed(workPerformed);
        return this;
    }

    public void setWorkPerformed(String workPerformed) {
        this.workPerformed = workPerformed;
    }

    public Integer getDowntimeMinutes() {
        return this.downtimeMinutes;
    }

    public MaintenanceExecution downtimeMinutes(Integer downtimeMinutes) {
        this.setDowntimeMinutes(downtimeMinutes);
        return this;
    }

    public void setDowntimeMinutes(Integer downtimeMinutes) {
        this.downtimeMinutes = downtimeMinutes;
    }

    public BigDecimal getLaborHours() {
        return this.laborHours;
    }

    public MaintenanceExecution laborHours(BigDecimal laborHours) {
        this.setLaborHours(laborHours);
        return this;
    }

    public void setLaborHours(BigDecimal laborHours) {
        this.laborHours = laborHours;
    }

    public BigDecimal getTotalCost() {
        return this.totalCost;
    }

    public MaintenanceExecution totalCost(BigDecimal totalCost) {
        this.setTotalCost(totalCost);
        return this;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public Boolean getFollowUpRequired() {
        return this.followUpRequired;
    }

    public MaintenanceExecution followUpRequired(Boolean followUpRequired) {
        this.setFollowUpRequired(followUpRequired);
        return this;
    }

    public void setFollowUpRequired(Boolean followUpRequired) {
        this.followUpRequired = followUpRequired;
    }

    public String getFollowUpDescription() {
        return this.followUpDescription;
    }

    public MaintenanceExecution followUpDescription(String followUpDescription) {
        this.setFollowUpDescription(followUpDescription);
        return this;
    }

    public void setFollowUpDescription(String followUpDescription) {
        this.followUpDescription = followUpDescription;
    }

    public String getSignoffNotes() {
        return this.signoffNotes;
    }

    public MaintenanceExecution signoffNotes(String signoffNotes) {
        this.setSignoffNotes(signoffNotes);
        return this;
    }

    public void setSignoffNotes(String signoffNotes) {
        this.signoffNotes = signoffNotes;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MaintenanceExecution createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MaintenanceExecution createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public MaintenanceExecution lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public MaintenanceExecution lastModifiedDate(Instant lastModifiedDate) {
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

    public MaintenanceExecution setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public EquipmentMaintenancePlan getPlan() {
        return this.plan;
    }

    public void setPlan(EquipmentMaintenancePlan equipmentMaintenancePlan) {
        this.plan = equipmentMaintenancePlan;
    }

    public MaintenanceExecution plan(EquipmentMaintenancePlan equipmentMaintenancePlan) {
        this.setPlan(equipmentMaintenancePlan);
        return this;
    }

    public OrganizationMember getExecutedBy() {
        return this.executedBy;
    }

    public void setExecutedBy(OrganizationMember organizationMember) {
        this.executedBy = organizationMember;
    }

    public MaintenanceExecution executedBy(OrganizationMember organizationMember) {
        this.setExecutedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceExecution)) {
            return false;
        }
        return getId() != null && getId().equals(((MaintenanceExecution) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceExecution{" +
            "id=" + getId() +
            ", executionCode='" + getExecutionCode() + "'" +
            ", status='" + getStatus() + "'" +
            ", result='" + getResult() + "'" +
            ", actualStart='" + getActualStart() + "'" +
            ", actualFinish='" + getActualFinish() + "'" +
            ", findings='" + getFindings() + "'" +
            ", workPerformed='" + getWorkPerformed() + "'" +
            ", downtimeMinutes=" + getDowntimeMinutes() +
            ", laborHours=" + getLaborHours() +
            ", totalCost=" + getTotalCost() +
            ", followUpRequired='" + getFollowUpRequired() + "'" +
            ", followUpDescription='" + getFollowUpDescription() + "'" +
            ", signoffNotes='" + getSignoffNotes() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
