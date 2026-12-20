package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.LeaveRequestStatus;
import com.ocmms.cmms.domain.enumeration.LeaveType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A LeaveRequest.
 */
@Entity
@Table(name = "leave_request")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LeaveRequest extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "request_code", nullable = false, unique = true)
    private String requestCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "leave_type")
    private LeaveType leaveType;

    @Column(name = "start_date_time")
    private ZonedDateTime startDateTime;

    @Column(name = "end_date_time")
    private ZonedDateTime endDateTime;

    @Column(name = "approve_date_time")
    private ZonedDateTime approveDateTime;

    @Column(name = "request_date")
    private LocalDate requestDate;

    @Column(name = "duration_hours", precision = 21, scale = 2)
    private BigDecimal durationHours;

    @Column(name = "description")
    private String description;

    @Column(name = "attachments")
    private String attachments;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private LeaveRequestStatus status;

    @Column(name = "submitted_at")
    private ZonedDateTime submittedAt;

    @Column(name = "decision_comment")
    private String decisionComment;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember requestor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approver;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public LeaveRequest id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestCode() {
        return this.requestCode;
    }

    public LeaveRequest requestCode(String requestCode) {
        this.setRequestCode(requestCode);
        return this;
    }

    public void setRequestCode(String requestCode) {
        this.requestCode = requestCode;
    }

    public LeaveType getLeaveType() {
        return this.leaveType;
    }

    public LeaveRequest leaveType(LeaveType leaveType) {
        this.setLeaveType(leaveType);
        return this;
    }

    public void setLeaveType(LeaveType leaveType) {
        this.leaveType = leaveType;
    }

    public ZonedDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public LeaveRequest startDateTime(ZonedDateTime startDateTime) {
        this.setStartDateTime(startDateTime);
        return this;
    }

    public void setStartDateTime(ZonedDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public LeaveRequest endDateTime(ZonedDateTime endDateTime) {
        this.setEndDateTime(endDateTime);
        return this;
    }

    public void setEndDateTime(ZonedDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public ZonedDateTime getApproveDateTime() {
        return this.approveDateTime;
    }

    public LeaveRequest approveDateTime(ZonedDateTime approveDateTime) {
        this.setApproveDateTime(approveDateTime);
        return this;
    }

    public void setApproveDateTime(ZonedDateTime approveDateTime) {
        this.approveDateTime = approveDateTime;
    }

    public LocalDate getRequestDate() {
        return this.requestDate;
    }

    public LeaveRequest requestDate(LocalDate requestDate) {
        this.setRequestDate(requestDate);
        return this;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public BigDecimal getDurationHours() {
        return this.durationHours;
    }

    public LeaveRequest durationHours(BigDecimal durationHours) {
        this.setDurationHours(durationHours);
        return this;
    }

    public void setDurationHours(BigDecimal durationHours) {
        this.durationHours = durationHours;
    }

    public String getDescription() {
        return this.description;
    }

    public LeaveRequest description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAttachments() {
        return this.attachments;
    }

    public LeaveRequest attachments(String attachments) {
        this.setAttachments(attachments);
        return this;
    }

    public void setAttachments(String attachments) {
        this.attachments = attachments;
    }

    public LeaveRequestStatus getStatus() {
        return this.status;
    }

    public LeaveRequest status(LeaveRequestStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(LeaveRequestStatus status) {
        this.status = status;
    }

    public ZonedDateTime getSubmittedAt() {
        return this.submittedAt;
    }

    public LeaveRequest submittedAt(ZonedDateTime submittedAt) {
        this.setSubmittedAt(submittedAt);
        return this;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getDecisionComment() {
        return this.decisionComment;
    }

    public LeaveRequest decisionComment(String decisionComment) {
        this.setDecisionComment(decisionComment);
        return this;
    }

    public void setDecisionComment(String decisionComment) {
        this.decisionComment = decisionComment;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public LeaveRequest createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public LeaveRequest createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public LeaveRequest lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public LeaveRequest lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public LeaveRequest setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getRequestor() {
        return this.requestor;
    }

    public void setRequestor(OrganizationMember organizationMember) {
        this.requestor = organizationMember;
    }

    public LeaveRequest requestor(OrganizationMember organizationMember) {
        this.setRequestor(organizationMember);
        return this;
    }

    public OrganizationMember getApprover() {
        return this.approver;
    }

    public void setApprover(OrganizationMember organizationMember) {
        this.approver = organizationMember;
    }

    public LeaveRequest approver(OrganizationMember organizationMember) {
        this.setApprover(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LeaveRequest)) {
            return false;
        }
        return getId() != null && getId().equals(((LeaveRequest) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LeaveRequest{" +
            "id=" + getId() +
            ", requestCode='" + getRequestCode() + "'" +
            ", leaveType='" + getLeaveType() + "'" +
            ", startDateTime='" + getStartDateTime() + "'" +
            ", endDateTime='" + getEndDateTime() + "'" +
            ", approveDateTime='" + getApproveDateTime() + "'" +
            ", requestDate='" + getRequestDate() + "'" +
            ", durationHours=" + getDurationHours() +
            ", description='" + getDescription() + "'" +
            ", attachments='" + getAttachments() + "'" +
            ", status='" + getStatus() + "'" +
            ", submittedAt='" + getSubmittedAt() + "'" +
            ", decisionComment='" + getDecisionComment() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
