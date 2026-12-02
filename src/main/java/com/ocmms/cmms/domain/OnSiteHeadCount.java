package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A OnSiteHeadCount.
 */
@Entity
@Table(name = "on_site_head_count")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OnSiteHeadCount implements Serializable {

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

    @Column(name = "org_group_index_code")
    private String orgGroupIndexCode;

    @Column(name = "org_count")
    private Integer orgCount;

    @Column(name = "memo")
    private String memo;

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

    public String getOrgGroupIndexCode() {
        return this.orgGroupIndexCode;
    }

    public OnSiteHeadCount orgGroupIndexCode(String orgGroupIndexCode) {
        this.setOrgGroupIndexCode(orgGroupIndexCode);
        return this;
    }

    public void setOrgGroupIndexCode(String orgGroupIndexCode) {
        this.orgGroupIndexCode = orgGroupIndexCode;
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
            ", orgGroupIndexCode='" + getOrgGroupIndexCode() + "'" +
            ", orgCount=" + getOrgCount() +
            ", memo='" + getMemo() + "'" +
            "}";
    }
}
