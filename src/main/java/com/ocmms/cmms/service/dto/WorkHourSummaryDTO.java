package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.WorkHourPeriodType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkHourSummary} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkHourSummaryDTO implements Serializable {

    private Long id;

    @NotNull
    private WorkHourPeriodType periodType;

    @NotNull
    private LocalDate periodStart;

    @NotNull
    private LocalDate periodEnd;

    private BigDecimal scheduledHours;

    private BigDecimal actualHours;

    private BigDecimal regularHours;

    private BigDecimal overtimeHours;

    private BigDecimal approvedOvertimeHours;

    private BigDecimal leaveHours;

    private BigDecimal absenceHours;

    private Integer lateCount;

    @NotNull
    private ZonedDateTime calculatedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private OrganizationMemberDTO member;

    private PlantSectionDTO plantSection;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public WorkHourPeriodType getPeriodType() {
        return periodType;
    }

    public void setPeriodType(WorkHourPeriodType periodType) {
        this.periodType = periodType;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getScheduledHours() {
        return scheduledHours;
    }

    public void setScheduledHours(BigDecimal scheduledHours) {
        this.scheduledHours = scheduledHours;
    }

    public BigDecimal getActualHours() {
        return actualHours;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getRegularHours() {
        return regularHours;
    }

    public void setRegularHours(BigDecimal regularHours) {
        this.regularHours = regularHours;
    }

    public BigDecimal getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimal getApprovedOvertimeHours() {
        return approvedOvertimeHours;
    }

    public void setApprovedOvertimeHours(BigDecimal approvedOvertimeHours) {
        this.approvedOvertimeHours = approvedOvertimeHours;
    }

    public BigDecimal getLeaveHours() {
        return leaveHours;
    }

    public void setLeaveHours(BigDecimal leaveHours) {
        this.leaveHours = leaveHours;
    }

    public BigDecimal getAbsenceHours() {
        return absenceHours;
    }

    public void setAbsenceHours(BigDecimal absenceHours) {
        this.absenceHours = absenceHours;
    }

    public Integer getLateCount() {
        return lateCount;
    }

    public void setLateCount(Integer lateCount) {
        this.lateCount = lateCount;
    }

    public ZonedDateTime getCalculatedAt() {
        return calculatedAt;
    }

    public void setCalculatedAt(ZonedDateTime calculatedAt) {
        this.calculatedAt = calculatedAt;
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

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkHourSummaryDTO)) {
            return false;
        }

        WorkHourSummaryDTO workHourSummaryDTO = (WorkHourSummaryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workHourSummaryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkHourSummaryDTO{" +
            "id=" + getId() +
            ", periodType='" + getPeriodType() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", scheduledHours=" + getScheduledHours() +
            ", actualHours=" + getActualHours() +
            ", regularHours=" + getRegularHours() +
            ", overtimeHours=" + getOvertimeHours() +
            ", approvedOvertimeHours=" + getApprovedOvertimeHours() +
            ", leaveHours=" + getLeaveHours() +
            ", absenceHours=" + getAbsenceHours() +
            ", lateCount=" + getLateCount() +
            ", calculatedAt='" + getCalculatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", member=" + getMember() +
            ", plantSection=" + getPlantSection() +
            "}";
    }
}
