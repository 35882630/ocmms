package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProductionRecordType;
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
 * A ProductionRecord.
 */
@Entity
@Table(name = "production_record")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductionRecord extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "record_code", nullable = false, unique = true)
    private String recordCode;

    @NotNull
    @Column(name = "period_start", nullable = false)
    private ZonedDateTime periodStart;

    @NotNull
    @Column(name = "period_end", nullable = false)
    private ZonedDateTime periodEnd;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "production_type", nullable = false)
    private ProductionRecordType productionType;

    @Column(name = "product_code")
    private String productCode;

    @Column(name = "product_name")
    private String productName;

    @NotNull
    @Column(name = "produced_quantity", precision = 21, scale = 2, nullable = false)
    private BigDecimal producedQuantity;

    @Column(name = "good_quantity", precision = 21, scale = 2)
    private BigDecimal goodQuantity;

    @Column(name = "scrap_quantity", precision = 21, scale = 2)
    private BigDecimal scrapQuantity;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "workShift", "plantSection", "processOrder" }, allowSetters = true)
    private ProductionShiftSchedule productionShiftSchedule;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(optional = false)
    @NotNull
    private UnitOfMeasure unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "unitOfMeasure", "customer", "productLabelTemplate" }, allowSetters = true)
    private ProcessOrder processOrder;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProductionRecord id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordCode() {
        return this.recordCode;
    }

    public ProductionRecord recordCode(String recordCode) {
        this.setRecordCode(recordCode);
        return this;
    }

    public void setRecordCode(String recordCode) {
        this.recordCode = recordCode;
    }

    public ZonedDateTime getPeriodStart() {
        return this.periodStart;
    }

    public ProductionRecord periodStart(ZonedDateTime periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return this.periodEnd;
    }

    public ProductionRecord periodEnd(ZonedDateTime periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public ProductionRecordType getProductionType() {
        return this.productionType;
    }

    public ProductionRecord productionType(ProductionRecordType productionType) {
        this.setProductionType(productionType);
        return this;
    }

    public void setProductionType(ProductionRecordType productionType) {
        this.productionType = productionType;
    }

    public String getProductCode() {
        return this.productCode;
    }

    public ProductionRecord productCode(String productCode) {
        this.setProductCode(productCode);
        return this;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return this.productName;
    }

    public ProductionRecord productName(String productName) {
        this.setProductName(productName);
        return this;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getProducedQuantity() {
        return this.producedQuantity;
    }

    public ProductionRecord producedQuantity(BigDecimal producedQuantity) {
        this.setProducedQuantity(producedQuantity);
        return this;
    }

    public void setProducedQuantity(BigDecimal producedQuantity) {
        this.producedQuantity = producedQuantity;
    }

    public BigDecimal getGoodQuantity() {
        return this.goodQuantity;
    }

    public ProductionRecord goodQuantity(BigDecimal goodQuantity) {
        this.setGoodQuantity(goodQuantity);
        return this;
    }

    public void setGoodQuantity(BigDecimal goodQuantity) {
        this.goodQuantity = goodQuantity;
    }

    public BigDecimal getScrapQuantity() {
        return this.scrapQuantity;
    }

    public ProductionRecord scrapQuantity(BigDecimal scrapQuantity) {
        this.setScrapQuantity(scrapQuantity);
        return this;
    }

    public void setScrapQuantity(BigDecimal scrapQuantity) {
        this.scrapQuantity = scrapQuantity;
    }

    public ZonedDateTime getRecordedAt() {
        return this.recordedAt;
    }

    public ProductionRecord recordedAt(ZonedDateTime recordedAt) {
        this.setRecordedAt(recordedAt);
        return this;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProductionRecord memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProductionRecord createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProductionRecord createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProductionRecord lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProductionRecord lastModifiedDate(Instant lastModifiedDate) {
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

    public ProductionRecord setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public ProductionShiftSchedule getProductionShiftSchedule() {
        return this.productionShiftSchedule;
    }

    public void setProductionShiftSchedule(ProductionShiftSchedule productionShiftSchedule) {
        this.productionShiftSchedule = productionShiftSchedule;
    }

    public ProductionRecord productionShiftSchedule(ProductionShiftSchedule productionShiftSchedule) {
        this.setProductionShiftSchedule(productionShiftSchedule);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public ProductionRecord plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public UnitOfMeasure getUnit() {
        return this.unit;
    }

    public void setUnit(UnitOfMeasure unitOfMeasure) {
        this.unit = unitOfMeasure;
    }

    public ProductionRecord unit(UnitOfMeasure unitOfMeasure) {
        this.setUnit(unitOfMeasure);
        return this;
    }

    public ProcessOrder getProcessOrder() {
        return this.processOrder;
    }

    public void setProcessOrder(ProcessOrder processOrder) {
        this.processOrder = processOrder;
    }

    public ProductionRecord processOrder(ProcessOrder processOrder) {
        this.setProcessOrder(processOrder);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductionRecord)) {
            return false;
        }
        return getId() != null && getId().equals(((ProductionRecord) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductionRecord{" +
            "id=" + getId() +
            ", recordCode='" + getRecordCode() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", productionType='" + getProductionType() + "'" +
            ", productCode='" + getProductCode() + "'" +
            ", productName='" + getProductName() + "'" +
            ", producedQuantity=" + getProducedQuantity() +
            ", goodQuantity=" + getGoodQuantity() +
            ", scrapQuantity=" + getScrapQuantity() +
            ", recordedAt='" + getRecordedAt() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
