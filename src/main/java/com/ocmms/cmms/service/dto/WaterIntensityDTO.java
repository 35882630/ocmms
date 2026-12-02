package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WaterIntensity} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WaterIntensityDTO implements Serializable {

    private Long id;

    private BigDecimal resultValue;

    private ZonedDateTime dataRecordTime;

    private String memo;

    private ZonedDateTime periodStart;

    private ZonedDateTime periodEnd;

    private BigDecimal consumptionM3;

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

    public BigDecimal getResultValue() {
        return resultValue;
    }

    public void setResultValue(BigDecimal resultValue) {
        this.resultValue = resultValue;
    }

    public ZonedDateTime getDataRecordTime() {
        return dataRecordTime;
    }

    public void setDataRecordTime(ZonedDateTime dataRecordTime) {
        this.dataRecordTime = dataRecordTime;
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

    public BigDecimal getConsumptionM3() {
        return consumptionM3;
    }

    public void setConsumptionM3(BigDecimal consumptionM3) {
        this.consumptionM3 = consumptionM3;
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
        if (!(o instanceof WaterIntensityDTO)) {
            return false;
        }

        WaterIntensityDTO waterIntensityDTO = (WaterIntensityDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, waterIntensityDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WaterIntensityDTO{" +
            "id=" + getId() +
            ", resultValue=" + getResultValue() +
            ", dataRecordTime='" + getDataRecordTime() + "'" +
            ", memo='" + getMemo() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", consumptionM3=" + getConsumptionM3() +
            ", productionQuantity=" + getProductionQuantity() +
            ", plantSection=" + getPlantSection() +
            ", uom=" + getUom() +
            ", dashboardSubTopic=" + getDashboardSubTopic() +
            "}";
    }
}
