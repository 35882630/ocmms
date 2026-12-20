package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProjectExecutionStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProjectExecutionRecord.
 */
@Entity
@Table(name = "project_execution_record")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectExecutionRecord extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "execution_date", nullable = false)
    private LocalDate executionDate;

    @Column(name = "progress_pct", precision = 21, scale = 2)
    private BigDecimal progressPct;

    @Column(name = "worked_hours", precision = 21, scale = 2)
    private BigDecimal workedHours;

    @Lob
    @Column(name = "completed_work")
    private String completedWork;

    @Lob
    @Column(name = "issues")
    private String issues;

    @Lob
    @Column(name = "next_steps")
    private String nextSteps;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectExecutionStatus status;

    @NotNull
    @Column(name = "recorded_at", nullable = false)
    private ZonedDateTime recordedAt;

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
    @JsonIgnoreProperties(value = { "project", "plan", "parent", "assignee", "childrens" }, allowSetters = true)
    private ProjectTask projectTask;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember recordedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectExecutionRecord id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getExecutionDate() {
        return this.executionDate;
    }

    public ProjectExecutionRecord executionDate(LocalDate executionDate) {
        this.setExecutionDate(executionDate);
        return this;
    }

    public void setExecutionDate(LocalDate executionDate) {
        this.executionDate = executionDate;
    }

    public BigDecimal getProgressPct() {
        return this.progressPct;
    }

    public ProjectExecutionRecord progressPct(BigDecimal progressPct) {
        this.setProgressPct(progressPct);
        return this;
    }

    public void setProgressPct(BigDecimal progressPct) {
        this.progressPct = progressPct;
    }

    public BigDecimal getWorkedHours() {
        return this.workedHours;
    }

    public ProjectExecutionRecord workedHours(BigDecimal workedHours) {
        this.setWorkedHours(workedHours);
        return this;
    }

    public void setWorkedHours(BigDecimal workedHours) {
        this.workedHours = workedHours;
    }

    public String getCompletedWork() {
        return this.completedWork;
    }

    public ProjectExecutionRecord completedWork(String completedWork) {
        this.setCompletedWork(completedWork);
        return this;
    }

    public void setCompletedWork(String completedWork) {
        this.completedWork = completedWork;
    }

    public String getIssues() {
        return this.issues;
    }

    public ProjectExecutionRecord issues(String issues) {
        this.setIssues(issues);
        return this;
    }

    public void setIssues(String issues) {
        this.issues = issues;
    }

    public String getNextSteps() {
        return this.nextSteps;
    }

    public ProjectExecutionRecord nextSteps(String nextSteps) {
        this.setNextSteps(nextSteps);
        return this;
    }

    public void setNextSteps(String nextSteps) {
        this.nextSteps = nextSteps;
    }

    public ProjectExecutionStatus getStatus() {
        return this.status;
    }

    public ProjectExecutionRecord status(ProjectExecutionStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ProjectExecutionStatus status) {
        this.status = status;
    }

    public ZonedDateTime getRecordedAt() {
        return this.recordedAt;
    }

    public ProjectExecutionRecord recordedAt(ZonedDateTime recordedAt) {
        this.setRecordedAt(recordedAt);
        return this;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProjectExecutionRecord createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProjectExecutionRecord createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProjectExecutionRecord lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProjectExecutionRecord lastModifiedDate(Instant lastModifiedDate) {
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

    public ProjectExecutionRecord setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public ProjectTask getProjectTask() {
        return this.projectTask;
    }

    public void setProjectTask(ProjectTask projectTask) {
        this.projectTask = projectTask;
    }

    public ProjectExecutionRecord projectTask(ProjectTask projectTask) {
        this.setProjectTask(projectTask);
        return this;
    }

    public OrganizationMember getRecordedBy() {
        return this.recordedBy;
    }

    public void setRecordedBy(OrganizationMember organizationMember) {
        this.recordedBy = organizationMember;
    }

    public ProjectExecutionRecord recordedBy(OrganizationMember organizationMember) {
        this.setRecordedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectExecutionRecord)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectExecutionRecord) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectExecutionRecord{" +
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
            "}";
    }
}
