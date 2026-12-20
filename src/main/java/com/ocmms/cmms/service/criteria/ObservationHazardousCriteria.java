package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.IncidentCategory;
import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.domain.enumeration.IncidentType;
import com.ocmms.cmms.domain.enumeration.ObservationStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ObservationHazardous} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ObservationHazardousResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /observation-hazardous?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ObservationHazardousCriteria implements Serializable, Criteria {

    /**
     * Class for filtering IncidentSeverity
     */
    public static class IncidentSeverityFilter extends Filter<IncidentSeverity> {

        public IncidentSeverityFilter() {}

        public IncidentSeverityFilter(IncidentSeverityFilter filter) {
            super(filter);
        }

        @Override
        public IncidentSeverityFilter copy() {
            return new IncidentSeverityFilter(this);
        }
    }

    /**
     * Class for filtering IncidentCategory
     */
    public static class IncidentCategoryFilter extends Filter<IncidentCategory> {

        public IncidentCategoryFilter() {}

        public IncidentCategoryFilter(IncidentCategoryFilter filter) {
            super(filter);
        }

        @Override
        public IncidentCategoryFilter copy() {
            return new IncidentCategoryFilter(this);
        }
    }

    /**
     * Class for filtering IncidentType
     */
    public static class IncidentTypeFilter extends Filter<IncidentType> {

        public IncidentTypeFilter() {}

        public IncidentTypeFilter(IncidentTypeFilter filter) {
            super(filter);
        }

        @Override
        public IncidentTypeFilter copy() {
            return new IncidentTypeFilter(this);
        }
    }

    /**
     * Class for filtering ObservationStatus
     */
    public static class ObservationStatusFilter extends Filter<ObservationStatus> {

        public ObservationStatusFilter() {}

        public ObservationStatusFilter(ObservationStatusFilter filter) {
            super(filter);
        }

        @Override
        public ObservationStatusFilter copy() {
            return new ObservationStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter description;

    private LocalDateFilter submitDate;

    private ZonedDateTimeFilter observationDateTime;

    private BooleanFilter highPotential;

    private StringFilter memo;

    private BigDecimalFilter rewardPoint;

    private ZonedDateTimeFilter plannedCompletionTime;

    private BooleanFilter overDue;

    private ZonedDateTimeFilter actualCompletionTime;

    private StringFilter code;

    private IncidentSeverityFilter severity;

    private IncidentCategoryFilter category;

    private IncidentTypeFilter type;

    private ObservationStatusFilter status;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter submitterId;

    private LongFilter ownerId;

    private LongFilter functionalLocationId;

    private LongFilter equipmentId;

    private LongFilter abcIndicatorId;

    private Boolean distinct;

    public ObservationHazardousCriteria() {}

    public ObservationHazardousCriteria(ObservationHazardousCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.submitDate = other.optionalSubmitDate().map(LocalDateFilter::copy).orElse(null);
        this.observationDateTime = other.optionalObservationDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.highPotential = other.optionalHighPotential().map(BooleanFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.rewardPoint = other.optionalRewardPoint().map(BigDecimalFilter::copy).orElse(null);
        this.plannedCompletionTime = other.optionalPlannedCompletionTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.overDue = other.optionalOverDue().map(BooleanFilter::copy).orElse(null);
        this.actualCompletionTime = other.optionalActualCompletionTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.code = other.optionalCode().map(StringFilter::copy).orElse(null);
        this.severity = other.optionalSeverity().map(IncidentSeverityFilter::copy).orElse(null);
        this.category = other.optionalCategory().map(IncidentCategoryFilter::copy).orElse(null);
        this.type = other.optionalType().map(IncidentTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ObservationStatusFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.submitterId = other.optionalSubmitterId().map(LongFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.functionalLocationId = other.optionalFunctionalLocationId().map(LongFilter::copy).orElse(null);
        this.equipmentId = other.optionalEquipmentId().map(LongFilter::copy).orElse(null);
        this.abcIndicatorId = other.optionalAbcIndicatorId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ObservationHazardousCriteria copy() {
        return new ObservationHazardousCriteria(this);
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

    public LocalDateFilter getSubmitDate() {
        return submitDate;
    }

    public Optional<LocalDateFilter> optionalSubmitDate() {
        return Optional.ofNullable(submitDate);
    }

    public LocalDateFilter submitDate() {
        if (submitDate == null) {
            setSubmitDate(new LocalDateFilter());
        }
        return submitDate;
    }

    public void setSubmitDate(LocalDateFilter submitDate) {
        this.submitDate = submitDate;
    }

    public ZonedDateTimeFilter getObservationDateTime() {
        return observationDateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalObservationDateTime() {
        return Optional.ofNullable(observationDateTime);
    }

    public ZonedDateTimeFilter observationDateTime() {
        if (observationDateTime == null) {
            setObservationDateTime(new ZonedDateTimeFilter());
        }
        return observationDateTime;
    }

    public void setObservationDateTime(ZonedDateTimeFilter observationDateTime) {
        this.observationDateTime = observationDateTime;
    }

    public BooleanFilter getHighPotential() {
        return highPotential;
    }

    public Optional<BooleanFilter> optionalHighPotential() {
        return Optional.ofNullable(highPotential);
    }

    public BooleanFilter highPotential() {
        if (highPotential == null) {
            setHighPotential(new BooleanFilter());
        }
        return highPotential;
    }

    public void setHighPotential(BooleanFilter highPotential) {
        this.highPotential = highPotential;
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

    public BigDecimalFilter getRewardPoint() {
        return rewardPoint;
    }

    public Optional<BigDecimalFilter> optionalRewardPoint() {
        return Optional.ofNullable(rewardPoint);
    }

    public BigDecimalFilter rewardPoint() {
        if (rewardPoint == null) {
            setRewardPoint(new BigDecimalFilter());
        }
        return rewardPoint;
    }

    public void setRewardPoint(BigDecimalFilter rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    public ZonedDateTimeFilter getPlannedCompletionTime() {
        return plannedCompletionTime;
    }

    public Optional<ZonedDateTimeFilter> optionalPlannedCompletionTime() {
        return Optional.ofNullable(plannedCompletionTime);
    }

    public ZonedDateTimeFilter plannedCompletionTime() {
        if (plannedCompletionTime == null) {
            setPlannedCompletionTime(new ZonedDateTimeFilter());
        }
        return plannedCompletionTime;
    }

    public void setPlannedCompletionTime(ZonedDateTimeFilter plannedCompletionTime) {
        this.plannedCompletionTime = plannedCompletionTime;
    }

    public BooleanFilter getOverDue() {
        return overDue;
    }

    public Optional<BooleanFilter> optionalOverDue() {
        return Optional.ofNullable(overDue);
    }

    public BooleanFilter overDue() {
        if (overDue == null) {
            setOverDue(new BooleanFilter());
        }
        return overDue;
    }

    public void setOverDue(BooleanFilter overDue) {
        this.overDue = overDue;
    }

    public ZonedDateTimeFilter getActualCompletionTime() {
        return actualCompletionTime;
    }

    public Optional<ZonedDateTimeFilter> optionalActualCompletionTime() {
        return Optional.ofNullable(actualCompletionTime);
    }

    public ZonedDateTimeFilter actualCompletionTime() {
        if (actualCompletionTime == null) {
            setActualCompletionTime(new ZonedDateTimeFilter());
        }
        return actualCompletionTime;
    }

    public void setActualCompletionTime(ZonedDateTimeFilter actualCompletionTime) {
        this.actualCompletionTime = actualCompletionTime;
    }

    public StringFilter getCode() {
        return code;
    }

    public Optional<StringFilter> optionalCode() {
        return Optional.ofNullable(code);
    }

    public StringFilter code() {
        if (code == null) {
            setCode(new StringFilter());
        }
        return code;
    }

    public void setCode(StringFilter code) {
        this.code = code;
    }

    public IncidentSeverityFilter getSeverity() {
        return severity;
    }

    public Optional<IncidentSeverityFilter> optionalSeverity() {
        return Optional.ofNullable(severity);
    }

    public IncidentSeverityFilter severity() {
        if (severity == null) {
            setSeverity(new IncidentSeverityFilter());
        }
        return severity;
    }

    public void setSeverity(IncidentSeverityFilter severity) {
        this.severity = severity;
    }

    public IncidentCategoryFilter getCategory() {
        return category;
    }

    public Optional<IncidentCategoryFilter> optionalCategory() {
        return Optional.ofNullable(category);
    }

    public IncidentCategoryFilter category() {
        if (category == null) {
            setCategory(new IncidentCategoryFilter());
        }
        return category;
    }

    public void setCategory(IncidentCategoryFilter category) {
        this.category = category;
    }

    public IncidentTypeFilter getType() {
        return type;
    }

    public Optional<IncidentTypeFilter> optionalType() {
        return Optional.ofNullable(type);
    }

    public IncidentTypeFilter type() {
        if (type == null) {
            setType(new IncidentTypeFilter());
        }
        return type;
    }

    public void setType(IncidentTypeFilter type) {
        this.type = type;
    }

    public ObservationStatusFilter getStatus() {
        return status;
    }

    public Optional<ObservationStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ObservationStatusFilter status() {
        if (status == null) {
            setStatus(new ObservationStatusFilter());
        }
        return status;
    }

    public void setStatus(ObservationStatusFilter status) {
        this.status = status;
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

    public LongFilter getSubmitterId() {
        return submitterId;
    }

    public Optional<LongFilter> optionalSubmitterId() {
        return Optional.ofNullable(submitterId);
    }

    public LongFilter submitterId() {
        if (submitterId == null) {
            setSubmitterId(new LongFilter());
        }
        return submitterId;
    }

    public void setSubmitterId(LongFilter submitterId) {
        this.submitterId = submitterId;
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

    public LongFilter getAbcIndicatorId() {
        return abcIndicatorId;
    }

    public Optional<LongFilter> optionalAbcIndicatorId() {
        return Optional.ofNullable(abcIndicatorId);
    }

    public LongFilter abcIndicatorId() {
        if (abcIndicatorId == null) {
            setAbcIndicatorId(new LongFilter());
        }
        return abcIndicatorId;
    }

    public void setAbcIndicatorId(LongFilter abcIndicatorId) {
        this.abcIndicatorId = abcIndicatorId;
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
        final ObservationHazardousCriteria that = (ObservationHazardousCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(description, that.description) &&
            Objects.equals(submitDate, that.submitDate) &&
            Objects.equals(observationDateTime, that.observationDateTime) &&
            Objects.equals(highPotential, that.highPotential) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(rewardPoint, that.rewardPoint) &&
            Objects.equals(plannedCompletionTime, that.plannedCompletionTime) &&
            Objects.equals(overDue, that.overDue) &&
            Objects.equals(actualCompletionTime, that.actualCompletionTime) &&
            Objects.equals(code, that.code) &&
            Objects.equals(severity, that.severity) &&
            Objects.equals(category, that.category) &&
            Objects.equals(type, that.type) &&
            Objects.equals(status, that.status) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(submitterId, that.submitterId) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(functionalLocationId, that.functionalLocationId) &&
            Objects.equals(equipmentId, that.equipmentId) &&
            Objects.equals(abcIndicatorId, that.abcIndicatorId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            description,
            submitDate,
            observationDateTime,
            highPotential,
            memo,
            rewardPoint,
            plannedCompletionTime,
            overDue,
            actualCompletionTime,
            code,
            severity,
            category,
            type,
            status,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            submitterId,
            ownerId,
            functionalLocationId,
            equipmentId,
            abcIndicatorId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ObservationHazardousCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalSubmitDate().map(f -> "submitDate=" + f + ", ").orElse("") +
            optionalObservationDateTime().map(f -> "observationDateTime=" + f + ", ").orElse("") +
            optionalHighPotential().map(f -> "highPotential=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalRewardPoint().map(f -> "rewardPoint=" + f + ", ").orElse("") +
            optionalPlannedCompletionTime().map(f -> "plannedCompletionTime=" + f + ", ").orElse("") +
            optionalOverDue().map(f -> "overDue=" + f + ", ").orElse("") +
            optionalActualCompletionTime().map(f -> "actualCompletionTime=" + f + ", ").orElse("") +
            optionalCode().map(f -> "code=" + f + ", ").orElse("") +
            optionalSeverity().map(f -> "severity=" + f + ", ").orElse("") +
            optionalCategory().map(f -> "category=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalSubmitterId().map(f -> "submitterId=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalFunctionalLocationId().map(f -> "functionalLocationId=" + f + ", ").orElse("") +
            optionalEquipmentId().map(f -> "equipmentId=" + f + ", ").orElse("") +
            optionalAbcIndicatorId().map(f -> "abcIndicatorId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
