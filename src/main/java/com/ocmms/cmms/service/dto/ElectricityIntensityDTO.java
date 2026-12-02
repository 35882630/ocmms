package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ElectricityIntensity} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ElectricityIntensityDTO implements Serializable {

    private Long id;

    private ZonedDateTime dataRecordTime;

    private BigDecimal resultValue;

    private String memo;

    private ZonedDateTime periodStart;

    private ZonedDateTime periodEnd;

    private BigDecimal consumptionKwh;

    private BigDecimal productionQuantity;

    private PlantSectionDTO plantSection;

    private UnitOfMeasureDTO uom;

    private DashboardSubTopicDTO dashboardSubTopic;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getDataRecordTime() {
        return dataRecordTime;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
    }

    public BigDecimal getResultValue() {
        return resultValue;
    }

    public void setResultValue(BigDecimal resultValue) {
        this.resultValue = resultValue;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public BigDecimal getConsumptionKwh() {
        return consumptionKwh;
    }

    public void setConsumptionKwh(BigDecimal consumptionKwh) {
        this.consumptionKwh = consumptionKwh;
    }

    public BigDecimal getProductionQuantity() {
        return productionQuantity;
    }

    public void setProductionQuantity(BigDecimal productionQuantity) {
        this.productionQuantity = productionQuantity;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    public UnitOfMeasureDTO getUom() {
        return uom;
    }

    public void setUom(UnitOfMeasureDTO uom) {
        this.uom = uom;
    }

    public DashboardSubTopicDTO getDashboardSubTopic() {
        return dashboardSubTopic;
    }

    public void setDashboardSubTopic(DashboardSubTopicDTO dashboardSubTopic) {
        this.dashboardSubTopic = dashboardSubTopic;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ElectricityIntensityDTO)) {
            return false;
        }

        ElectricityIntensityDTO electricityIntensityDTO = (ElectricityIntensityDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, electricityIntensityDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ElectricityIntensityDTO{" +
            "id=" + getId() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", resultValue=" + getResultValue() +
            ", memo='" + getMemo() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", consumptionKwh=" + getConsumptionKwh() +
            ", productionQuantity=" + getProductionQuantity() +
            ", plantSection=" + getPlantSection() +
            ", uom=" + getUom() +
            ", dashboardSubTopic=" + getDashboardSubTopic() +
            "}";
    }
}
