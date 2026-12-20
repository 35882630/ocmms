package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ExcavationPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ExcavationPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private BigDecimal depthMeters;

    @NotNull
    private String soilType;

    @NotNull
    private Boolean undergroundUtilitiesLocated;

    @NotNull
    private Boolean shoringRequired;

    @NotNull
    private Boolean shoringInstalled;

    @NotNull
    private Boolean barricadesInstalled;

    @NotNull
    private Boolean permitToDigObtained;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkPermitDTO workPermit;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getDepthMeters() {
        return depthMeters;
    }

    public void setDepthMeters(BigDecimal depthMeters) {
        this.depthMeters = depthMeters;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public Boolean getUndergroundUtilitiesLocated() {
        return undergroundUtilitiesLocated;
    }

    public void setUndergroundUtilitiesLocated(Boolean undergroundUtilitiesLocated) {
        this.undergroundUtilitiesLocated = undergroundUtilitiesLocated;
    }

    public Boolean getShoringRequired() {
        return shoringRequired;
    }

    public void setShoringRequired(Boolean shoringRequired) {
        this.shoringRequired = shoringRequired;
    }

    public Boolean getShoringInstalled() {
        return shoringInstalled;
    }

    public void setShoringInstalled(Boolean shoringInstalled) {
        this.shoringInstalled = shoringInstalled;
    }

    public Boolean getBarricadesInstalled() {
        return barricadesInstalled;
    }

    public void setBarricadesInstalled(Boolean barricadesInstalled) {
        this.barricadesInstalled = barricadesInstalled;
    }

    public Boolean getPermitToDigObtained() {
        return permitToDigObtained;
    }

    public void setPermitToDigObtained(Boolean permitToDigObtained) {
        this.permitToDigObtained = permitToDigObtained;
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

    public WorkPermitDTO getWorkPermit() {
        return workPermit;
    }

    public void setWorkPermit(WorkPermitDTO workPermit) {
        this.workPermit = workPermit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ExcavationPermitDTO)) {
            return false;
        }

        ExcavationPermitDTO excavationPermitDTO = (ExcavationPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, excavationPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ExcavationPermitDTO{" +
            "id=" + getId() +
            ", depthMeters=" + getDepthMeters() +
            ", soilType='" + getSoilType() + "'" +
            ", undergroundUtilitiesLocated='" + getUndergroundUtilitiesLocated() + "'" +
            ", shoringRequired='" + getShoringRequired() + "'" +
            ", shoringInstalled='" + getShoringInstalled() + "'" +
            ", barricadesInstalled='" + getBarricadesInstalled() + "'" +
            ", permitToDigObtained='" + getPermitToDigObtained() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
