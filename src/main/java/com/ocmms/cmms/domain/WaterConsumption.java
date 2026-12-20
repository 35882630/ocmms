package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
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
 * A WaterConsumption.
 */
@Entity
@Table(name = "water_consumption")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WaterConsumption extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "data_record_time", nullable = false)
    private ZonedDateTime dataRecordTime;

    @NotNull
    @Column(name = "period_start", nullable = false)
    private ZonedDateTime periodStart;

    @NotNull
    @Column(name = "period_end", nullable = false)
    private ZonedDateTime periodEnd;

    @Column(name = "previous_reading", precision = 21, scale = 2)
    private BigDecimal previousReading;

    @Column(name = "current_reading", precision = 21, scale = 2)
    private BigDecimal currentReading;

    @NotNull
    @Column(name = "consumption_m_3", precision = 21, scale = 2, nullable = false)
    private BigDecimal consumptionM3;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "record_quality", nullable = false)
    private ConsumptionRecordQuality recordQuality;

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
    private UnitOfMeasure unit;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WaterConsumption id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return this.dataRecordTime;
    }

    public WaterConsumption dataRecordTime(ZonedDateTime dataRecordTime) {
        this.setDataRecordTime(dataRecordTime);
        return this;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public ZonedDateTime getPeriodStart() {
        return this.periodStart;
    }

    public WaterConsumption periodStart(ZonedDateTime periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return this.periodEnd;
    }

    public WaterConsumption periodEnd(ZonedDateTime periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getPreviousReading() {
        return this.previousReading;
    }

    public WaterConsumption previousReading(BigDecimal previousReading) {
        this.setPreviousReading(previousReading);
        return this;
    }

    public void setPreviousReading(BigDecimal previousReading) {
        this.previousReading = previousReading;
    }

    public BigDecimal getCurrentReading() {
        return this.currentReading;
    }

    public WaterConsumption currentReading(BigDecimal currentReading) {
        this.setCurrentReading(currentReading);
        return this;
    }

    public void setCurrentReading(BigDecimal currentReading) {
        this.currentReading = currentReading;
    }

    public BigDecimal getConsumptionM3() {
        return this.consumptionM3;
    }

    public WaterConsumption consumptionM3(BigDecimal consumptionM3) {
        this.setConsumptionM3(consumptionM3);
        return this;
    }

    public void setConsumptionM3(BigDecimal consumptionM3) {
        this.consumptionM3 = consumptionM3;
    }

    public ConsumptionRecordQuality getRecordQuality() {
        return this.recordQuality;
    }

    public WaterConsumption recordQuality(ConsumptionRecordQuality recordQuality) {
        this.setRecordQuality(recordQuality);
        return this;
    }

    public void setRecordQuality(ConsumptionRecordQuality recordQuality) {
        this.recordQuality = recordQuality;
    }

    public String getMemo() {
        return this.memo;
    }

    public WaterConsumption memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public WaterConsumption createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public WaterConsumption createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public WaterConsumption lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public WaterConsumption lastModifiedDate(Instant lastModifiedDate) {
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

    public WaterConsumption setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public UtilityMeter getMeter() {
        return this.meter;
    }

    public void setMeter(UtilityMeter utilityMeter) {
        this.meter = utilityMeter;
    }

    public WaterConsumption meter(UtilityMeter utilityMeter) {
        this.setMeter(utilityMeter);
        return this;
    }

    public UnitOfMeasure getUnit() {
        return this.unit;
    }

    public void setUnit(UnitOfMeasure unitOfMeasure) {
        this.unit = unitOfMeasure;
    }

    public WaterConsumption unit(UnitOfMeasure unitOfMeasure) {
        this.setUnit(unitOfMeasure);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WaterConsumption)) {
            return false;
        }
        return getId() != null && getId().equals(((WaterConsumption) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WaterConsumption{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", previousReading=" + getPreviousReading() +
            ", currentReading=" + getCurrentReading() +
            ", consumptionM3=" + getConsumptionM3() +
            ", recordQuality='" + getRecordQuality() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
