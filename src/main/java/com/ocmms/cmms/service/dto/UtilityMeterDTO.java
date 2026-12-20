package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MeterReadingMode;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.UtilityMeter} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UtilityMeterDTO implements Serializable {

    private Long id;

    @NotNull
    private String meterCode;

    @NotNull
    private String name;

    @NotNull
    private UtilityType utilityType;

    private String serialNumber;

    @NotNull
    private MeterReadingMode readingMode;

    @NotNull
    private BigDecimal multiplier;

    private LocalDate installationDate;

    @NotNull
    private Boolean active;

    private ZonedDateTime lastReadingAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private UnitOfMeasureDTO unit;

    private PlantSectionDTO plantSection;

    private FunctionalLocationDTO functionalLocation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMeterCode() {
        return meterCode;
    }

    public void setMeterCode(String meterCode) {
        this.meterCode = meterCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UtilityType getUtilityType() {
        return utilityType;
    }

    public void setUtilityType(UtilityType utilityType) {
        this.utilityType = utilityType;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public MeterReadingMode getReadingMode() {
        return readingMode;
    }

    public void setReadingMode(MeterReadingMode readingMode) {
        this.readingMode = readingMode;
    }

    public BigDecimal getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(BigDecimal multiplier) {
        this.multiplier = multiplier;
    }

    public LocalDate getInstallationDate() {
        return installationDate;
    }

    public void setInstallationDate(LocalDate installationDate) {
        this.installationDate = installationDate;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public ZonedDateTime getLastReadingAt() {
        return lastReadingAt;
    }

    public void setLastReadingAt(ZonedDateTime lastReadingAt) {
        this.lastReadingAt = lastReadingAt;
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

    public UnitOfMeasureDTO getUnit() {
        return unit;
    }

    public void setUnit(UnitOfMeasureDTO unit) {
        this.unit = unit;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    public FunctionalLocationDTO getFunctionalLocation() {
        return functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocationDTO functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UtilityMeterDTO)) {
            return false;
        }

        UtilityMeterDTO utilityMeterDTO = (UtilityMeterDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, utilityMeterDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UtilityMeterDTO{" +
            "id=" + getId() +
            ", meterCode='" + getMeterCode() + "'" +
            ", name='" + getName() + "'" +
            ", utilityType='" + getUtilityType() + "'" +
            ", serialNumber='" + getSerialNumber() + "'" +
            ", readingMode='" + getReadingMode() + "'" +
            ", multiplier=" + getMultiplier() +
            ", installationDate='" + getInstallationDate() + "'" +
            ", active='" + getActive() + "'" +
            ", lastReadingAt='" + getLastReadingAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", unit=" + getUnit() +
            ", plantSection=" + getPlantSection() +
            ", functionalLocation=" + getFunctionalLocation() +
            "}";
    }
}
