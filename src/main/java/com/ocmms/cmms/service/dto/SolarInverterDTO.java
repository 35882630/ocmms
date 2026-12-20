package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.SolarInverterStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarInverter} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarInverterDTO implements Serializable {

    private Long id;

    @NotNull
    private String inverterCode;

    private String serialNumber;

    private String manufacturer;

    private String model;

    @NotNull
    private BigDecimal ratedAcPowerKw;

    private BigDecimal maxDcInputPowerKw;

    private BigDecimal ratedEfficiencyPct;

    private Integer mpptCount;

    private LocalDate commissionedAt;

    @NotNull
    private SolarInverterStatus status;

    private ZonedDateTime lastCommunicationAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private SolarPowerStationDTO station;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInverterCode() {
        return inverterCode;
    }

    public void setInverterCode(String inverterCode) {
        this.inverterCode = inverterCode;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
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

    public BigDecimal getRatedAcPowerKw() {
        return ratedAcPowerKw;
    }

    public void setRatedAcPowerKw(BigDecimal ratedAcPowerKw) {
        this.ratedAcPowerKw = ratedAcPowerKw;
    }

    public BigDecimal getMaxDcInputPowerKw() {
        return maxDcInputPowerKw;
    }

    public void setMaxDcInputPowerKw(BigDecimal maxDcInputPowerKw) {
        this.maxDcInputPowerKw = maxDcInputPowerKw;
    }

    public BigDecimal getRatedEfficiencyPct() {
        return ratedEfficiencyPct;
    }

    public void setRatedEfficiencyPct(BigDecimal ratedEfficiencyPct) {
        this.ratedEfficiencyPct = ratedEfficiencyPct;
    }

    public Integer getMpptCount() {
        return mpptCount;
    }

    public void setMpptCount(Integer mpptCount) {
        this.mpptCount = mpptCount;
    }

    public LocalDate getCommissionedAt() {
        return commissionedAt;
    }

    public void setCommissionedAt(LocalDate commissionedAt) {
        this.commissionedAt = commissionedAt;
    }

    public SolarInverterStatus getStatus() {
        return status;
    }

    public void setStatus(SolarInverterStatus status) {
        this.status = status;
    }

    public ZonedDateTime getLastCommunicationAt() {
        return lastCommunicationAt;
    }

    public void setLastCommunicationAt(ZonedDateTime lastCommunicationAt) {
        this.lastCommunicationAt = lastCommunicationAt;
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

    public SolarPowerStationDTO getStation() {
        return station;
    }

    public void setStation(SolarPowerStationDTO station) {
        this.station = station;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarInverterDTO)) {
            return false;
        }

        SolarInverterDTO solarInverterDTO = (SolarInverterDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarInverterDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarInverterDTO{" +
            "id=" + getId() +
            ", inverterCode='" + getInverterCode() + "'" +
            ", serialNumber='" + getSerialNumber() + "'" +
            ", manufacturer='" + getManufacturer() + "'" +
            ", model='" + getModel() + "'" +
            ", ratedAcPowerKw=" + getRatedAcPowerKw() +
            ", maxDcInputPowerKw=" + getMaxDcInputPowerKw() +
            ", ratedEfficiencyPct=" + getRatedEfficiencyPct() +
            ", mpptCount=" + getMpptCount() +
            ", commissionedAt='" + getCommissionedAt() + "'" +
            ", status='" + getStatus() + "'" +
            ", lastCommunicationAt='" + getLastCommunicationAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", station=" + getStation() +
            "}";
    }
}
