package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.Project} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /projects?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectType
     */
    public static class ProjectTypeFilter extends Filter<ProjectType> {

        public ProjectTypeFilter() {}

        public ProjectTypeFilter(ProjectTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProjectTypeFilter copy() {
            return new ProjectTypeFilter(this);
        }
    }

    /**
     * Class for filtering ProjectStatus
     */
    public static class ProjectStatusFilter extends Filter<ProjectStatus> {

        public ProjectStatusFilter() {}

        public ProjectStatusFilter(ProjectStatusFilter filter) {
            super(filter);
        }

        @Override
        public ProjectStatusFilter copy() {
            return new ProjectStatusFilter(this);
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

    private StringFilter projectCode;

    private StringFilter name;

    private ProjectTypeFilter projectType;

    private ProjectStatusFilter status;

    private ProjectPriorityFilter priority;

    private LocalDateFilter plannedStart;

    private LocalDateFilter plannedFinish;

    private LocalDateFilter actualStart;

    private LocalDateFilter actualFinish;

    private BigDecimalFilter approvedBudget;

    private BigDecimalFilter forecastCost;

    private BigDecimalFilter actualCost;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter managerId;

    private LongFilter sponsorId;

    private LongFilter customerId;

    private Boolean distinct;

    public ProjectCriteria() {}

    public ProjectCriteria(ProjectCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.projectCode = other.optionalProjectCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.projectType = other.optionalProjectType().map(ProjectTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ProjectStatusFilter::copy).orElse(null);
        this.priority = other.optionalPriority().map(ProjectPriorityFilter::copy).orElse(null);
        this.plannedStart = other.optionalPlannedStart().map(LocalDateFilter::copy).orElse(null);
        this.plannedFinish = other.optionalPlannedFinish().map(LocalDateFilter::copy).orElse(null);
        this.actualStart = other.optionalActualStart().map(LocalDateFilter::copy).orElse(null);
        this.actualFinish = other.optionalActualFinish().map(LocalDateFilter::copy).orElse(null);
        this.approvedBudget = other.optionalApprovedBudget().map(BigDecimalFilter::copy).orElse(null);
        this.forecastCost = other.optionalForecastCost().map(BigDecimalFilter::copy).orElse(null);
        this.actualCost = other.optionalActualCost().map(BigDecimalFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.managerId = other.optionalManagerId().map(LongFilter::copy).orElse(null);
        this.sponsorId = other.optionalSponsorId().map(LongFilter::copy).orElse(null);
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectCriteria copy() {
        return new ProjectCriteria(this);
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

    public StringFilter getProjectCode() {
        return projectCode;
    }

    public Optional<StringFilter> optionalProjectCode() {
        return Optional.ofNullable(projectCode);
    }

    public StringFilter projectCode() {
        if (projectCode == null) {
            setProjectCode(new StringFilter());
        }
        return projectCode;
    }

    public void setProjectCode(StringFilter projectCode) {
        this.projectCode = projectCode;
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

    public ProjectTypeFilter getProjectType() {
        return projectType;
    }

    public Optional<ProjectTypeFilter> optionalProjectType() {
        return Optional.ofNullable(projectType);
    }

    public ProjectTypeFilter projectType() {
        if (projectType == null) {
            setProjectType(new ProjectTypeFilter());
        }
        return projectType;
    }

    public void setProjectType(ProjectTypeFilter projectType) {
        this.projectType = projectType;
    }

    public ProjectStatusFilter getStatus() {
        return status;
    }

    public Optional<ProjectStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ProjectStatusFilter status() {
        if (status == null) {
            setStatus(new ProjectStatusFilter());
        }
        return status;
    }

    public void setStatus(ProjectStatusFilter status) {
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

    public BigDecimalFilter getApprovedBudget() {
        return approvedBudget;
    }

    public Optional<BigDecimalFilter> optionalApprovedBudget() {
        return Optional.ofNullable(approvedBudget);
    }

    public BigDecimalFilter approvedBudget() {
        if (approvedBudget == null) {
            setApprovedBudget(new BigDecimalFilter());
        }
        return approvedBudget;
    }

    public void setApprovedBudget(BigDecimalFilter approvedBudget) {
        this.approvedBudget = approvedBudget;
    }

    public BigDecimalFilter getForecastCost() {
        return forecastCost;
    }

    public Optional<BigDecimalFilter> optionalForecastCost() {
        return Optional.ofNullable(forecastCost);
    }

    public BigDecimalFilter forecastCost() {
        if (forecastCost == null) {
            setForecastCost(new BigDecimalFilter());
        }
        return forecastCost;
    }

    public void setForecastCost(BigDecimalFilter forecastCost) {
        this.forecastCost = forecastCost;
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

    public LongFilter getManagerId() {
        return managerId;
    }

    public Optional<LongFilter> optionalManagerId() {
        return Optional.ofNullable(managerId);
    }

    public LongFilter managerId() {
        if (managerId == null) {
            setManagerId(new LongFilter());
        }
        return managerId;
    }

    public void setManagerId(LongFilter managerId) {
        this.managerId = managerId;
    }

    public LongFilter getSponsorId() {
        return sponsorId;
    }

    public Optional<LongFilter> optionalSponsorId() {
        return Optional.ofNullable(sponsorId);
    }

    public LongFilter sponsorId() {
        if (sponsorId == null) {
            setSponsorId(new LongFilter());
        }
        return sponsorId;
    }

    public void setSponsorId(LongFilter sponsorId) {
        this.sponsorId = sponsorId;
    }

    public LongFilter getCustomerId() {
        return customerId;
    }

    public Optional<LongFilter> optionalCustomerId() {
        return Optional.ofNullable(customerId);
    }

    public LongFilter customerId() {
        if (customerId == null) {
            setCustomerId(new LongFilter());
        }
        return customerId;
    }

    public void setCustomerId(LongFilter customerId) {
        this.customerId = customerId;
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
        final ProjectCriteria that = (ProjectCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(projectCode, that.projectCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(projectType, that.projectType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(priority, that.priority) &&
            Objects.equals(plannedStart, that.plannedStart) &&
            Objects.equals(plannedFinish, that.plannedFinish) &&
            Objects.equals(actualStart, that.actualStart) &&
            Objects.equals(actualFinish, that.actualFinish) &&
            Objects.equals(approvedBudget, that.approvedBudget) &&
            Objects.equals(forecastCost, that.forecastCost) &&
            Objects.equals(actualCost, that.actualCost) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(managerId, that.managerId) &&
            Objects.equals(sponsorId, that.sponsorId) &&
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            projectCode,
            name,
            projectType,
            status,
            priority,
            plannedStart,
            plannedFinish,
            actualStart,
            actualFinish,
            approvedBudget,
            forecastCost,
            actualCost,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            managerId,
            sponsorId,
            customerId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalProjectCode().map(f -> "projectCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalProjectType().map(f -> "projectType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalPriority().map(f -> "priority=" + f + ", ").orElse("") +
            optionalPlannedStart().map(f -> "plannedStart=" + f + ", ").orElse("") +
            optionalPlannedFinish().map(f -> "plannedFinish=" + f + ", ").orElse("") +
            optionalActualStart().map(f -> "actualStart=" + f + ", ").orElse("") +
            optionalActualFinish().map(f -> "actualFinish=" + f + ", ").orElse("") +
            optionalApprovedBudget().map(f -> "approvedBudget=" + f + ", ").orElse("") +
            optionalForecastCost().map(f -> "forecastCost=" + f + ", ").orElse("") +
            optionalActualCost().map(f -> "actualCost=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalManagerId().map(f -> "managerId=" + f + ", ").orElse("") +
            optionalSponsorId().map(f -> "sponsorId=" + f + ", ").orElse("") +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
