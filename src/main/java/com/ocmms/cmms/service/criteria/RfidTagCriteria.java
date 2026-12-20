package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidGoodsType;
import com.ocmms.cmms.domain.enumeration.RfidTagStatus;
import com.ocmms.cmms.domain.enumeration.RfidTagType;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.RfidTag} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.RfidTagResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /rfid-tags?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidTagCriteria implements Serializable, Criteria {

    /**
     * Class for filtering RfidTagType
     */
    public static class RfidTagTypeFilter extends Filter<RfidTagType> {

        public RfidTagTypeFilter() {}

        public RfidTagTypeFilter(RfidTagTypeFilter filter) {
            super(filter);
        }

        @Override
        public RfidTagTypeFilter copy() {
            return new RfidTagTypeFilter(this);
        }
    }

    /**
     * Class for filtering RfidGoodsType
     */
    public static class RfidGoodsTypeFilter extends Filter<RfidGoodsType> {

        public RfidGoodsTypeFilter() {}

        public RfidGoodsTypeFilter(RfidGoodsTypeFilter filter) {
            super(filter);
        }

        @Override
        public RfidGoodsTypeFilter copy() {
            return new RfidGoodsTypeFilter(this);
        }
    }

    /**
     * Class for filtering RfidTagStatus
     */
    public static class RfidTagStatusFilter extends Filter<RfidTagStatus> {

        public RfidTagStatusFilter() {}

        public RfidTagStatusFilter(RfidTagStatusFilter filter) {
            super(filter);
        }

        @Override
        public RfidTagStatusFilter copy() {
            return new RfidTagStatusFilter(this);
        }
    }

    /**
     * Class for filtering RfidTrackingStatus
     */
    public static class RfidTrackingStatusFilter extends Filter<RfidTrackingStatus> {

        public RfidTrackingStatusFilter() {}

        public RfidTrackingStatusFilter(RfidTrackingStatusFilter filter) {
            super(filter);
        }

        @Override
        public RfidTrackingStatusFilter copy() {
            return new RfidTrackingStatusFilter(this);
        }
    }

    /**
     * Class for filtering RfidEventType
     */
    public static class RfidEventTypeFilter extends Filter<RfidEventType> {

        public RfidEventTypeFilter() {}

        public RfidEventTypeFilter(RfidEventTypeFilter filter) {
            super(filter);
        }

        @Override
        public RfidEventTypeFilter copy() {
            return new RfidEventTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter tagUid;

    private StringFilter tid;

    private RfidTagTypeFilter tagType;

    private RfidGoodsTypeFilter goodsType;

    private StringFilter goodsCode;

    private StringFilter goodsName;

    private RfidTagStatusFilter tagStatus;

    private RfidTrackingStatusFilter trackingStatus;

    private ZonedDateTimeFilter registeredAt;

    private ZonedDateTimeFilter lastSeenAt;

    private IntegerFilter lastSignalStrength;

    private RfidEventTypeFilter lastEventType;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter equipmentId;

    private LongFilter materialInventoryId;

    private LongFilter fixedAssetId;

    private LongFilter lastKnownFunctionalLocationId;

    private LongFilter lastKnownWarehouseId;

    private Boolean distinct;

    public RfidTagCriteria() {}

    public RfidTagCriteria(RfidTagCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.tagUid = other.optionalTagUid().map(StringFilter::copy).orElse(null);
        this.tid = other.optionalTid().map(StringFilter::copy).orElse(null);
        this.tagType = other.optionalTagType().map(RfidTagTypeFilter::copy).orElse(null);
        this.goodsType = other.optionalGoodsType().map(RfidGoodsTypeFilter::copy).orElse(null);
        this.goodsCode = other.optionalGoodsCode().map(StringFilter::copy).orElse(null);
        this.goodsName = other.optionalGoodsName().map(StringFilter::copy).orElse(null);
        this.tagStatus = other.optionalTagStatus().map(RfidTagStatusFilter::copy).orElse(null);
        this.trackingStatus = other.optionalTrackingStatus().map(RfidTrackingStatusFilter::copy).orElse(null);
        this.registeredAt = other.optionalRegisteredAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.lastSeenAt = other.optionalLastSeenAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.lastSignalStrength = other.optionalLastSignalStrength().map(IntegerFilter::copy).orElse(null);
        this.lastEventType = other.optionalLastEventType().map(RfidEventTypeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.equipmentId = other.optionalEquipmentId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.fixedAssetId = other.optionalFixedAssetId().map(LongFilter::copy).orElse(null);
        this.lastKnownFunctionalLocationId = other.optionalLastKnownFunctionalLocationId().map(LongFilter::copy).orElse(null);
        this.lastKnownWarehouseId = other.optionalLastKnownWarehouseId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public RfidTagCriteria copy() {
        return new RfidTagCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getTagUid() {
        return tagUid;
    }

    public Optional<StringFilter> optionalTagUid() {
        return Optional.ofNullable(tagUid);
    }

    public StringFilter tagUid() {
        if (tagUid == null) {
            setTagUid(new StringFilter());
        }
        return tagUid;
    }

    public void setTagUid(StringFilter tagUid) {
        this.tagUid = tagUid;
    }

    public StringFilter getTid() {
        return tid;
    }

    public Optional<StringFilter> optionalTid() {
        return Optional.ofNullable(tid);
    }

    public StringFilter tid() {
        if (tid == null) {
            setTid(new StringFilter());
        }
        return tid;
    }

    public void setTid(StringFilter tid) {
        this.tid = tid;
    }

    public RfidTagTypeFilter getTagType() {
        return tagType;
    }

    public Optional<RfidTagTypeFilter> optionalTagType() {
        return Optional.ofNullable(tagType);
    }

    public RfidTagTypeFilter tagType() {
        if (tagType == null) {
            setTagType(new RfidTagTypeFilter());
        }
        return tagType;
    }

    public void setTagType(RfidTagTypeFilter tagType) {
        this.tagType = tagType;
    }

    public RfidGoodsTypeFilter getGoodsType() {
        return goodsType;
    }

    public Optional<RfidGoodsTypeFilter> optionalGoodsType() {
        return Optional.ofNullable(goodsType);
    }

    public RfidGoodsTypeFilter goodsType() {
        if (goodsType == null) {
            setGoodsType(new RfidGoodsTypeFilter());
        }
        return goodsType;
    }

    public void setGoodsType(RfidGoodsTypeFilter goodsType) {
        this.goodsType = goodsType;
    }

    public StringFilter getGoodsCode() {
        return goodsCode;
    }

    public Optional<StringFilter> optionalGoodsCode() {
        return Optional.ofNullable(goodsCode);
    }

    public StringFilter goodsCode() {
        if (goodsCode == null) {
            setGoodsCode(new StringFilter());
        }
        return goodsCode;
    }

    public void setGoodsCode(StringFilter goodsCode) {
        this.goodsCode = goodsCode;
    }

    public StringFilter getGoodsName() {
        return goodsName;
    }

    public Optional<StringFilter> optionalGoodsName() {
        return Optional.ofNullable(goodsName);
    }

    public StringFilter goodsName() {
        if (goodsName == null) {
            setGoodsName(new StringFilter());
        }
        return goodsName;
    }

    public void setGoodsName(StringFilter goodsName) {
        this.goodsName = goodsName;
    }

    public RfidTagStatusFilter getTagStatus() {
        return tagStatus;
    }

    public Optional<RfidTagStatusFilter> optionalTagStatus() {
        return Optional.ofNullable(tagStatus);
    }

    public RfidTagStatusFilter tagStatus() {
        if (tagStatus == null) {
            setTagStatus(new RfidTagStatusFilter());
        }
        return tagStatus;
    }

    public void setTagStatus(RfidTagStatusFilter tagStatus) {
        this.tagStatus = tagStatus;
    }

    public RfidTrackingStatusFilter getTrackingStatus() {
        return trackingStatus;
    }

    public Optional<RfidTrackingStatusFilter> optionalTrackingStatus() {
        return Optional.ofNullable(trackingStatus);
    }

    public RfidTrackingStatusFilter trackingStatus() {
        if (trackingStatus == null) {
            setTrackingStatus(new RfidTrackingStatusFilter());
        }
        return trackingStatus;
    }

    public void setTrackingStatus(RfidTrackingStatusFilter trackingStatus) {
        this.trackingStatus = trackingStatus;
    }

    public ZonedDateTimeFilter getRegisteredAt() {
        return registeredAt;
    }

    public Optional<ZonedDateTimeFilter> optionalRegisteredAt() {
        return Optional.ofNullable(registeredAt);
    }

    public ZonedDateTimeFilter registeredAt() {
        if (registeredAt == null) {
            setRegisteredAt(new ZonedDateTimeFilter());
        }
        return registeredAt;
    }

    public void setRegisteredAt(ZonedDateTimeFilter registeredAt) {
        this.registeredAt = registeredAt;
    }

    public ZonedDateTimeFilter getLastSeenAt() {
        return lastSeenAt;
    }

    public Optional<ZonedDateTimeFilter> optionalLastSeenAt() {
        return Optional.ofNullable(lastSeenAt);
    }

    public ZonedDateTimeFilter lastSeenAt() {
        if (lastSeenAt == null) {
            setLastSeenAt(new ZonedDateTimeFilter());
        }
        return lastSeenAt;
    }

    public void setLastSeenAt(ZonedDateTimeFilter lastSeenAt) {
        this.lastSeenAt = lastSeenAt;
    }

    public IntegerFilter getLastSignalStrength() {
        return lastSignalStrength;
    }

    public Optional<IntegerFilter> optionalLastSignalStrength() {
        return Optional.ofNullable(lastSignalStrength);
    }

    public IntegerFilter lastSignalStrength() {
        if (lastSignalStrength == null) {
            setLastSignalStrength(new IntegerFilter());
        }
        return lastSignalStrength;
    }

    public void setLastSignalStrength(IntegerFilter lastSignalStrength) {
        this.lastSignalStrength = lastSignalStrength;
    }

    public RfidEventTypeFilter getLastEventType() {
        return lastEventType;
    }

    public Optional<RfidEventTypeFilter> optionalLastEventType() {
        return Optional.ofNullable(lastEventType);
    }

    public RfidEventTypeFilter lastEventType() {
        if (lastEventType == null) {
            setLastEventType(new RfidEventTypeFilter());
        }
        return lastEventType;
    }

    public void setLastEventType(RfidEventTypeFilter lastEventType) {
        this.lastEventType = lastEventType;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getEquipmentId() {
        return equipmentId;
    }

    public Optional<LongFilter> optionalEquipmentId() {
        return Optional.ofNullable(equipmentId);
    }

    public LongFilter equipmentId() {
        if (equipmentId == null) {
            setEquipmentId(new LongFilter());
        }
        return equipmentId;
    }

    public void setEquipmentId(LongFilter equipmentId) {
        this.equipmentId = equipmentId;
    }

    public LongFilter getMaterialInventoryId() {
        return materialInventoryId;
    }

    public Optional<LongFilter> optionalMaterialInventoryId() {
        return Optional.ofNullable(materialInventoryId);
    }

    public LongFilter materialInventoryId() {
        if (materialInventoryId == null) {
            setMaterialInventoryId(new LongFilter());
        }
        return materialInventoryId;
    }

    public void setMaterialInventoryId(LongFilter materialInventoryId) {
        this.materialInventoryId = materialInventoryId;
    }

    public LongFilter getFixedAssetId() {
        return fixedAssetId;
    }

    public Optional<LongFilter> optionalFixedAssetId() {
        return Optional.ofNullable(fixedAssetId);
    }

    public LongFilter fixedAssetId() {
        if (fixedAssetId == null) {
            setFixedAssetId(new LongFilter());
        }
        return fixedAssetId;
    }

    public void setFixedAssetId(LongFilter fixedAssetId) {
        this.fixedAssetId = fixedAssetId;
    }

    public LongFilter getLastKnownFunctionalLocationId() {
        return lastKnownFunctionalLocationId;
    }

    public Optional<LongFilter> optionalLastKnownFunctionalLocationId() {
        return Optional.ofNullable(lastKnownFunctionalLocationId);
    }

    public LongFilter lastKnownFunctionalLocationId() {
        if (lastKnownFunctionalLocationId == null) {
            setLastKnownFunctionalLocationId(new LongFilter());
        }
        return lastKnownFunctionalLocationId;
    }

    public void setLastKnownFunctionalLocationId(LongFilter lastKnownFunctionalLocationId) {
        this.lastKnownFunctionalLocationId = lastKnownFunctionalLocationId;
    }

    public LongFilter getLastKnownWarehouseId() {
        return lastKnownWarehouseId;
    }

    public Optional<LongFilter> optionalLastKnownWarehouseId() {
        return Optional.ofNullable(lastKnownWarehouseId);
    }

    public LongFilter lastKnownWarehouseId() {
        if (lastKnownWarehouseId == null) {
            setLastKnownWarehouseId(new LongFilter());
        }
        return lastKnownWarehouseId;
    }

    public void setLastKnownWarehouseId(LongFilter lastKnownWarehouseId) {
        this.lastKnownWarehouseId = lastKnownWarehouseId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final RfidTagCriteria that = (RfidTagCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(tagUid, that.tagUid) &&
            Objects.equals(tid, that.tid) &&
            Objects.equals(tagType, that.tagType) &&
            Objects.equals(goodsType, that.goodsType) &&
            Objects.equals(goodsCode, that.goodsCode) &&
            Objects.equals(goodsName, that.goodsName) &&
            Objects.equals(tagStatus, that.tagStatus) &&
            Objects.equals(trackingStatus, that.trackingStatus) &&
            Objects.equals(registeredAt, that.registeredAt) &&
            Objects.equals(lastSeenAt, that.lastSeenAt) &&
            Objects.equals(lastSignalStrength, that.lastSignalStrength) &&
            Objects.equals(lastEventType, that.lastEventType) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(equipmentId, that.equipmentId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(fixedAssetId, that.fixedAssetId) &&
            Objects.equals(lastKnownFunctionalLocationId, that.lastKnownFunctionalLocationId) &&
            Objects.equals(lastKnownWarehouseId, that.lastKnownWarehouseId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            tagUid,
            tid,
            tagType,
            goodsType,
            goodsCode,
            goodsName,
            tagStatus,
            trackingStatus,
            registeredAt,
            lastSeenAt,
            lastSignalStrength,
            lastEventType,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            equipmentId,
            materialInventoryId,
            fixedAssetId,
            lastKnownFunctionalLocationId,
            lastKnownWarehouseId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidTagCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTagUid().map(f -> "tagUid=" + f + ", ").orElse("") +
            optionalTid().map(f -> "tid=" + f + ", ").orElse("") +
            optionalTagType().map(f -> "tagType=" + f + ", ").orElse("") +
            optionalGoodsType().map(f -> "goodsType=" + f + ", ").orElse("") +
            optionalGoodsCode().map(f -> "goodsCode=" + f + ", ").orElse("") +
            optionalGoodsName().map(f -> "goodsName=" + f + ", ").orElse("") +
            optionalTagStatus().map(f -> "tagStatus=" + f + ", ").orElse("") +
            optionalTrackingStatus().map(f -> "trackingStatus=" + f + ", ").orElse("") +
            optionalRegisteredAt().map(f -> "registeredAt=" + f + ", ").orElse("") +
            optionalLastSeenAt().map(f -> "lastSeenAt=" + f + ", ").orElse("") +
            optionalLastSignalStrength().map(f -> "lastSignalStrength=" + f + ", ").orElse("") +
            optionalLastEventType().map(f -> "lastEventType=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalEquipmentId().map(f -> "equipmentId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalFixedAssetId().map(f -> "fixedAssetId=" + f + ", ").orElse("") +
            optionalLastKnownFunctionalLocationId().map(f -> "lastKnownFunctionalLocationId=" + f + ", ").orElse("") +
            optionalLastKnownWarehouseId().map(f -> "lastKnownWarehouseId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
