package com.ocmms.cmms.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.OverhaulStandardStep} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OverhaulStandardStepDTO implements Serializable {

    private Long id;

    @NotNull
    private String stepCode;

    @NotNull
    private Integer sequenceNumber;

    @NotNull
    private String name;

    @Lob
    private String description;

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
    private OverhaulStandardDTO standard;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStepCode() {
        return stepCode;
    }

    public void setStepCode(String stepCode) {
        this.stepCode = stepCode;
    }

    public Integer getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public OverhaulStandardDTO getStandard() {
        return standard;
    }

    public void setStandard(OverhaulStandardDTO standard) {
        this.standard = standard;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OverhaulStandardStepDTO)) {
            return false;
        }

        OverhaulStandardStepDTO overhaulStandardStepDTO = (OverhaulStandardStepDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, overhaulStandardStepDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OverhaulStandardStepDTO{" +
            "id=" + getId() +
            ", stepCode='" + getStepCode() + "'" +
            ", sequenceNumber=" + getSequenceNumber() +
            ", name='" + getName() + "'" +
            ", description='" + getDescription() + "'" +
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
