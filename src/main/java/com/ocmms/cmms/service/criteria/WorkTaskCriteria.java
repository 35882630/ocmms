package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.WorkTask} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.WorkTaskResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /work-tasks?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTaskCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter taskNumber;

    private StringFilter description;

    private StringFilter memo;

    private ZonedDateTimeFilter plannedCompletionDate;

    private ZonedDateTimeFilter actualCompletionDate;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter observationHazardousId;

    private LongFilter workTaskPriorityId;

    private LongFilter ownerId;

    private LongFilter observationStatusId;

    private LongFilter approverId;

    private LongFilter functionalLocationId;

    private LongFilter equipmentId;

    private LongFilter workTaskCategoriesId;

    private Boolean distinct;

    public WorkTaskCriteria() {}

    public WorkTaskCriteria(WorkTaskCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.taskNumber = other.optionalTaskNumber().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.plannedCompletionDate = other.optionalPlannedCompletionDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.actualCompletionDate = other.optionalActualCompletionDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.observationHazardousId = other.optionalObservationHazardousId().map(LongFilter::copy).orElse(null);
        this.workTaskPriorityId = other.optionalWorkTaskPriorityId().map(LongFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.observationStatusId = other.optionalObservationStatusId().map(LongFilter::copy).orElse(null);
        this.approverId = other.optionalApproverId().map(LongFilter::copy).orElse(null);
        this.functionalLocationId = other.optionalFunctionalLocationId().map(LongFilter::copy).orElse(null);
        this.equipmentId = other.optionalEquipmentId().map(LongFilter::copy).orElse(null);
        this.workTaskCategoriesId = other.optionalWorkTaskCategoriesId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WorkTaskCriteria copy() {
        return new WorkTaskCriteria(this);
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

    public StringFilter getTaskNumber() {
        return taskNumber;
    }

    public Optional<StringFilter> optionalTaskNumber() {
        return Optional.ofNullable(taskNumber);
    }

    public StringFilter taskNumber() {
        if (taskNumber == null) {
            setTaskNumber(new StringFilter());
        }
        return taskNumber;
    }

    public void setTaskNumber(StringFilter taskNumber) {
        this.taskNumber = taskNumber;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
    }

    public ZonedDateTimeFilter getPlannedCompletionDate() {
        return plannedCompletionDate;
    }

    public Optional<ZonedDateTimeFilter> optionalPlannedCompletionDate() {
        return Optional.ofNullable(plannedCompletionDate);
    }

    public ZonedDateTimeFilter plannedCompletionDate() {
        if (plannedCompletionDate == null) {
            setPlannedCompletionDate(new ZonedDateTimeFilter());
        }
        return plannedCompletionDate;
    }

    public void setPlannedCompletionDate(ZonedDateTimeFilter plannedCompletionDate) {
        this.plannedCompletionDate = plannedCompletionDate;
    }

    public ZonedDateTimeFilter getActualCompletionDate() {
        return actualCompletionDate;
    }

    public Optional<ZonedDateTimeFilter> optionalActualCompletionDate() {
        return Optional.ofNullable(actualCompletionDate);
    }

    public ZonedDateTimeFilter actualCompletionDate() {
        if (actualCompletionDate == null) {
            setActualCompletionDate(new ZonedDateTimeFilter());
        }
        return actualCompletionDate;
    }

    public void setActualCompletionDate(ZonedDateTimeFilter actualCompletionDate) {
        this.actualCompletionDate = actualCompletionDate;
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

    public LongFilter getObservationHazardousId() {
        return observationHazardousId;
    }

    public Optional<LongFilter> optionalObservationHazardousId() {
        return Optional.ofNullable(observationHazardousId);
    }

    public LongFilter observationHazardousId() {
        if (observationHazardousId == null) {
            setObservationHazardousId(new LongFilter());
        }
        return observationHazardousId;
    }

    public void setObservationHazardousId(LongFilter observationHazardousId) {
        this.observationHazardousId = observationHazardousId;
    }

    public LongFilter getWorkTaskPriorityId() {
        return workTaskPriorityId;
    }

    public Optional<LongFilter> optionalWorkTaskPriorityId() {
        return Optional.ofNullable(workTaskPriorityId);
    }

    public LongFilter workTaskPriorityId() {
        if (workTaskPriorityId == null) {
            setWorkTaskPriorityId(new LongFilter());
        }
        return workTaskPriorityId;
    }

    public void setWorkTaskPriorityId(LongFilter workTaskPriorityId) {
        this.workTaskPriorityId = workTaskPriorityId;
    }

    public LongFilter getOwnerId() {
        return ownerId;
    }

    public Optional<LongFilter> optionalOwnerId() {
        return Optional.ofNullable(ownerId);
    }

    public LongFilter ownerId() {
        if (ownerId == null) {
            setOwnerId(new LongFilter());
        }
        return ownerId;
    }

    public void setOwnerId(LongFilter ownerId) {
        this.ownerId = ownerId;
    }

    public LongFilter getObservationStatusId() {
        return observationStatusId;
    }

    public Optional<LongFilter> optionalObservationStatusId() {
        return Optional.ofNullable(observationStatusId);
    }

    public LongFilter observationStatusId() {
        if (observationStatusId == null) {
            setObservationStatusId(new LongFilter());
        }
        return observationStatusId;
    }

    public void setObservationStatusId(LongFilter observationStatusId) {
        this.observationStatusId = observationStatusId;
    }

    public LongFilter getApproverId() {
        return approverId;
    }

    public Optional<LongFilter> optionalApproverId() {
        return Optional.ofNullable(approverId);
    }

    public LongFilter approverId() {
        if (approverId == null) {
            setApproverId(new LongFilter());
        }
        return approverId;
    }

    public void setApproverId(LongFilter approverId) {
        this.approverId = approverId;
    }

    public LongFilter getFunctionalLocationId() {
        return functionalLocationId;
    }

    public Optional<LongFilter> optionalFunctionalLocationId() {
        return Optional.ofNullable(functionalLocationId);
    }

    public LongFilter functionalLocationId() {
        if (functionalLocationId == null) {
            setFunctionalLocationId(new LongFilter());
        }
        return functionalLocationId;
    }

    public void setFunctionalLocationId(LongFilter functionalLocationId) {
        this.functionalLocationId = functionalLocationId;
    }

    public LongFilter getEquipmentId() {
        return equipmentId;
    }

    public Optional<LongFilter> optionalEquipmentId() {
        return Optional.ofNullable(equipmentId);
    }

    public LongFilter equipmentId() {
        if (equipmentId == null) {
            setEquipmentId(new LongFilter());
        }
        return equipmentId;
    }

    public void setEquipmentId(LongFilter equipmentId) {
        this.equipmentId = equipmentId;
    }

    public LongFilter getWorkTaskCategoriesId() {
        return workTaskCategoriesId;
    }

    public Optional<LongFilter> optionalWorkTaskCategoriesId() {
        return Optional.ofNullable(workTaskCategoriesId);
    }

    public LongFilter workTaskCategoriesId() {
        if (workTaskCategoriesId == null) {
            setWorkTaskCategoriesId(new LongFilter());
        }
        return workTaskCategoriesId;
    }

    public void setWorkTaskCategoriesId(LongFilter workTaskCategoriesId) {
        this.workTaskCategoriesId = workTaskCategoriesId;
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
        final WorkTaskCriteria that = (WorkTaskCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(taskNumber, that.taskNumber) &&
            Objects.equals(description, that.description) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(plannedCompletionDate, that.plannedCompletionDate) &&
            Objects.equals(actualCompletionDate, that.actualCompletionDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(observationHazardousId, that.observationHazardousId) &&
            Objects.equals(workTaskPriorityId, that.workTaskPriorityId) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(observationStatusId, that.observationStatusId) &&
            Objects.equals(approverId, that.approverId) &&
            Objects.equals(functionalLocationId, that.functionalLocationId) &&
            Objects.equals(equipmentId, that.equipmentId) &&
            Objects.equals(workTaskCategoriesId, that.workTaskCategoriesId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            taskNumber,
            description,
            memo,
            plannedCompletionDate,
            actualCompletionDate,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            observationHazardousId,
            workTaskPriorityId,
            ownerId,
            observationStatusId,
            approverId,
            functionalLocationId,
            equipmentId,
            workTaskCategoriesId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkTaskCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTaskNumber().map(f -> "taskNumber=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalPlannedCompletionDate().map(f -> "plannedCompletionDate=" + f + ", ").orElse("") +
            optionalActualCompletionDate().map(f -> "actualCompletionDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalObservationHazardousId().map(f -> "observationHazardousId=" + f + ", ").orElse("") +
            optionalWorkTaskPriorityId().map(f -> "workTaskPriorityId=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalObservationStatusId().map(f -> "observationStatusId=" + f + ", ").orElse("") +
            optionalApproverId().map(f -> "approverId=" + f + ", ").orElse("") +
            optionalFunctionalLocationId().map(f -> "functionalLocationId=" + f + ", ").orElse("") +
            optionalEquipmentId().map(f -> "equipmentId=" + f + ", ").orElse("") +
            optionalWorkTaskCategoriesId().map(f -> "workTaskCategoriesId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
