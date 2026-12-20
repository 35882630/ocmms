package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.LotoGeneralInformation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoGeneralInformationDTO implements Serializable {

    private Long id;

    private String logoUrl;

    private String preparation;

    private String restorationEnergySource;

    private String safetyReminder;

    private String shutdown;

    private String title;

    private String execution;

    private String pointReminder;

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

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getPreparation() {
        return preparation;
    }

    public void setPreparation(String preparation) {
        this.preparation = preparation;
    }

    public String getRestorationEnergySource() {
        return restorationEnergySource;
    }

    public void setRestorationEnergySource(String restorationEnergySource) {
        this.restorationEnergySource = restorationEnergySource;
    }

    public String getSafetyReminder() {
        return safetyReminder;
    }

    public void setSafetyReminder(String safetyReminder) {
        this.safetyReminder = safetyReminder;
    }

    public String getShutdown() {
        return shutdown;
    }

    public void setShutdown(String shutdown) {
        this.shutdown = shutdown;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getExecution() {
        return execution;
    }

    public void setExecution(String execution) {
        this.execution = execution;
    }

    public String getPointReminder() {
        return pointReminder;
    }

    public void setPointReminder(String pointReminder) {
        this.pointReminder = pointReminder;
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
        if (!(o instanceof LotoGeneralInformationDTO)) {
            return false;
        }

        LotoGeneralInformationDTO lotoGeneralInformationDTO = (LotoGeneralInformationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lotoGeneralInformationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoGeneralInformationDTO{" +
            "id=" + getId() +
            ", logoUrl='" + getLogoUrl() + "'" +
            ", preparation='" + getPreparation() + "'" +
            ", restorationEnergySource='" + getRestorationEnergySource() + "'" +
            ", safetyReminder='" + getSafetyReminder() + "'" +
            ", shutdown='" + getShutdown() + "'" +
            ", title='" + getTitle() + "'" +
            ", execution='" + getExecution() + "'" +
            ", pointReminder='" + getPointReminder() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
