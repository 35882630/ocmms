package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkPermitPpe} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitPpeDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer quantityRequired;

    @NotNull
    private Boolean verified;

    private String verificationNote;

    private ZonedDateTime verifiedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkPermitDTO workPermit;

    @NotNull
    private PpeTypeDTO ppeType;

    private OrganizationMemberDTO verifiedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQuantityRequired() {
        return quantityRequired;
    }

    public void setQuantityRequired(Integer quantityRequired) {
        this.quantityRequired = quantityRequired;
    }

    public Boolean getVerified() {
        return verified;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public String getVerificationNote() {
        return verificationNote;
    }

    public void setVerificationNote(String verificationNote) {
        this.verificationNote = verificationNote;
    }

    public ZonedDateTime getVerifiedAt() {
        return verifiedAt;
    }

    public void setVerifiedAt(ZonedDateTime verifiedAt) {
        this.verifiedAt = verifiedAt;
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

    public PpeTypeDTO getPpeType() {
        return ppeType;
    }

    public void setPpeType(PpeTypeDTO ppeType) {
        this.ppeType = ppeType;
    }

    public OrganizationMemberDTO getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(OrganizationMemberDTO verifiedBy) {
        this.verifiedBy = verifiedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermitPpeDTO)) {
            return false;
        }

        WorkPermitPpeDTO workPermitPpeDTO = (WorkPermitPpeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workPermitPpeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitPpeDTO{" +
            "id=" + getId() +
            ", quantityRequired=" + getQuantityRequired() +
            ", verified='" + getVerified() + "'" +
            ", verificationNote='" + getVerificationNote() + "'" +
            ", verifiedAt='" + getVerifiedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workPermit=" + getWorkPermit() +
            ", ppeType=" + getPpeType() +
            ", verifiedBy=" + getVerifiedBy() +
            "}";
    }
}
