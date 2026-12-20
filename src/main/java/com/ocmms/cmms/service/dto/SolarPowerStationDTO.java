package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.SolarStationStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarPowerStation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarPowerStationDTO implements Serializable {

    private Long id;

    @NotNull
    private String stationCode;

    @NotNull
    private String name;

    private String location;

    private BigDecimal latitude;

    private BigDecimal longitude;

    @NotNull
    private BigDecimal ratedAcCapacityKw;

    @NotNull
    private BigDecimal installedDcCapacityKw;

    private LocalDate commissionedAt;

    private String timezone;

    @NotNull
    private SolarStationStatus status;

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

    public String getStationCode() {
        return stationCode;
    }

    public void setStationCode(String stationCode) {
        this.stationCode = stationCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getRatedAcCapacityKw() {
        return ratedAcCapacityKw;
    }

    public void setRatedAcCapacityKw(BigDecimal ratedAcCapacityKw) {
        this.ratedAcCapacityKw = ratedAcCapacityKw;
    }

    public BigDecimal getInstalledDcCapacityKw() {
        return installedDcCapacityKw;
    }

    public void setInstalledDcCapacityKw(BigDecimal installedDcCapacityKw) {
        this.installedDcCapacityKw = installedDcCapacityKw;
    }

    public LocalDate getCommissionedAt() {
        return commissionedAt;
    }

    public void setCommissionedAt(LocalDate commissionedAt) {
        this.commissionedAt = commissionedAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public SolarStationStatus getStatus() {
        return status;
    }

    public void setStatus(SolarStationStatus status) {
        this.status = status;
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
        if (!(o instanceof SolarPowerStationDTO)) {
            return false;
        }

        SolarPowerStationDTO solarPowerStationDTO = (SolarPowerStationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarPowerStationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarPowerStationDTO{" +
            "id=" + getId() +
            ", stationCode='" + getStationCode() + "'" +
            ", name='" + getName() + "'" +
            ", location='" + getLocation() + "'" +
            ", latitude=" + getLatitude() +
            ", longitude=" + getLongitude() +
            ", ratedAcCapacityKw=" + getRatedAcCapacityKw() +
            ", installedDcCapacityKw=" + getInstalledDcCapacityKw() +
            ", commissionedAt='" + getCommissionedAt() + "'" +
            ", timezone='" + getTimezone() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
