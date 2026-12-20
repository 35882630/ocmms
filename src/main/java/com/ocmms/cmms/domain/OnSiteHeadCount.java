package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.PersonType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A OnSiteHeadCount.
 */
@Entity
@Table(name = "on_site_head_count")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OnSiteHeadCount extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "org_index_code")
    private String orgIndexCode;

    @Column(name = "org_group_name")
    private String orgGroupName;

    @Column(name = "org_name")
    private String orgName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "person_type", nullable = false)
    private PersonType personType;

    @Column(name = "org_count")
    private Integer orgCount;

    @Column(name = "memo")
    private String memo;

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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OnSiteHeadCount id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrgIndexCode() {
        return this.orgIndexCode;
    }

    public OnSiteHeadCount orgIndexCode(String orgIndexCode) {
        this.setOrgIndexCode(orgIndexCode);
        return this;
    }

    public void setOrgIndexCode(String orgIndexCode) {
        this.orgIndexCode = orgIndexCode;
    }

    public String getOrgGroupName() {
        return this.orgGroupName;
    }

    public OnSiteHeadCount orgGroupName(String orgGroupName) {
        this.setOrgGroupName(orgGroupName);
        return this;
    }

    public void setOrgGroupName(String orgGroupName) {
        this.orgGroupName = orgGroupName;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public OnSiteHeadCount orgName(String orgName) {
        this.setOrgName(orgName);
        return this;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public PersonType getPersonType() {
        return this.personType;
    }

    public OnSiteHeadCount personType(PersonType personType) {
        this.setPersonType(personType);
        return this;
    }

    public void setPersonType(PersonType personType) {
        this.personType = personType;
    }

    public Integer getOrgCount() {
        return this.orgCount;
    }

    public OnSiteHeadCount orgCount(Integer orgCount) {
        this.setOrgCount(orgCount);
        return this;
    }

    public void setOrgCount(Integer orgCount) {
        this.orgCount = orgCount;
    }

    public String getMemo() {
        return this.memo;
    }

    public OnSiteHeadCount memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public OnSiteHeadCount createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public OnSiteHeadCount createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public OnSiteHeadCount lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public OnSiteHeadCount lastModifiedDate(Instant lastModifiedDate) {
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

    public OnSiteHeadCount setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OnSiteHeadCount)) {
            return false;
        }
        return getId() != null && getId().equals(((OnSiteHeadCount) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OnSiteHeadCount{" +
            "id=" + getId() +
            ", orgIndexCode='" + getOrgIndexCode() + "'" +
            ", orgGroupName='" + getOrgGroupName() + "'" +
            ", orgName='" + getOrgName() + "'" +
            ", personType='" + getPersonType() + "'" +
            ", orgCount=" + getOrgCount() +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
