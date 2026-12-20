package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.RadiationType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.RadiationWorkPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RadiationWorkPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private String radiationSource;

    @NotNull
    private RadiationType radiationType;

    @NotNull
    private BigDecimal doseRateMicrosievertPerHour;

    @NotNull
    private Boolean dosimeterRequired;

    @NotNull
    private Boolean dosimeterAvailable;

    @NotNull
    private Boolean radiationSurveyCompleted;

    @NotNull
    private Boolean controlledAreaEstablished;

    @NotNull
    private String radiationSafetyOfficer;

    @NotNull
    private String emergencyPlan;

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

    public String getRadiationSource() {
        return radiationSource;
    }

    public void setRadiationSource(String radiationSource) {
        this.radiationSource = radiationSource;
    }

    public RadiationType getRadiationType() {
        return radiationType;
    }

    public void setRadiationType(RadiationType radiationType) {
        this.radiationType = radiationType;
    }

    public BigDecimal getDoseRateMicrosievertPerHour() {
        return doseRateMicrosievertPerHour;
    }

    public void setDoseRateMicrosievertPerHour(BigDecimal doseRateMicrosievertPerHour) {
        this.doseRateMicrosievertPerHour = doseRateMicrosievertPerHour;
    }

    public Boolean getDosimeterRequired() {
        return dosimeterRequired;
    }

    public void setDosimeterRequired(Boolean dosimeterRequired) {
        this.dosimeterRequired = dosimeterRequired;
    }

    public Boolean getDosimeterAvailable() {
        return dosimeterAvailable;
    }

    public void setDosimeterAvailable(Boolean dosimeterAvailable) {
        this.dosimeterAvailable = dosimeterAvailable;
    }

    public Boolean getRadiationSurveyCompleted() {
        return radiationSurveyCompleted;
    }

    public void setRadiationSurveyCompleted(Boolean radiationSurveyCompleted) {
        this.radiationSurveyCompleted = radiationSurveyCompleted;
    }

    public Boolean getControlledAreaEstablished() {
        return controlledAreaEstablished;
    }

    public void setControlledAreaEstablished(Boolean controlledAreaEstablished) {
        this.controlledAreaEstablished = controlledAreaEstablished;
    }

    public String getRadiationSafetyOfficer() {
        return radiationSafetyOfficer;
    }

    public void setRadiationSafetyOfficer(String radiationSafetyOfficer) {
        this.radiationSafetyOfficer = radiationSafetyOfficer;
    }

    public String getEmergencyPlan() {
        return emergencyPlan;
    }

    public void setEmergencyPlan(String emergencyPlan) {
        this.emergencyPlan = emergencyPlan;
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
        if (!(o instanceof RadiationWorkPermitDTO)) {
            return false;
        }

        RadiationWorkPermitDTO radiationWorkPermitDTO = (RadiationWorkPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, radiationWorkPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RadiationWorkPermitDTO{" +
            "id=" + getId() +
            ", radiationSource='" + getRadiationSource() + "'" +
            ", radiationType='" + getRadiationType() + "'" +
            ", doseRateMicrosievertPerHour=" + getDoseRateMicrosievertPerHour() +
            ", dosimeterRequired='" + getDosimeterRequired() + "'" +
            ", dosimeterAvailable='" + getDosimeterAvailable() + "'" +
            ", radiationSurveyCompleted='" + getRadiationSurveyCompleted() + "'" +
            ", controlledAreaEstablished='" + getControlledAreaEstablished() + "'" +
            ", radiationSafetyOfficer='" + getRadiationSafetyOfficer() + "'" +
            ", emergencyPlan='" + getEmergencyPlan() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            "}";
    }
}
