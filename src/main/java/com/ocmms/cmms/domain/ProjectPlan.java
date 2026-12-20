package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProjectPlanStatus;
import com.ocmms.cmms.domain.enumeration.ProjectPlanType;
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
 * A ProjectPlan.
 */
@Entity
@Table(name = "project_plan")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectPlan extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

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
    @Column(name = "version_number", nullable = false)
    private Integer versionNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "plan_type", nullable = false)
    private ProjectPlanType planType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectPlanStatus status;

    @Column(name = "planned_start")
    private LocalDate plannedStart;

    @Column(name = "planned_finish")
    private LocalDate plannedFinish;

    @Column(name = "baseline_start")
    private LocalDate baselineStart;

    @Column(name = "baseline_finish")
    private LocalDate baselineFinish;

    @Column(name = "budget_baseline", precision = 21, scale = 2)
    private BigDecimal budgetBaseline;

    @Column(name = "approved_at")
    private ZonedDateTime approvedAt;

    @Column(name = "change_summary")
    private String changeSummary;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approvedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectPlan id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlanCode() {
        return this.planCode;
    }

    public ProjectPlan planCode(String planCode) {
        this.setPlanCode(planCode);
        return this;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public Integer getVersionNumber() {
        return this.versionNumber;
    }

    public ProjectPlan versionNumber(Integer versionNumber) {
        this.setVersionNumber(versionNumber);
        return this;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public ProjectPlanType getPlanType() {
        return this.planType;
    }

    public ProjectPlan planType(ProjectPlanType planType) {
        this.setPlanType(planType);
        return this;
    }

    public void setPlanType(ProjectPlanType planType) {
        this.planType = planType;
    }

    public ProjectPlanStatus getStatus() {
        return this.status;
    }

    public ProjectPlan status(ProjectPlanStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ProjectPlanStatus status) {
        this.status = status;
    }

    public LocalDate getPlannedStart() {
        return this.plannedStart;
    }

    public ProjectPlan plannedStart(LocalDate plannedStart) {
        this.setPlannedStart(plannedStart);
        return this;
    }

    public void setPlannedStart(LocalDate plannedStart) {
        this.plannedStart = plannedStart;
    }

    public LocalDate getPlannedFinish() {
        return this.plannedFinish;
    }

    public ProjectPlan plannedFinish(LocalDate plannedFinish) {
        this.setPlannedFinish(plannedFinish);
        return this;
    }

    public void setPlannedFinish(LocalDate plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public LocalDate getBaselineStart() {
        return this.baselineStart;
    }

    public ProjectPlan baselineStart(LocalDate baselineStart) {
        this.setBaselineStart(baselineStart);
        return this;
    }

    public void setBaselineStart(LocalDate baselineStart) {
        this.baselineStart = baselineStart;
    }

    public LocalDate getBaselineFinish() {
        return this.baselineFinish;
    }

    public ProjectPlan baselineFinish(LocalDate baselineFinish) {
        this.setBaselineFinish(baselineFinish);
        return this;
    }

    public void setBaselineFinish(LocalDate baselineFinish) {
        this.baselineFinish = baselineFinish;
    }

    public BigDecimal getBudgetBaseline() {
        return this.budgetBaseline;
    }

    public ProjectPlan budgetBaseline(BigDecimal budgetBaseline) {
        this.setBudgetBaseline(budgetBaseline);
        return this;
    }

    public void setBudgetBaseline(BigDecimal budgetBaseline) {
        this.budgetBaseline = budgetBaseline;
    }

    public ZonedDateTime getApprovedAt() {
        return this.approvedAt;
    }

    public ProjectPlan approvedAt(ZonedDateTime approvedAt) {
        this.setApprovedAt(approvedAt);
        return this;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getChangeSummary() {
        return this.changeSummary;
    }

    public ProjectPlan changeSummary(String changeSummary) {
        this.setChangeSummary(changeSummary);
        return this;
    }

    public void setChangeSummary(String changeSummary) {
        this.changeSummary = changeSummary;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProjectPlan createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProjectPlan createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProjectPlan lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProjectPlan lastModifiedDate(Instant lastModifiedDate) {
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

    public ProjectPlan setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Project getProject() {
        return this.project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public ProjectPlan project(Project project) {
        this.setProject(project);
        return this;
    }

    public OrganizationMember getApprovedBy() {
        return this.approvedBy;
    }

    public void setApprovedBy(OrganizationMember organizationMember) {
        this.approvedBy = organizationMember;
    }

    public ProjectPlan approvedBy(OrganizationMember organizationMember) {
        this.setApprovedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectPlan)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectPlan) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectPlan{" +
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
            "}";
    }
}
