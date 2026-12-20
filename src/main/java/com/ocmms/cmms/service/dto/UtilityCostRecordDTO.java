package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.UtilityCostType;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.UtilityCostRecord} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UtilityCostRecordDTO implements Serializable {

    private Long id;

    @NotNull
    private String costRecordCode;

    @NotNull
    private UtilityType utilityType;

    @NotNull
    private UtilityCostType costType;

    @NotNull
    private ZonedDateTime periodStart;

    @NotNull
    private ZonedDateTime periodEnd;

    private BigDecimal usageQuantity;

    private BigDecimal unitPrice;

    private BigDecimal fixedCharge;

    private BigDecimal taxAmount;

    @NotNull
    private BigDecimal totalAmount;

    private String invoiceNumber;

    @NotNull
    private ZonedDateTime recordedAt;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private UtilityMeterDTO meter;

    @NotNull
    private CurrencyDTO currency;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCostRecordCode() {
        return costRecordCode;
    }

    public void setCostRecordCode(String costRecordCode) {
        this.costRecordCode = costRecordCode;
    }

    public UtilityType getUtilityType() {
        return utilityType;
    }

    public void setUtilityType(UtilityType utilityType) {
        this.utilityType = utilityType;
    }

    public UtilityCostType getCostType() {
        return costType;
    }

    public void setCostType(UtilityCostType costType) {
        this.costType = costType;
    }

    public ZonedDateTime getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getUsageQuantity() {
        return usageQuantity;
    }

    public void setUsageQuantity(BigDecimal usageQuantity) {
        this.usageQuantity = usageQuantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getFixedCharge() {
        return fixedCharge;
    }

    public void setFixedCharge(BigDecimal fixedCharge) {
        this.fixedCharge = fixedCharge;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public ZonedDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public UtilityMeterDTO getMeter() {
        return meter;
    }

    public void setMeter(UtilityMeterDTO meter) {
        this.meter = meter;
    }

    public CurrencyDTO getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyDTO currency) {
        this.currency = currency;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UtilityCostRecordDTO)) {
            return false;
        }

        UtilityCostRecordDTO utilityCostRecordDTO = (UtilityCostRecordDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, utilityCostRecordDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UtilityCostRecordDTO{" +
            "id=" + getId() +
            ", costRecordCode='" + getCostRecordCode() + "'" +
            ", utilityType='" + getUtilityType() + "'" +
            ", costType='" + getCostType() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", usageQuantity=" + getUsageQuantity() +
            ", unitPrice=" + getUnitPrice() +
            ", fixedCharge=" + getFixedCharge() +
            ", taxAmount=" + getTaxAmount() +
            ", totalAmount=" + getTotalAmount() +
            ", invoiceNumber='" + getInvoiceNumber() + "'" +
            ", recordedAt='" + getRecordedAt() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", meter=" + getMeter() +
            ", currency=" + getCurrency() +
            "}";
    }
}
