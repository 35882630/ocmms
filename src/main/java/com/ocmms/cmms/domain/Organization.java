package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.OrganizationLevel;
import com.ocmms.cmms.domain.enumeration.OrganizationType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A Organization.
 */
@Entity
@Table(name = "organization")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Organization extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Column(name = "org_name")
    private String orgName;

    @Column(name = "address")
    private String address;

    @Pattern(regexp = "^[a-zA-Z0-9]*$")
    @Column(name = "phone")
    private String phone;

    @Column(name = "mail")
    private String mail;

    @Column(name = "is_sub_org")
    private Boolean isSubOrg;

    @Column(name = "disabled")
    private Boolean disabled;

    @Enumerated(EnumType.STRING)
    @Column(name = "organization_level")
    private OrganizationLevel organizationLevel;

    @Enumerated(EnumType.STRING)
    @Column(name = "organization_type")
    private OrganizationType organizationType;

    @Column(name = "root")
    private Boolean root;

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
    @JsonIgnoreProperties(value = { "parentOrganization", "childOrganizationses" }, allowSetters = true)
    private Organization parentOrganization;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentOrganization")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "parentOrganization", "childOrganizationses" }, allowSetters = true)
    private Set<Organization> childOrganizationses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Organization id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public Organization code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public Organization orgName(String orgName) {
        this.setOrgName(orgName);
        return this;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getAddress() {
        return this.address;
    }

    public Organization address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return this.phone;
    }

    public Organization phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMail() {
        return this.mail;
    }

    public Organization mail(String mail) {
        this.setMail(mail);
        return this;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Boolean getIsSubOrg() {
        return this.isSubOrg;
    }

    public Organization isSubOrg(Boolean isSubOrg) {
        this.setIsSubOrg(isSubOrg);
        return this;
    }

    public void setIsSubOrg(Boolean isSubOrg) {
        this.isSubOrg = isSubOrg;
    }

    public Boolean getDisabled() {
        return this.disabled;
    }

    public Organization disabled(Boolean disabled) {
        this.setDisabled(disabled);
        return this;
    }

    public void setDisabled(Boolean disabled) {
        this.disabled = disabled;
    }

    public OrganizationLevel getOrganizationLevel() {
        return this.organizationLevel;
    }

    public Organization organizationLevel(OrganizationLevel organizationLevel) {
        this.setOrganizationLevel(organizationLevel);
        return this;
    }

    public void setOrganizationLevel(OrganizationLevel organizationLevel) {
        this.organizationLevel = organizationLevel;
    }

    public OrganizationType getOrganizationType() {
        return this.organizationType;
    }

    public Organization organizationType(OrganizationType organizationType) {
        this.setOrganizationType(organizationType);
        return this;
    }

    public void setOrganizationType(OrganizationType organizationType) {
        this.organizationType = organizationType;
    }

    public Boolean getRoot() {
        return this.root;
    }

    public Organization root(Boolean root) {
        this.setRoot(root);
        return this;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public Organization createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public Organization createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public Organization lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public Organization lastModifiedDate(Instant lastModifiedDate) {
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

    public Organization setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Organization getParentOrganization() {
        return this.parentOrganization;
    }

    public void setParentOrganization(Organization organization) {
        this.parentOrganization = organization;
    }

    public Organization parentOrganization(Organization organization) {
        this.setParentOrganization(organization);
        return this;
    }

    public Set<Organization> getChildOrganizationses() {
        return this.childOrganizationses;
    }

    public Set<Organization> getChildOrganizations() {
        return this.childOrganizationses;
    }

    public void setChildOrganizations(Set<Organization> organizations) {
        this.setChildOrganizationses(organizations);
    }

    public void setChildOrganizationses(Set<Organization> organizations) {
        if (this.childOrganizationses != null) {
            this.childOrganizationses.forEach(i -> i.setParentOrganization(null));
        }
        if (organizations != null) {
            organizations.forEach(i -> i.setParentOrganization(this));
        }
        this.childOrganizationses = organizations;
    }

    public Organization childOrganizationses(Set<Organization> organizations) {
        this.setChildOrganizationses(organizations);
        return this;
    }

    public Organization addChildOrganizations(Organization organization) {
        this.childOrganizationses.add(organization);
        organization.setParentOrganization(this);
        return this;
    }

    public Organization removeChildOrganizations(Organization organization) {
        this.childOrganizationses.remove(organization);
        organization.setParentOrganization(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Organization)) {
            return false;
        }
        return getId() != null && getId().equals(((Organization) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Organization{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", orgName='" + getOrgName() + "'" +
            ", address='" + getAddress() + "'" +
            ", phone='" + getPhone() + "'" +
            ", mail='" + getMail() + "'" +
            ", isSubOrg='" + getIsSubOrg() + "'" +
            ", disabled='" + getDisabled() + "'" +
            ", organizationLevel='" + getOrganizationLevel() + "'" +
            ", organizationType='" + getOrganizationType() + "'" +
            ", root='" + getRoot() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
