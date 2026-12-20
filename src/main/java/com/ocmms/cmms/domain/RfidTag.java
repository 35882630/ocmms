package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidGoodsType;
import com.ocmms.cmms.domain.enumeration.RfidTagStatus;
import com.ocmms.cmms.domain.enumeration.RfidTagType;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A RfidTag.
 */
@Entity
@Table(name = "rfid_tag")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidTag extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "tag_uid", nullable = false, unique = true)
    private String tagUid;

    @Column(name = "tid")
    private String tid;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tag_type", nullable = false)
    private RfidTagType tagType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "goods_type", nullable = false)
    private RfidGoodsType goodsType;

    @NotNull
    @Column(name = "goods_code", nullable = false)
    private String goodsCode;

    @NotNull
    @Column(name = "goods_name", nullable = false)
    private String goodsName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tag_status", nullable = false)
    private RfidTagStatus tagStatus;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tracking_status", nullable = false)
    private RfidTrackingStatus trackingStatus;

    @NotNull
    @Column(name = "registered_at", nullable = false)
    private ZonedDateTime registeredAt;

    @Column(name = "last_seen_at")
    private ZonedDateTime lastSeenAt;

    @Column(name = "last_signal_strength")
    private Integer lastSignalStrength;

    @Enumerated(EnumType.STRING)
    @Column(name = "last_event_type")
    private RfidEventType lastEventType;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "manufacturer",
            "plantSection",
            "equipmentCategory",
            "equipmentType",
            "plantLocation",
            "weightUom",
            "procurementInformation",
            "ehssCriticalType",
            "regulatoryType",
            "equipmentStatus",
            "owner",
            "fixedAsset",
            "materialInventory",
            "workTasks",
        },
        allowSetters = true
    )
    private Equipment equipment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "owner",
            "abcIndicator",
            "unitOfMeasure",
            "materialType",
            "materialDiscipline",
            "materialCategory",
            "instockType",
            "unspscCode",
            "materialInstocks",
        },
        allowSetters = true
    )
    private MaterialInventory materialInventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "assetStatus", "assetType", "organization", "focalPoint", "capitalizedCurrency", "costCenter" },
        allowSetters = true
    )
    private FixedAsset fixedAsset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation", "workTasks" },
        allowSetters = true
    )
    private FunctionalLocation lastKnownFunctionalLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    private Warehouse lastKnownWarehouse;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RfidTag id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTagUid() {
        return this.tagUid;
    }

    public RfidTag tagUid(String tagUid) {
        this.setTagUid(tagUid);
        return this;
    }

    public void setTagUid(String tagUid) {
        this.tagUid = tagUid;
    }

    public String getTid() {
        return this.tid;
    }

    public RfidTag tid(String tid) {
        this.setTid(tid);
        return this;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    public RfidTagType getTagType() {
        return this.tagType;
    }

    public RfidTag tagType(RfidTagType tagType) {
        this.setTagType(tagType);
        return this;
    }

    public void setTagType(RfidTagType tagType) {
        this.tagType = tagType;
    }

    public RfidGoodsType getGoodsType() {
        return this.goodsType;
    }

    public RfidTag goodsType(RfidGoodsType goodsType) {
        this.setGoodsType(goodsType);
        return this;
    }

    public void setGoodsType(RfidGoodsType goodsType) {
        this.goodsType = goodsType;
    }

    public String getGoodsCode() {
        return this.goodsCode;
    }

    public RfidTag goodsCode(String goodsCode) {
        this.setGoodsCode(goodsCode);
        return this;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public RfidTag goodsName(String goodsName) {
        this.setGoodsName(goodsName);
        return this;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public RfidTagStatus getTagStatus() {
        return this.tagStatus;
    }

    public RfidTag tagStatus(RfidTagStatus tagStatus) {
        this.setTagStatus(tagStatus);
        return this;
    }

    public void setTagStatus(RfidTagStatus tagStatus) {
        this.tagStatus = tagStatus;
    }

    public RfidTrackingStatus getTrackingStatus() {
        return this.trackingStatus;
    }

    public RfidTag trackingStatus(RfidTrackingStatus trackingStatus) {
        this.setTrackingStatus(trackingStatus);
        return this;
    }

    public void setTrackingStatus(RfidTrackingStatus trackingStatus) {
        this.trackingStatus = trackingStatus;
    }

    public ZonedDateTime getRegisteredAt() {
        return this.registeredAt;
    }

    public RfidTag registeredAt(ZonedDateTime registeredAt) {
        this.setRegisteredAt(registeredAt);
        return this;
    }

    public void setRegisteredAt(ZonedDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }

    public ZonedDateTime getLastSeenAt() {
        return this.lastSeenAt;
    }

    public RfidTag lastSeenAt(ZonedDateTime lastSeenAt) {
        this.setLastSeenAt(lastSeenAt);
        return this;
    }

    public void setLastSeenAt(ZonedDateTime lastSeenAt) {
        this.lastSeenAt = lastSeenAt;
    }

    public Integer getLastSignalStrength() {
        return this.lastSignalStrength;
    }

    public RfidTag lastSignalStrength(Integer lastSignalStrength) {
        this.setLastSignalStrength(lastSignalStrength);
        return this;
    }

    public void setLastSignalStrength(Integer lastSignalStrength) {
        this.lastSignalStrength = lastSignalStrength;
    }

    public RfidEventType getLastEventType() {
        return this.lastEventType;
    }

    public RfidTag lastEventType(RfidEventType lastEventType) {
        this.setLastEventType(lastEventType);
        return this;
    }

    public void setLastEventType(RfidEventType lastEventType) {
        this.lastEventType = lastEventType;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public RfidTag createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public RfidTag createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public RfidTag lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public RfidTag lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public RfidTag setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public RfidTag equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public MaterialInventory getMaterialInventory() {
        return this.materialInventory;
    }

    public void setMaterialInventory(MaterialInventory materialInventory) {
        this.materialInventory = materialInventory;
    }

    public RfidTag materialInventory(MaterialInventory materialInventory) {
        this.setMaterialInventory(materialInventory);
        return this;
    }

    public FixedAsset getFixedAsset() {
        return this.fixedAsset;
    }

    public void setFixedAsset(FixedAsset fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    public RfidTag fixedAsset(FixedAsset fixedAsset) {
        this.setFixedAsset(fixedAsset);
        return this;
    }

    public FunctionalLocation getLastKnownFunctionalLocation() {
        return this.lastKnownFunctionalLocation;
    }

    public void setLastKnownFunctionalLocation(FunctionalLocation functionalLocation) {
        this.lastKnownFunctionalLocation = functionalLocation;
    }

    public RfidTag lastKnownFunctionalLocation(FunctionalLocation functionalLocation) {
        this.setLastKnownFunctionalLocation(functionalLocation);
        return this;
    }

    public Warehouse getLastKnownWarehouse() {
        return this.lastKnownWarehouse;
    }

    public void setLastKnownWarehouse(Warehouse warehouse) {
        this.lastKnownWarehouse = warehouse;
    }

    public RfidTag lastKnownWarehouse(Warehouse warehouse) {
        this.setLastKnownWarehouse(warehouse);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RfidTag)) {
            return false;
        }
        return getId() != null && getId().equals(((RfidTag) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidTag{" +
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
            "}";
    }
}
