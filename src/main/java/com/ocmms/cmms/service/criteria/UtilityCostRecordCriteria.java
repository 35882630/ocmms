package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.UtilityCostType;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.UtilityCostRecord} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.UtilityCostRecordResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /utility-cost-records?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UtilityCostRecordCriteria implements Serializable, Criteria {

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
     * Class for filtering UtilityCostType
     */
    public static class UtilityCostTypeFilter extends Filter<UtilityCostType> {

        public UtilityCostTypeFilter() {}

        public UtilityCostTypeFilter(UtilityCostTypeFilter filter) {
            super(filter);
        }

        @Override
        public UtilityCostTypeFilter copy() {
            return new UtilityCostTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter costRecordCode;

    private UtilityTypeFilter utilityType;

    private UtilityCostTypeFilter costType;

    private ZonedDateTimeFilter periodStart;

    private ZonedDateTimeFilter periodEnd;

    private BigDecimalFilter usageQuantity;

    private BigDecimalFilter unitPrice;

    private BigDecimalFilter fixedCharge;

    private BigDecimalFilter taxAmount;

    private BigDecimalFilter totalAmount;

    private StringFilter invoiceNumber;

    private ZonedDateTimeFilter recordedAt;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter meterId;

    private LongFilter currencyId;

    private Boolean distinct;

    public UtilityCostRecordCriteria() {}

    public UtilityCostRecordCriteria(UtilityCostRecordCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.costRecordCode = other.optionalCostRecordCode().map(StringFilter::copy).orElse(null);
        this.utilityType = other.optionalUtilityType().map(UtilityTypeFilter::copy).orElse(null);
        this.costType = other.optionalCostType().map(UtilityCostTypeFilter::copy).orElse(null);
        this.periodStart = other.optionalPeriodStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.periodEnd = other.optionalPeriodEnd().map(ZonedDateTimeFilter::copy).orElse(null);
        this.usageQuantity = other.optionalUsageQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.unitPrice = other.optionalUnitPrice().map(BigDecimalFilter::copy).orElse(null);
        this.fixedCharge = other.optionalFixedCharge().map(BigDecimalFilter::copy).orElse(null);
        this.taxAmount = other.optionalTaxAmount().map(BigDecimalFilter::copy).orElse(null);
        this.totalAmount = other.optionalTotalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.invoiceNumber = other.optionalInvoiceNumber().map(StringFilter::copy).orElse(null);
        this.recordedAt = other.optionalRecordedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.meterId = other.optionalMeterId().map(LongFilter::copy).orElse(null);
        this.currencyId = other.optionalCurrencyId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public UtilityCostRecordCriteria copy() {
        return new UtilityCostRecordCriteria(this);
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

    public StringFilter getCostRecordCode() {
        return costRecordCode;
    }

    public Optional<StringFilter> optionalCostRecordCode() {
        return Optional.ofNullable(costRecordCode);
    }

    public StringFilter costRecordCode() {
        if (costRecordCode == null) {
            setCostRecordCode(new StringFilter());
        }
        return costRecordCode;
    }

    public void setCostRecordCode(StringFilter costRecordCode) {
        this.costRecordCode = costRecordCode;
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

    public UtilityCostTypeFilter getCostType() {
        return costType;
    }

    public Optional<UtilityCostTypeFilter> optionalCostType() {
        return Optional.ofNullable(costType);
    }

    public UtilityCostTypeFilter costType() {
        if (costType == null) {
            setCostType(new UtilityCostTypeFilter());
        }
        return costType;
    }

    public void setCostType(UtilityCostTypeFilter costType) {
        this.costType = costType;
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

    public BigDecimalFilter getUsageQuantity() {
        return usageQuantity;
    }

    public Optional<BigDecimalFilter> optionalUsageQuantity() {
        return Optional.ofNullable(usageQuantity);
    }

    public BigDecimalFilter usageQuantity() {
        if (usageQuantity == null) {
            setUsageQuantity(new BigDecimalFilter());
        }
        return usageQuantity;
    }

    public void setUsageQuantity(BigDecimalFilter usageQuantity) {
        this.usageQuantity = usageQuantity;
    }

    public BigDecimalFilter getUnitPrice() {
        return unitPrice;
    }

    public Optional<BigDecimalFilter> optionalUnitPrice() {
        return Optional.ofNullable(unitPrice);
    }

    public BigDecimalFilter unitPrice() {
        if (unitPrice == null) {
            setUnitPrice(new BigDecimalFilter());
        }
        return unitPrice;
    }

    public void setUnitPrice(BigDecimalFilter unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimalFilter getFixedCharge() {
        return fixedCharge;
    }

    public Optional<BigDecimalFilter> optionalFixedCharge() {
        return Optional.ofNullable(fixedCharge);
    }

    public BigDecimalFilter fixedCharge() {
        if (fixedCharge == null) {
            setFixedCharge(new BigDecimalFilter());
        }
        return fixedCharge;
    }

    public void setFixedCharge(BigDecimalFilter fixedCharge) {
        this.fixedCharge = fixedCharge;
    }

    public BigDecimalFilter getTaxAmount() {
        return taxAmount;
    }

    public Optional<BigDecimalFilter> optionalTaxAmount() {
        return Optional.ofNullable(taxAmount);
    }

    public BigDecimalFilter taxAmount() {
        if (taxAmount == null) {
            setTaxAmount(new BigDecimalFilter());
        }
        return taxAmount;
    }

    public void setTaxAmount(BigDecimalFilter taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimalFilter getTotalAmount() {
        return totalAmount;
    }

    public Optional<BigDecimalFilter> optionalTotalAmount() {
        return Optional.ofNullable(totalAmount);
    }

    public BigDecimalFilter totalAmount() {
        if (totalAmount == null) {
            setTotalAmount(new BigDecimalFilter());
        }
        return totalAmount;
    }

    public void setTotalAmount(BigDecimalFilter totalAmount) {
        this.totalAmount = totalAmount;
    }

    public StringFilter getInvoiceNumber() {
        return invoiceNumber;
    }

    public Optional<StringFilter> optionalInvoiceNumber() {
        return Optional.ofNullable(invoiceNumber);
    }

    public StringFilter invoiceNumber() {
        if (invoiceNumber == null) {
            setInvoiceNumber(new StringFilter());
        }
        return invoiceNumber;
    }

    public void setInvoiceNumber(StringFilter invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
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

    public LongFilter getMeterId() {
        return meterId;
    }

    public Optional<LongFilter> optionalMeterId() {
        return Optional.ofNullable(meterId);
    }

    public LongFilter meterId() {
        if (meterId == null) {
            setMeterId(new LongFilter());
        }
        return meterId;
    }

    public void setMeterId(LongFilter meterId) {
        this.meterId = meterId;
    }

    public LongFilter getCurrencyId() {
        return currencyId;
    }

    public Optional<LongFilter> optionalCurrencyId() {
        return Optional.ofNullable(currencyId);
    }

    public LongFilter currencyId() {
        if (currencyId == null) {
            setCurrencyId(new LongFilter());
        }
        return currencyId;
    }

    public void setCurrencyId(LongFilter currencyId) {
        this.currencyId = currencyId;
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
        final UtilityCostRecordCriteria that = (UtilityCostRecordCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(costRecordCode, that.costRecordCode) &&
            Objects.equals(utilityType, that.utilityType) &&
            Objects.equals(costType, that.costType) &&
            Objects.equals(periodStart, that.periodStart) &&
            Objects.equals(periodEnd, that.periodEnd) &&
            Objects.equals(usageQuantity, that.usageQuantity) &&
            Objects.equals(unitPrice, that.unitPrice) &&
            Objects.equals(fixedCharge, that.fixedCharge) &&
            Objects.equals(taxAmount, that.taxAmount) &&
            Objects.equals(totalAmount, that.totalAmount) &&
            Objects.equals(invoiceNumber, that.invoiceNumber) &&
            Objects.equals(recordedAt, that.recordedAt) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(meterId, that.meterId) &&
            Objects.equals(currencyId, that.currencyId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            costRecordCode,
            utilityType,
            costType,
            periodStart,
            periodEnd,
            usageQuantity,
            unitPrice,
            fixedCharge,
            taxAmount,
            totalAmount,
            invoiceNumber,
            recordedAt,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            meterId,
            currencyId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UtilityCostRecordCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCostRecordCode().map(f -> "costRecordCode=" + f + ", ").orElse("") +
            optionalUtilityType().map(f -> "utilityType=" + f + ", ").orElse("") +
            optionalCostType().map(f -> "costType=" + f + ", ").orElse("") +
            optionalPeriodStart().map(f -> "periodStart=" + f + ", ").orElse("") +
            optionalPeriodEnd().map(f -> "periodEnd=" + f + ", ").orElse("") +
            optionalUsageQuantity().map(f -> "usageQuantity=" + f + ", ").orElse("") +
            optionalUnitPrice().map(f -> "unitPrice=" + f + ", ").orElse("") +
            optionalFixedCharge().map(f -> "fixedCharge=" + f + ", ").orElse("") +
            optionalTaxAmount().map(f -> "taxAmount=" + f + ", ").orElse("") +
            optionalTotalAmount().map(f -> "totalAmount=" + f + ", ").orElse("") +
            optionalInvoiceNumber().map(f -> "invoiceNumber=" + f + ", ").orElse("") +
            optionalRecordedAt().map(f -> "recordedAt=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMeterId().map(f -> "meterId=" + f + ", ").orElse("") +
            optionalCurrencyId().map(f -> "currencyId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
