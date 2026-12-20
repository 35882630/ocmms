package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidGoodsType;
import com.ocmms.cmms.domain.enumeration.RfidTagStatus;
import com.ocmms.cmms.domain.enumeration.RfidTagType;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.RfidTag} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidTagDTO implements Serializable {

    private Long id;

    @NotNull
    private String tagUid;

    private String tid;

    @NotNull
    private RfidTagType tagType;

    @NotNull
    private RfidGoodsType goodsType;

    @NotNull
    private String goodsCode;

    @NotNull
    private String goodsName;

    @NotNull
    private RfidTagStatus tagStatus;

    @NotNull
    private RfidTrackingStatus trackingStatus;

    @NotNull
    private ZonedDateTime registeredAt;

    private ZonedDateTime lastSeenAt;

    private Integer lastSignalStrength;

    private RfidEventType lastEventType;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private EquipmentDTO equipment;

    private MaterialInventoryDTO materialInventory;

    private FixedAssetDTO fixedAsset;

    private FunctionalLocationDTO lastKnownFunctionalLocation;

    private WarehouseDTO lastKnownWarehouse;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTagUid() {
        return tagUid;
    }

    public void setTagUid(String tagUid) {
        this.tagUid = tagUid;
    }

    public String getTid() {
        return tid;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    public RfidTagType getTagType() {
        return tagType;
    }

    public void setTagType(RfidTagType tagType) {
        this.tagType = tagType;
    }

    public RfidGoodsType getGoodsType() {
        return goodsType;
    }

    public void setGoodsType(RfidGoodsType goodsType) {
        this.goodsType = goodsType;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public RfidTagStatus getTagStatus() {
        return tagStatus;
    }

    public void setTagStatus(RfidTagStatus tagStatus) {
        this.tagStatus = tagStatus;
    }

    public RfidTrackingStatus getTrackingStatus() {
        return trackingStatus;
    }

    public void setTrackingStatus(RfidTrackingStatus trackingStatus) {
        this.trackingStatus = trackingStatus;
    }

    public ZonedDateTime getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(ZonedDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }

    public ZonedDateTime getLastSeenAt() {
        return lastSeenAt;
    }

    public void setLastSeenAt(ZonedDateTime lastSeenAt) {
        this.lastSeenAt = lastSeenAt;
    }

    public Integer getLastSignalStrength() {
        return lastSignalStrength;
    }

    public void setLastSignalStrength(Integer lastSignalStrength) {
        this.lastSignalStrength = lastSignalStrength;
    }

    public RfidEventType getLastEventType() {
        return lastEventType;
    }

    public void setLastEventType(RfidEventType lastEventType) {
        this.lastEventType = lastEventType;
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

    public EquipmentDTO getEquipment() {
        return equipment;
    }

    public void setEquipment(EquipmentDTO equipment) {
        this.equipment = equipment;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    public FixedAssetDTO getFixedAsset() {
        return fixedAsset;
    }

    public void setFixedAsset(FixedAssetDTO fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    public FunctionalLocationDTO getLastKnownFunctionalLocation() {
        return lastKnownFunctionalLocation;
    }

    public void setLastKnownFunctionalLocation(FunctionalLocationDTO lastKnownFunctionalLocation) {
        this.lastKnownFunctionalLocation = lastKnownFunctionalLocation;
    }

    public WarehouseDTO getLastKnownWarehouse() {
        return lastKnownWarehouse;
    }

    public void setLastKnownWarehouse(WarehouseDTO lastKnownWarehouse) {
        this.lastKnownWarehouse = lastKnownWarehouse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RfidTagDTO)) {
            return false;
        }

        RfidTagDTO rfidTagDTO = (RfidTagDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, rfidTagDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidTagDTO{" +
            "id=" + getId() +
            ", tagUid='" + getTagUid() + "'" +
            ", tid='" + getTid() + "'" +
            ", tagType='" + getTagType() + "'" +
            ", goodsType='" + getGoodsType() + "'" +
            ", goodsCode='" + getGoodsCode() + "'" +
            ", goodsName='" + getGoodsName() + "'" +
            ", tagStatus='" + getTagStatus() + "'" +
            ", trackingStatus='" + getTrackingStatus() + "'" +
            ", registeredAt='" + getRegisteredAt() + "'" +
            ", lastSeenAt='" + getLastSeenAt() + "'" +
            ", lastSignalStrength=" + getLastSignalStrength() +
            ", lastEventType='" + getLastEventType() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", equipment=" + getEquipment() +
            ", materialInventory=" + getMaterialInventory() +
            ", fixedAsset=" + getFixedAsset() +
            ", lastKnownFunctionalLocation=" + getLastKnownFunctionalLocation() +
            ", lastKnownWarehouse=" + getLastKnownWarehouse() +
            "}";
    }
}
