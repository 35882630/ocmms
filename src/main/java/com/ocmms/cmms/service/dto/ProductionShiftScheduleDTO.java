package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ShiftScheduleStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProductionShiftSchedule} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductionShiftScheduleDTO implements Serializable {

    private Long id;

    @NotNull
    private String scheduleCode;

    @NotNull
    private LocalDate workDate;

    @NotNull
    private ZonedDateTime plannedStart;

    @NotNull
    private ZonedDateTime plannedEnd;

    private BigDecimal plannedQuantity;

    @NotNull
    private ShiftScheduleStatus status;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkShiftDTO workShift;

    @NotNull
    private PlantSectionDTO plantSection;

    private ProcessOrderDTO processOrder;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScheduleCode() {
        return scheduleCode;
    }

    public void setScheduleCode(String scheduleCode) {
        this.scheduleCode = scheduleCode;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public ZonedDateTime getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedEnd() {
        return plannedEnd;
    }

    public void setPlannedEnd(ZonedDateTime plannedEnd) {
        this.plannedEnd = plannedEnd;
    }

    public BigDecimal getPlannedQuantity() {
        return plannedQuantity;
    }

    public void setPlannedQuantity(BigDecimal plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public ShiftScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ShiftScheduleStatus status) {
        this.status = status;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public WorkShiftDTO getWorkShift() {
        return workShift;
    }

    public void setWorkShift(WorkShiftDTO workShift) {
        this.workShift = workShift;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    public ProcessOrderDTO getProcessOrder() {
        return processOrder;
    }

    public void setProcessOrder(ProcessOrderDTO processOrder) {
        this.processOrder = processOrder;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductionShiftScheduleDTO)) {
            return false;
        }

        ProductionShiftScheduleDTO productionShiftScheduleDTO = (ProductionShiftScheduleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, productionShiftScheduleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductionShiftScheduleDTO{" +
            "id=" + getId() +
            ", scheduleCode='" + getScheduleCode() + "'" +
            ", workDate='" + getWorkDate() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedEnd='" + getPlannedEnd() + "'" +
            ", plannedQuantity=" + getPlannedQuantity() +
            ", status='" + getStatus() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workShift=" + getWorkShift() +
            ", plantSection=" + getPlantSection() +
            ", processOrder=" + getProcessOrder() +
            "}";
    }
}
