package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarDcArray} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarDcArrayDTO implements Serializable {

    private Long id;

    @NotNull
    private String arrayCode;

    @NotNull
    private Integer stringCount;

    @NotNull
    private Integer modulesPerString;

    @NotNull
    private BigDecimal ratedDcCapacityKw;

    private BigDecimal azimuthDegrees;

    private BigDecimal tiltDegrees;

    @NotNull
    private LocalDate validFrom;

    private LocalDate validTo;

    @NotNull
    private Boolean active;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private SolarInverterDTO inverter;

    @NotNull
    private SolarPanelModelDTO panelModel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getArrayCode() {
        return arrayCode;
    }

    public void setArrayCode(String arrayCode) {
        this.arrayCode = arrayCode;
    }

    public Integer getStringCount() {
        return stringCount;
    }

    public void setStringCount(Integer stringCount) {
        this.stringCount = stringCount;
    }

    public Integer getModulesPerString() {
        return modulesPerString;
    }

    public void setModulesPerString(Integer modulesPerString) {
        this.modulesPerString = modulesPerString;
    }

    public BigDecimal getRatedDcCapacityKw() {
        return ratedDcCapacityKw;
    }

    public void setRatedDcCapacityKw(BigDecimal ratedDcCapacityKw) {
        this.ratedDcCapacityKw = ratedDcCapacityKw;
    }

    public BigDecimal getAzimuthDegrees() {
        return azimuthDegrees;
    }

    public void setAzimuthDegrees(BigDecimal azimuthDegrees) {
        this.azimuthDegrees = azimuthDegrees;
    }

    public BigDecimal getTiltDegrees() {
        return tiltDegrees;
    }

    public void setTiltDegrees(BigDecimal tiltDegrees) {
        this.tiltDegrees = tiltDegrees;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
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

    public SolarInverterDTO getInverter() {
        return inverter;
    }

    public void setInverter(SolarInverterDTO inverter) {
        this.inverter = inverter;
    }

    public SolarPanelModelDTO getPanelModel() {
        return panelModel;
    }

    public void setPanelModel(SolarPanelModelDTO panelModel) {
        this.panelModel = panelModel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarDcArrayDTO)) {
            return false;
        }

        SolarDcArrayDTO solarDcArrayDTO = (SolarDcArrayDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarDcArrayDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarDcArrayDTO{" +
            "id=" + getId() +
            ", arrayCode='" + getArrayCode() + "'" +
            ", stringCount=" + getStringCount() +
            ", modulesPerString=" + getModulesPerString() +
            ", ratedDcCapacityKw=" + getRatedDcCapacityKw() +
            ", azimuthDegrees=" + getAzimuthDegrees() +
            ", tiltDegrees=" + getTiltDegrees() +
            ", validFrom='" + getValidFrom() + "'" +
            ", validTo='" + getValidTo() + "'" +
            ", active='" + getActive() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", inverter=" + getInverter() +
            ", panelModel=" + getPanelModel() +
            "}";
    }
}
