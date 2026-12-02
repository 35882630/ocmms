package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.DoorFunctionType;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.AccessControlDoor} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AccessControlDoorDTO implements Serializable {

    private Long id;

    private String doorIndexCode;

    private String doorName;

    private String memo;

    private String description;

    private DoorFunctionType functionType;

    private String inAndOutType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDoorIndexCode() {
        return doorIndexCode;
    }

    public void setDoorIndexCode(String doorIndexCode) {
        this.doorIndexCode = doorIndexCode;
    }

    public String getDoorName() {
        return doorName;
    }

    public void setDoorName(String doorName) {
        this.doorName = doorName;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DoorFunctionType getFunctionType() {
        return functionType;
    }

    public void setFunctionType(DoorFunctionType functionType) {
        this.functionType = functionType;
    }

    public String getInAndOutType() {
        return inAndOutType;
    }

    public void setInAndOutType(String inAndOutType) {
        this.inAndOutType = inAndOutType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AccessControlDoorDTO)) {
            return false;
        }

        AccessControlDoorDTO accessControlDoorDTO = (AccessControlDoorDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, accessControlDoorDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccessControlDoorDTO{" +
            "id=" + getId() +
            ", doorIndexCode='" + getDoorIndexCode() + "'" +
            ", doorName='" + getDoorName() + "'" +
            ", memo='" + getMemo() + "'" +
            ", description='" + getDescription() + "'" +
            ", functionType='" + getFunctionType() + "'" +
            ", inAndOutType='" + getInAndOutType() + "'" +
            "}";
    }
}
