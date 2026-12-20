package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectSummaryType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProjectSummary} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectSummaryResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /project-summaries?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectSummaryCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectSummaryType
     */
    public static class ProjectSummaryTypeFilter extends Filter<ProjectSummaryType> {

        public ProjectSummaryTypeFilter() {}

        public ProjectSummaryTypeFilter(ProjectSummaryTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProjectSummaryTypeFilter copy() {
            return new ProjectSummaryTypeFilter(this);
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

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter summaryCode;

    private ProjectSummaryTypeFilter summaryType;

    private LocalDateFilter periodStart;

    private LocalDateFilter periodEnd;

    private ProjectStatusFilter overallStatus;

    private BigDecimalFilter finalCost;

    private ZonedDateTimeFilter reportedAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter projectId;

    private LongFilter reportedById;

    private Boolean distinct;

    public ProjectSummaryCriteria() {}

    public ProjectSummaryCriteria(ProjectSummaryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.summaryCode = other.optionalSummaryCode().map(StringFilter::copy).orElse(null);
        this.summaryType = other.optionalSummaryType().map(ProjectSummaryTypeFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(LocalDateFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(LocalDateFilter::copy).orElse(null);
        this.overallStatus = other.optionalOverallStatus().map(ProjectStatusFilter::copy).orElse(null);
        this.finalCost = other.optionalFinalCost().map(BigDecimalFilter::copy).orElse(null);
        this.reportedAt = other.optionalReportedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.projectId = other.optionalProjectId().map(LongFilter::copy).orElse(null);
        this.reportedById = other.optionalReportedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectSummaryCriteria copy() {
        return new ProjectSummaryCriteria(this);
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

    public StringFilter getSummaryCode() {
        return summaryCode;
    }

    public Optional<StringFilter> optionalSummaryCode() {
        return Optional.ofNullable(summaryCode);
    }

    public StringFilter summaryCode() {
        if (summaryCode == null) {
            setSummaryCode(new StringFilter());
        }
        return summaryCode;
    }

    public void setSummaryCode(StringFilter summaryCode) {
        this.summaryCode = summaryCode;
    }

    public ProjectSummaryTypeFilter getSummaryType() {
        return summaryType;
    }

    public Optional<ProjectSummaryTypeFilter> optionalSummaryType() {
        return Optional.ofNullable(summaryType);
    }

    public ProjectSummaryTypeFilter summaryType() {
        if (summaryType == null) {
            setSummaryType(new ProjectSummaryTypeFilter());
        }
        return summaryType;
    }

    public void setSummaryType(ProjectSummaryTypeFilter summaryType) {
        this.summaryType = summaryType;
    }

    public LocalDateFilter getPeriodStart() {
        return periodStart;
    }

    public Optional<LocalDateFilter> optionalPeriodStart() {
        return Optional.ofNullable(periodStart);
    }

    public LocalDateFilter periodStart() {
        if (periodStart == null) {
            setPeriodStart(new LocalDateFilter());
        }
        return periodStart;
    }

    public void setPeriodStart(LocalDateFilter periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDateFilter getPeriodEnd() {
        return periodEnd;
    }

    public Optional<LocalDateFilter> optionalPeriodEnd() {
        return Optional.ofNullable(periodEnd);
    }

    public LocalDateFilter periodEnd() {
        if (periodEnd == null) {
            setPeriodEnd(new LocalDateFilter());
        }
        return periodEnd;
    }

    public void setPeriodEnd(LocalDateFilter periodEnd) {
        this.periodEnd = periodEnd;
    }

    public ProjectStatusFilter getOverallStatus() {
        return overallStatus;
    }

    public Optional<ProjectStatusFilter> optionalOverallStatus() {
        return Optional.ofNullable(overallStatus);
    }

    public ProjectStatusFilter overallStatus() {
        if (overallStatus == null) {
            setOverallStatus(new ProjectStatusFilter());
        }
        return overallStatus;
    }

    public void setOverallStatus(ProjectStatusFilter overallStatus) {
        this.overallStatus = overallStatus;
    }

    public BigDecimalFilter getFinalCost() {
        return finalCost;
    }

    public Optional<BigDecimalFilter> optionalFinalCost() {
        return Optional.ofNullable(finalCost);
    }

    public BigDecimalFilter finalCost() {
        if (finalCost == null) {
            setFinalCost(new BigDecimalFilter());
        }
        return finalCost;
    }

    public void setFinalCost(BigDecimalFilter finalCost) {
        this.finalCost = finalCost;
    }

    public ZonedDateTimeFilter getReportedAt() {
        return reportedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalReportedAt() {
        return Optional.ofNullable(reportedAt);
    }

    public ZonedDateTimeFilter reportedAt() {
        if (reportedAt == null) {
            setReportedAt(new ZonedDateTimeFilter());
        }
        return reportedAt;
    }

    public void setReportedAt(ZonedDateTimeFilter reportedAt) {
        this.reportedAt = reportedAt;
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

    public LongFilter getReportedById() {
        return reportedById;
    }

    public Optional<LongFilter> optionalReportedById() {
        return Optional.ofNullable(reportedById);
    }

    public LongFilter reportedById() {
        if (reportedById == null) {
            setReportedById(new LongFilter());
        }
        return reportedById;
    }

    public void setReportedById(LongFilter reportedById) {
        this.reportedById = reportedById;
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
        final ProjectSummaryCriteria that = (ProjectSummaryCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(summaryCode, that.summaryCode) &&
            Objects.equals(summaryType, that.summaryType) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(overallStatus, that.overallStatus) &&
            Objects.equals(finalCost, that.finalCost) &&
            Objects.equals(reportedAt, that.reportedAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(projectId, that.projectId) &&
            Objects.equals(reportedById, that.reportedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            summaryCode,
            summaryType,
            periodStart,
            periodEnd,
            overallStatus,
            finalCost,
            reportedAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            projectId,
            reportedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectSummaryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSummaryCode().map(f -> "summaryCode=" + f + ", ").orElse("") +
            optionalSummaryType().map(f -> "summaryType=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalOverallStatus().map(f -> "overallStatus=" + f + ", ").orElse("") +
            optionalFinalCost().map(f -> "finalCost=" + f + ", ").orElse("") +
            optionalReportedAt().map(f -> "reportedAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProjectId().map(f -> "projectId=" + f + ", ").orElse("") +
            optionalReportedById().map(f -> "reportedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
