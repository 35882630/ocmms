package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ShiftAssignmentStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ShiftAssignment} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ShiftAssignmentDTO implements Serializable {

    private Long id;

    @NotNull
    private String assignmentCode;

    private String assignmentRole;

    @NotNull
    private ShiftAssignmentStatus status;

    @NotNull
    private ZonedDateTime assignedAt;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProductionShiftScheduleDTO schedule;

    @NotNull
    private OrganizationMemberDTO member;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAssignmentCode() {
        return assignmentCode;
    }

    public void setAssignmentCode(String assignmentCode) {
        this.assignmentCode = assignmentCode;
    }

    public String getAssignmentRole() {
        return assignmentRole;
    }

    public void setAssignmentRole(String assignmentRole) {
        this.assignmentRole = assignmentRole;
    }

    public ShiftAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ShiftAssignmentStatus status) {
        this.status = status;
    }

    public ZonedDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(ZonedDateTime assignedAt) {
        this.assignedAt = assignedAt;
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

    public ProductionShiftScheduleDTO getSchedule() {
        return schedule;
    }

    public void setSchedule(ProductionShiftScheduleDTO schedule) {
        this.schedule = schedule;
    }

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ShiftAssignmentDTO)) {
            return false;
        }

        ShiftAssignmentDTO shiftAssignmentDTO = (ShiftAssignmentDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, shiftAssignmentDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ShiftAssignmentDTO{" +
            "id=" + getId() +
            ", assignmentCode='" + getAssignmentCode() + "'" +
            ", assignmentRole='" + getAssignmentRole() + "'" +
            ", status='" + getStatus() + "'" +
            ", assignedAt='" + getAssignedAt() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", schedule=" + getSchedule() +
            ", member=" + getMember() +
            "}";
    }
}
