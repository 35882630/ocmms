package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectPlanStatus;
import com.ocmms.cmms.domain.enumeration.ProjectPlanType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProjectPlan} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectPlanDTO implements Serializable {

    private Long id;

    @NotNull
    private String planCode;

    @NotNull
    private Integer versionNumber;

    @NotNull
    private ProjectPlanType planType;

    @NotNull
    private ProjectPlanStatus status;

    private LocalDate plannedStart;

    private LocalDate plannedFinish;

    private LocalDate baselineStart;

    private LocalDate baselineFinish;

    private BigDecimal budgetBaseline;

    private ZonedDateTime approvedAt;

    private String changeSummary;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProjectDTO project;

    private OrganizationMemberDTO approvedBy;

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

    public Integer getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public ProjectPlanType getPlanType() {
        return planType;
    }

    public void setPlanType(ProjectPlanType planType) {
        this.planType = planType;
    }

    public ProjectPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectPlanStatus status) {
        this.status = status;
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

    public BigDecimal getBudgetBaseline() {
        return budgetBaseline;
    }

    public void setBudgetBaseline(BigDecimal budgetBaseline) {
        this.budgetBaseline = budgetBaseline;
    }

    public ZonedDateTime getApprovedAt() {
        return approvedAt;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getChangeSummary() {
        return changeSummary;
    }

    public void setChangeSummary(String changeSummary) {
        this.changeSummary = changeSummary;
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

    public OrganizationMemberDTO getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(OrganizationMemberDTO approvedBy) {
        this.approvedBy = approvedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectPlanDTO)) {
            return false;
        }

        ProjectPlanDTO projectPlanDTO = (ProjectPlanDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectPlanDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectPlanDTO{" +
            "id=" + getId() +
            ", planCode='" + getPlanCode() + "'" +
            ", versionNumber=" + getVersionNumber() +
            ", planType='" + getPlanType() + "'" +
            ", status='" + getStatus() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedFinish='" + getPlannedFinish() + "'" +
            ", baselineStart='" + getBaselineStart() + "'" +
            ", baselineFinish='" + getBaselineFinish() + "'" +
            ", budgetBaseline=" + getBudgetBaseline() +
            ", approvedAt='" + getApprovedAt() + "'" +
            ", changeSummary='" + getChangeSummary() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", project=" + getProject() +
            ", approvedBy=" + getApprovedBy() +
            "}";
    }
}
