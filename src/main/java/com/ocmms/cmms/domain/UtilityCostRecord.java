package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.UtilityCostType;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A UtilityCostRecord.
 */
@Entity
@Table(name = "utility_cost_record")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UtilityCostRecord extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "cost_record_code", nullable = false, unique = true)
    private String costRecordCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "utility_type", nullable = false)
    private UtilityType utilityType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "cost_type", nullable = false)
    private UtilityCostType costType;

    @NotNull
    @Column(name = "period_start", nullable = false)
    private ZonedDateTime periodStart;

    @NotNull
    @Column(name = "period_end", nullable = false)
    private ZonedDateTime periodEnd;

    @Column(name = "usage_quantity", precision = 21, scale = 2)
    private BigDecimal usageQuantity;

    @Column(name = "unit_price", precision = 21, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "fixed_charge", precision = 21, scale = 2)
    private BigDecimal fixedCharge;

    @Column(name = "tax_amount", precision = 21, scale = 2)
    private BigDecimal taxAmount;

    @NotNull
    @Column(name = "total_amount", precision = 21, scale = 2, nullable = false)
    private BigDecimal totalAmount;

    @Column(name = "invoice_number")
    private String invoiceNumber;

    @NotNull
    @Column(name = "recorded_at", nullable = false)
    private ZonedDateTime recordedAt;

    @Column(name = "memo")
    private String memo;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "unit", "plantSection", "functionalLocation" }, allowSetters = true)
    private UtilityMeter meter;

    @ManyToOne(optional = false)
    @NotNull
    private Currency currency;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public UtilityCostRecord id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCostRecordCode() {
        return this.costRecordCode;
    }

    public UtilityCostRecord costRecordCode(String costRecordCode) {
        this.setCostRecordCode(costRecordCode);
        return this;
    }

    public void setCostRecordCode(String costRecordCode) {
        this.costRecordCode = costRecordCode;
    }

    public UtilityType getUtilityType() {
        return this.utilityType;
    }

    public UtilityCostRecord utilityType(UtilityType utilityType) {
        this.setUtilityType(utilityType);
        return this;
    }

    public void setUtilityType(UtilityType utilityType) {
        this.utilityType = utilityType;
    }

    public UtilityCostType getCostType() {
        return this.costType;
    }

    public UtilityCostRecord costType(UtilityCostType costType) {
        this.setCostType(costType);
        return this;
    }

    public void setCostType(UtilityCostType costType) {
        this.costType = costType;
    }

    public ZonedDateTime getPeriodStart() {
        return this.periodStart;
    }

    public UtilityCostRecord periodStart(ZonedDateTime periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return this.periodEnd;
    }

    public UtilityCostRecord periodEnd(ZonedDateTime periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getUsageQuantity() {
        return this.usageQuantity;
    }

    public UtilityCostRecord usageQuantity(BigDecimal usageQuantity) {
        this.setUsageQuantity(usageQuantity);
        return this;
    }

    public void setUsageQuantity(BigDecimal usageQuantity) {
        this.usageQuantity = usageQuantity;
    }

    public BigDecimal getUnitPrice() {
        return this.unitPrice;
    }

    public UtilityCostRecord unitPrice(BigDecimal unitPrice) {
        this.setUnitPrice(unitPrice);
        return this;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getFixedCharge() {
        return this.fixedCharge;
    }

    public UtilityCostRecord fixedCharge(BigDecimal fixedCharge) {
        this.setFixedCharge(fixedCharge);
        return this;
    }

    public void setFixedCharge(BigDecimal fixedCharge) {
        this.fixedCharge = fixedCharge;
    }

    public BigDecimal getTaxAmount() {
        return this.taxAmount;
    }

    public UtilityCostRecord taxAmount(BigDecimal taxAmount) {
        this.setTaxAmount(taxAmount);
        return this;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getTotalAmount() {
        return this.totalAmount;
    }

    public UtilityCostRecord totalAmount(BigDecimal totalAmount) {
        this.setTotalAmount(totalAmount);
        return this;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public UtilityCostRecord invoiceNumber(String invoiceNumber) {
        this.setInvoiceNumber(invoiceNumber);
        return this;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public ZonedDateTime getRecordedAt() {
        return this.recordedAt;
    }

    public UtilityCostRecord recordedAt(ZonedDateTime recordedAt) {
        this.setRecordedAt(recordedAt);
        return this;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public String getMemo() {
        return this.memo;
    }

    public UtilityCostRecord memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public UtilityCostRecord createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public UtilityCostRecord createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public UtilityCostRecord lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public UtilityCostRecord lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public UtilityCostRecord setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public UtilityMeter getMeter() {
        return this.meter;
    }

    public void setMeter(UtilityMeter utilityMeter) {
        this.meter = utilityMeter;
    }

    public UtilityCostRecord meter(UtilityMeter utilityMeter) {
        this.setMeter(utilityMeter);
        return this;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public UtilityCostRecord currency(Currency currency) {
        this.setCurrency(currency);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UtilityCostRecord)) {
            return false;
        }
        return getId() != null && getId().equals(((UtilityCostRecord) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UtilityCostRecord{" +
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
            "}";
    }
}
