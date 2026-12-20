package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProductionRecordType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProductionRecord} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductionRecordDTO implements Serializable {

    private Long id;

    @NotNull
    private String recordCode;

    @NotNull
    private ZonedDateTime periodStart;

    @NotNull
    private ZonedDateTime periodEnd;

    @NotNull
    private ProductionRecordType productionType;

    private String productCode;

    private String productName;

    @NotNull
    private BigDecimal producedQuantity;

    private BigDecimal goodQuantity;

    private BigDecimal scrapQuantity;

    @NotNull
    private ZonedDateTime recordedAt;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private ProductionShiftScheduleDTO productionShiftSchedule;

    @NotNull
    private PlantSectionDTO plantSection;

    @NotNull
    private UnitOfMeasureDTO unit;

    private ProcessOrderDTO processOrder;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordCode() {
        return recordCode;
    }

    public void setRecordCode(String recordCode) {
        this.recordCode = recordCode;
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

    public ProductionRecordType getProductionType() {
        return productionType;
    }

    public void setProductionType(ProductionRecordType productionType) {
        this.productionType = productionType;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getProducedQuantity() {
        return producedQuantity;
    }

    public void setProducedQuantity(BigDecimal producedQuantity) {
        this.producedQuantity = producedQuantity;
    }

    public BigDecimal getGoodQuantity() {
        return goodQuantity;
    }

    public void setGoodQuantity(BigDecimal goodQuantity) {
        this.goodQuantity = goodQuantity;
    }

    public BigDecimal getScrapQuantity() {
        return scrapQuantity;
    }

    public void setScrapQuantity(BigDecimal scrapQuantity) {
        this.scrapQuantity = scrapQuantity;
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

    public ProductionShiftScheduleDTO getProductionShiftSchedule() {
        return productionShiftSchedule;
    }

    public void setProductionShiftSchedule(ProductionShiftScheduleDTO productionShiftSchedule) {
        this.productionShiftSchedule = productionShiftSchedule;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    public UnitOfMeasureDTO getUnit() {
        return unit;
    }

    public void setUnit(UnitOfMeasureDTO unit) {
        this.unit = unit;
    }

    public ProcessOrderDTO getProcessOrder() {
        return processOrder;
    }

    public void setProcessOrder(ProcessOrderDTO processOrder) {
        this.processOrder = processOrder;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductionRecordDTO)) {
            return false;
        }

        ProductionRecordDTO productionRecordDTO = (ProductionRecordDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, productionRecordDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductionRecordDTO{" +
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
            ", productionShiftSchedule=" + getProductionShiftSchedule() +
            ", plantSection=" + getPlantSection() +
            ", unit=" + getUnit() +
            ", processOrder=" + getProcessOrder() +
            "}";
    }
}
