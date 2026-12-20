package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.OtTagType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.OtTagConfiguration} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.OtTagConfigurationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /ot-tag-configurations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OtTagConfigurationCriteria implements Serializable, Criteria {

    /**
     * Class for filtering OtTagType
     */
    public static class OtTagTypeFilter extends Filter<OtTagType> {

        public OtTagTypeFilter() {}

        public OtTagTypeFilter(OtTagTypeFilter filter) {
            super(filter);
        }

        @Override
        public OtTagTypeFilter copy() {
            return new OtTagTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter tagName;

    private StringFilter tagAddress;

    private OtTagTypeFilter tagType;

    private StringFilter unit;

    private IntegerFilter gain;

    private IntegerFilter quantity;

    private StringFilter valueRange;

    private StringFilter description;

    private StringFilter singleValue;

    private StringFilter capacity;

    private StringFilter dataType;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter dataSourceId;

    private Boolean distinct;

    public OtTagConfigurationCriteria() {}

    public OtTagConfigurationCriteria(OtTagConfigurationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.tagName = other.optionalTagName().map(StringFilter::copy).orElse(null);
        this.tagAddress = other.optionalTagAddress().map(StringFilter::copy).orElse(null);
        this.tagType = other.optionalTagType().map(OtTagTypeFilter::copy).orElse(null);
        this.unit = other.optionalUnit().map(StringFilter::copy).orElse(null);
        this.gain = other.optionalGain().map(IntegerFilter::copy).orElse(null);
        this.quantity = other.optionalQuantity().map(IntegerFilter::copy).orElse(null);
        this.valueRange = other.optionalValueRange().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.singleValue = other.optionalSingleValue().map(StringFilter::copy).orElse(null);
        this.capacity = other.optionalCapacity().map(StringFilter::copy).orElse(null);
        this.dataType = other.optionalDataType().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.dataSourceId = other.optionalDataSourceId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public OtTagConfigurationCriteria copy() {
        return new OtTagConfigurationCriteria(this);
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

    public StringFilter getTagName() {
        return tagName;
    }

    public Optional<StringFilter> optionalTagName() {
        return Optional.ofNullable(tagName);
    }

    public StringFilter tagName() {
        if (tagName == null) {
            setTagName(new StringFilter());
        }
        return tagName;
    }

    public void setTagName(StringFilter tagName) {
        this.tagName = tagName;
    }

    public StringFilter getTagAddress() {
        return tagAddress;
    }

    public Optional<StringFilter> optionalTagAddress() {
        return Optional.ofNullable(tagAddress);
    }

    public StringFilter tagAddress() {
        if (tagAddress == null) {
            setTagAddress(new StringFilter());
        }
        return tagAddress;
    }

    public void setTagAddress(StringFilter tagAddress) {
        this.tagAddress = tagAddress;
    }

    public OtTagTypeFilter getTagType() {
        return tagType;
    }

    public Optional<OtTagTypeFilter> optionalTagType() {
        return Optional.ofNullable(tagType);
    }

    public OtTagTypeFilter tagType() {
        if (tagType == null) {
            setTagType(new OtTagTypeFilter());
        }
        return tagType;
    }

    public void setTagType(OtTagTypeFilter tagType) {
        this.tagType = tagType;
    }

    public StringFilter getUnit() {
        return unit;
    }

    public Optional<StringFilter> optionalUnit() {
        return Optional.ofNullable(unit);
    }

    public StringFilter unit() {
        if (unit == null) {
            setUnit(new StringFilter());
        }
        return unit;
    }

    public void setUnit(StringFilter unit) {
        this.unit = unit;
    }

    public IntegerFilter getGain() {
        return gain;
    }

    public Optional<IntegerFilter> optionalGain() {
        return Optional.ofNullable(gain);
    }

    public IntegerFilter gain() {
        if (gain == null) {
            setGain(new IntegerFilter());
        }
        return gain;
    }

    public void setGain(IntegerFilter gain) {
        this.gain = gain;
    }

    public IntegerFilter getQuantity() {
        return quantity;
    }

    public Optional<IntegerFilter> optionalQuantity() {
        return Optional.ofNullable(quantity);
    }

    public IntegerFilter quantity() {
        if (quantity == null) {
            setQuantity(new IntegerFilter());
        }
        return quantity;
    }

    public void setQuantity(IntegerFilter quantity) {
        this.quantity = quantity;
    }

    public StringFilter getValueRange() {
        return valueRange;
    }

    public Optional<StringFilter> optionalValueRange() {
        return Optional.ofNullable(valueRange);
    }

    public StringFilter valueRange() {
        if (valueRange == null) {
            setValueRange(new StringFilter());
        }
        return valueRange;
    }

    public void setValueRange(StringFilter valueRange) {
        this.valueRange = valueRange;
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

    public StringFilter getSingleValue() {
        return singleValue;
    }

    public Optional<StringFilter> optionalSingleValue() {
        return Optional.ofNullable(singleValue);
    }

    public StringFilter singleValue() {
        if (singleValue == null) {
            setSingleValue(new StringFilter());
        }
        return singleValue;
    }

    public void setSingleValue(StringFilter singleValue) {
        this.singleValue = singleValue;
    }

    public StringFilter getCapacity() {
        return capacity;
    }

    public Optional<StringFilter> optionalCapacity() {
        return Optional.ofNullable(capacity);
    }

    public StringFilter capacity() {
        if (capacity == null) {
            setCapacity(new StringFilter());
        }
        return capacity;
    }

    public void setCapacity(StringFilter capacity) {
        this.capacity = capacity;
    }

    public StringFilter getDataType() {
        return dataType;
    }

    public Optional<StringFilter> optionalDataType() {
        return Optional.ofNullable(dataType);
    }

    public StringFilter dataType() {
        if (dataType == null) {
            setDataType(new StringFilter());
        }
        return dataType;
    }

    public void setDataType(StringFilter dataType) {
        this.dataType = dataType;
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

    public LongFilter getDataSourceId() {
        return dataSourceId;
    }

    public Optional<LongFilter> optionalDataSourceId() {
        return Optional.ofNullable(dataSourceId);
    }

    public LongFilter dataSourceId() {
        if (dataSourceId == null) {
            setDataSourceId(new LongFilter());
        }
        return dataSourceId;
    }

    public void setDataSourceId(LongFilter dataSourceId) {
        this.dataSourceId = dataSourceId;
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
        final OtTagConfigurationCriteria that = (OtTagConfigurationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(tagName, that.tagName) &&
            Objects.equals(tagAddress, that.tagAddress) &&
            Objects.equals(tagType, that.tagType) &&
            Objects.equals(unit, that.unit) &&
            Objects.equals(gain, that.gain) &&
            Objects.equals(quantity, that.quantity) &&
            Objects.equals(valueRange, that.valueRange) &&
            Objects.equals(description, that.description) &&
            Objects.equals(singleValue, that.singleValue) &&
            Objects.equals(capacity, that.capacity) &&
            Objects.equals(dataType, that.dataType) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(dataSourceId, that.dataSourceId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            tagName,
            tagAddress,
            tagType,
            unit,
            gain,
            quantity,
            valueRange,
            description,
            singleValue,
            capacity,
            dataType,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            dataSourceId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OtTagConfigurationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTagName().map(f -> "tagName=" + f + ", ").orElse("") +
            optionalTagAddress().map(f -> "tagAddress=" + f + ", ").orElse("") +
            optionalTagType().map(f -> "tagType=" + f + ", ").orElse("") +
            optionalUnit().map(f -> "unit=" + f + ", ").orElse("") +
            optionalGain().map(f -> "gain=" + f + ", ").orElse("") +
            optionalQuantity().map(f -> "quantity=" + f + ", ").orElse("") +
            optionalValueRange().map(f -> "valueRange=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalSingleValue().map(f -> "singleValue=" + f + ", ").orElse("") +
            optionalCapacity().map(f -> "capacity=" + f + ", ").orElse("") +
            optionalDataType().map(f -> "dataType=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDataSourceId().map(f -> "dataSourceId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
