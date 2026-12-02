package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarDcArrayRealtimeData} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarDcArrayRealtimeDataDTO implements Serializable {

    private Long id;

    @NotNull
    private ZonedDateTime sampledAt;

    private BigDecimal voltageV;

    private BigDecimal currentA;

    private BigDecimal powerKw;

    private BigDecimal normalizedOutputPct;

    private String alarmCode;

    @NotNull
    private SolarDcArrayDTO dcArray;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ZonedDateTime getSampledAt() {
        return sampledAt;
    }

    public void setSampledAt(ZonedDateTime sampledAt) {
        this.sampledAt = sampledAt;
    }

    public BigDecimal getVoltageV() {
        return voltageV;
    }

    public void setVoltageV(BigDecimal voltageV) {
        this.voltageV = voltageV;
    }

    public BigDecimal getCurrentA() {
        return currentA;
    }

    public void setCurrentA(BigDecimal currentA) {
        this.currentA = currentA;
    }

    public BigDecimal getPowerKw() {
        return powerKw;
    }

    public void setPowerKw(BigDecimal powerKw) {
        this.powerKw = powerKw;
    }

    public BigDecimal getNormalizedOutputPct() {
        return normalizedOutputPct;
    }

    public void setNormalizedOutputPct(BigDecimal normalizedOutputPct) {
        this.normalizedOutputPct = normalizedOutputPct;
    }

    public String getAlarmCode() {
        return alarmCode;
    }

    public void setAlarmCode(String alarmCode) {
        this.alarmCode = alarmCode;
    }

    public SolarDcArrayDTO getDcArray() {
        return dcArray;
    }

    public void setDcArray(SolarDcArrayDTO dcArray) {
        this.dcArray = dcArray;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarDcArrayRealtimeDataDTO)) {
            return false;
        }

        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = (SolarDcArrayRealtimeDataDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarDcArrayRealtimeDataDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarDcArrayRealtimeDataDTO{" +
            "id=" + getId() +
            ", sampledAt='" + getSampledAt() + "'" +
            ", voltageV=" + getVoltageV() +
            ", currentA=" + getCurrentA() +
            ", powerKw=" + getPowerKw() +
            ", normalizedOutputPct=" + getNormalizedOutputPct() +
            ", alarmCode='" + getAlarmCode() + "'" +
            ", dcArray=" + getDcArray() +
            "}";
    }
}
