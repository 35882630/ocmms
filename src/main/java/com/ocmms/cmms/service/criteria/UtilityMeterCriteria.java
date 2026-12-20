package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.MeterReadingMode;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.UtilityMeter} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.UtilityMeterResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /utility-meters?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UtilityMeterCriteria implements Serializable, Criteria {

    /**
     * Class for filtering UtilityType
     */
    public static class UtilityTypeFilter extends Filter<UtilityType> {

        public UtilityTypeFilter() {}

        public UtilityTypeFilter(UtilityTypeFilter filter) {
            super(filter);
        }

        @Override
        public UtilityTypeFilter copy() {
            return new UtilityTypeFilter(this);
        }
    }

    /**
     * Class for filtering MeterReadingMode
     */
    public static class MeterReadingModeFilter extends Filter<MeterReadingMode> {

        public MeterReadingModeFilter() {}

        public MeterReadingModeFilter(MeterReadingModeFilter filter) {
            super(filter);
        }

        @Override
        public MeterReadingModeFilter copy() {
            return new MeterReadingModeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter meterCode;

    private StringFilter name;

    private UtilityTypeFilter utilityType;

    private StringFilter serialNumber;

    private MeterReadingModeFilter readingMode;

    private BigDecimalFilter multiplier;

    private LocalDateFilter installationDate;

    private BooleanFilter active;

    private ZonedDateTimeFilter lastReadingAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter unitId;

    private LongFilter plantSectionId;

    private LongFilter functionalLocationId;

    private Boolean distinct;

    public UtilityMeterCriteria() {}

    public UtilityMeterCriteria(UtilityMeterCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.meterCode = other.optionalMeterCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.utilityType = other.optionalUtilityType().map(UtilityTypeFilter::copy).orElse(null);
        this.serialNumber = other.optionalSerialNumber().map(StringFilter::copy).orElse(null);
        this.readingMode = other.optionalReadingMode().map(MeterReadingModeFilter::copy).orElse(null);
        this.multiplier = other.optionalMultiplier().map(BigDecimalFilter::copy).orElse(null);
        this.installationDate = other.optionalInstallationDate().map(LocalDateFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.lastReadingAt = other.optionalLastReadingAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.unitId = other.optionalUnitId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.functionalLocationId = other.optionalFunctionalLocationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public UtilityMeterCriteria copy() {
        return new UtilityMeterCriteria(this);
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

    public StringFilter getMeterCode() {
        return meterCode;
    }

    public Optional<StringFilter> optionalMeterCode() {
        return Optional.ofNullable(meterCode);
    }

    public StringFilter meterCode() {
        if (meterCode == null) {
            setMeterCode(new StringFilter());
        }
        return meterCode;
    }

    public void setMeterCode(StringFilter meterCode) {
        this.meterCode = meterCode;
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

    public UtilityTypeFilter getUtilityType() {
        return utilityType;
    }

    public Optional<UtilityTypeFilter> optionalUtilityType() {
        return Optional.ofNullable(utilityType);
    }

    public UtilityTypeFilter utilityType() {
        if (utilityType == null) {
            setUtilityType(new UtilityTypeFilter());
        }
        return utilityType;
    }

    public void setUtilityType(UtilityTypeFilter utilityType) {
        this.utilityType = utilityType;
    }

    public StringFilter getSerialNumber() {
        return serialNumber;
    }

    public Optional<StringFilter> optionalSerialNumber() {
        return Optional.ofNullable(serialNumber);
    }

    public StringFilter serialNumber() {
        if (serialNumber == null) {
            setSerialNumber(new StringFilter());
        }
        return serialNumber;
    }

    public void setSerialNumber(StringFilter serialNumber) {
        this.serialNumber = serialNumber;
    }

    public MeterReadingModeFilter getReadingMode() {
        return readingMode;
    }

    public Optional<MeterReadingModeFilter> optionalReadingMode() {
        return Optional.ofNullable(readingMode);
    }

    public MeterReadingModeFilter readingMode() {
        if (readingMode == null) {
            setReadingMode(new MeterReadingModeFilter());
        }
        return readingMode;
    }

    public void setReadingMode(MeterReadingModeFilter readingMode) {
        this.readingMode = readingMode;
    }

    public BigDecimalFilter getMultiplier() {
        return multiplier;
    }

    public Optional<BigDecimalFilter> optionalMultiplier() {
        return Optional.ofNullable(multiplier);
    }

    public BigDecimalFilter multiplier() {
        if (multiplier == null) {
            setMultiplier(new BigDecimalFilter());
        }
        return multiplier;
    }

    public void setMultiplier(BigDecimalFilter multiplier) {
        this.multiplier = multiplier;
    }

    public LocalDateFilter getInstallationDate() {
        return installationDate;
    }

    public Optional<LocalDateFilter> optionalInstallationDate() {
        return Optional.ofNullable(installationDate);
    }

    public LocalDateFilter installationDate() {
        if (installationDate == null) {
            setInstallationDate(new LocalDateFilter());
        }
        return installationDate;
    }

    public void setInstallationDate(LocalDateFilter installationDate) {
        this.installationDate = installationDate;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public Optional<BooleanFilter> optionalActive() {
        return Optional.ofNullable(active);
    }

    public BooleanFilter active() {
        if (active == null) {
            setActive(new BooleanFilter());
        }
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
    }

    public ZonedDateTimeFilter getLastReadingAt() {
        return lastReadingAt;
    }

    public Optional<ZonedDateTimeFilter> optionalLastReadingAt() {
        return Optional.ofNullable(lastReadingAt);
    }

    public ZonedDateTimeFilter lastReadingAt() {
        if (lastReadingAt == null) {
            setLastReadingAt(new ZonedDateTimeFilter());
        }
        return lastReadingAt;
    }

    public void setLastReadingAt(ZonedDateTimeFilter lastReadingAt) {
        this.lastReadingAt = lastReadingAt;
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

    public LongFilter getUnitId() {
        return unitId;
    }

    public Optional<LongFilter> optionalUnitId() {
        return Optional.ofNullable(unitId);
    }

    public LongFilter unitId() {
        if (unitId == null) {
            setUnitId(new LongFilter());
        }
        return unitId;
    }

    public void setUnitId(LongFilter unitId) {
        this.unitId = unitId;
    }

    public LongFilter getPlantSectionId() {
        return plantSectionId;
    }

    public Optional<LongFilter> optionalPlantSectionId() {
        return Optional.ofNullable(plantSectionId);
    }

    public LongFilter plantSectionId() {
        if (plantSectionId == null) {
            setPlantSectionId(new LongFilter());
        }
        return plantSectionId;
    }

    public void setPlantSectionId(LongFilter plantSectionId) {
        this.plantSectionId = plantSectionId;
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
        final UtilityMeterCriteria that = (UtilityMeterCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(meterCode, that.meterCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(utilityType, that.utilityType) &&
            Objects.equals(serialNumber, that.serialNumber) &&
            Objects.equals(readingMode, that.readingMode) &&
            Objects.equals(multiplier, that.multiplier) &&
            Objects.equals(installationDate, that.installationDate) &&
            Objects.equals(active, that.active) &&
            Objects.equals(lastReadingAt, that.lastReadingAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(unitId, that.unitId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(functionalLocationId, that.functionalLocationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            meterCode,
            name,
            utilityType,
            serialNumber,
            readingMode,
            multiplier,
            installationDate,
            active,
            lastReadingAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            unitId,
            plantSectionId,
            functionalLocationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UtilityMeterCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalMeterCode().map(f -> "meterCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalUtilityType().map(f -> "utilityType=" + f + ", ").orElse("") +
            optionalSerialNumber().map(f -> "serialNumber=" + f + ", ").orElse("") +
            optionalReadingMode().map(f -> "readingMode=" + f + ", ").orElse("") +
            optionalMultiplier().map(f -> "multiplier=" + f + ", ").orElse("") +
            optionalInstallationDate().map(f -> "installationDate=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalLastReadingAt().map(f -> "lastReadingAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalUnitId().map(f -> "unitId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalFunctionalLocationId().map(f -> "functionalLocationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
