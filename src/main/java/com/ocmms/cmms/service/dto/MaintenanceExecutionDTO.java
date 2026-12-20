package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MaintenanceExecutionStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceResultStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaintenanceExecution} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceExecutionDTO implements Serializable {

    private Long id;

    @NotNull
    private String executionCode;

    @NotNull
    private MaintenanceExecutionStatus status;

    private MaintenanceResultStatus result;

    private ZonedDateTime actualStart;

    private ZonedDateTime actualFinish;

    @Lob
    private String findings;

    @Lob
    private String workPerformed;

    private Integer downtimeMinutes;

    private BigDecimal laborHours;

    private BigDecimal totalCost;

    @NotNull
    private Boolean followUpRequired;

    @Lob
    private String followUpDescription;

    @Lob
    private String signoffNotes;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private EquipmentMaintenancePlanDTO plan;

    private OrganizationMemberDTO executedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExecutionCode() {
        return executionCode;
    }

    public void setExecutionCode(String executionCode) {
        this.executionCode = executionCode;
    }

    public MaintenanceExecutionStatus getStatus() {
        return status;
    }

    public void setStatus(MaintenanceExecutionStatus status) {
        this.status = status;
    }

    public MaintenanceResultStatus getResult() {
        return result;
    }

    public void setResult(MaintenanceResultStatus result) {
        this.result = result;
    }

    public ZonedDateTime getActualStart() {
        return actualStart;
    }

    public void setActualStart(ZonedDateTime actualStart) {
        this.actualStart = actualStart;
    }

    public ZonedDateTime getActualFinish() {
        return actualFinish;
    }

    public void setActualFinish(ZonedDateTime actualFinish) {
        this.actualFinish = actualFinish;
    }

    public String getFindings() {
        return findings;
    }

    public void setFindings(String findings) {
        this.findings = findings;
    }

    public String getWorkPerformed() {
        return workPerformed;
    }

    public void setWorkPerformed(String workPerformed) {
        this.workPerformed = workPerformed;
    }

    public Integer getDowntimeMinutes() {
        return downtimeMinutes;
    }

    public void setDowntimeMinutes(Integer downtimeMinutes) {
        this.downtimeMinutes = downtimeMinutes;
    }

    public BigDecimal getLaborHours() {
        return laborHours;
    }

    public void setLaborHours(BigDecimal laborHours) {
        this.laborHours = laborHours;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public Boolean getFollowUpRequired() {
        return followUpRequired;
    }

    public void setFollowUpRequired(Boolean followUpRequired) {
        this.followUpRequired = followUpRequired;
    }

    public String getFollowUpDescription() {
        return followUpDescription;
    }

    public void setFollowUpDescription(String followUpDescription) {
        this.followUpDescription = followUpDescription;
    }

    public String getSignoffNotes() {
        return signoffNotes;
    }

    public void setSignoffNotes(String signoffNotes) {
        this.signoffNotes = signoffNotes;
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

    public EquipmentMaintenancePlanDTO getPlan() {
        return plan;
    }

    public void setPlan(EquipmentMaintenancePlanDTO plan) {
        this.plan = plan;
    }

    public OrganizationMemberDTO getExecutedBy() {
        return executedBy;
    }

    public void setExecutedBy(OrganizationMemberDTO executedBy) {
        this.executedBy = executedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceExecutionDTO)) {
            return false;
        }

        MaintenanceExecutionDTO maintenanceExecutionDTO = (MaintenanceExecutionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, maintenanceExecutionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceExecutionDTO{" +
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
            ", plan=" + getPlan() +
            ", executedBy=" + getExecutedBy() +
            "}";
    }
}
