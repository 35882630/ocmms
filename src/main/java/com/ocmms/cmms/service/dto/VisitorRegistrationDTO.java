package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.VisitorRegistration} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VisitorRegistrationDTO implements Serializable {

    private Long id;

    private String visitorPhone;

    private String visitorName;

    private String purpose;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private AccessMemberDTO baggeNumber;

    private AccessMemberDTO host;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVisitorPhone() {
        return visitorPhone;
    }

    public void setVisitorPhone(String visitorPhone) {
        this.visitorPhone = visitorPhone;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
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

    public AccessMemberDTO getBaggeNumber() {
        return baggeNumber;
    }

    public void setBaggeNumber(AccessMemberDTO baggeNumber) {
        this.baggeNumber = baggeNumber;
    }

    public AccessMemberDTO getHost() {
        return host;
    }

    public void setHost(AccessMemberDTO host) {
        this.host = host;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VisitorRegistrationDTO)) {
            return false;
        }

        VisitorRegistrationDTO visitorRegistrationDTO = (VisitorRegistrationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, visitorRegistrationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VisitorRegistrationDTO{" +
            "id=" + getId() +
            ", visitorPhone='" + getVisitorPhone() + "'" +
            ", visitorName='" + getVisitorName() + "'" +
            ", purpose='" + getPurpose() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", baggeNumber=" + getBaggeNumber() +
            ", host=" + getHost() +
            "}";
    }
}
