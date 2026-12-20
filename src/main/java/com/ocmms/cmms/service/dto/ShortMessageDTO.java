package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MessageType;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ShortMessage} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ShortMessageDTO implements Serializable {

    private Long id;

    private String message;

    private MessageType messageType;

    private Boolean enabled;

    private ZonedDateTime startDay;

    private ZonedDateTime endDate;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO submitter;

    private OrganizationMemberDTO approver;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public MessageType getMessageType() {
        return messageType;
    }

    public void setMessageType(MessageType messageType) {
        this.messageType = messageType;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public ZonedDateTime getStartDay() {
        return startDay;
    }

    public void setStartDay(ZonedDateTime startDay) {
        this.startDay = startDay;
    }

    public ZonedDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(ZonedDateTime endDate) {
        this.endDate = endDate;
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

    public OrganizationMemberDTO getSubmitter() {
        return submitter;
    }

    public void setSubmitter(OrganizationMemberDTO submitter) {
        this.submitter = submitter;
    }

    public OrganizationMemberDTO getApprover() {
        return approver;
    }

    public void setApprover(OrganizationMemberDTO approver) {
        this.approver = approver;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ShortMessageDTO)) {
            return false;
        }

        ShortMessageDTO shortMessageDTO = (ShortMessageDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, shortMessageDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ShortMessageDTO{" +
            "id=" + getId() +
            ", message='" + getMessage() + "'" +
            ", messageType='" + getMessageType() + "'" +
            ", enabled='" + getEnabled() + "'" +
            ", startDay='" + getStartDay() + "'" +
            ", endDate='" + getEndDate() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", submitter=" + getSubmitter() +
            ", approver=" + getApprover() +
            "}";
    }
}
