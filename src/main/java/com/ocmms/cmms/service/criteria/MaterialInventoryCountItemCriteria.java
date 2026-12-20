package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryMethod;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryResult;
import com.ocmms.cmms.domain.enumeration.FixedAssetObservedCondition;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MaterialInventoryCountItem} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MaterialInventoryCountItemResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /material-inventory-count-items?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryCountItemCriteria implements Serializable, Criteria {

    /**
     * Class for filtering FixedAssetInventoryResult
     */
    public static class FixedAssetInventoryResultFilter extends Filter<FixedAssetInventoryResult> {

        public FixedAssetInventoryResultFilter() {}

        public FixedAssetInventoryResultFilter(FixedAssetInventoryResultFilter filter) {
            super(filter);
        }

        @Override
        public FixedAssetInventoryResultFilter copy() {
            return new FixedAssetInventoryResultFilter(this);
        }
    }

    /**
     * Class for filtering FixedAssetInventoryMethod
     */
    public static class FixedAssetInventoryMethodFilter extends Filter<FixedAssetInventoryMethod> {

        public FixedAssetInventoryMethodFilter() {}

        public FixedAssetInventoryMethodFilter(FixedAssetInventoryMethodFilter filter) {
            super(filter);
        }

        @Override
        public FixedAssetInventoryMethodFilter copy() {
            return new FixedAssetInventoryMethodFilter(this);
        }
    }

    /**
     * Class for filtering FixedAssetObservedCondition
     */
    public static class FixedAssetObservedConditionFilter extends Filter<FixedAssetObservedCondition> {

        public FixedAssetObservedConditionFilter() {}

        public FixedAssetObservedConditionFilter(FixedAssetObservedConditionFilter filter) {
            super(filter);
        }

        @Override
        public FixedAssetObservedConditionFilter copy() {
            return new FixedAssetObservedConditionFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter lineNumber;

    private FixedAssetInventoryResultFilter resultStatus;

    private FixedAssetInventoryMethodFilter inventoryMethod;

    private StringFilter expectedDepartment;

    private StringFilter actualDepartment;

    private StringFilter expectedLocation;

    private StringFilter actualLocation;

    private StringFilter expectedRoom;

    private StringFilter actualRoom;

    private StringFilter expectedCustodian;

    private StringFilter actualCustodian;

    private StringFilter expectedMaterialStatus;

    private StringFilter observedMaterialCode;

    private StringFilter observedDescription;

    private StringFilter observedSerialNumber;

    private FixedAssetObservedConditionFilter observedCondition;

    private BooleanFilter locationMatches;

    private BooleanFilter custodianMatches;

    private BooleanFilter conditionMatches;

    private BooleanFilter tagVerified;

    private ZonedDateTimeFilter countedAt;

    private StringFilter notes;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter materialInventoryCountId;

    private LongFilter materialInventoryId;

    private LongFilter countedById;

    private LongFilter confirmedById;

    private Boolean distinct;

    public MaterialInventoryCountItemCriteria() {}

    public MaterialInventoryCountItemCriteria(MaterialInventoryCountItemCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.lineNumber = other.optionalLineNumber().map(IntegerFilter::copy).orElse(null);
        this.resultStatus = other.optionalResultStatus().map(FixedAssetInventoryResultFilter::copy).orElse(null);
        this.inventoryMethod = other.optionalInventoryMethod().map(FixedAssetInventoryMethodFilter::copy).orElse(null);
        this.expectedDepartment = other.optionalExpectedDepartment().map(StringFilter::copy).orElse(null);
        this.actualDepartment = other.optionalActualDepartment().map(StringFilter::copy).orElse(null);
        this.expectedLocation = other.optionalExpectedLocation().map(StringFilter::copy).orElse(null);
        this.actualLocation = other.optionalActualLocation().map(StringFilter::copy).orElse(null);
        this.expectedRoom = other.optionalExpectedRoom().map(StringFilter::copy).orElse(null);
        this.actualRoom = other.optionalActualRoom().map(StringFilter::copy).orElse(null);
        this.expectedCustodian = other.optionalExpectedCustodian().map(StringFilter::copy).orElse(null);
        this.actualCustodian = other.optionalActualCustodian().map(StringFilter::copy).orElse(null);
        this.expectedMaterialStatus = other.optionalExpectedMaterialStatus().map(StringFilter::copy).orElse(null);
        this.observedMaterialCode = other.optionalObservedMaterialCode().map(StringFilter::copy).orElse(null);
        this.observedDescription = other.optionalObservedDescription().map(StringFilter::copy).orElse(null);
        this.observedSerialNumber = other.optionalObservedSerialNumber().map(StringFilter::copy).orElse(null);
        this.observedCondition = other.optionalObservedCondition().map(FixedAssetObservedConditionFilter::copy).orElse(null);
        this.locationMatches = other.optionalLocationMatches().map(BooleanFilter::copy).orElse(null);
        this.custodianMatches = other.optionalCustodianMatches().map(BooleanFilter::copy).orElse(null);
        this.conditionMatches = other.optionalConditionMatches().map(BooleanFilter::copy).orElse(null);
        this.tagVerified = other.optionalTagVerified().map(BooleanFilter::copy).orElse(null);
        this.countedAt = other.optionalCountedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.notes = other.optionalNotes().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.materialInventoryCountId = other.optionalMaterialInventoryCountId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.countedById = other.optionalCountedById().map(LongFilter::copy).orElse(null);
        this.confirmedById = other.optionalConfirmedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MaterialInventoryCountItemCriteria copy() {
        return new MaterialInventoryCountItemCriteria(this);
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

    public IntegerFilter getLineNumber() {
        return lineNumber;
    }

    public Optional<IntegerFilter> optionalLineNumber() {
        return Optional.ofNullable(lineNumber);
    }

    public IntegerFilter lineNumber() {
        if (lineNumber == null) {
            setLineNumber(new IntegerFilter());
        }
        return lineNumber;
    }

    public void setLineNumber(IntegerFilter lineNumber) {
        this.lineNumber = lineNumber;
    }

    public FixedAssetInventoryResultFilter getResultStatus() {
        return resultStatus;
    }

    public Optional<FixedAssetInventoryResultFilter> optionalResultStatus() {
        return Optional.ofNullable(resultStatus);
    }

    public FixedAssetInventoryResultFilter resultStatus() {
        if (resultStatus == null) {
            setResultStatus(new FixedAssetInventoryResultFilter());
        }
        return resultStatus;
    }

    public void setResultStatus(FixedAssetInventoryResultFilter resultStatus) {
        this.resultStatus = resultStatus;
    }

    public FixedAssetInventoryMethodFilter getInventoryMethod() {
        return inventoryMethod;
    }

    public Optional<FixedAssetInventoryMethodFilter> optionalInventoryMethod() {
        return Optional.ofNullable(inventoryMethod);
    }

    public FixedAssetInventoryMethodFilter inventoryMethod() {
        if (inventoryMethod == null) {
            setInventoryMethod(new FixedAssetInventoryMethodFilter());
        }
        return inventoryMethod;
    }

    public void setInventoryMethod(FixedAssetInventoryMethodFilter inventoryMethod) {
        this.inventoryMethod = inventoryMethod;
    }

    public StringFilter getExpectedDepartment() {
        return expectedDepartment;
    }

    public Optional<StringFilter> optionalExpectedDepartment() {
        return Optional.ofNullable(expectedDepartment);
    }

    public StringFilter expectedDepartment() {
        if (expectedDepartment == null) {
            setExpectedDepartment(new StringFilter());
        }
        return expectedDepartment;
    }

    public void setExpectedDepartment(StringFilter expectedDepartment) {
        this.expectedDepartment = expectedDepartment;
    }

    public StringFilter getActualDepartment() {
        return actualDepartment;
    }

    public Optional<StringFilter> optionalActualDepartment() {
        return Optional.ofNullable(actualDepartment);
    }

    public StringFilter actualDepartment() {
        if (actualDepartment == null) {
            setActualDepartment(new StringFilter());
        }
        return actualDepartment;
    }

    public void setActualDepartment(StringFilter actualDepartment) {
        this.actualDepartment = actualDepartment;
    }

    public StringFilter getExpectedLocation() {
        return expectedLocation;
    }

    public Optional<StringFilter> optionalExpectedLocation() {
        return Optional.ofNullable(expectedLocation);
    }

    public StringFilter expectedLocation() {
        if (expectedLocation == null) {
            setExpectedLocation(new StringFilter());
        }
        return expectedLocation;
    }

    public void setExpectedLocation(StringFilter expectedLocation) {
        this.expectedLocation = expectedLocation;
    }

    public StringFilter getActualLocation() {
        return actualLocation;
    }

    public Optional<StringFilter> optionalActualLocation() {
        return Optional.ofNullable(actualLocation);
    }

    public StringFilter actualLocation() {
        if (actualLocation == null) {
            setActualLocation(new StringFilter());
        }
        return actualLocation;
    }

    public void setActualLocation(StringFilter actualLocation) {
        this.actualLocation = actualLocation;
    }

    public StringFilter getExpectedRoom() {
        return expectedRoom;
    }

    public Optional<StringFilter> optionalExpectedRoom() {
        return Optional.ofNullable(expectedRoom);
    }

    public StringFilter expectedRoom() {
        if (expectedRoom == null) {
            setExpectedRoom(new StringFilter());
        }
        return expectedRoom;
    }

    public void setExpectedRoom(StringFilter expectedRoom) {
        this.expectedRoom = expectedRoom;
    }

    public StringFilter getActualRoom() {
        return actualRoom;
    }

    public Optional<StringFilter> optionalActualRoom() {
        return Optional.ofNullable(actualRoom);
    }

    public StringFilter actualRoom() {
        if (actualRoom == null) {
            setActualRoom(new StringFilter());
        }
        return actualRoom;
    }

    public void setActualRoom(StringFilter actualRoom) {
        this.actualRoom = actualRoom;
    }

    public StringFilter getExpectedCustodian() {
        return expectedCustodian;
    }

    public Optional<StringFilter> optionalExpectedCustodian() {
        return Optional.ofNullable(expectedCustodian);
    }

    public StringFilter expectedCustodian() {
        if (expectedCustodian == null) {
            setExpectedCustodian(new StringFilter());
        }
        return expectedCustodian;
    }

    public void setExpectedCustodian(StringFilter expectedCustodian) {
        this.expectedCustodian = expectedCustodian;
    }

    public StringFilter getActualCustodian() {
        return actualCustodian;
    }

    public Optional<StringFilter> optionalActualCustodian() {
        return Optional.ofNullable(actualCustodian);
    }

    public StringFilter actualCustodian() {
        if (actualCustodian == null) {
            setActualCustodian(new StringFilter());
        }
        return actualCustodian;
    }

    public void setActualCustodian(StringFilter actualCustodian) {
        this.actualCustodian = actualCustodian;
    }

    public StringFilter getExpectedMaterialStatus() {
        return expectedMaterialStatus;
    }

    public Optional<StringFilter> optionalExpectedMaterialStatus() {
        return Optional.ofNullable(expectedMaterialStatus);
    }

    public StringFilter expectedMaterialStatus() {
        if (expectedMaterialStatus == null) {
            setExpectedMaterialStatus(new StringFilter());
        }
        return expectedMaterialStatus;
    }

    public void setExpectedMaterialStatus(StringFilter expectedMaterialStatus) {
        this.expectedMaterialStatus = expectedMaterialStatus;
    }

    public StringFilter getObservedMaterialCode() {
        return observedMaterialCode;
    }

    public Optional<StringFilter> optionalObservedMaterialCode() {
        return Optional.ofNullable(observedMaterialCode);
    }

    public StringFilter observedMaterialCode() {
        if (observedMaterialCode == null) {
            setObservedMaterialCode(new StringFilter());
        }
        return observedMaterialCode;
    }

    public void setObservedMaterialCode(StringFilter observedMaterialCode) {
        this.observedMaterialCode = observedMaterialCode;
    }

    public StringFilter getObservedDescription() {
        return observedDescription;
    }

    public Optional<StringFilter> optionalObservedDescription() {
        return Optional.ofNullable(observedDescription);
    }

    public StringFilter observedDescription() {
        if (observedDescription == null) {
            setObservedDescription(new StringFilter());
        }
        return observedDescription;
    }

    public void setObservedDescription(StringFilter observedDescription) {
        this.observedDescription = observedDescription;
    }

    public StringFilter getObservedSerialNumber() {
        return observedSerialNumber;
    }

    public Optional<StringFilter> optionalObservedSerialNumber() {
        return Optional.ofNullable(observedSerialNumber);
    }

    public StringFilter observedSerialNumber() {
        if (observedSerialNumber == null) {
            setObservedSerialNumber(new StringFilter());
        }
        return observedSerialNumber;
    }

    public void setObservedSerialNumber(StringFilter observedSerialNumber) {
        this.observedSerialNumber = observedSerialNumber;
    }

    public FixedAssetObservedConditionFilter getObservedCondition() {
        return observedCondition;
    }

    public Optional<FixedAssetObservedConditionFilter> optionalObservedCondition() {
        return Optional.ofNullable(observedCondition);
    }

    public FixedAssetObservedConditionFilter observedCondition() {
        if (observedCondition == null) {
            setObservedCondition(new FixedAssetObservedConditionFilter());
        }
        return observedCondition;
    }

    public void setObservedCondition(FixedAssetObservedConditionFilter observedCondition) {
        this.observedCondition = observedCondition;
    }

    public BooleanFilter getLocationMatches() {
        return locationMatches;
    }

    public Optional<BooleanFilter> optionalLocationMatches() {
        return Optional.ofNullable(locationMatches);
    }

    public BooleanFilter locationMatches() {
        if (locationMatches == null) {
            setLocationMatches(new BooleanFilter());
        }
        return locationMatches;
    }

    public void setLocationMatches(BooleanFilter locationMatches) {
        this.locationMatches = locationMatches;
    }

    public BooleanFilter getCustodianMatches() {
        return custodianMatches;
    }

    public Optional<BooleanFilter> optionalCustodianMatches() {
        return Optional.ofNullable(custodianMatches);
    }

    public BooleanFilter custodianMatches() {
        if (custodianMatches == null) {
            setCustodianMatches(new BooleanFilter());
        }
        return custodianMatches;
    }

    public void setCustodianMatches(BooleanFilter custodianMatches) {
        this.custodianMatches = custodianMatches;
    }

    public BooleanFilter getConditionMatches() {
        return conditionMatches;
    }

    public Optional<BooleanFilter> optionalConditionMatches() {
        return Optional.ofNullable(conditionMatches);
    }

    public BooleanFilter conditionMatches() {
        if (conditionMatches == null) {
            setConditionMatches(new BooleanFilter());
        }
        return conditionMatches;
    }

    public void setConditionMatches(BooleanFilter conditionMatches) {
        this.conditionMatches = conditionMatches;
    }

    public BooleanFilter getTagVerified() {
        return tagVerified;
    }

    public Optional<BooleanFilter> optionalTagVerified() {
        return Optional.ofNullable(tagVerified);
    }

    public BooleanFilter tagVerified() {
        if (tagVerified == null) {
            setTagVerified(new BooleanFilter());
        }
        return tagVerified;
    }

    public void setTagVerified(BooleanFilter tagVerified) {
        this.tagVerified = tagVerified;
    }

    public ZonedDateTimeFilter getCountedAt() {
        return countedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalCountedAt() {
        return Optional.ofNullable(countedAt);
    }

    public ZonedDateTimeFilter countedAt() {
        if (countedAt == null) {
            setCountedAt(new ZonedDateTimeFilter());
        }
        return countedAt;
    }

    public void setCountedAt(ZonedDateTimeFilter countedAt) {
        this.countedAt = countedAt;
    }

    public StringFilter getNotes() {
        return notes;
    }

    public Optional<StringFilter> optionalNotes() {
        return Optional.ofNullable(notes);
    }

    public StringFilter notes() {
        if (notes == null) {
            setNotes(new StringFilter());
        }
        return notes;
    }

    public void setNotes(StringFilter notes) {
        this.notes = notes;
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

    public LongFilter getMaterialInventoryCountId() {
        return materialInventoryCountId;
    }

    public Optional<LongFilter> optionalMaterialInventoryCountId() {
        return Optional.ofNullable(materialInventoryCountId);
    }

    public LongFilter materialInventoryCountId() {
        if (materialInventoryCountId == null) {
            setMaterialInventoryCountId(new LongFilter());
        }
        return materialInventoryCountId;
    }

    public void setMaterialInventoryCountId(LongFilter materialInventoryCountId) {
        this.materialInventoryCountId = materialInventoryCountId;
    }

    public LongFilter getMaterialInventoryId() {
        return materialInventoryId;
    }

    public Optional<LongFilter> optionalMaterialInventoryId() {
        return Optional.ofNullable(materialInventoryId);
    }

    public LongFilter materialInventoryId() {
        if (materialInventoryId == null) {
            setMaterialInventoryId(new LongFilter());
        }
        return materialInventoryId;
    }

    public void setMaterialInventoryId(LongFilter materialInventoryId) {
        this.materialInventoryId = materialInventoryId;
    }

    public LongFilter getCountedById() {
        return countedById;
    }

    public Optional<LongFilter> optionalCountedById() {
        return Optional.ofNullable(countedById);
    }

    public LongFilter countedById() {
        if (countedById == null) {
            setCountedById(new LongFilter());
        }
        return countedById;
    }

    public void setCountedById(LongFilter countedById) {
        this.countedById = countedById;
    }

    public LongFilter getConfirmedById() {
        return confirmedById;
    }

    public Optional<LongFilter> optionalConfirmedById() {
        return Optional.ofNullable(confirmedById);
    }

    public LongFilter confirmedById() {
        if (confirmedById == null) {
            setConfirmedById(new LongFilter());
        }
        return confirmedById;
    }

    public void setConfirmedById(LongFilter confirmedById) {
        this.confirmedById = confirmedById;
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
        final MaterialInventoryCountItemCriteria that = (MaterialInventoryCountItemCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(lineNumber, that.lineNumber) &&
            Objects.equals(resultStatus, that.resultStatus) &&
            Objects.equals(inventoryMethod, that.inventoryMethod) &&
            Objects.equals(expectedDepartment, that.expectedDepartment) &&
            Objects.equals(actualDepartment, that.actualDepartment) &&
            Objects.equals(expectedLocation, that.expectedLocation) &&
            Objects.equals(actualLocation, that.actualLocation) &&
            Objects.equals(expectedRoom, that.expectedRoom) &&
            Objects.equals(actualRoom, that.actualRoom) &&
            Objects.equals(expectedCustodian, that.expectedCustodian) &&
            Objects.equals(actualCustodian, that.actualCustodian) &&
            Objects.equals(expectedMaterialStatus, that.expectedMaterialStatus) &&
            Objects.equals(observedMaterialCode, that.observedMaterialCode) &&
            Objects.equals(observedDescription, that.observedDescription) &&
            Objects.equals(observedSerialNumber, that.observedSerialNumber) &&
            Objects.equals(observedCondition, that.observedCondition) &&
            Objects.equals(locationMatches, that.locationMatches) &&
            Objects.equals(custodianMatches, that.custodianMatches) &&
            Objects.equals(conditionMatches, that.conditionMatches) &&
            Objects.equals(tagVerified, that.tagVerified) &&
            Objects.equals(countedAt, that.countedAt) &&
            Objects.equals(notes, that.notes) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(materialInventoryCountId, that.materialInventoryCountId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(countedById, that.countedById) &&
            Objects.equals(confirmedById, that.confirmedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            lineNumber,
            resultStatus,
            inventoryMethod,
            expectedDepartment,
            actualDepartment,
            expectedLocation,
            actualLocation,
            expectedRoom,
            actualRoom,
            expectedCustodian,
            actualCustodian,
            expectedMaterialStatus,
            observedMaterialCode,
            observedDescription,
            observedSerialNumber,
            observedCondition,
            locationMatches,
            custodianMatches,
            conditionMatches,
            tagVerified,
            countedAt,
            notes,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            materialInventoryCountId,
            materialInventoryId,
            countedById,
            confirmedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryCountItemCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalLineNumber().map(f -> "lineNumber=" + f + ", ").orElse("") +
            optionalResultStatus().map(f -> "resultStatus=" + f + ", ").orElse("") +
            optionalInventoryMethod().map(f -> "inventoryMethod=" + f + ", ").orElse("") +
            optionalExpectedDepartment().map(f -> "expectedDepartment=" + f + ", ").orElse("") +
            optionalActualDepartment().map(f -> "actualDepartment=" + f + ", ").orElse("") +
            optionalExpectedLocation().map(f -> "expectedLocation=" + f + ", ").orElse("") +
            optionalActualLocation().map(f -> "actualLocation=" + f + ", ").orElse("") +
            optionalExpectedRoom().map(f -> "expectedRoom=" + f + ", ").orElse("") +
            optionalActualRoom().map(f -> "actualRoom=" + f + ", ").orElse("") +
            optionalExpectedCustodian().map(f -> "expectedCustodian=" + f + ", ").orElse("") +
            optionalActualCustodian().map(f -> "actualCustodian=" + f + ", ").orElse("") +
            optionalExpectedMaterialStatus().map(f -> "expectedMaterialStatus=" + f + ", ").orElse("") +
            optionalObservedMaterialCode().map(f -> "observedMaterialCode=" + f + ", ").orElse("") +
            optionalObservedDescription().map(f -> "observedDescription=" + f + ", ").orElse("") +
            optionalObservedSerialNumber().map(f -> "observedSerialNumber=" + f + ", ").orElse("") +
            optionalObservedCondition().map(f -> "observedCondition=" + f + ", ").orElse("") +
            optionalLocationMatches().map(f -> "locationMatches=" + f + ", ").orElse("") +
            optionalCustodianMatches().map(f -> "custodianMatches=" + f + ", ").orElse("") +
            optionalConditionMatches().map(f -> "conditionMatches=" + f + ", ").orElse("") +
            optionalTagVerified().map(f -> "tagVerified=" + f + ", ").orElse("") +
            optionalCountedAt().map(f -> "countedAt=" + f + ", ").orElse("") +
            optionalNotes().map(f -> "notes=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMaterialInventoryCountId().map(f -> "materialInventoryCountId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalCountedById().map(f -> "countedById=" + f + ", ").orElse("") +
            optionalConfirmedById().map(f -> "confirmedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
