package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.AccessPermission;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A DocumentAccess.
 */
@Entity
@Table(name = "document_access")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentAccess implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "permission", nullable = false)
    private AccessPermission permission;

    @NotNull
    @Column(name = "granted_at", nullable = false)
    private ZonedDateTime grantedAt;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "parent", "owner", "childrens", "workPermits" }, allowSetters = true)
    private Document document;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember grantedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DocumentAccess id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AccessPermission getPermission() {
        return this.permission;
    }

    public DocumentAccess permission(AccessPermission permission) {
        this.setPermission(permission);
        return this;
    }

    public void setPermission(AccessPermission permission) {
        this.permission = permission;
    }

    public ZonedDateTime getGrantedAt() {
        return this.grantedAt;
    }

    public DocumentAccess grantedAt(ZonedDateTime grantedAt) {
        this.setGrantedAt(grantedAt);
        return this;
    }

    public void setGrantedAt(ZonedDateTime grantedAt) {
        this.grantedAt = grantedAt;
    }

    public Document getDocument() {
        return this.document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public DocumentAccess document(Document document) {
        this.setDocument(document);
        return this;
    }

    public OrganizationMember getMember() {
        return this.member;
    }

    public void setMember(OrganizationMember organizationMember) {
        this.member = organizationMember;
    }

    public DocumentAccess member(OrganizationMember organizationMember) {
        this.setMember(organizationMember);
        return this;
    }

    public OrganizationMember getGrantedBy() {
        return this.grantedBy;
    }

    public void setGrantedBy(OrganizationMember organizationMember) {
        this.grantedBy = organizationMember;
    }

    public DocumentAccess grantedBy(OrganizationMember organizationMember) {
        this.setGrantedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentAccess)) {
            return false;
        }
        return getId() != null && getId().equals(((DocumentAccess) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentAccess{" +
            "id=" + getId() +
            ", permission='" + getPermission() + "'" +
            ", grantedAt='" + getGrantedAt() + "'" +
            "}";
    }
}
