package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SpecialEquipment} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SpecialEquipmentDTO implements Serializable {

    private Long id;

    private LocalDate buildDate;

    private String buildUnitName;

    private String buildUnitUnitCode;

    private String unitName;

    private Integer desUseDate;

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

    public LocalDate getBuildDate() {
        return buildDate;
    }

    public void setBuildDate(LocalDate buildDate) {
        this.buildDate = buildDate;
    }

    public String getBuildUnitName() {
        return buildUnitName;
    }

    public void setBuildUnitName(String buildUnitName) {
        this.buildUnitName = buildUnitName;
    }

    public String getBuildUnitUnitCode() {
        return buildUnitUnitCode;
    }

    public void setBuildUnitUnitCode(String buildUnitUnitCode) {
        this.buildUnitUnitCode = buildUnitUnitCode;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public Integer getDesUseDate() {
        return desUseDate;
    }

    public void setDesUseDate(Integer desUseDate) {
        this.desUseDate = desUseDate;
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
        if (!(o instanceof SpecialEquipmentDTO)) {
            return false;
        }

        SpecialEquipmentDTO specialEquipmentDTO = (SpecialEquipmentDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, specialEquipmentDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SpecialEquipmentDTO{" +
            "id=" + getId() +
            ", buildDate='" + getBuildDate() + "'" +
            ", buildUnitName='" + getBuildUnitName() + "'" +
            ", buildUnitUnitCode='" + getBuildUnitUnitCode() + "'" +
            ", unitName='" + getUnitName() + "'" +
            ", desUseDate=" + getDesUseDate() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
