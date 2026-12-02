package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.PlantSection} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PlantSectionDTO implements Serializable {

    private Long id;

    private String description;

    private String code;

    private String sectionPhoneNumber;

    private String memo;

    private OrganizationDTO organization;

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSectionPhoneNumber() {
        return sectionPhoneNumber;
    }

    public void setSectionPhoneNumber(String sectionPhoneNumber) {
        this.sectionPhoneNumber = sectionPhoneNumber;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public OrganizationDTO getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationDTO organization) {
        this.organization = organization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PlantSectionDTO)) {
            return false;
        }

        PlantSectionDTO plantSectionDTO = (PlantSectionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, plantSectionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PlantSectionDTO{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", code='" + getCode() + "'" +
            ", sectionPhoneNumber='" + getSectionPhoneNumber() + "'" +
            ", memo='" + getMemo() + "'" +
            ", organization=" + getOrganization() +
            "}";
    }
}
