package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectTaskStatus;
import com.ocmms.cmms.domain.enumeration.ProjectTaskType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProjectTask} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectTaskResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /project-tasks?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectTaskCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectTaskType
     */
    public static class ProjectTaskTypeFilter extends Filter<ProjectTaskType> {

        public ProjectTaskTypeFilter() {}

        public ProjectTaskTypeFilter(ProjectTaskTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProjectTaskTypeFilter copy() {
            return new ProjectTaskTypeFilter(this);
        }
    }

    /**
     * Class for filtering ProjectTaskStatus
     */
    public static class ProjectTaskStatusFilter extends Filter<ProjectTaskStatus> {

        public ProjectTaskStatusFilter() {}

        public ProjectTaskStatusFilter(ProjectTaskStatusFilter filter) {
            super(filter);
        }

        @Override
        public ProjectTaskStatusFilter copy() {
            return new ProjectTaskStatusFilter(this);
        }
    }

    /**
     * Class for filtering ProjectPriority
     */
    public static class ProjectPriorityFilter extends Filter<ProjectPriority> {

        public ProjectPriorityFilter() {}

        public ProjectPriorityFilter(ProjectPriorityFilter filter) {
            super(filter);
        }

        @Override
        public ProjectPriorityFilter copy() {
            return new ProjectPriorityFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter taskCode;

    private StringFilter wbsCode;

    private StringFilter name;

    private ProjectTaskTypeFilter taskType;

    private ProjectTaskStatusFilter status;

    private ProjectPriorityFilter priority;

    private IntegerFilter sortOrder;

    private LocalDateFilter plannedStart;

    private LocalDateFilter plannedFinish;

    private LocalDateFilter baselineStart;

    private LocalDateFilter baselineFinish;

    private LocalDateFilter actualStart;

    private LocalDateFilter actualFinish;

    private BigDecimalFilter progressPct;

    private BigDecimalFilter estimatedHours;

    private BigDecimalFilter actualHours;

    private BigDecimalFilter plannedCost;

    private BigDecimalFilter actualCost;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter projectId;

    private LongFilter planId;

    private LongFilter parentId;

    private LongFilter assigneeId;

    private LongFilter childrenId;

    private Boolean distinct;

    public ProjectTaskCriteria() {}

    public ProjectTaskCriteria(ProjectTaskCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.taskCode = other.optionalTaskCode().map(StringFilter::copy).orElse(null);
        this.wbsCode = other.optionalWbsCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.taskType = other.optionalTaskType().map(ProjectTaskTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ProjectTaskStatusFilter::copy).orElse(null);
        this.priority = other.optionalPriority().map(ProjectPriorityFilter::copy).orElse(null);
        this.sortOrder = other.optionalSortOrder().map(IntegerFilter::copy).orElse(null);
        this.plannedStart = other.optionalPlannedStart().map(LocalDateFilter::copy).orElse(null);
        this.plannedFinish = other.optionalPlannedFinish().map(LocalDateFilter::copy).orElse(null);
        this.baselineStart = other.optionalBaselineStart().map(LocalDateFilter::copy).orElse(null);
        this.baselineFinish = other.optionalBaselineFinish().map(LocalDateFilter::copy).orElse(null);
        this.actualStart = other.optionalActualStart().map(LocalDateFilter::copy).orElse(null);
        this.actualFinish = other.optionalActualFinish().map(LocalDateFilter::copy).orElse(null);
        this.progressPct = other.optionalProgressPct().map(BigDecimalFilter::copy).orElse(null);
        this.estimatedHours = other.optionalEstimatedHours().map(BigDecimalFilter::copy).orElse(null);
        this.actualHours = other.optionalActualHours().map(BigDecimalFilter::copy).orElse(null);
        this.plannedCost = other.optionalPlannedCost().map(BigDecimalFilter::copy).orElse(null);
        this.actualCost = other.optionalActualCost().map(BigDecimalFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.projectId = other.optionalProjectId().map(LongFilter::copy).orElse(null);
        this.planId = other.optionalPlanId().map(LongFilter::copy).orElse(null);
        this.parentId = other.optionalParentId().map(LongFilter::copy).orElse(null);
        this.assigneeId = other.optionalAssigneeId().map(LongFilter::copy).orElse(null);
        this.childrenId = other.optionalChildrenId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectTaskCriteria copy() {
        return new ProjectTaskCriteria(this);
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

    public StringFilter getTaskCode() {
        return taskCode;
    }

    public Optional<StringFilter> optionalTaskCode() {
        return Optional.ofNullable(taskCode);
    }

    public StringFilter taskCode() {
        if (taskCode == null) {
            setTaskCode(new StringFilter());
        }
        return taskCode;
    }

    public void setTaskCode(StringFilter taskCode) {
        this.taskCode = taskCode;
    }

    public StringFilter getWbsCode() {
        return wbsCode;
    }

    public Optional<StringFilter> optionalWbsCode() {
        return Optional.ofNullable(wbsCode);
    }

    public StringFilter wbsCode() {
        if (wbsCode == null) {
            setWbsCode(new StringFilter());
        }
        return wbsCode;
    }

    public void setWbsCode(StringFilter wbsCode) {
        this.wbsCode = wbsCode;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public ProjectTaskTypeFilter getTaskType() {
        return taskType;
    }

    public Optional<ProjectTaskTypeFilter> optionalTaskType() {
        return Optional.ofNullable(taskType);
    }

    public ProjectTaskTypeFilter taskType() {
        if (taskType == null) {
            setTaskType(new ProjectTaskTypeFilter());
        }
        return taskType;
    }

    public void setTaskType(ProjectTaskTypeFilter taskType) {
        this.taskType = taskType;
    }

    public ProjectTaskStatusFilter getStatus() {
        return status;
    }

    public Optional<ProjectTaskStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ProjectTaskStatusFilter status() {
        if (status == null) {
            setStatus(new ProjectTaskStatusFilter());
        }
        return status;
    }

    public void setStatus(ProjectTaskStatusFilter status) {
        this.status = status;
    }

    public ProjectPriorityFilter getPriority() {
        return priority;
    }

    public Optional<ProjectPriorityFilter> optionalPriority() {
        return Optional.ofNullable(priority);
    }

    public ProjectPriorityFilter priority() {
        if (priority == null) {
            setPriority(new ProjectPriorityFilter());
        }
        return priority;
    }

    public void setPriority(ProjectPriorityFilter priority) {
        this.priority = priority;
    }

    public IntegerFilter getSortOrder() {
        return sortOrder;
    }

    public Optional<IntegerFilter> optionalSortOrder() {
        return Optional.ofNullable(sortOrder);
    }

    public IntegerFilter sortOrder() {
        if (sortOrder == null) {
            setSortOrder(new IntegerFilter());
        }
        return sortOrder;
    }

    public void setSortOrder(IntegerFilter sortOrder) {
        this.sortOrder = sortOrder;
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

    public LocalDateFilter getActualStart() {
        return actualStart;
    }

    public Optional<LocalDateFilter> optionalActualStart() {
        return Optional.ofNullable(actualStart);
    }

    public LocalDateFilter actualStart() {
        if (actualStart == null) {
            setActualStart(new LocalDateFilter());
        }
        return actualStart;
    }

    public void setActualStart(LocalDateFilter actualStart) {
        this.actualStart = actualStart;
    }

    public LocalDateFilter getActualFinish() {
        return actualFinish;
    }

    public Optional<LocalDateFilter> optionalActualFinish() {
        return Optional.ofNullable(actualFinish);
    }

    public LocalDateFilter actualFinish() {
        if (actualFinish == null) {
            setActualFinish(new LocalDateFilter());
        }
        return actualFinish;
    }

    public void setActualFinish(LocalDateFilter actualFinish) {
        this.actualFinish = actualFinish;
    }

    public BigDecimalFilter getProgressPct() {
        return progressPct;
    }

    public Optional<BigDecimalFilter> optionalProgressPct() {
        return Optional.ofNullable(progressPct);
    }

    public BigDecimalFilter progressPct() {
        if (progressPct == null) {
            setProgressPct(new BigDecimalFilter());
        }
        return progressPct;
    }

    public void setProgressPct(BigDecimalFilter progressPct) {
        this.progressPct = progressPct;
    }

    public BigDecimalFilter getEstimatedHours() {
        return estimatedHours;
    }

    public Optional<BigDecimalFilter> optionalEstimatedHours() {
        return Optional.ofNullable(estimatedHours);
    }

    public BigDecimalFilter estimatedHours() {
        if (estimatedHours == null) {
            setEstimatedHours(new BigDecimalFilter());
        }
        return estimatedHours;
    }

    public void setEstimatedHours(BigDecimalFilter estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public BigDecimalFilter getActualHours() {
        return actualHours;
    }

    public Optional<BigDecimalFilter> optionalActualHours() {
        return Optional.ofNullable(actualHours);
    }

    public BigDecimalFilter actualHours() {
        if (actualHours == null) {
            setActualHours(new BigDecimalFilter());
        }
        return actualHours;
    }

    public void setActualHours(BigDecimalFilter actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimalFilter getPlannedCost() {
        return plannedCost;
    }

    public Optional<BigDecimalFilter> optionalPlannedCost() {
        return Optional.ofNullable(plannedCost);
    }

    public BigDecimalFilter plannedCost() {
        if (plannedCost == null) {
            setPlannedCost(new BigDecimalFilter());
        }
        return plannedCost;
    }

    public void setPlannedCost(BigDecimalFilter plannedCost) {
        this.plannedCost = plannedCost;
    }

    public BigDecimalFilter getActualCost() {
        return actualCost;
    }

    public Optional<BigDecimalFilter> optionalActualCost() {
        return Optional.ofNullable(actualCost);
    }

    public BigDecimalFilter actualCost() {
        if (actualCost == null) {
            setActualCost(new BigDecimalFilter());
        }
        return actualCost;
    }

    public void setActualCost(BigDecimalFilter actualCost) {
        this.actualCost = actualCost;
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

    public LongFilter getPlanId() {
        return planId;
    }

    public Optional<LongFilter> optionalPlanId() {
        return Optional.ofNullable(planId);
    }

    public LongFilter planId() {
        if (planId == null) {
            setPlanId(new LongFilter());
        }
        return planId;
    }

    public void setPlanId(LongFilter planId) {
        this.planId = planId;
    }

    public LongFilter getParentId() {
        return parentId;
    }

    public Optional<LongFilter> optionalParentId() {
        return Optional.ofNullable(parentId);
    }

    public LongFilter parentId() {
        if (parentId == null) {
            setParentId(new LongFilter());
        }
        return parentId;
    }

    public void setParentId(LongFilter parentId) {
        this.parentId = parentId;
    }

    public LongFilter getAssigneeId() {
        return assigneeId;
    }

    public Optional<LongFilter> optionalAssigneeId() {
        return Optional.ofNullable(assigneeId);
    }

    public LongFilter assigneeId() {
        if (assigneeId == null) {
            setAssigneeId(new LongFilter());
        }
        return assigneeId;
    }

    public void setAssigneeId(LongFilter assigneeId) {
        this.assigneeId = assigneeId;
    }

    public LongFilter getChildrenId() {
        return childrenId;
    }

    public Optional<LongFilter> optionalChildrenId() {
        return Optional.ofNullable(childrenId);
    }

    public LongFilter childrenId() {
        if (childrenId == null) {
            setChildrenId(new LongFilter());
        }
        return childrenId;
    }

    public void setChildrenId(LongFilter childrenId) {
        this.childrenId = childrenId;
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
        final ProjectTaskCriteria that = (ProjectTaskCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(taskCode, that.taskCode) &&
            Objects.equals(wbsCode, that.wbsCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(taskType, that.taskType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(priority, that.priority) &&
            Objects.equals(sortOrder, that.sortOrder) &&
            Objects.equals(plannedStart, that.plannedStart) &&
            Objects.equals(plannedFinish, that.plannedFinish) &&
            Objects.equals(baselineStart, that.baselineStart) &&
            Objects.equals(baselineFinish, that.baselineFinish) &&
            Objects.equals(actualStart, that.actualStart) &&
            Objects.equals(actualFinish, that.actualFinish) &&
            Objects.equals(progressPct, that.progressPct) &&
            Objects.equals(estimatedHours, that.estimatedHours) &&
            Objects.equals(actualHours, that.actualHours) &&
            Objects.equals(plannedCost, that.plannedCost) &&
            Objects.equals(actualCost, that.actualCost) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(projectId, that.projectId) &&
            Objects.equals(planId, that.planId) &&
            Objects.equals(parentId, that.parentId) &&
            Objects.equals(assigneeId, that.assigneeId) &&
            Objects.equals(childrenId, that.childrenId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            taskCode,
            wbsCode,
            name,
            taskType,
            status,
            priority,
            sortOrder,
            plannedStart,
            plannedFinish,
            baselineStart,
            baselineFinish,
            actualStart,
            actualFinish,
            progressPct,
            estimatedHours,
            actualHours,
            plannedCost,
            actualCost,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            projectId,
            planId,
            parentId,
            assigneeId,
            childrenId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectTaskCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTaskCode().map(f -> "taskCode=" + f + ", ").orElse("") +
            optionalWbsCode().map(f -> "wbsCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalTaskType().map(f -> "taskType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalPriority().map(f -> "priority=" + f + ", ").orElse("") +
            optionalSortOrder().map(f -> "sortOrder=" + f + ", ").orElse("") +
            optionalPlannedStart().map(f -> "plannedStart=" + f + ", ").orElse("") +
            optionalPlannedFinish().map(f -> "plannedFinish=" + f + ", ").orElse("") +
            optionalBaselineStart().map(f -> "baselineStart=" + f + ", ").orElse("") +
            optionalBaselineFinish().map(f -> "baselineFinish=" + f + ", ").orElse("") +
            optionalActualStart().map(f -> "actualStart=" + f + ", ").orElse("") +
            optionalActualFinish().map(f -> "actualFinish=" + f + ", ").orElse("") +
            optionalProgressPct().map(f -> "progressPct=" + f + ", ").orElse("") +
            optionalEstimatedHours().map(f -> "estimatedHours=" + f + ", ").orElse("") +
            optionalActualHours().map(f -> "actualHours=" + f + ", ").orElse("") +
            optionalPlannedCost().map(f -> "plannedCost=" + f + ", ").orElse("") +
            optionalActualCost().map(f -> "actualCost=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProjectId().map(f -> "projectId=" + f + ", ").orElse("") +
            optionalPlanId().map(f -> "planId=" + f + ", ").orElse("") +
            optionalParentId().map(f -> "parentId=" + f + ", ").orElse("") +
            optionalAssigneeId().map(f -> "assigneeId=" + f + ", ").orElse("") +
            optionalChildrenId().map(f -> "childrenId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
