package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProcessAlarmDefinition} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProcessAlarmDefinitionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /process-alarm-definitions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessAlarmDefinitionCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BigDecimalFilter setValue;

    private BigDecimalFilter lowLow;

    private BigDecimalFilter low;

    private BigDecimalFilter high;

    private BigDecimalFilter highHigh;

    private StringFilter description;

    private BigDecimalFilter alarmDeadband;

    private BigDecimalFilter onDelay;

    private BigDecimalFilter offDelay;

    private StringFilter alarmGroup;

    private StringFilter alarmMessage;

    private StringFilter interlockAction;

    private StringFilter recommendAction;

    private StringFilter memo;

    private StringFilter alarmAction;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter otDeviceId;

    private LongFilter equipmentId;

    private Boolean distinct;

    public ProcessAlarmDefinitionCriteria() {}

    public ProcessAlarmDefinitionCriteria(ProcessAlarmDefinitionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.setValue = other.optionalSetValue().map(BigDecimalFilter::copy).orElse(null);
        this.lowLow = other.optionalLowLow().map(BigDecimalFilter::copy).orElse(null);
        this.low = other.optionalLow().map(BigDecimalFilter::copy).orElse(null);
        this.high = other.optionalHigh().map(BigDecimalFilter::copy).orElse(null);
        this.highHigh = other.optionalHighHigh().map(BigDecimalFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.alarmDeadband = other.optionalAlarmDeadband().map(BigDecimalFilter::copy).orElse(null);
        this.onDelay = other.optionalOnDelay().map(BigDecimalFilter::copy).orElse(null);
        this.offDelay = other.optionalOffDelay().map(BigDecimalFilter::copy).orElse(null);
        this.alarmGroup = other.optionalAlarmGroup().map(StringFilter::copy).orElse(null);
        this.alarmMessage = other.optionalAlarmMessage().map(StringFilter::copy).orElse(null);
        this.interlockAction = other.optionalInterlockAction().map(StringFilter::copy).orElse(null);
        this.recommendAction = other.optionalRecommendAction().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.alarmAction = other.optionalAlarmAction().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.otDeviceId = other.optionalOtDeviceId().map(LongFilter::copy).orElse(null);
        this.equipmentId = other.optionalEquipmentId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProcessAlarmDefinitionCriteria copy() {
        return new ProcessAlarmDefinitionCriteria(this);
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

    public BigDecimalFilter getSetValue() {
        return setValue;
    }

    public Optional<BigDecimalFilter> optionalSetValue() {
        return Optional.ofNullable(setValue);
    }

    public BigDecimalFilter setValue() {
        if (setValue == null) {
            setSetValue(new BigDecimalFilter());
        }
        return setValue;
    }

    public void setSetValue(BigDecimalFilter setValue) {
        this.setValue = setValue;
    }

    public BigDecimalFilter getLowLow() {
        return lowLow;
    }

    public Optional<BigDecimalFilter> optionalLowLow() {
        return Optional.ofNullable(lowLow);
    }

    public BigDecimalFilter lowLow() {
        if (lowLow == null) {
            setLowLow(new BigDecimalFilter());
        }
        return lowLow;
    }

    public void setLowLow(BigDecimalFilter lowLow) {
        this.lowLow = lowLow;
    }

    public BigDecimalFilter getLow() {
        return low;
    }

    public Optional<BigDecimalFilter> optionalLow() {
        return Optional.ofNullable(low);
    }

    public BigDecimalFilter low() {
        if (low == null) {
            setLow(new BigDecimalFilter());
        }
        return low;
    }

    public void setLow(BigDecimalFilter low) {
        this.low = low;
    }

    public BigDecimalFilter getHigh() {
        return high;
    }

    public Optional<BigDecimalFilter> optionalHigh() {
        return Optional.ofNullable(high);
    }

    public BigDecimalFilter high() {
        if (high == null) {
            setHigh(new BigDecimalFilter());
        }
        return high;
    }

    public void setHigh(BigDecimalFilter high) {
        this.high = high;
    }

    public BigDecimalFilter getHighHigh() {
        return highHigh;
    }

    public Optional<BigDecimalFilter> optionalHighHigh() {
        return Optional.ofNullable(highHigh);
    }

    public BigDecimalFilter highHigh() {
        if (highHigh == null) {
            setHighHigh(new BigDecimalFilter());
        }
        return highHigh;
    }

    public void setHighHigh(BigDecimalFilter highHigh) {
        this.highHigh = highHigh;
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

    public BigDecimalFilter getAlarmDeadband() {
        return alarmDeadband;
    }

    public Optional<BigDecimalFilter> optionalAlarmDeadband() {
        return Optional.ofNullable(alarmDeadband);
    }

    public BigDecimalFilter alarmDeadband() {
        if (alarmDeadband == null) {
            setAlarmDeadband(new BigDecimalFilter());
        }
        return alarmDeadband;
    }

    public void setAlarmDeadband(BigDecimalFilter alarmDeadband) {
        this.alarmDeadband = alarmDeadband;
    }

    public BigDecimalFilter getOnDelay() {
        return onDelay;
    }

    public Optional<BigDecimalFilter> optionalOnDelay() {
        return Optional.ofNullable(onDelay);
    }

    public BigDecimalFilter onDelay() {
        if (onDelay == null) {
            setOnDelay(new BigDecimalFilter());
        }
        return onDelay;
    }

    public void setOnDelay(BigDecimalFilter onDelay) {
        this.onDelay = onDelay;
    }

    public BigDecimalFilter getOffDelay() {
        return offDelay;
    }

    public Optional<BigDecimalFilter> optionalOffDelay() {
        return Optional.ofNullable(offDelay);
    }

    public BigDecimalFilter offDelay() {
        if (offDelay == null) {
            setOffDelay(new BigDecimalFilter());
        }
        return offDelay;
    }

    public void setOffDelay(BigDecimalFilter offDelay) {
        this.offDelay = offDelay;
    }

    public StringFilter getAlarmGroup() {
        return alarmGroup;
    }

    public Optional<StringFilter> optionalAlarmGroup() {
        return Optional.ofNullable(alarmGroup);
    }

    public StringFilter alarmGroup() {
        if (alarmGroup == null) {
            setAlarmGroup(new StringFilter());
        }
        return alarmGroup;
    }

    public void setAlarmGroup(StringFilter alarmGroup) {
        this.alarmGroup = alarmGroup;
    }

    public StringFilter getAlarmMessage() {
        return alarmMessage;
    }

    public Optional<StringFilter> optionalAlarmMessage() {
        return Optional.ofNullable(alarmMessage);
    }

    public StringFilter alarmMessage() {
        if (alarmMessage == null) {
            setAlarmMessage(new StringFilter());
        }
        return alarmMessage;
    }

    public void setAlarmMessage(StringFilter alarmMessage) {
        this.alarmMessage = alarmMessage;
    }

    public StringFilter getInterlockAction() {
        return interlockAction;
    }

    public Optional<StringFilter> optionalInterlockAction() {
        return Optional.ofNullable(interlockAction);
    }

    public StringFilter interlockAction() {
        if (interlockAction == null) {
            setInterlockAction(new StringFilter());
        }
        return interlockAction;
    }

    public void setInterlockAction(StringFilter interlockAction) {
        this.interlockAction = interlockAction;
    }

    public StringFilter getRecommendAction() {
        return recommendAction;
    }

    public Optional<StringFilter> optionalRecommendAction() {
        return Optional.ofNullable(recommendAction);
    }

    public StringFilter recommendAction() {
        if (recommendAction == null) {
            setRecommendAction(new StringFilter());
        }
        return recommendAction;
    }

    public void setRecommendAction(StringFilter recommendAction) {
        this.recommendAction = recommendAction;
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

    public StringFilter getAlarmAction() {
        return alarmAction;
    }

    public Optional<StringFilter> optionalAlarmAction() {
        return Optional.ofNullable(alarmAction);
    }

    public StringFilter alarmAction() {
        if (alarmAction == null) {
            setAlarmAction(new StringFilter());
        }
        return alarmAction;
    }

    public void setAlarmAction(StringFilter alarmAction) {
        this.alarmAction = alarmAction;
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

    public LongFilter getOtDeviceId() {
        return otDeviceId;
    }

    public Optional<LongFilter> optionalOtDeviceId() {
        return Optional.ofNullable(otDeviceId);
    }

    public LongFilter otDeviceId() {
        if (otDeviceId == null) {
            setOtDeviceId(new LongFilter());
        }
        return otDeviceId;
    }

    public void setOtDeviceId(LongFilter otDeviceId) {
        this.otDeviceId = otDeviceId;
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
        final ProcessAlarmDefinitionCriteria that = (ProcessAlarmDefinitionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(setValue, that.setValue) &&
            Objects.equals(lowLow, that.lowLow) &&
            Objects.equals(low, that.low) &&
            Objects.equals(high, that.high) &&
            Objects.equals(highHigh, that.highHigh) &&
            Objects.equals(description, that.description) &&
            Objects.equals(alarmDeadband, that.alarmDeadband) &&
            Objects.equals(onDelay, that.onDelay) &&
            Objects.equals(offDelay, that.offDelay) &&
            Objects.equals(alarmGroup, that.alarmGroup) &&
            Objects.equals(alarmMessage, that.alarmMessage) &&
            Objects.equals(interlockAction, that.interlockAction) &&
            Objects.equals(recommendAction, that.recommendAction) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(alarmAction, that.alarmAction) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(otDeviceId, that.otDeviceId) &&
            Objects.equals(equipmentId, that.equipmentId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            setValue,
            lowLow,
            low,
            high,
            highHigh,
            description,
            alarmDeadband,
            onDelay,
            offDelay,
            alarmGroup,
            alarmMessage,
            interlockAction,
            recommendAction,
            memo,
            alarmAction,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            otDeviceId,
            equipmentId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessAlarmDefinitionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSetValue().map(f -> "setValue=" + f + ", ").orElse("") +
            optionalLowLow().map(f -> "lowLow=" + f + ", ").orElse("") +
            optionalLow().map(f -> "low=" + f + ", ").orElse("") +
            optionalHigh().map(f -> "high=" + f + ", ").orElse("") +
            optionalHighHigh().map(f -> "highHigh=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalAlarmDeadband().map(f -> "alarmDeadband=" + f + ", ").orElse("") +
            optionalOnDelay().map(f -> "onDelay=" + f + ", ").orElse("") +
            optionalOffDelay().map(f -> "offDelay=" + f + ", ").orElse("") +
            optionalAlarmGroup().map(f -> "alarmGroup=" + f + ", ").orElse("") +
            optionalAlarmMessage().map(f -> "alarmMessage=" + f + ", ").orElse("") +
            optionalInterlockAction().map(f -> "interlockAction=" + f + ", ").orElse("") +
            optionalRecommendAction().map(f -> "recommendAction=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalAlarmAction().map(f -> "alarmAction=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalOtDeviceId().map(f -> "otDeviceId=" + f + ", ").orElse("") +
            optionalEquipmentId().map(f -> "equipmentId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
