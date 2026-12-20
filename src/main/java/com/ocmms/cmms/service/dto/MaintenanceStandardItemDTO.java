package com.ocmms.cmms.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaintenanceStandardItem} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceStandardItemDTO implements Serializable {

    private Long id;

    @NotNull
    private String itemCode;

    @NotNull
    private Integer sequenceNumber;

    @NotNull
    private String action;

    @Lob
    private String acceptanceCriteria;

    @NotNull
    private Boolean mandatory;

    private BigDecimal estimatedDurationHours;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private MaintenanceStandardDTO standard;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public Integer getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public Boolean getMandatory() {
        return mandatory;
    }

    public void setMandatory(Boolean mandatory) {
        this.mandatory = mandatory;
    }

    public BigDecimal getEstimatedDurationHours() {
        return estimatedDurationHours;
    }

    public void setEstimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.estimatedDurationHours = estimatedDurationHours;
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

    public MaintenanceStandardDTO getStandard() {
        return standard;
    }

    public void setStandard(MaintenanceStandardDTO standard) {
        this.standard = standard;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceStandardItemDTO)) {
            return false;
        }

        MaintenanceStandardItemDTO maintenanceStandardItemDTO = (MaintenanceStandardItemDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, maintenanceStandardItemDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceStandardItemDTO{" +
            "id=" + getId() +
            ", itemCode='" + getItemCode() + "'" +
            ", sequenceNumber=" + getSequenceNumber() +
            ", action='" + getAction() + "'" +
            ", acceptanceCriteria='" + getAcceptanceCriteria() + "'" +
            ", mandatory='" + getMandatory() + "'" +
            ", estimatedDurationHours=" + getEstimatedDurationHours() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", standard=" + getStandard() +
            "}";
    }
}
