package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.CostCenter} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CostCenterDTO implements Serializable {

    private Long id;

    @NotNull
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
        if (!(o instanceof CostCenterDTO)) {
            return false;
        }

        CostCenterDTO costCenterDTO = (CostCenterDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, costCenterDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CostCenterDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", organization=" + getOrganization() +
            "}";
    }
}
