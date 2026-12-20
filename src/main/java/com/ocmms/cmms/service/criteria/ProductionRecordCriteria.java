package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProductionRecordType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProductionRecord} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProductionRecordResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /production-records?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductionRecordCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProductionRecordType
     */
    public static class ProductionRecordTypeFilter extends Filter<ProductionRecordType> {

        public ProductionRecordTypeFilter() {}

        public ProductionRecordTypeFilter(ProductionRecordTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProductionRecordTypeFilter copy() {
            return new ProductionRecordTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter recordCode;

    private ZonedDateTimeFilter periodStart;

    private ZonedDateTimeFilter periodEnd;

    private ProductionRecordTypeFilter productionType;

    private StringFilter productCode;

    private StringFilter productName;

    private BigDecimalFilter producedQuantity;

    private BigDecimalFilter goodQuantity;

    private BigDecimalFilter scrapQuantity;

    private ZonedDateTimeFilter recordedAt;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter productionShiftScheduleId;

    private LongFilter plantSectionId;

    private LongFilter unitId;

    private LongFilter processOrderId;

    private Boolean distinct;

    public ProductionRecordCriteria() {}

    public ProductionRecordCriteria(ProductionRecordCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.recordCode = other.optionalRecordCode().map(StringFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(ZonedDateTimeFilter::copy).orElse(null);
        this.productionType = other.optionalProductionType().map(ProductionRecordTypeFilter::copy).orElse(null);
        this.productCode = other.optionalProductCode().map(StringFilter::copy).orElse(null);
        this.productName = other.optionalProductName().map(StringFilter::copy).orElse(null);
        this.producedQuantity = other.optionalProducedQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.goodQuantity = other.optionalGoodQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.scrapQuantity = other.optionalScrapQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.recordedAt = other.optionalRecordedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.productionShiftScheduleId = other.optionalProductionShiftScheduleId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.unitId = other.optionalUnitId().map(LongFilter::copy).orElse(null);
        this.processOrderId = other.optionalProcessOrderId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProductionRecordCriteria copy() {
        return new ProductionRecordCriteria(this);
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

    public StringFilter getRecordCode() {
        return recordCode;
    }

    public Optional<StringFilter> optionalRecordCode() {
        return Optional.ofNullable(recordCode);
    }

    public StringFilter recordCode() {
        if (recordCode == null) {
            setRecordCode(new StringFilter());
        }
        return recordCode;
    }

    public void setRecordCode(StringFilter recordCode) {
        this.recordCode = recordCode;
    }

    public ZonedDateTimeFilter getPeriodStart() {
        return periodStart;
    }

    public Optional<ZonedDateTimeFilter> optionalPeriodStart() {
        return Optional.ofNullable(periodStart);
    }

    public ZonedDateTimeFilter periodStart() {
        if (periodStart == null) {
            setPeriodStart(new ZonedDateTimeFilter());
        }
        return periodStart;
    }

    public void setPeriodStart(ZonedDateTimeFilter periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTimeFilter getPeriodEnd() {
        return periodEnd;
    }

    public Optional<ZonedDateTimeFilter> optionalPeriodEnd() {
        return Optional.ofNullable(periodEnd);
    }

    public ZonedDateTimeFilter periodEnd() {
        if (periodEnd == null) {
            setPeriodEnd(new ZonedDateTimeFilter());
        }
        return periodEnd;
    }

    public void setPeriodEnd(ZonedDateTimeFilter periodEnd) {
        this.periodEnd = periodEnd;
    }

    public ProductionRecordTypeFilter getProductionType() {
        return productionType;
    }

    public Optional<ProductionRecordTypeFilter> optionalProductionType() {
        return Optional.ofNullable(productionType);
    }

    public ProductionRecordTypeFilter productionType() {
        if (productionType == null) {
            setProductionType(new ProductionRecordTypeFilter());
        }
        return productionType;
    }

    public void setProductionType(ProductionRecordTypeFilter productionType) {
        this.productionType = productionType;
    }

    public StringFilter getProductCode() {
        return productCode;
    }

    public Optional<StringFilter> optionalProductCode() {
        return Optional.ofNullable(productCode);
    }

    public StringFilter productCode() {
        if (productCode == null) {
            setProductCode(new StringFilter());
        }
        return productCode;
    }

    public void setProductCode(StringFilter productCode) {
        this.productCode = productCode;
    }

    public StringFilter getProductName() {
        return productName;
    }

    public Optional<StringFilter> optionalProductName() {
        return Optional.ofNullable(productName);
    }

    public StringFilter productName() {
        if (productName == null) {
            setProductName(new StringFilter());
        }
        return productName;
    }

    public void setProductName(StringFilter productName) {
        this.productName = productName;
    }

    public BigDecimalFilter getProducedQuantity() {
        return producedQuantity;
    }

    public Optional<BigDecimalFilter> optionalProducedQuantity() {
        return Optional.ofNullable(producedQuantity);
    }

    public BigDecimalFilter producedQuantity() {
        if (producedQuantity == null) {
            setProducedQuantity(new BigDecimalFilter());
        }
        return producedQuantity;
    }

    public void setProducedQuantity(BigDecimalFilter producedQuantity) {
        this.producedQuantity = producedQuantity;
    }

    public BigDecimalFilter getGoodQuantity() {
        return goodQuantity;
    }

    public Optional<BigDecimalFilter> optionalGoodQuantity() {
        return Optional.ofNullable(goodQuantity);
    }

    public BigDecimalFilter goodQuantity() {
        if (goodQuantity == null) {
            setGoodQuantity(new BigDecimalFilter());
        }
        return goodQuantity;
    }

    public void setGoodQuantity(BigDecimalFilter goodQuantity) {
        this.goodQuantity = goodQuantity;
    }

    public BigDecimalFilter getScrapQuantity() {
        return scrapQuantity;
    }

    public Optional<BigDecimalFilter> optionalScrapQuantity() {
        return Optional.ofNullable(scrapQuantity);
    }

    public BigDecimalFilter scrapQuantity() {
        if (scrapQuantity == null) {
            setScrapQuantity(new BigDecimalFilter());
        }
        return scrapQuantity;
    }

    public void setScrapQuantity(BigDecimalFilter scrapQuantity) {
        this.scrapQuantity = scrapQuantity;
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

    public LongFilter getProductionShiftScheduleId() {
        return productionShiftScheduleId;
    }

    public Optional<LongFilter> optionalProductionShiftScheduleId() {
        return Optional.ofNullable(productionShiftScheduleId);
    }

    public LongFilter productionShiftScheduleId() {
        if (productionShiftScheduleId == null) {
            setProductionShiftScheduleId(new LongFilter());
        }
        return productionShiftScheduleId;
    }

    public void setProductionShiftScheduleId(LongFilter productionShiftScheduleId) {
        this.productionShiftScheduleId = productionShiftScheduleId;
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

    public LongFilter getProcessOrderId() {
        return processOrderId;
    }

    public Optional<LongFilter> optionalProcessOrderId() {
        return Optional.ofNullable(processOrderId);
    }

    public LongFilter processOrderId() {
        if (processOrderId == null) {
            setProcessOrderId(new LongFilter());
        }
        return processOrderId;
    }

    public void setProcessOrderId(LongFilter processOrderId) {
        this.processOrderId = processOrderId;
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
        final ProductionRecordCriteria that = (ProductionRecordCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(recordCode, that.recordCode) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(productionType, that.productionType) &&
            Objects.equals(productCode, that.productCode) &&
            Objects.equals(productName, that.productName) &&
            Objects.equals(producedQuantity, that.producedQuantity) &&
            Objects.equals(goodQuantity, that.goodQuantity) &&
            Objects.equals(scrapQuantity, that.scrapQuantity) &&
            Objects.equals(recordedAt, that.recordedAt) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(productionShiftScheduleId, that.productionShiftScheduleId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(unitId, that.unitId) &&
            Objects.equals(processOrderId, that.processOrderId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            recordCode,
            periodStart,
            periodEnd,
            productionType,
            productCode,
            productName,
            producedQuantity,
            goodQuantity,
            scrapQuantity,
            recordedAt,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            productionShiftScheduleId,
            plantSectionId,
            unitId,
            processOrderId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductionRecordCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRecordCode().map(f -> "recordCode=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalProductionType().map(f -> "productionType=" + f + ", ").orElse("") +
            optionalProductCode().map(f -> "productCode=" + f + ", ").orElse("") +
            optionalProductName().map(f -> "productName=" + f + ", ").orElse("") +
            optionalProducedQuantity().map(f -> "producedQuantity=" + f + ", ").orElse("") +
            optionalGoodQuantity().map(f -> "goodQuantity=" + f + ", ").orElse("") +
            optionalScrapQuantity().map(f -> "scrapQuantity=" + f + ", ").orElse("") +
            optionalRecordedAt().map(f -> "recordedAt=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProductionShiftScheduleId().map(f -> "productionShiftScheduleId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalUnitId().map(f -> "unitId=" + f + ", ").orElse("") +
            optionalProcessOrderId().map(f -> "processOrderId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
