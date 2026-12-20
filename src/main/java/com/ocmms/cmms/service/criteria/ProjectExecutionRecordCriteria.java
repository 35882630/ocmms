package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectExecutionStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProjectExecutionRecord} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectExecutionRecordResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /project-execution-records?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectExecutionRecordCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectExecutionStatus
     */
    public static class ProjectExecutionStatusFilter extends Filter<ProjectExecutionStatus> {

        public ProjectExecutionStatusFilter() {}

        public ProjectExecutionStatusFilter(ProjectExecutionStatusFilter filter) {
            super(filter);
        }

        @Override
        public ProjectExecutionStatusFilter copy() {
            return new ProjectExecutionStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter executionDate;

    private BigDecimalFilter progressPct;

    private BigDecimalFilter workedHours;

    private ProjectExecutionStatusFilter status;

    private ZonedDateTimeFilter recordedAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter projectTaskId;

    private LongFilter recordedById;

    private Boolean distinct;

    public ProjectExecutionRecordCriteria() {}

    public ProjectExecutionRecordCriteria(ProjectExecutionRecordCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.executionDate = other.optionalExecutionDate().map(LocalDateFilter::copy).orElse(null);
        this.progressPct = other.optionalProgressPct().map(BigDecimalFilter::copy).orElse(null);
        this.workedHours = other.optionalWorkedHours().map(BigDecimalFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ProjectExecutionStatusFilter::copy).orElse(null);
        this.recordedAt = other.optionalRecordedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.projectTaskId = other.optionalProjectTaskId().map(LongFilter::copy).orElse(null);
        this.recordedById = other.optionalRecordedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectExecutionRecordCriteria copy() {
        return new ProjectExecutionRecordCriteria(this);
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

    public LocalDateFilter getExecutionDate() {
        return executionDate;
    }

    public Optional<LocalDateFilter> optionalExecutionDate() {
        return Optional.ofNullable(executionDate);
    }

    public LocalDateFilter executionDate() {
        if (executionDate == null) {
            setExecutionDate(new LocalDateFilter());
        }
        return executionDate;
    }

    public void setExecutionDate(LocalDateFilter executionDate) {
        this.executionDate = executionDate;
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

    public BigDecimalFilter getWorkedHours() {
        return workedHours;
    }

    public Optional<BigDecimalFilter> optionalWorkedHours() {
        return Optional.ofNullable(workedHours);
    }

    public BigDecimalFilter workedHours() {
        if (workedHours == null) {
            setWorkedHours(new BigDecimalFilter());
        }
        return workedHours;
    }

    public void setWorkedHours(BigDecimalFilter workedHours) {
        this.workedHours = workedHours;
    }

    public ProjectExecutionStatusFilter getStatus() {
        return status;
    }

    public Optional<ProjectExecutionStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ProjectExecutionStatusFilter status() {
        if (status == null) {
            setStatus(new ProjectExecutionStatusFilter());
        }
        return status;
    }

    public void setStatus(ProjectExecutionStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getRecordedAt() {
        return recordedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalRecordedAt() {
        return Optional.ofNullable(recordedAt);
    }

    public ZonedDateTimeFilter recordedAt() {
        if (recordedAt == null) {
            setRecordedAt(new ZonedDateTimeFilter());
        }
        return recordedAt;
    }

    public void setRecordedAt(ZonedDateTimeFilter recordedAt) {
        this.recordedAt = recordedAt;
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

    public LongFilter getProjectTaskId() {
        return projectTaskId;
    }

    public Optional<LongFilter> optionalProjectTaskId() {
        return Optional.ofNullable(projectTaskId);
    }

    public LongFilter projectTaskId() {
        if (projectTaskId == null) {
            setProjectTaskId(new LongFilter());
        }
        return projectTaskId;
    }

    public void setProjectTaskId(LongFilter projectTaskId) {
        this.projectTaskId = projectTaskId;
    }

    public LongFilter getRecordedById() {
        return recordedById;
    }

    public Optional<LongFilter> optionalRecordedById() {
        return Optional.ofNullable(recordedById);
    }

    public LongFilter recordedById() {
        if (recordedById == null) {
            setRecordedById(new LongFilter());
        }
        return recordedById;
    }

    public void setRecordedById(LongFilter recordedById) {
        this.recordedById = recordedById;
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
        final ProjectExecutionRecordCriteria that = (ProjectExecutionRecordCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(executionDate, that.executionDate) &&
            Objects.equals(progressPct, that.progressPct) &&
            Objects.equals(workedHours, that.workedHours) &&
            Objects.equals(status, that.status) &&
            Objects.equals(recordedAt, that.recordedAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(projectTaskId, that.projectTaskId) &&
            Objects.equals(recordedById, that.recordedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            executionDate,
            progressPct,
            workedHours,
            status,
            recordedAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            projectTaskId,
            recordedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectExecutionRecordCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalExecutionDate().map(f -> "executionDate=" + f + ", ").orElse("") +
            optionalProgressPct().map(f -> "progressPct=" + f + ", ").orElse("") +
            optionalWorkedHours().map(f -> "workedHours=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalRecordedAt().map(f -> "recordedAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProjectTaskId().map(f -> "projectTaskId=" + f + ", ").orElse("") +
            optionalRecordedById().map(f -> "recordedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
