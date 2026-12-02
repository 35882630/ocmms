package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.OnSiteHeadCount} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OnSiteHeadCountDTO implements Serializable {

    private Long id;

    private String orgIndexCode;

    private String orgGroupName;

    private String orgName;

    private String orgGroupIndexCode;

    private Integer orgCount;

    private String memo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrgIndexCode() {
        return orgIndexCode;
    }

    public void setOrgIndexCode(String orgIndexCode) {
        this.orgIndexCode = orgIndexCode;
    }

    public String getOrgGroupName() {
        return orgGroupName;
    }

    public void setOrgGroupName(String orgGroupName) {
        this.orgGroupName = orgGroupName;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgGroupIndexCode() {
        return orgGroupIndexCode;
    }

    public void setOrgGroupIndexCode(String orgGroupIndexCode) {
        this.orgGroupIndexCode = orgGroupIndexCode;
    }

    public Integer getOrgCount() {
        return orgCount;
    }

    public void setOrgCount(Integer orgCount) {
        this.orgCount = orgCount;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OnSiteHeadCountDTO)) {
            return false;
        }

        OnSiteHeadCountDTO onSiteHeadCountDTO = (OnSiteHeadCountDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, onSiteHeadCountDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OnSiteHeadCountDTO{" +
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
