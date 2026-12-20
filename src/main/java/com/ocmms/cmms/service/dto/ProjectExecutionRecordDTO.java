package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectExecutionStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProjectExecutionRecord} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectExecutionRecordDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate executionDate;

    private BigDecimal progressPct;

    private BigDecimal workedHours;

    @Lob
    private String completedWork;

    @Lob
    private String issues;

    @Lob
    private String nextSteps;

    @NotNull
    private ProjectExecutionStatus status;

    @NotNull
    private ZonedDateTime recordedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProjectTaskDTO projectTask;

    @NotNull
    private OrganizationMemberDTO recordedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(LocalDate executionDate) {
        this.executionDate = executionDate;
    }

    public BigDecimal getProgressPct() {
        return progressPct;
    }

    public void setProgressPct(BigDecimal progressPct) {
        this.progressPct = progressPct;
    }

    public BigDecimal getWorkedHours() {
        return workedHours;
    }

    public void setWorkedHours(BigDecimal workedHours) {
        this.workedHours = workedHours;
    }

    public String getCompletedWork() {
        return completedWork;
    }

    public void setCompletedWork(String completedWork) {
        this.completedWork = completedWork;
    }

    public String getIssues() {
        return issues;
    }

    public void setIssues(String issues) {
        this.issues = issues;
    }

    public String getNextSteps() {
        return nextSteps;
    }

    public void setNextSteps(String nextSteps) {
        this.nextSteps = nextSteps;
    }

    public ProjectExecutionStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectExecutionStatus status) {
        this.status = status;
    }

    public ZonedDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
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

    public ProjectTaskDTO getProjectTask() {
        return projectTask;
    }

    public void setProjectTask(ProjectTaskDTO projectTask) {
        this.projectTask = projectTask;
    }

    public OrganizationMemberDTO getRecordedBy() {
        return recordedBy;
    }

    public void setRecordedBy(OrganizationMemberDTO recordedBy) {
        this.recordedBy = recordedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectExecutionRecordDTO)) {
            return false;
        }

        ProjectExecutionRecordDTO projectExecutionRecordDTO = (ProjectExecutionRecordDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectExecutionRecordDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectExecutionRecordDTO{" +
            "id=" + getId() +
            ", executionDate='" + getExecutionDate() + "'" +
            ", progressPct=" + getProgressPct() +
            ", workedHours=" + getWorkedHours() +
            ", completedWork='" + getCompletedWork() + "'" +
            ", issues='" + getIssues() + "'" +
            ", nextSteps='" + getNextSteps() + "'" +
            ", status='" + getStatus() + "'" +
            ", recordedAt='" + getRecordedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", projectTask=" + getProjectTask() +
            ", recordedBy=" + getRecordedBy() +
            "}";
    }
}
