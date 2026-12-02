package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.PlantLocation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PlantLocationDTO implements Serializable {

    private Long id;

    private String code;

    private String description;

    private OrganizationDTO organization;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
        if (!(o instanceof PlantLocationDTO)) {
            return false;
        }

        PlantLocationDTO plantLocationDTO = (PlantLocationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, plantLocationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PlantLocationDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", organization=" + getOrganization() +
            "}";
    }
}
