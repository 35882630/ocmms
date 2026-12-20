package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.InspectionMethod;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.InspectionStandardItem} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InspectionStandardItemDTO implements Serializable {

    private Long id;

    @NotNull
    private String itemCode;

    @NotNull
    private String itemName;

    private String inspectionPoint;

    @NotNull
    private InspectionMethod inspectionMethod;

    @Lob
    private String acceptanceCriteria;

    private String unit;

    private BigDecimal lowerLimit;

    private BigDecimal upperLimit;

    @NotNull
    private Integer sequenceNumber;

    @NotNull
    private Boolean mandatory;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private InspectionStandardDTO standard;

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

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getInspectionPoint() {
        return inspectionPoint;
    }

    public void setInspectionPoint(String inspectionPoint) {
        this.inspectionPoint = inspectionPoint;
    }

    public InspectionMethod getInspectionMethod() {
        return inspectionMethod;
    }

    public void setInspectionMethod(InspectionMethod inspectionMethod) {
        this.inspectionMethod = inspectionMethod;
    }

    public String getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getLowerLimit() {
        return lowerLimit;
    }

    public void setLowerLimit(BigDecimal lowerLimit) {
        this.lowerLimit = lowerLimit;
    }

    public BigDecimal getUpperLimit() {
        return upperLimit;
    }

    public void setUpperLimit(BigDecimal upperLimit) {
        this.upperLimit = upperLimit;
    }

    public Integer getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public Boolean getMandatory() {
        return mandatory;
    }

    public void setMandatory(Boolean mandatory) {
        this.mandatory = mandatory;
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

    public InspectionStandardDTO getStandard() {
        return standard;
    }

    public void setStandard(InspectionStandardDTO standard) {
        this.standard = standard;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InspectionStandardItemDTO)) {
            return false;
        }

        InspectionStandardItemDTO inspectionStandardItemDTO = (InspectionStandardItemDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, inspectionStandardItemDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InspectionStandardItemDTO{" +
            "id=" + getId() +
            ", itemCode='" + getItemCode() + "'" +
            ", itemName='" + getItemName() + "'" +
            ", inspectionPoint='" + getInspectionPoint() + "'" +
            ", inspectionMethod='" + getInspectionMethod() + "'" +
            ", acceptanceCriteria='" + getAcceptanceCriteria() + "'" +
            ", unit='" + getUnit() + "'" +
            ", lowerLimit=" + getLowerLimit() +
            ", upperLimit=" + getUpperLimit() +
            ", sequenceNumber=" + getSequenceNumber() +
            ", mandatory='" + getMandatory() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", standard=" + getStandard() +
            "}";
    }
}
