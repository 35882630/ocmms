package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.EquipmentType} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EquipmentTypeDTO implements Serializable {

    private Long id;

    private String code;

    private String description;

    private Boolean root;

    private String memo;

    private EquipmentTypeDTO parentEquipmentType;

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

    public Boolean getRoot() {
        return root;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public EquipmentTypeDTO getParentEquipmentType() {
        return parentEquipmentType;
    }

    public void setParentEquipmentType(EquipmentTypeDTO parentEquipmentType) {
        this.parentEquipmentType = parentEquipmentType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EquipmentTypeDTO)) {
            return false;
        }

        EquipmentTypeDTO equipmentTypeDTO = (EquipmentTypeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, equipmentTypeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EquipmentTypeDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", root='" + getRoot() + "'" +
            ", memo='" + getMemo() + "'" +
            ", parentEquipmentType=" + getParentEquipmentType() +
            "}";
    }
}
