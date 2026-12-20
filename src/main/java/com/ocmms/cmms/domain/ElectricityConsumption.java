package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ConsumptionRecordQuality;
import com.ocmms.cmms.domain.enumeration.ElectricityType;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ElectricityConsumption.
 */
@Entity
@Table(name = "electricity_consumption")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ElectricityConsumption extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "data_record_time")
    private ZonedDateTime dataRecordTime;

    @Column(name = "result_value", precision = 21, scale = 2)
    private BigDecimal resultValue;

    @Column(name = "memo")
    private String memo;

    @Enumerated(EnumType.STRING)
    @Column(name = "electricity_type")
    private ElectricityType electricityType;

    @Column(name = "period_start")
    private ZonedDateTime periodStart;

    @Column(name = "period_end")
    private ZonedDateTime periodEnd;

    @Column(name = "previous_reading", precision = 21, scale = 2)
    private BigDecimal previousReading;

    @Column(name = "current_reading", precision = 21, scale = 2)
    private BigDecimal currentReading;

    @Column(name = "consumption_kwh", precision = 21, scale = 2)
    private BigDecimal consumptionKwh;

    @Enumerated(EnumType.STRING)
    @Column(name = "record_quality")
    private ConsumptionRecordQuality recordQuality;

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
    @JsonIgnoreProperties(value = { "unit", "plantSection", "functionalLocation" }, allowSetters = true)
    private UtilityMeter meter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(fetch = FetchType.LAZY)
    private UnitOfMeasure uom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dashboardTopic", "owner", "otTagName" }, allowSetters = true)
    private DashboardSubTopic dashboardSubTopic;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ElectricityConsumption id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return this.dataRecordTime;
    }

    public ElectricityConsumption dataRecordTime(ZonedDateTime dataRecordTime) {
        this.setDataRecordTime(dataRecordTime);
        return this;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public BigDecimal getResultValue() {
        return this.resultValue;
    }

    public ElectricityConsumption resultValue(BigDecimal resultValue) {
        this.setResultValue(resultValue);
        return this;
    }

    public void setResultValue(BigDecimal resultValue) {
        this.resultValue = resultValue;
    }

    public String getMemo() {
        return this.memo;
    }

    public ElectricityConsumption memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public ElectricityType getElectricityType() {
        return this.electricityType;
    }

    public ElectricityConsumption electricityType(ElectricityType electricityType) {
        this.setElectricityType(electricityType);
        return this;
    }

    public void setElectricityType(ElectricityType electricityType) {
        this.electricityType = electricityType;
    }

    public ZonedDateTime getPeriodStart() {
        return this.periodStart;
    }

    public ElectricityConsumption periodStart(ZonedDateTime periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return this.periodEnd;
    }

    public ElectricityConsumption periodEnd(ZonedDateTime periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getPreviousReading() {
        return this.previousReading;
    }

    public ElectricityConsumption previousReading(BigDecimal previousReading) {
        this.setPreviousReading(previousReading);
        return this;
    }

    public void setPreviousReading(BigDecimal previousReading) {
        this.previousReading = previousReading;
    }

    public BigDecimal getCurrentReading() {
        return this.currentReading;
    }

    public ElectricityConsumption currentReading(BigDecimal currentReading) {
        this.setCurrentReading(currentReading);
        return this;
    }

    public void setCurrentReading(BigDecimal currentReading) {
        this.currentReading = currentReading;
    }

    public BigDecimal getConsumptionKwh() {
        return this.consumptionKwh;
    }

    public ElectricityConsumption consumptionKwh(BigDecimal consumptionKwh) {
        this.setConsumptionKwh(consumptionKwh);
        return this;
    }

    public void setConsumptionKwh(BigDecimal consumptionKwh) {
        this.consumptionKwh = consumptionKwh;
    }

    public ConsumptionRecordQuality getRecordQuality() {
        return this.recordQuality;
    }

    public ElectricityConsumption recordQuality(ConsumptionRecordQuality recordQuality) {
        this.setRecordQuality(recordQuality);
        return this;
    }

    public void setRecordQuality(ConsumptionRecordQuality recordQuality) {
        this.recordQuality = recordQuality;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ElectricityConsumption createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ElectricityConsumption createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ElectricityConsumption lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ElectricityConsumption lastModifiedDate(Instant lastModifiedDate) {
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

    public ElectricityConsumption setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public UtilityMeter getMeter() {
        return this.meter;
    }

    public void setMeter(UtilityMeter utilityMeter) {
        this.meter = utilityMeter;
    }

    public ElectricityConsumption meter(UtilityMeter utilityMeter) {
        this.setMeter(utilityMeter);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public ElectricityConsumption plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public UnitOfMeasure getUom() {
        return this.uom;
    }

    public void setUom(UnitOfMeasure unitOfMeasure) {
        this.uom = unitOfMeasure;
    }

    public ElectricityConsumption uom(UnitOfMeasure unitOfMeasure) {
        this.setUom(unitOfMeasure);
        return this;
    }

    public DashboardSubTopic getDashboardSubTopic() {
        return this.dashboardSubTopic;
    }

    public void setDashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        this.dashboardSubTopic = dashboardSubTopic;
    }

    public ElectricityConsumption dashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        this.setDashboardSubTopic(dashboardSubTopic);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ElectricityConsumption)) {
            return false;
        }
        return getId() != null && getId().equals(((ElectricityConsumption) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ElectricityConsumption{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", resultValue=" + getResultValue() +
            ", memo='" + getMemo() + "'" +
            ", electricityType='" + getElectricityType() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", previousReading=" + getPreviousReading() +
            ", currentReading=" + getCurrentReading() +
            ", consumptionKwh=" + getConsumptionKwh() +
            ", recordQuality='" + getRecordQuality() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
