package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.SafetyDayType;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SafetyOperationDay} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SafetyOperationDayDTO implements Serializable {

    private Long id;

    private SafetyDayType safetyDayType;

    private ZonedDateTime startDay;

    private Integer days;

    private ZonedDateTime endDay;

    private String memo;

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

    public SafetyDayType getSafetyDayType() {
        return safetyDayType;
    }

    public void setSafetyDayType(SafetyDayType safetyDayType) {
        this.safetyDayType = safetyDayType;
    }

    public ZonedDateTime getStartDay() {
        return startDay;
    }

    public void setStartDay(ZonedDateTime startDay) {
        this.startDay = startDay;
    }

    public Integer getDays() {
        return days;
    }

    public void setDays(Integer days) {
        this.days = days;
    }

    public ZonedDateTime getEndDay() {
        return endDay;
    }

    public void setEndDay(ZonedDateTime endDay) {
        this.endDay = endDay;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SafetyOperationDayDTO)) {
            return false;
        }

        SafetyOperationDayDTO safetyOperationDayDTO = (SafetyOperationDayDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, safetyOperationDayDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SafetyOperationDayDTO{" +
            "id=" + getId() +
            ", safetyDayType='" + getSafetyDayType() + "'" +
            ", startDay='" + getStartDay() + "'" +
            ", days=" + getDays() +
            ", endDay='" + getEndDay() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
