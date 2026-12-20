package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectSummaryType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProjectSummary} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectSummaryDTO implements Serializable {

    private Long id;

    @NotNull
    private String summaryCode;

    @NotNull
    private ProjectSummaryType summaryType;

    private LocalDate periodStart;

    private LocalDate periodEnd;

    @NotNull
    private ProjectStatus overallStatus;

    @Lob
    private String executiveSummary;

    @Lob
    private String completedMilestones;

    @Lob
    private String risksAndIssues;

    @Lob
    private String lessonsLearned;

    @Lob
    private String nextSteps;

    private BigDecimal finalCost;

    @NotNull
    private ZonedDateTime reportedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProjectDTO project;

    @NotNull
    private OrganizationMemberDTO reportedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSummaryCode() {
        return summaryCode;
    }

    public void setSummaryCode(String summaryCode) {
        this.summaryCode = summaryCode;
    }

    public ProjectSummaryType getSummaryType() {
        return summaryType;
    }

    public void setSummaryType(ProjectSummaryType summaryType) {
        this.summaryType = summaryType;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public ProjectStatus getOverallStatus() {
        return overallStatus;
    }

    public void setOverallStatus(ProjectStatus overallStatus) {
        this.overallStatus = overallStatus;
    }

    public String getExecutiveSummary() {
        return executiveSummary;
    }

    public void setExecutiveSummary(String executiveSummary) {
        this.executiveSummary = executiveSummary;
    }

    public String getCompletedMilestones() {
        return completedMilestones;
    }

    public void setCompletedMilestones(String completedMilestones) {
        this.completedMilestones = completedMilestones;
    }

    public String getRisksAndIssues() {
        return risksAndIssues;
    }

    public void setRisksAndIssues(String risksAndIssues) {
        this.risksAndIssues = risksAndIssues;
    }

    public String getLessonsLearned() {
        return lessonsLearned;
    }

    public void setLessonsLearned(String lessonsLearned) {
        this.lessonsLearned = lessonsLearned;
    }

    public String getNextSteps() {
        return nextSteps;
    }

    public void setNextSteps(String nextSteps) {
        this.nextSteps = nextSteps;
    }

    public BigDecimal getFinalCost() {
        return finalCost;
    }

    public void setFinalCost(BigDecimal finalCost) {
        this.finalCost = finalCost;
    }

    public ZonedDateTime getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(ZonedDateTime reportedAt) {
        this.reportedAt = reportedAt;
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

    public OrganizationMemberDTO getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(OrganizationMemberDTO reportedBy) {
        this.reportedBy = reportedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectSummaryDTO)) {
            return false;
        }

        ProjectSummaryDTO projectSummaryDTO = (ProjectSummaryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectSummaryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectSummaryDTO{" +
            "id=" + getId() +
            ", summaryCode='" + getSummaryCode() + "'" +
            ", summaryType='" + getSummaryType() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", overallStatus='" + getOverallStatus() + "'" +
            ", executiveSummary='" + getExecutiveSummary() + "'" +
            ", completedMilestones='" + getCompletedMilestones() + "'" +
            ", risksAndIssues='" + getRisksAndIssues() + "'" +
            ", lessonsLearned='" + getLessonsLearned() + "'" +
            ", nextSteps='" + getNextSteps() + "'" +
            ", finalCost=" + getFinalCost() +
            ", reportedAt='" + getReportedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", project=" + getProject() +
            ", reportedBy=" + getReportedBy() +
            "}";
    }
}
