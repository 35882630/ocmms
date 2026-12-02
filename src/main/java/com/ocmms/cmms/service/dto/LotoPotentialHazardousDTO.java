package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.LotoPotentialHazardous} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoPotentialHazardousDTO implements Serializable {

    private Long id;

    private String code;

    private String description;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LotoPotentialHazardousDTO)) {
            return false;
        }

        LotoPotentialHazardousDTO lotoPotentialHazardousDTO = (LotoPotentialHazardousDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lotoPotentialHazardousDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoPotentialHazardousDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            "}";
    }
}
