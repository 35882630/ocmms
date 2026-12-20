package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
 * A ElectricityIntensity.
 */
@Entity
@Table(name = "electricity_intensity")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ElectricityIntensity extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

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

    @Column(name = "period_start")
    private ZonedDateTime periodStart;

    @Column(name = "period_end")
    private ZonedDateTime periodEnd;

    @Column(name = "consumption_kwh", precision = 21, scale = 2)
    private BigDecimal consumptionKwh;

    @Column(name = "production_quantity", precision = 21, scale = 2)
    private BigDecimal productionQuantity;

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

    public ElectricityIntensity id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return this.dataRecordTime;
    }

    public ElectricityIntensity dataRecordTime(ZonedDateTime dataRecordTime) {
        this.setDataRecordTime(dataRecordTime);
        return this;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public BigDecimal getResultValue() {
        return this.resultValue;
    }

    public ElectricityIntensity resultValue(BigDecimal resultValue) {
        this.setResultValue(resultValue);
        return this;
    }

    public void setResultValue(BigDecimal resultValue) {
        this.resultValue = resultValue;
    }

    public String getMemo() {
        return this.memo;
    }

    public ElectricityIntensity memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public ZonedDateTime getPeriodStart() {
        return this.periodStart;
    }

    public ElectricityIntensity periodStart(ZonedDateTime periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(ZonedDateTime periodStart) {
        this.periodStart = periodStart;
    }

    public ZonedDateTime getPeriodEnd() {
        return this.periodEnd;
    }

    public ElectricityIntensity periodEnd(ZonedDateTime periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(ZonedDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getConsumptionKwh() {
        return this.consumptionKwh;
    }

    public ElectricityIntensity consumptionKwh(BigDecimal consumptionKwh) {
        this.setConsumptionKwh(consumptionKwh);
        return this;
    }

    public void setConsumptionKwh(BigDecimal consumptionKwh) {
        this.consumptionKwh = consumptionKwh;
    }

    public BigDecimal getProductionQuantity() {
        return this.productionQuantity;
    }

    public ElectricityIntensity productionQuantity(BigDecimal productionQuantity) {
        this.setProductionQuantity(productionQuantity);
        return this;
    }

    public void setProductionQuantity(BigDecimal productionQuantity) {
        this.productionQuantity = productionQuantity;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ElectricityIntensity createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ElectricityIntensity createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ElectricityIntensity lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ElectricityIntensity lastModifiedDate(Instant lastModifiedDate) {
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

    public ElectricityIntensity setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public ElectricityIntensity plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public UnitOfMeasure getUom() {
        return this.uom;
    }

    public void setUom(UnitOfMeasure unitOfMeasure) {
        this.uom = unitOfMeasure;
    }

    public ElectricityIntensity uom(UnitOfMeasure unitOfMeasure) {
        this.setUom(unitOfMeasure);
        return this;
    }

    public DashboardSubTopic getDashboardSubTopic() {
        return this.dashboardSubTopic;
    }

    public void setDashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        this.dashboardSubTopic = dashboardSubTopic;
    }

    public ElectricityIntensity dashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        this.setDashboardSubTopic(dashboardSubTopic);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ElectricityIntensity)) {
            return false;
        }
        return getId() != null && getId().equals(((ElectricityIntensity) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ElectricityIntensity{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", resultValue=" + getResultValue() +
            ", memo='" + getMemo() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", consumptionKwh=" + getConsumptionKwh() +
            ", productionQuantity=" + getProductionQuantity() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
