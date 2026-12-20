package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.RewardRecognition} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RewardRecognitionDTO implements Serializable {

    private Long id;

    private String description;

    private String department;

    private String avatar;

    private Boolean enabled;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO member;

    private OrganizationDTO release;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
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

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    public OrganizationDTO getRelease() {
        return release;
    }

    public void setRelease(OrganizationDTO release) {
        this.release = release;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RewardRecognitionDTO)) {
            return false;
        }

        RewardRecognitionDTO rewardRecognitionDTO = (RewardRecognitionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, rewardRecognitionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RewardRecognitionDTO{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", department='" + getDepartment() + "'" +
            ", avatar='" + getAvatar() + "'" +
            ", enabled='" + getEnabled() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", member=" + getMember() +
            ", release=" + getRelease() +
            "}";
    }
}
