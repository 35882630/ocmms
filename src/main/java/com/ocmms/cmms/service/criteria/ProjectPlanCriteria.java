package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectPlanStatus;
import com.ocmms.cmms.domain.enumeration.ProjectPlanType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProjectPlan} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectPlanResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /project-plans?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectPlanCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectPlanType
     */
    public static class ProjectPlanTypeFilter extends Filter<ProjectPlanType> {

        public ProjectPlanTypeFilter() {}

        public ProjectPlanTypeFilter(ProjectPlanTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProjectPlanTypeFilter copy() {
            return new ProjectPlanTypeFilter(this);
        }
    }

    /**
     * Class for filtering ProjectPlanStatus
     */
    public static class ProjectPlanStatusFilter extends Filter<ProjectPlanStatus> {

        public ProjectPlanStatusFilter() {}

        public ProjectPlanStatusFilter(ProjectPlanStatusFilter filter) {
            super(filter);
        }

        @Override
        public ProjectPlanStatusFilter copy() {
            return new ProjectPlanStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter planCode;

    private IntegerFilter versionNumber;

    private ProjectPlanTypeFilter planType;

    private ProjectPlanStatusFilter status;

    private LocalDateFilter plannedStart;

    private LocalDateFilter plannedFinish;

    private LocalDateFilter baselineStart;

    private LocalDateFilter baselineFinish;

    private BigDecimalFilter budgetBaseline;

    private ZonedDateTimeFilter approvedAt;

    private StringFilter changeSummary;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter projectId;

    private LongFilter approvedById;

    private Boolean distinct;

    public ProjectPlanCriteria() {}

    public ProjectPlanCriteria(ProjectPlanCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.planCode = other.optionalPlanCode().map(StringFilter::copy).orElse(null);
        this.versionNumber = other.optionalVersionNumber().map(IntegerFilter::copy).orElse(null);
        this.planType = other.optionalPlanType().map(ProjectPlanTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ProjectPlanStatusFilter::copy).orElse(null);
        this.plannedStart = other.optionalPlannedStart().map(LocalDateFilter::copy).orElse(null);
        this.plannedFinish = other.optionalPlannedFinish().map(LocalDateFilter::copy).orElse(null);
        this.baselineStart = other.optionalBaselineStart().map(LocalDateFilter::copy).orElse(null);
        this.baselineFinish = other.optionalBaselineFinish().map(LocalDateFilter::copy).orElse(null);
        this.budgetBaseline = other.optionalBudgetBaseline().map(BigDecimalFilter::copy).orElse(null);
        this.approvedAt = other.optionalApprovedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.changeSummary = other.optionalChangeSummary().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.projectId = other.optionalProjectId().map(LongFilter::copy).orElse(null);
        this.approvedById = other.optionalApprovedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectPlanCriteria copy() {
        return new ProjectPlanCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getPlanCode() {
        return planCode;
    }

    public Optional<StringFilter> optionalPlanCode() {
        return Optional.ofNullable(planCode);
    }

    public StringFilter planCode() {
        if (planCode == null) {
            setPlanCode(new StringFilter());
        }
        return planCode;
    }

    public void setPlanCode(StringFilter planCode) {
        this.planCode = planCode;
    }

    public IntegerFilter getVersionNumber() {
        return versionNumber;
    }

    public Optional<IntegerFilter> optionalVersionNumber() {
        return Optional.ofNullable(versionNumber);
    }

    public IntegerFilter versionNumber() {
        if (versionNumber == null) {
            setVersionNumber(new IntegerFilter());
        }
        return versionNumber;
    }

    public void setVersionNumber(IntegerFilter versionNumber) {
        this.versionNumber = versionNumber;
    }

    public ProjectPlanTypeFilter getPlanType() {
        return planType;
    }

    public Optional<ProjectPlanTypeFilter> optionalPlanType() {
        return Optional.ofNullable(planType);
    }

    public ProjectPlanTypeFilter planType() {
        if (planType == null) {
            setPlanType(new ProjectPlanTypeFilter());
        }
        return planType;
    }

    public void setPlanType(ProjectPlanTypeFilter planType) {
        this.planType = planType;
    }

    public ProjectPlanStatusFilter getStatus() {
        return status;
    }

    public Optional<ProjectPlanStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ProjectPlanStatusFilter status() {
        if (status == null) {
            setStatus(new ProjectPlanStatusFilter());
        }
        return status;
    }

    public void setStatus(ProjectPlanStatusFilter status) {
        this.status = status;
    }

    public LocalDateFilter getPlannedStart() {
        return plannedStart;
    }

    public Optional<LocalDateFilter> optionalPlannedStart() {
        return Optional.ofNullable(plannedStart);
    }

    public LocalDateFilter plannedStart() {
        if (plannedStart == null) {
            setPlannedStart(new LocalDateFilter());
        }
        return plannedStart;
    }

    public void setPlannedStart(LocalDateFilter plannedStart) {
        this.plannedStart = plannedStart;
    }

    public LocalDateFilter getPlannedFinish() {
        return plannedFinish;
    }

    public Optional<LocalDateFilter> optionalPlannedFinish() {
        return Optional.ofNullable(plannedFinish);
    }

    public LocalDateFilter plannedFinish() {
        if (plannedFinish == null) {
            setPlannedFinish(new LocalDateFilter());
        }
        return plannedFinish;
    }

    public void setPlannedFinish(LocalDateFilter plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public LocalDateFilter getBaselineStart() {
        return baselineStart;
    }

    public Optional<LocalDateFilter> optionalBaselineStart() {
        return Optional.ofNullable(baselineStart);
    }

    public LocalDateFilter baselineStart() {
        if (baselineStart == null) {
            setBaselineStart(new LocalDateFilter());
        }
        return baselineStart;
    }

    public void setBaselineStart(LocalDateFilter baselineStart) {
        this.baselineStart = baselineStart;
    }

    public LocalDateFilter getBaselineFinish() {
        return baselineFinish;
    }

    public Optional<LocalDateFilter> optionalBaselineFinish() {
        return Optional.ofNullable(baselineFinish);
    }

    public LocalDateFilter baselineFinish() {
        if (baselineFinish == null) {
            setBaselineFinish(new LocalDateFilter());
        }
        return baselineFinish;
    }

    public void setBaselineFinish(LocalDateFilter baselineFinish) {
        this.baselineFinish = baselineFinish;
    }

    public BigDecimalFilter getBudgetBaseline() {
        return budgetBaseline;
    }

    public Optional<BigDecimalFilter> optionalBudgetBaseline() {
        return Optional.ofNullable(budgetBaseline);
    }

    public BigDecimalFilter budgetBaseline() {
        if (budgetBaseline == null) {
            setBudgetBaseline(new BigDecimalFilter());
        }
        return budgetBaseline;
    }

    public void setBudgetBaseline(BigDecimalFilter budgetBaseline) {
        this.budgetBaseline = budgetBaseline;
    }

    public ZonedDateTimeFilter getApprovedAt() {
        return approvedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalApprovedAt() {
        return Optional.ofNullable(approvedAt);
    }

    public ZonedDateTimeFilter approvedAt() {
        if (approvedAt == null) {
            setApprovedAt(new ZonedDateTimeFilter());
        }
        return approvedAt;
    }

    public void setApprovedAt(ZonedDateTimeFilter approvedAt) {
        this.approvedAt = approvedAt;
    }

    public StringFilter getChangeSummary() {
        return changeSummary;
    }

    public Optional<StringFilter> optionalChangeSummary() {
        return Optional.ofNullable(changeSummary);
    }

    public StringFilter changeSummary() {
        if (changeSummary == null) {
            setChangeSummary(new StringFilter());
        }
        return changeSummary;
    }

    public void setChangeSummary(StringFilter changeSummary) {
        this.changeSummary = changeSummary;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getProjectId() {
        return projectId;
    }

    public Optional<LongFilter> optionalProjectId() {
        return Optional.ofNullable(projectId);
    }

    public LongFilter projectId() {
        if (projectId == null) {
            setProjectId(new LongFilter());
        }
        return projectId;
    }

    public void setProjectId(LongFilter projectId) {
        this.projectId = projectId;
    }

    public LongFilter getApprovedById() {
        return approvedById;
    }

    public Optional<LongFilter> optionalApprovedById() {
        return Optional.ofNullable(approvedById);
    }

    public LongFilter approvedById() {
        if (approvedById == null) {
            setApprovedById(new LongFilter());
        }
        return approvedById;
    }

    public void setApprovedById(LongFilter approvedById) {
        this.approvedById = approvedById;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ProjectPlanCriteria that = (ProjectPlanCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(planCode, that.planCode) &&
            Objects.equals(versionNumber, that.versionNumber) &&
            Objects.equals(planType, that.planType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(plannedStart, that.plannedStart) &&
            Objects.equals(plannedFinish, that.plannedFinish) &&
            Objects.equals(baselineStart, that.baselineStart) &&
            Objects.equals(baselineFinish, that.baselineFinish) &&
            Objects.equals(budgetBaseline, that.budgetBaseline) &&
            Objects.equals(approvedAt, that.approvedAt) &&
            Objects.equals(changeSummary, that.changeSummary) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(projectId, that.projectId) &&
            Objects.equals(approvedById, that.approvedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            planCode,
            versionNumber,
            planType,
            status,
            plannedStart,
            plannedFinish,
            baselineStart,
            baselineFinish,
            budgetBaseline,
            approvedAt,
            changeSummary,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            projectId,
            approvedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectPlanCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalPlanCode().map(f -> "planCode=" + f + ", ").orElse("") +
            optionalVersionNumber().map(f -> "versionNumber=" + f + ", ").orElse("") +
            optionalPlanType().map(f -> "planType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalPlannedStart().map(f -> "plannedStart=" + f + ", ").orElse("") +
            optionalPlannedFinish().map(f -> "plannedFinish=" + f + ", ").orElse("") +
            optionalBaselineStart().map(f -> "baselineStart=" + f + ", ").orElse("") +
            optionalBaselineFinish().map(f -> "baselineFinish=" + f + ", ").orElse("") +
            optionalBudgetBaseline().map(f -> "budgetBaseline=" + f + ", ").orElse("") +
            optionalApprovedAt().map(f -> "approvedAt=" + f + ", ").orElse("") +
            optionalChangeSummary().map(f -> "changeSummary=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProjectId().map(f -> "projectId=" + f + ", ").orElse("") +
            optionalApprovedById().map(f -> "approvedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
