package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarPanelModel} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarPanelModelDTO implements Serializable {

    private Long id;

    @NotNull
    private String modelCode;

    private String manufacturer;

    @NotNull
    private String model;

    @NotNull
    private BigDecimal ratedPowerW;

    private BigDecimal moduleEfficiencyPct;

    private BigDecimal openCircuitVoltageV;

    private BigDecimal shortCircuitCurrentA;

    private BigDecimal maxPowerVoltageV;

    private BigDecimal maxPowerCurrentA;

    private BigDecimal powerTemperatureCoefficientPctPerC;

    private Integer warrantyYears;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getRatedPowerW() {
        return ratedPowerW;
    }

    public void setRatedPowerW(BigDecimal ratedPowerW) {
        this.ratedPowerW = ratedPowerW;
    }

    public BigDecimal getModuleEfficiencyPct() {
        return moduleEfficiencyPct;
    }

    public void setModuleEfficiencyPct(BigDecimal moduleEfficiencyPct) {
        this.moduleEfficiencyPct = moduleEfficiencyPct;
    }

    public BigDecimal getOpenCircuitVoltageV() {
        return openCircuitVoltageV;
    }

    public void setOpenCircuitVoltageV(BigDecimal openCircuitVoltageV) {
        this.openCircuitVoltageV = openCircuitVoltageV;
    }

    public BigDecimal getShortCircuitCurrentA() {
        return shortCircuitCurrentA;
    }

    public void setShortCircuitCurrentA(BigDecimal shortCircuitCurrentA) {
        this.shortCircuitCurrentA = shortCircuitCurrentA;
    }

    public BigDecimal getMaxPowerVoltageV() {
        return maxPowerVoltageV;
    }

    public void setMaxPowerVoltageV(BigDecimal maxPowerVoltageV) {
        this.maxPowerVoltageV = maxPowerVoltageV;
    }

    public BigDecimal getMaxPowerCurrentA() {
        return maxPowerCurrentA;
    }

    public void setMaxPowerCurrentA(BigDecimal maxPowerCurrentA) {
        this.maxPowerCurrentA = maxPowerCurrentA;
    }

    public BigDecimal getPowerTemperatureCoefficientPctPerC() {
        return powerTemperatureCoefficientPctPerC;
    }

    public void setPowerTemperatureCoefficientPctPerC(BigDecimal powerTemperatureCoefficientPctPerC) {
        this.powerTemperatureCoefficientPctPerC = powerTemperatureCoefficientPctPerC;
    }

    public Integer getWarrantyYears() {
        return warrantyYears;
    }

    public void setWarrantyYears(Integer warrantyYears) {
        this.warrantyYears = warrantyYears;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarPanelModelDTO)) {
            return false;
        }

        SolarPanelModelDTO solarPanelModelDTO = (SolarPanelModelDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarPanelModelDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarPanelModelDTO{" +
            "id=" + getId() +
            ", modelCode='" + getModelCode() + "'" +
            ", manufacturer='" + getManufacturer() + "'" +
            ", model='" + getModel() + "'" +
            ", ratedPowerW=" + getRatedPowerW() +
            ", moduleEfficiencyPct=" + getModuleEfficiencyPct() +
            ", openCircuitVoltageV=" + getOpenCircuitVoltageV() +
            ", shortCircuitCurrentA=" + getShortCircuitCurrentA() +
            ", maxPowerVoltageV=" + getMaxPowerVoltageV() +
            ", maxPowerCurrentA=" + getMaxPowerCurrentA() +
            ", powerTemperatureCoefficientPctPerC=" + getPowerTemperatureCoefficientPctPerC() +
            ", warrantyYears=" + getWarrantyYears() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
