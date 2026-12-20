package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MaintenanceResultStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaintenanceExecutionItem} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceExecutionItemDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer sequenceNumber;

    @NotNull
    private String itemName;

    @Lob
    private String expectedCriteria;

    private BigDecimal measuredValue;

    private String measuredText;

    @Lob
    private String actualResult;

    @NotNull
    private MaintenanceResultStatus resultStatus;

    @Lob
    private String notes;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private MaintenanceExecutionDTO execution;

    private InspectionStandardItemDTO inspectionStandardItem;

    private MaintenanceStandardItemDTO maintenanceStandardItem;

    private OverhaulStandardStepDTO overhaulStandardStep;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getExpectedCriteria() {
        return expectedCriteria;
    }

    public void setExpectedCriteria(String expectedCriteria) {
        this.expectedCriteria = expectedCriteria;
    }

    public BigDecimal getMeasuredValue() {
        return measuredValue;
    }

    public void setMeasuredValue(BigDecimal measuredValue) {
        this.measuredValue = measuredValue;
    }

    public String getMeasuredText() {
        return measuredText;
    }

    public void setMeasuredText(String measuredText) {
        this.measuredText = measuredText;
    }

    public String getActualResult() {
        return actualResult;
    }

    public void setActualResult(String actualResult) {
        this.actualResult = actualResult;
    }

    public MaintenanceResultStatus getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(MaintenanceResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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

    public MaintenanceExecutionDTO getExecution() {
        return execution;
    }

    public void setExecution(MaintenanceExecutionDTO execution) {
        this.execution = execution;
    }

    public InspectionStandardItemDTO getInspectionStandardItem() {
        return inspectionStandardItem;
    }

    public void setInspectionStandardItem(InspectionStandardItemDTO inspectionStandardItem) {
        this.inspectionStandardItem = inspectionStandardItem;
    }

    public MaintenanceStandardItemDTO getMaintenanceStandardItem() {
        return maintenanceStandardItem;
    }

    public void setMaintenanceStandardItem(MaintenanceStandardItemDTO maintenanceStandardItem) {
        this.maintenanceStandardItem = maintenanceStandardItem;
    }

    public OverhaulStandardStepDTO getOverhaulStandardStep() {
        return overhaulStandardStep;
    }

    public void setOverhaulStandardStep(OverhaulStandardStepDTO overhaulStandardStep) {
        this.overhaulStandardStep = overhaulStandardStep;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceExecutionItemDTO)) {
            return false;
        }

        MaintenanceExecutionItemDTO maintenanceExecutionItemDTO = (MaintenanceExecutionItemDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, maintenanceExecutionItemDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceExecutionItemDTO{" +
            "id=" + getId() +
            ", sequenceNumber=" + getSequenceNumber() +
            ", itemName='" + getItemName() + "'" +
            ", expectedCriteria='" + getExpectedCriteria() + "'" +
            ", measuredValue=" + getMeasuredValue() +
            ", measuredText='" + getMeasuredText() + "'" +
            ", actualResult='" + getActualResult() + "'" +
            ", resultStatus='" + getResultStatus() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", execution=" + getExecution() +
            ", inspectionStandardItem=" + getInspectionStandardItem() +
            ", maintenanceStandardItem=" + getMaintenanceStandardItem() +
            ", overhaulStandardStep=" + getOverhaulStandardStep() +
            "}";
    }
}
