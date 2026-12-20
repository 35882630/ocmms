package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.EhssCriticalType} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EhssCriticalTypeDTO implements Serializable {

    private Long id;

    private String code;

    private Boolean root;

    private String description;

    private String riskMatrix;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private EhssCriticalTypeDTO parentCriticalType;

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

    public Boolean getRoot() {
        return root;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRiskMatrix() {
        return riskMatrix;
    }

    public void setRiskMatrix(String riskMatrix) {
        this.riskMatrix = riskMatrix;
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

    public EhssCriticalTypeDTO getParentCriticalType() {
        return parentCriticalType;
    }

    public void setParentCriticalType(EhssCriticalTypeDTO parentCriticalType) {
        this.parentCriticalType = parentCriticalType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EhssCriticalTypeDTO)) {
            return false;
        }

        EhssCriticalTypeDTO ehssCriticalTypeDTO = (EhssCriticalTypeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, ehssCriticalTypeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EhssCriticalTypeDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", root='" + getRoot() + "'" +
            ", description='" + getDescription() + "'" +
            ", riskMatrix='" + getRiskMatrix() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", parentCriticalType=" + getParentCriticalType() +
            "}";
    }
}
