package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.AccessPermission;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DocumentAccess} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentAccessDTO implements Serializable {

    private Long id;

    @NotNull
    private AccessPermission permission;

    @NotNull
    private ZonedDateTime grantedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private DocumentDTO document;

    @NotNull
    private OrganizationMemberDTO member;

    private OrganizationMemberDTO grantedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccessPermission getPermission() {
        return permission;
    }

    public void setPermission(AccessPermission permission) {
        this.permission = permission;
    }

    public ZonedDateTime getGrantedAt() {
        return grantedAt;
    }

    public void setGrantedAt(ZonedDateTime grantedAt) {
        this.grantedAt = grantedAt;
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

    public DocumentDTO getDocument() {
        return document;
    }

    public void setDocument(DocumentDTO document) {
        this.document = document;
    }

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    public OrganizationMemberDTO getGrantedBy() {
        return grantedBy;
    }

    public void setGrantedBy(OrganizationMemberDTO grantedBy) {
        this.grantedBy = grantedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentAccessDTO)) {
            return false;
        }

        DocumentAccessDTO documentAccessDTO = (DocumentAccessDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, documentAccessDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentAccessDTO{" +
            "id=" + getId() +
            ", permission='" + getPermission() + "'" +
            ", grantedAt='" + getGrantedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", document=" + getDocument() +
            ", member=" + getMember() +
            ", grantedBy=" + getGrantedBy() +
            "}";
    }
}
