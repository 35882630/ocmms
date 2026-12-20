package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.EffectiveCapability} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.EffectiveCapabilityResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /effective-capabilities?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EffectiveCapabilityCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private ZonedDateTimeFilter dataRecordTime;

    private BigDecimalFilter resultValue;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter uomId;

    private LongFilter dashboardSubTopicId;

    private Boolean distinct;

    public EffectiveCapabilityCriteria() {}

    public EffectiveCapabilityCriteria(EffectiveCapabilityCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.dataRecordTime = other.optionalDataRecordTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.resultValue = other.optionalResultValue().map(BigDecimalFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.uomId = other.optionalUomId().map(LongFilter::copy).orElse(null);
        this.dashboardSubTopicId = other.optionalDashboardSubTopicId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public EffectiveCapabilityCriteria copy() {
        return new EffectiveCapabilityCriteria(this);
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

    public ZonedDateTimeFilter getDataRecordTime() {
        return dataRecordTime;
    }

    public Optional<ZonedDateTimeFilter> optionalDataRecordTime() {
        return Optional.ofNullable(dataRecordTime);
    }

    public ZonedDateTimeFilter dataRecordTime() {
        if (dataRecordTime == null) {
            setDataRecordTime(new ZonedDateTimeFilter());
        }
        return dataRecordTime;
    }

    public void setDataRecordTime(ZonedDateTimeFilter dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public BigDecimalFilter getResultValue() {
        return resultValue;
    }

    public Optional<BigDecimalFilter> optionalResultValue() {
        return Optional.ofNullable(resultValue);
    }

    public BigDecimalFilter resultValue() {
        if (resultValue == null) {
            setResultValue(new BigDecimalFilter());
        }
        return resultValue;
    }

    public void setResultValue(BigDecimalFilter resultValue) {
        this.resultValue = resultValue;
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

    public LongFilter getUomId() {
        return uomId;
    }

    public Optional<LongFilter> optionalUomId() {
        return Optional.ofNullable(uomId);
    }

    public LongFilter uomId() {
        if (uomId == null) {
            setUomId(new LongFilter());
        }
        return uomId;
    }

    public void setUomId(LongFilter uomId) {
        this.uomId = uomId;
    }

    public LongFilter getDashboardSubTopicId() {
        return dashboardSubTopicId;
    }

    public Optional<LongFilter> optionalDashboardSubTopicId() {
        return Optional.ofNullable(dashboardSubTopicId);
    }

    public LongFilter dashboardSubTopicId() {
        if (dashboardSubTopicId == null) {
            setDashboardSubTopicId(new LongFilter());
        }
        return dashboardSubTopicId;
    }

    public void setDashboardSubTopicId(LongFilter dashboardSubTopicId) {
        this.dashboardSubTopicId = dashboardSubTopicId;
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
        final EffectiveCapabilityCriteria that = (EffectiveCapabilityCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(dataRecordTime, that.dataRecordTime) &&
            Objects.equals(resultValue, that.resultValue) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(uomId, that.uomId) &&
            Objects.equals(dashboardSubTopicId, that.dashboardSubTopicId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            dataRecordTime,
            resultValue,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            uomId,
            dashboardSubTopicId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EffectiveCapabilityCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDataRecordTime().map(f -> "dataRecordTime=" + f + ", ").orElse("") +
            optionalResultValue().map(f -> "resultValue=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalUomId().map(f -> "uomId=" + f + ", ").orElse("") +
            optionalDashboardSubTopicId().map(f -> "dashboardSubTopicId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
