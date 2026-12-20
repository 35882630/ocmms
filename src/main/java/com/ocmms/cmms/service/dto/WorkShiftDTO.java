package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.WorkShiftType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkShift} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkShiftDTO implements Serializable {

    private Long id;

    @NotNull
    private String shiftCode;

    @NotNull
    private String name;

    @NotNull
    private WorkShiftType shiftType;

    @NotNull
    private ZonedDateTime startTime;

    @NotNull
    private ZonedDateTime endTime;

    @NotNull
    private Integer breakMinutes;

    @NotNull
    private Boolean crossesMidnight;

    @NotNull
    private Boolean active;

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

    public String getShiftCode() {
        return shiftCode;
    }

    public void setShiftCode(String shiftCode) {
        this.shiftCode = shiftCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkShiftType getShiftType() {
        return shiftType;
    }

    public void setShiftType(WorkShiftType shiftType) {
        this.shiftType = shiftType;
    }

    public ZonedDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }

    public Integer getBreakMinutes() {
        return breakMinutes;
    }

    public void setBreakMinutes(Integer breakMinutes) {
        this.breakMinutes = breakMinutes;
    }

    public Boolean getCrossesMidnight() {
        return crossesMidnight;
    }

    public void setCrossesMidnight(Boolean crossesMidnight) {
        this.crossesMidnight = crossesMidnight;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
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
        if (!(o instanceof WorkShiftDTO)) {
            return false;
        }

        WorkShiftDTO workShiftDTO = (WorkShiftDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workShiftDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkShiftDTO{" +
            "id=" + getId() +
            ", shiftCode='" + getShiftCode() + "'" +
            ", name='" + getName() + "'" +
            ", shiftType='" + getShiftType() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", endTime='" + getEndTime() + "'" +
            ", breakMinutes=" + getBreakMinutes() +
            ", crossesMidnight='" + getCrossesMidnight() + "'" +
            ", active='" + getActive() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
