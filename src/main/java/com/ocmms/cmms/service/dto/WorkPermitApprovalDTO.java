package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.PermitApprovalStage;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkPermitApproval} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitApprovalDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer stepNumber;

    @NotNull
    private PermitApprovalStage stage;

    @NotNull
    private PermitApprovalStatus status;

    private String comment;

    @NotNull
    private ZonedDateTime assignedAt;

    private ZonedDateTime decidedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkPermitDTO workPermit;

    @NotNull
    private OrganizationMemberDTO reviewer;

    private OrganizationMemberDTO actionBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getStepNumber() {
        return stepNumber;
    }

    public void setStepNumber(Integer stepNumber) {
        this.stepNumber = stepNumber;
    }

    public PermitApprovalStage getStage() {
        return stage;
    }

    public void setStage(PermitApprovalStage stage) {
        this.stage = stage;
    }

    public PermitApprovalStatus getStatus() {
        return status;
    }

    public void setStatus(PermitApprovalStatus status) {
        this.status = status;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public ZonedDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(ZonedDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public ZonedDateTime getDecidedAt() {
        return decidedAt;
    }

    public void setDecidedAt(ZonedDateTime decidedAt) {
        this.decidedAt = decidedAt;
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

    public WorkPermitDTO getWorkPermit() {
        return workPermit;
    }

    public void setWorkPermit(WorkPermitDTO workPermit) {
        this.workPermit = workPermit;
    }

    public OrganizationMemberDTO getReviewer() {
        return reviewer;
    }

    public void setReviewer(OrganizationMemberDTO reviewer) {
        this.reviewer = reviewer;
    }

    public OrganizationMemberDTO getActionBy() {
        return actionBy;
    }

    public void setActionBy(OrganizationMemberDTO actionBy) {
        this.actionBy = actionBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermitApprovalDTO)) {
            return false;
        }

        WorkPermitApprovalDTO workPermitApprovalDTO = (WorkPermitApprovalDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workPermitApprovalDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitApprovalDTO{" +
            "id=" + getId() +
            ", stepNumber=" + getStepNumber() +
            ", stage='" + getStage() + "'" +
            ", status='" + getStatus() + "'" +
            ", comment='" + getComment() + "'" +
            ", assignedAt='" + getAssignedAt() + "'" +
            ", decidedAt='" + getDecidedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            ", reviewer=" + getReviewer() +
            ", actionBy=" + getActionBy() +
            "}";
    }
}
