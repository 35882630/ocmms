package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.AbcIndicator} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AbcIndicatorDTO implements Serializable {

    private Long id;

    private String riskLevel;

    private String description;

    private String status;

    private String indicator;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIndicator() {
        return indicator;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbcIndicatorDTO)) {
            return false;
        }

        AbcIndicatorDTO abcIndicatorDTO = (AbcIndicatorDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, abcIndicatorDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AbcIndicatorDTO{" +
            "id=" + getId() +
            ", riskLevel='" + getRiskLevel() + "'" +
            ", description='" + getDescription() + "'" +
            ", status='" + getStatus() + "'" +
            ", indicator='" + getIndicator() + "'" +
            "}";
    }
}
