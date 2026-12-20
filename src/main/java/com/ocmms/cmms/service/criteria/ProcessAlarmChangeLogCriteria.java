package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProcessAlarmChangeLog} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProcessAlarmChangeLogResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /process-alarm-change-logs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessAlarmChangeLogCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter changedAttribute;

    private StringFilter beforeValue;

    private StringFilter newValue;

    private StringFilter changeReason;

    private LocalDateFilter changeDate;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter releasedById;

    private LongFilter reviewedById;

    private LongFilter developedById;

    private LongFilter processAlarmDefinitionId;

    private Boolean distinct;

    public ProcessAlarmChangeLogCriteria() {}

    public ProcessAlarmChangeLogCriteria(ProcessAlarmChangeLogCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.changedAttribute = other.optionalChangedAttribute().map(StringFilter::copy).orElse(null);
        this.beforeValue = other.optionalBeforeValue().map(StringFilter::copy).orElse(null);
        this.newValue = other.optionalNewValue().map(StringFilter::copy).orElse(null);
        this.changeReason = other.optionalChangeReason().map(StringFilter::copy).orElse(null);
        this.changeDate = other.optionalChangeDate().map(LocalDateFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.releasedById = other.optionalReleasedById().map(LongFilter::copy).orElse(null);
        this.reviewedById = other.optionalReviewedById().map(LongFilter::copy).orElse(null);
        this.developedById = other.optionalDevelopedById().map(LongFilter::copy).orElse(null);
        this.processAlarmDefinitionId = other.optionalProcessAlarmDefinitionId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProcessAlarmChangeLogCriteria copy() {
        return new ProcessAlarmChangeLogCriteria(this);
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

    public StringFilter getChangedAttribute() {
        return changedAttribute;
    }

    public Optional<StringFilter> optionalChangedAttribute() {
        return Optional.ofNullable(changedAttribute);
    }

    public StringFilter changedAttribute() {
        if (changedAttribute == null) {
            setChangedAttribute(new StringFilter());
        }
        return changedAttribute;
    }

    public void setChangedAttribute(StringFilter changedAttribute) {
        this.changedAttribute = changedAttribute;
    }

    public StringFilter getBeforeValue() {
        return beforeValue;
    }

    public Optional<StringFilter> optionalBeforeValue() {
        return Optional.ofNullable(beforeValue);
    }

    public StringFilter beforeValue() {
        if (beforeValue == null) {
            setBeforeValue(new StringFilter());
        }
        return beforeValue;
    }

    public void setBeforeValue(StringFilter beforeValue) {
        this.beforeValue = beforeValue;
    }

    public StringFilter getNewValue() {
        return newValue;
    }

    public Optional<StringFilter> optionalNewValue() {
        return Optional.ofNullable(newValue);
    }

    public StringFilter newValue() {
        if (newValue == null) {
            setNewValue(new StringFilter());
        }
        return newValue;
    }

    public void setNewValue(StringFilter newValue) {
        this.newValue = newValue;
    }

    public StringFilter getChangeReason() {
        return changeReason;
    }

    public Optional<StringFilter> optionalChangeReason() {
        return Optional.ofNullable(changeReason);
    }

    public StringFilter changeReason() {
        if (changeReason == null) {
            setChangeReason(new StringFilter());
        }
        return changeReason;
    }

    public void setChangeReason(StringFilter changeReason) {
        this.changeReason = changeReason;
    }

    public LocalDateFilter getChangeDate() {
        return changeDate;
    }

    public Optional<LocalDateFilter> optionalChangeDate() {
        return Optional.ofNullable(changeDate);
    }

    public LocalDateFilter changeDate() {
        if (changeDate == null) {
            setChangeDate(new LocalDateFilter());
        }
        return changeDate;
    }

    public void setChangeDate(LocalDateFilter changeDate) {
        this.changeDate = changeDate;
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

    public LongFilter getReleasedById() {
        return releasedById;
    }

    public Optional<LongFilter> optionalReleasedById() {
        return Optional.ofNullable(releasedById);
    }

    public LongFilter releasedById() {
        if (releasedById == null) {
            setReleasedById(new LongFilter());
        }
        return releasedById;
    }

    public void setReleasedById(LongFilter releasedById) {
        this.releasedById = releasedById;
    }

    public LongFilter getReviewedById() {
        return reviewedById;
    }

    public Optional<LongFilter> optionalReviewedById() {
        return Optional.ofNullable(reviewedById);
    }

    public LongFilter reviewedById() {
        if (reviewedById == null) {
            setReviewedById(new LongFilter());
        }
        return reviewedById;
    }

    public void setReviewedById(LongFilter reviewedById) {
        this.reviewedById = reviewedById;
    }

    public LongFilter getDevelopedById() {
        return developedById;
    }

    public Optional<LongFilter> optionalDevelopedById() {
        return Optional.ofNullable(developedById);
    }

    public LongFilter developedById() {
        if (developedById == null) {
            setDevelopedById(new LongFilter());
        }
        return developedById;
    }

    public void setDevelopedById(LongFilter developedById) {
        this.developedById = developedById;
    }

    public LongFilter getProcessAlarmDefinitionId() {
        return processAlarmDefinitionId;
    }

    public Optional<LongFilter> optionalProcessAlarmDefinitionId() {
        return Optional.ofNullable(processAlarmDefinitionId);
    }

    public LongFilter processAlarmDefinitionId() {
        if (processAlarmDefinitionId == null) {
            setProcessAlarmDefinitionId(new LongFilter());
        }
        return processAlarmDefinitionId;
    }

    public void setProcessAlarmDefinitionId(LongFilter processAlarmDefinitionId) {
        this.processAlarmDefinitionId = processAlarmDefinitionId;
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
        final ProcessAlarmChangeLogCriteria that = (ProcessAlarmChangeLogCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(changedAttribute, that.changedAttribute) &&
            Objects.equals(beforeValue, that.beforeValue) &&
            Objects.equals(newValue, that.newValue) &&
            Objects.equals(changeReason, that.changeReason) &&
            Objects.equals(changeDate, that.changeDate) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(releasedById, that.releasedById) &&
            Objects.equals(reviewedById, that.reviewedById) &&
            Objects.equals(developedById, that.developedById) &&
            Objects.equals(processAlarmDefinitionId, that.processAlarmDefinitionId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            changedAttribute,
            beforeValue,
            newValue,
            changeReason,
            changeDate,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            releasedById,
            reviewedById,
            developedById,
            processAlarmDefinitionId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessAlarmChangeLogCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalChangedAttribute().map(f -> "changedAttribute=" + f + ", ").orElse("") +
            optionalBeforeValue().map(f -> "beforeValue=" + f + ", ").orElse("") +
            optionalNewValue().map(f -> "newValue=" + f + ", ").orElse("") +
            optionalChangeReason().map(f -> "changeReason=" + f + ", ").orElse("") +
            optionalChangeDate().map(f -> "changeDate=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalReleasedById().map(f -> "releasedById=" + f + ", ").orElse("") +
            optionalReviewedById().map(f -> "reviewedById=" + f + ", ").orElse("") +
            optionalDevelopedById().map(f -> "developedById=" + f + ", ").orElse("") +
            optionalProcessAlarmDefinitionId().map(f -> "processAlarmDefinitionId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
