package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectTaskStatus;
import com.ocmms.cmms.domain.enumeration.ProjectTaskType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProjectTask} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectTaskDTO implements Serializable {

    private Long id;

    @NotNull
    private String taskCode;

    @NotNull
    private String wbsCode;

    @NotNull
    private String name;

    @Lob
    private String description;

    @NotNull
    private ProjectTaskType taskType;

    @NotNull
    private ProjectTaskStatus status;

    @NotNull
    private ProjectPriority priority;

    private Integer sortOrder;

    private LocalDate plannedStart;

    private LocalDate plannedFinish;

    private LocalDate baselineStart;

    private LocalDate baselineFinish;

    private LocalDate actualStart;

    private LocalDate actualFinish;

    private BigDecimal progressPct;

    private BigDecimal estimatedHours;

    private BigDecimal actualHours;

    private BigDecimal plannedCost;

    private BigDecimal actualCost;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProjectDTO project;

    @NotNull
    private ProjectPlanDTO plan;

    private ProjectTaskDTO parent;

    private OrganizationMemberDTO assignee;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskCode() {
        return taskCode;
    }

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode;
    }

    public String getWbsCode() {
        return wbsCode;
    }

    public void setWbsCode(String wbsCode) {
        this.wbsCode = wbsCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectTaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(ProjectTaskType taskType) {
        this.taskType = taskType;
    }

    public ProjectTaskStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectTaskStatus status) {
        this.status = status;
    }

    public ProjectPriority getPriority() {
        return priority;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public LocalDate getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(LocalDate plannedStart) {
        this.plannedStart = plannedStart;
    }

    public LocalDate getPlannedFinish() {
        return plannedFinish;
    }

    public void setPlannedFinish(LocalDate plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public LocalDate getBaselineStart() {
        return baselineStart;
    }

    public void setBaselineStart(LocalDate baselineStart) {
        this.baselineStart = baselineStart;
    }

    public LocalDate getBaselineFinish() {
        return baselineFinish;
    }

    public void setBaselineFinish(LocalDate baselineFinish) {
        this.baselineFinish = baselineFinish;
    }

    public LocalDate getActualStart() {
        return actualStart;
    }

    public void setActualStart(LocalDate actualStart) {
        this.actualStart = actualStart;
    }

    public LocalDate getActualFinish() {
        return actualFinish;
    }

    public void setActualFinish(LocalDate actualFinish) {
        this.actualFinish = actualFinish;
    }

    public BigDecimal getProgressPct() {
        return progressPct;
    }

    public void setProgressPct(BigDecimal progressPct) {
        this.progressPct = progressPct;
    }

    public BigDecimal getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(BigDecimal estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public BigDecimal getActualHours() {
        return actualHours;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getPlannedCost() {
        return plannedCost;
    }

    public void setPlannedCost(BigDecimal plannedCost) {
        this.plannedCost = plannedCost;
    }

    public BigDecimal getActualCost() {
        return actualCost;
    }

    public void setActualCost(BigDecimal actualCost) {
        this.actualCost = actualCost;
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

    public ProjectDTO getProject() {
        return project;
    }

    public void setProject(ProjectDTO project) {
        this.project = project;
    }

    public ProjectPlanDTO getPlan() {
        return plan;
    }

    public void setPlan(ProjectPlanDTO plan) {
        this.plan = plan;
    }

    public ProjectTaskDTO getParent() {
        return parent;
    }

    public void setParent(ProjectTaskDTO parent) {
        this.parent = parent;
    }

    public OrganizationMemberDTO getAssignee() {
        return assignee;
    }

    public void setAssignee(OrganizationMemberDTO assignee) {
        this.assignee = assignee;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectTaskDTO)) {
            return false;
        }

        ProjectTaskDTO projectTaskDTO = (ProjectTaskDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectTaskDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectTaskDTO{" +
            "id=" + getId() +
            ", taskCode='" + getTaskCode() + "'" +
            ", wbsCode='" + getWbsCode() + "'" +
            ", name='" + getName() + "'" +
            ", description='" + getDescription() + "'" +
            ", taskType='" + getTaskType() + "'" +
            ", status='" + getStatus() + "'" +
            ", priority='" + getPriority() + "'" +
            ", sortOrder=" + getSortOrder() +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedFinish='" + getPlannedFinish() + "'" +
            ", baselineStart='" + getBaselineStart() + "'" +
            ", baselineFinish='" + getBaselineFinish() + "'" +
            ", actualStart='" + getActualStart() + "'" +
            ", actualFinish='" + getActualFinish() + "'" +
            ", progressPct=" + getProgressPct() +
            ", estimatedHours=" + getEstimatedHours() +
            ", actualHours=" + getActualHours() +
            ", plannedCost=" + getPlannedCost() +
            ", actualCost=" + getActualCost() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", project=" + getProject() +
            ", plan=" + getPlan() +
            ", parent=" + getParent() +
            ", assignee=" + getAssignee() +
            "}";
    }
}
