package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.LotoStatus;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.LotoLabelInformation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoLabelInformationDTO implements Serializable {

    private Long id;

    private String barContent;

    private String lotoTag;

    private LocalDate nextReviewDate;

    private String note;

    private String deviceDescription;

    private String location;

    private String memo;

    private LotoStatus status;

    private ZonedDateTime developedDate;

    private ZonedDateTime reviewedDate;

    private String processComment;

    private ZonedDateTime releasedDate;

    private Long version;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO developedBy;

    private OrganizationMemberDTO reviewedBy;

    private OrganizationMemberDTO releasedBy;

    private LotoGeneralInformationDTO lotoGeneralInformation;

    private Set<LotoHazardousPointDTO> lotoHazardousPoints = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBarContent() {
        return barContent;
    }

    public void setBarContent(String barContent) {
        this.barContent = barContent;
    }

    public String getLotoTag() {
        return lotoTag;
    }

    public void setLotoTag(String lotoTag) {
        this.lotoTag = lotoTag;
    }

    public LocalDate getNextReviewDate() {
        return nextReviewDate;
    }

    public void setNextReviewDate(LocalDate nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getDeviceDescription() {
        return deviceDescription;
    }

    public void setDeviceDescription(String deviceDescription) {
        this.deviceDescription = deviceDescription;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public LotoStatus getStatus() {
        return status;
    }

    public void setStatus(LotoStatus status) {
        this.status = status;
    }

    public ZonedDateTime getDevelopedDate() {
        return developedDate;
    }

    public void setDevelopedDate(ZonedDateTime developedDate) {
        this.developedDate = developedDate;
    }

    public ZonedDateTime getReviewedDate() {
        return reviewedDate;
    }

    public void setReviewedDate(ZonedDateTime reviewedDate) {
        this.reviewedDate = reviewedDate;
    }

    public String getProcessComment() {
        return processComment;
    }

    public void setProcessComment(String processComment) {
        this.processComment = processComment;
    }

    public ZonedDateTime getReleasedDate() {
        return releasedDate;
    }

    public void setReleasedDate(ZonedDateTime releasedDate) {
        this.releasedDate = releasedDate;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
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

    public OrganizationMemberDTO getDevelopedBy() {
        return developedBy;
    }

    public void setDevelopedBy(OrganizationMemberDTO developedBy) {
        this.developedBy = developedBy;
    }

    public OrganizationMemberDTO getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(OrganizationMemberDTO reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    public OrganizationMemberDTO getReleasedBy() {
        return releasedBy;
    }

    public void setReleasedBy(OrganizationMemberDTO releasedBy) {
        this.releasedBy = releasedBy;
    }

    public LotoGeneralInformationDTO getLotoGeneralInformation() {
        return lotoGeneralInformation;
    }

    public void setLotoGeneralInformation(LotoGeneralInformationDTO lotoGeneralInformation) {
        this.lotoGeneralInformation = lotoGeneralInformation;
    }

    public Set<LotoHazardousPointDTO> getLotoHazardousPoints() {
        return lotoHazardousPoints;
    }

    public void setLotoHazardousPoints(Set<LotoHazardousPointDTO> lotoHazardousPoints) {
        this.lotoHazardousPoints = lotoHazardousPoints;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LotoLabelInformationDTO)) {
            return false;
        }

        LotoLabelInformationDTO lotoLabelInformationDTO = (LotoLabelInformationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lotoLabelInformationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoLabelInformationDTO{" +
            "id=" + getId() +
            ", barContent='" + getBarContent() + "'" +
            ", lotoTag='" + getLotoTag() + "'" +
            ", nextReviewDate='" + getNextReviewDate() + "'" +
            ", note='" + getNote() + "'" +
            ", deviceDescription='" + getDeviceDescription() + "'" +
            ", location='" + getLocation() + "'" +
            ", memo='" + getMemo() + "'" +
            ", status='" + getStatus() + "'" +
            ", developedDate='" + getDevelopedDate() + "'" +
            ", reviewedDate='" + getReviewedDate() + "'" +
            ", processComment='" + getProcessComment() + "'" +
            ", releasedDate='" + getReleasedDate() + "'" +
            ", version=" + getVersion() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", developedBy=" + getDevelopedBy() +
            ", reviewedBy=" + getReviewedBy() +
            ", releasedBy=" + getReleasedBy() +
            ", lotoGeneralInformation=" + getLotoGeneralInformation() +
            ", lotoHazardousPoints=" + getLotoHazardousPoints() +
            "}";
    }
}
