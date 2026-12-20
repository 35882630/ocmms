package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.LotoStatus;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.LotoHazardousPoint} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoHazardousPointDTO implements Serializable {

    private Long id;

    private String location;

    private String method;

    private String note;

    private String pointTag;

    private String verification;

    private String energyDimension;

    private String energyRelease;

    private LotoStatus status;

    private Long version;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private LotoPotentialHazardousDTO lotoPotentialHazardous;

    private OrganizationMemberDTO developedBy;

    private OrganizationMemberDTO reviewedBy;

    private OrganizationMemberDTO releasedBy;

    private Set<LotoLabelInformationDTO> lotoLabelInformations = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getPointTag() {
        return pointTag;
    }

    public void setPointTag(String pointTag) {
        this.pointTag = pointTag;
    }

    public String getVerification() {
        return verification;
    }

    public void setVerification(String verification) {
        this.verification = verification;
    }

    public String getEnergyDimension() {
        return energyDimension;
    }

    public void setEnergyDimension(String energyDimension) {
        this.energyDimension = energyDimension;
    }

    public String getEnergyRelease() {
        return energyRelease;
    }

    public void setEnergyRelease(String energyRelease) {
        this.energyRelease = energyRelease;
    }

    public LotoStatus getStatus() {
        return status;
    }

    public void setStatus(LotoStatus status) {
        this.status = status;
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

    public LotoPotentialHazardousDTO getLotoPotentialHazardous() {
        return lotoPotentialHazardous;
    }

    public void setLotoPotentialHazardous(LotoPotentialHazardousDTO lotoPotentialHazardous) {
        this.lotoPotentialHazardous = lotoPotentialHazardous;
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

    public Set<LotoLabelInformationDTO> getLotoLabelInformations() {
        return lotoLabelInformations;
    }

    public void setLotoLabelInformations(Set<LotoLabelInformationDTO> lotoLabelInformations) {
        this.lotoLabelInformations = lotoLabelInformations;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LotoHazardousPointDTO)) {
            return false;
        }

        LotoHazardousPointDTO lotoHazardousPointDTO = (LotoHazardousPointDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lotoHazardousPointDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoHazardousPointDTO{" +
            "id=" + getId() +
            ", location='" + getLocation() + "'" +
            ", method='" + getMethod() + "'" +
            ", note='" + getNote() + "'" +
            ", pointTag='" + getPointTag() + "'" +
            ", verification='" + getVerification() + "'" +
            ", energyDimension='" + getEnergyDimension() + "'" +
            ", energyRelease='" + getEnergyRelease() + "'" +
            ", status='" + getStatus() + "'" +
            ", version=" + getVersion() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", lotoPotentialHazardous=" + getLotoPotentialHazardous() +
            ", developedBy=" + getDevelopedBy() +
            ", reviewedBy=" + getReviewedBy() +
            ", releasedBy=" + getReleasedBy() +
            ", lotoLabelInformations=" + getLotoLabelInformations() +
            "}";
    }
}
