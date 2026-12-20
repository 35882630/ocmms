package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.CompensationType;
import com.ocmms.cmms.domain.enumeration.OvertimeRate;
import com.ocmms.cmms.domain.enumeration.OvertimeRequestStatus;
import com.ocmms.cmms.domain.enumeration.OvertimeType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.OvertimeRegister} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OvertimeRegisterDTO implements Serializable {

    private Long id;

    @NotNull
    private String requestCode;

    private ZonedDateTime startDateTime;

    private ZonedDateTime endDateTime;

    private String description;

    private BigDecimal overtimeHours;

    private BigDecimal approvedHours;

    private BigDecimal confirmedHours;

    private OvertimeRate payroll;

    private OvertimeType overtimeType;

    private CompensationType compensationType;

    @NotNull
    private OvertimeRequestStatus status;

    private ZonedDateTime submittedAt;

    private LocalDate requestDate;

    private LocalDate requestApproveDate;

    private LocalDate confirmApproveDate;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO requester;

    private OrganizationMemberDTO approvedBy;

    private OrganizationMemberDTO confirmedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestCode() {
        return requestCode;
    }

    public void setRequestCode(String requestCode) {
        this.requestCode = requestCode;
    }

    public ZonedDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(ZonedDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(ZonedDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimal getApprovedHours() {
        return approvedHours;
    }

    public void setApprovedHours(BigDecimal approvedHours) {
        this.approvedHours = approvedHours;
    }

    public BigDecimal getConfirmedHours() {
        return confirmedHours;
    }

    public void setConfirmedHours(BigDecimal confirmedHours) {
        this.confirmedHours = confirmedHours;
    }

    public OvertimeRate getPayroll() {
        return payroll;
    }

    public void setPayroll(OvertimeRate payroll) {
        this.payroll = payroll;
    }

    public OvertimeType getOvertimeType() {
        return overtimeType;
    }

    public void setOvertimeType(OvertimeType overtimeType) {
        this.overtimeType = overtimeType;
    }

    public CompensationType getCompensationType() {
        return compensationType;
    }

    public void setCompensationType(CompensationType compensationType) {
        this.compensationType = compensationType;
    }

    public OvertimeRequestStatus getStatus() {
        return status;
    }

    public void setStatus(OvertimeRequestStatus status) {
        this.status = status;
    }

    public ZonedDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getRequestApproveDate() {
        return requestApproveDate;
    }

    public void setRequestApproveDate(LocalDate requestApproveDate) {
        this.requestApproveDate = requestApproveDate;
    }

    public LocalDate getConfirmApproveDate() {
        return confirmApproveDate;
    }

    public void setConfirmApproveDate(LocalDate confirmApproveDate) {
        this.confirmApproveDate = confirmApproveDate;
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

    public OrganizationMemberDTO getRequester() {
        return requester;
    }

    public void setRequester(OrganizationMemberDTO requester) {
        this.requester = requester;
    }

    public OrganizationMemberDTO getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(OrganizationMemberDTO approvedBy) {
        this.approvedBy = approvedBy;
    }

    public OrganizationMemberDTO getConfirmedBy() {
        return confirmedBy;
    }

    public void setConfirmedBy(OrganizationMemberDTO confirmedBy) {
        this.confirmedBy = confirmedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OvertimeRegisterDTO)) {
            return false;
        }

        OvertimeRegisterDTO overtimeRegisterDTO = (OvertimeRegisterDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, overtimeRegisterDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OvertimeRegisterDTO{" +
            "id=" + getId() +
            ", requestCode='" + getRequestCode() + "'" +
            ", startDateTime='" + getStartDateTime() + "'" +
            ", endDateTime='" + getEndDateTime() + "'" +
            ", description='" + getDescription() + "'" +
            ", overtimeHours=" + getOvertimeHours() +
            ", approvedHours=" + getApprovedHours() +
            ", confirmedHours=" + getConfirmedHours() +
            ", payroll='" + getPayroll() + "'" +
            ", overtimeType='" + getOvertimeType() + "'" +
            ", compensationType='" + getCompensationType() + "'" +
            ", status='" + getStatus() + "'" +
            ", submittedAt='" + getSubmittedAt() + "'" +
            ", requestDate='" + getRequestDate() + "'" +
            ", requestApproveDate='" + getRequestApproveDate() + "'" +
            ", confirmApproveDate='" + getConfirmApproveDate() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", requester=" + getRequester() +
            ", approvedBy=" + getApprovedBy() +
            ", confirmedBy=" + getConfirmedBy() +
            "}";
    }
}
