package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectSummaryType;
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
 * A ProjectSummary.
 */
@Entity
@Table(name = "project_summary")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectSummary extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "summary_code", nullable = false, unique = true)
    private String summaryCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "summary_type", nullable = false)
    private ProjectSummaryType summaryType;

    @Column(name = "period_start")
    private LocalDate periodStart;

    @Column(name = "period_end")
    private LocalDate periodEnd;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "overall_status", nullable = false)
    private ProjectStatus overallStatus;

    @Lob
    @Column(name = "executive_summary", nullable = false)
    private String executiveSummary;

    @Lob
    @Column(name = "completed_milestones")
    private String completedMilestones;

    @Lob
    @Column(name = "risks_and_issues")
    private String risksAndIssues;

    @Lob
    @Column(name = "lessons_learned")
    private String lessonsLearned;

    @Lob
    @Column(name = "next_steps")
    private String nextSteps;

    @Column(name = "final_cost", precision = 21, scale = 2)
    private BigDecimal finalCost;

    @NotNull
    @Column(name = "reported_at", nullable = false)
    private ZonedDateTime reportedAt;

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
    @JsonIgnoreProperties(value = { "manager", "sponsor", "customer" }, allowSetters = true)
    private Project project;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember reportedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectSummary id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSummaryCode() {
        return this.summaryCode;
    }

    public ProjectSummary summaryCode(String summaryCode) {
        this.setSummaryCode(summaryCode);
        return this;
    }

    public void setSummaryCode(String summaryCode) {
        this.summaryCode = summaryCode;
    }

    public ProjectSummaryType getSummaryType() {
        return this.summaryType;
    }

    public ProjectSummary summaryType(ProjectSummaryType summaryType) {
        this.setSummaryType(summaryType);
        return this;
    }

    public void setSummaryType(ProjectSummaryType summaryType) {
        this.summaryType = summaryType;
    }

    public LocalDate getPeriodStart() {
        return this.periodStart;
    }

    public ProjectSummary periodStart(LocalDate periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return this.periodEnd;
    }

    public ProjectSummary periodEnd(LocalDate periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public ProjectStatus getOverallStatus() {
        return this.overallStatus;
    }

    public ProjectSummary overallStatus(ProjectStatus overallStatus) {
        this.setOverallStatus(overallStatus);
        return this;
    }

    public void setOverallStatus(ProjectStatus overallStatus) {
        this.overallStatus = overallStatus;
    }

    public String getExecutiveSummary() {
        return this.executiveSummary;
    }

    public ProjectSummary executiveSummary(String executiveSummary) {
        this.setExecutiveSummary(executiveSummary);
        return this;
    }

    public void setExecutiveSummary(String executiveSummary) {
        this.executiveSummary = executiveSummary;
    }

    public String getCompletedMilestones() {
        return this.completedMilestones;
    }

    public ProjectSummary completedMilestones(String completedMilestones) {
        this.setCompletedMilestones(completedMilestones);
        return this;
    }

    public void setCompletedMilestones(String completedMilestones) {
        this.completedMilestones = completedMilestones;
    }

    public String getRisksAndIssues() {
        return this.risksAndIssues;
    }

    public ProjectSummary risksAndIssues(String risksAndIssues) {
        this.setRisksAndIssues(risksAndIssues);
        return this;
    }

    public void setRisksAndIssues(String risksAndIssues) {
        this.risksAndIssues = risksAndIssues;
    }

    public String getLessonsLearned() {
        return this.lessonsLearned;
    }

    public ProjectSummary lessonsLearned(String lessonsLearned) {
        this.setLessonsLearned(lessonsLearned);
        return this;
    }

    public void setLessonsLearned(String lessonsLearned) {
        this.lessonsLearned = lessonsLearned;
    }

    public String getNextSteps() {
        return this.nextSteps;
    }

    public ProjectSummary nextSteps(String nextSteps) {
        this.setNextSteps(nextSteps);
        return this;
    }

    public void setNextSteps(String nextSteps) {
        this.nextSteps = nextSteps;
    }

    public BigDecimal getFinalCost() {
        return this.finalCost;
    }

    public ProjectSummary finalCost(BigDecimal finalCost) {
        this.setFinalCost(finalCost);
        return this;
    }

    public void setFinalCost(BigDecimal finalCost) {
        this.finalCost = finalCost;
    }

    public ZonedDateTime getReportedAt() {
        return this.reportedAt;
    }

    public ProjectSummary reportedAt(ZonedDateTime reportedAt) {
        this.setReportedAt(reportedAt);
        return this;
    }

    public void setReportedAt(ZonedDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProjectSummary createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProjectSummary createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProjectSummary lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProjectSummary lastModifiedDate(Instant lastModifiedDate) {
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

    public ProjectSummary setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Project getProject() {
        return this.project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public ProjectSummary project(Project project) {
        this.setProject(project);
        return this;
    }

    public OrganizationMember getReportedBy() {
        return this.reportedBy;
    }

    public void setReportedBy(OrganizationMember organizationMember) {
        this.reportedBy = organizationMember;
    }

    public ProjectSummary reportedBy(OrganizationMember organizationMember) {
        this.setReportedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectSummary)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectSummary) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectSummary{" +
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
            "}";
    }
}
