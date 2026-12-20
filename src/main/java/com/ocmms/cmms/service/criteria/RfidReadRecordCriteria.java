package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidProcessingStatus;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.RfidReadRecord} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.RfidReadRecordResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /rfid-read-records?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidReadRecordCriteria implements Serializable, Criteria {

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

    /**
     * Class for filtering RfidProcessingStatus
     */
    public static class RfidProcessingStatusFilter extends Filter<RfidProcessingStatus> {

        public RfidProcessingStatusFilter() {}

        public RfidProcessingStatusFilter(RfidProcessingStatusFilter filter) {
            super(filter);
        }

        @Override
        public RfidProcessingStatusFilter copy() {
            return new RfidProcessingStatusFilter(this);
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

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter sourceEventId;

    private StringFilter tagUid;

    private RfidEventTypeFilter eventType;

    private ZonedDateTimeFilter readAt;

    private ZonedDateTimeFilter receivedAt;

    private IntegerFilter antennaNumber;

    private IntegerFilter signalStrength;

    private BigDecimalFilter frequencyMhz;

    private RfidProcessingStatusFilter processingStatus;

    private StringFilter processingMessage;

    private RfidTrackingStatusFilter trackingStatusSnapshot;

    private StringFilter locationNameAtRead;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter rfidTagId;

    private LongFilter functionalLocationAtReadId;

    private LongFilter warehouseAtReadId;

    private LongFilter terminalId;

    private LongFilter equipmentId;

    private LongFilter memberId;

    private LongFilter accessControlDoorId;

    private Boolean distinct;

    public RfidReadRecordCriteria() {}

    public RfidReadRecordCriteria(RfidReadRecordCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.sourceEventId = other.optionalSourceEventId().map(StringFilter::copy).orElse(null);
        this.tagUid = other.optionalTagUid().map(StringFilter::copy).orElse(null);
        this.eventType = other.optionalEventType().map(RfidEventTypeFilter::copy).orElse(null);
        this.readAt = other.optionalReadAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.receivedAt = other.optionalReceivedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.antennaNumber = other.optionalAntennaNumber().map(IntegerFilter::copy).orElse(null);
        this.signalStrength = other.optionalSignalStrength().map(IntegerFilter::copy).orElse(null);
        this.frequencyMhz = other.optionalFrequencyMhz().map(BigDecimalFilter::copy).orElse(null);
        this.processingStatus = other.optionalProcessingStatus().map(RfidProcessingStatusFilter::copy).orElse(null);
        this.processingMessage = other.optionalProcessingMessage().map(StringFilter::copy).orElse(null);
        this.trackingStatusSnapshot = other.optionalTrackingStatusSnapshot().map(RfidTrackingStatusFilter::copy).orElse(null);
        this.locationNameAtRead = other.optionalLocationNameAtRead().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.rfidTagId = other.optionalRfidTagId().map(LongFilter::copy).orElse(null);
        this.functionalLocationAtReadId = other.optionalFunctionalLocationAtReadId().map(LongFilter::copy).orElse(null);
        this.warehouseAtReadId = other.optionalWarehouseAtReadId().map(LongFilter::copy).orElse(null);
        this.terminalId = other.optionalTerminalId().map(LongFilter::copy).orElse(null);
        this.equipmentId = other.optionalEquipmentId().map(LongFilter::copy).orElse(null);
        this.memberId = other.optionalMemberId().map(LongFilter::copy).orElse(null);
        this.accessControlDoorId = other.optionalAccessControlDoorId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public RfidReadRecordCriteria copy() {
        return new RfidReadRecordCriteria(this);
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

    public StringFilter getSourceEventId() {
        return sourceEventId;
    }

    public Optional<StringFilter> optionalSourceEventId() {
        return Optional.ofNullable(sourceEventId);
    }

    public StringFilter sourceEventId() {
        if (sourceEventId == null) {
            setSourceEventId(new StringFilter());
        }
        return sourceEventId;
    }

    public void setSourceEventId(StringFilter sourceEventId) {
        this.sourceEventId = sourceEventId;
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

    public RfidEventTypeFilter getEventType() {
        return eventType;
    }

    public Optional<RfidEventTypeFilter> optionalEventType() {
        return Optional.ofNullable(eventType);
    }

    public RfidEventTypeFilter eventType() {
        if (eventType == null) {
            setEventType(new RfidEventTypeFilter());
        }
        return eventType;
    }

    public void setEventType(RfidEventTypeFilter eventType) {
        this.eventType = eventType;
    }

    public ZonedDateTimeFilter getReadAt() {
        return readAt;
    }

    public Optional<ZonedDateTimeFilter> optionalReadAt() {
        return Optional.ofNullable(readAt);
    }

    public ZonedDateTimeFilter readAt() {
        if (readAt == null) {
            setReadAt(new ZonedDateTimeFilter());
        }
        return readAt;
    }

    public void setReadAt(ZonedDateTimeFilter readAt) {
        this.readAt = readAt;
    }

    public ZonedDateTimeFilter getReceivedAt() {
        return receivedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalReceivedAt() {
        return Optional.ofNullable(receivedAt);
    }

    public ZonedDateTimeFilter receivedAt() {
        if (receivedAt == null) {
            setReceivedAt(new ZonedDateTimeFilter());
        }
        return receivedAt;
    }

    public void setReceivedAt(ZonedDateTimeFilter receivedAt) {
        this.receivedAt = receivedAt;
    }

    public IntegerFilter getAntennaNumber() {
        return antennaNumber;
    }

    public Optional<IntegerFilter> optionalAntennaNumber() {
        return Optional.ofNullable(antennaNumber);
    }

    public IntegerFilter antennaNumber() {
        if (antennaNumber == null) {
            setAntennaNumber(new IntegerFilter());
        }
        return antennaNumber;
    }

    public void setAntennaNumber(IntegerFilter antennaNumber) {
        this.antennaNumber = antennaNumber;
    }

    public IntegerFilter getSignalStrength() {
        return signalStrength;
    }

    public Optional<IntegerFilter> optionalSignalStrength() {
        return Optional.ofNullable(signalStrength);
    }

    public IntegerFilter signalStrength() {
        if (signalStrength == null) {
            setSignalStrength(new IntegerFilter());
        }
        return signalStrength;
    }

    public void setSignalStrength(IntegerFilter signalStrength) {
        this.signalStrength = signalStrength;
    }

    public BigDecimalFilter getFrequencyMhz() {
        return frequencyMhz;
    }

    public Optional<BigDecimalFilter> optionalFrequencyMhz() {
        return Optional.ofNullable(frequencyMhz);
    }

    public BigDecimalFilter frequencyMhz() {
        if (frequencyMhz == null) {
            setFrequencyMhz(new BigDecimalFilter());
        }
        return frequencyMhz;
    }

    public void setFrequencyMhz(BigDecimalFilter frequencyMhz) {
        this.frequencyMhz = frequencyMhz;
    }

    public RfidProcessingStatusFilter getProcessingStatus() {
        return processingStatus;
    }

    public Optional<RfidProcessingStatusFilter> optionalProcessingStatus() {
        return Optional.ofNullable(processingStatus);
    }

    public RfidProcessingStatusFilter processingStatus() {
        if (processingStatus == null) {
            setProcessingStatus(new RfidProcessingStatusFilter());
        }
        return processingStatus;
    }

    public void setProcessingStatus(RfidProcessingStatusFilter processingStatus) {
        this.processingStatus = processingStatus;
    }

    public StringFilter getProcessingMessage() {
        return processingMessage;
    }

    public Optional<StringFilter> optionalProcessingMessage() {
        return Optional.ofNullable(processingMessage);
    }

    public StringFilter processingMessage() {
        if (processingMessage == null) {
            setProcessingMessage(new StringFilter());
        }
        return processingMessage;
    }

    public void setProcessingMessage(StringFilter processingMessage) {
        this.processingMessage = processingMessage;
    }

    public RfidTrackingStatusFilter getTrackingStatusSnapshot() {
        return trackingStatusSnapshot;
    }

    public Optional<RfidTrackingStatusFilter> optionalTrackingStatusSnapshot() {
        return Optional.ofNullable(trackingStatusSnapshot);
    }

    public RfidTrackingStatusFilter trackingStatusSnapshot() {
        if (trackingStatusSnapshot == null) {
            setTrackingStatusSnapshot(new RfidTrackingStatusFilter());
        }
        return trackingStatusSnapshot;
    }

    public void setTrackingStatusSnapshot(RfidTrackingStatusFilter trackingStatusSnapshot) {
        this.trackingStatusSnapshot = trackingStatusSnapshot;
    }

    public StringFilter getLocationNameAtRead() {
        return locationNameAtRead;
    }

    public Optional<StringFilter> optionalLocationNameAtRead() {
        return Optional.ofNullable(locationNameAtRead);
    }

    public StringFilter locationNameAtRead() {
        if (locationNameAtRead == null) {
            setLocationNameAtRead(new StringFilter());
        }
        return locationNameAtRead;
    }

    public void setLocationNameAtRead(StringFilter locationNameAtRead) {
        this.locationNameAtRead = locationNameAtRead;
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

    public LongFilter getRfidTagId() {
        return rfidTagId;
    }

    public Optional<LongFilter> optionalRfidTagId() {
        return Optional.ofNullable(rfidTagId);
    }

    public LongFilter rfidTagId() {
        if (rfidTagId == null) {
            setRfidTagId(new LongFilter());
        }
        return rfidTagId;
    }

    public void setRfidTagId(LongFilter rfidTagId) {
        this.rfidTagId = rfidTagId;
    }

    public LongFilter getFunctionalLocationAtReadId() {
        return functionalLocationAtReadId;
    }

    public Optional<LongFilter> optionalFunctionalLocationAtReadId() {
        return Optional.ofNullable(functionalLocationAtReadId);
    }

    public LongFilter functionalLocationAtReadId() {
        if (functionalLocationAtReadId == null) {
            setFunctionalLocationAtReadId(new LongFilter());
        }
        return functionalLocationAtReadId;
    }

    public void setFunctionalLocationAtReadId(LongFilter functionalLocationAtReadId) {
        this.functionalLocationAtReadId = functionalLocationAtReadId;
    }

    public LongFilter getWarehouseAtReadId() {
        return warehouseAtReadId;
    }

    public Optional<LongFilter> optionalWarehouseAtReadId() {
        return Optional.ofNullable(warehouseAtReadId);
    }

    public LongFilter warehouseAtReadId() {
        if (warehouseAtReadId == null) {
            setWarehouseAtReadId(new LongFilter());
        }
        return warehouseAtReadId;
    }

    public void setWarehouseAtReadId(LongFilter warehouseAtReadId) {
        this.warehouseAtReadId = warehouseAtReadId;
    }

    public LongFilter getTerminalId() {
        return terminalId;
    }

    public Optional<LongFilter> optionalTerminalId() {
        return Optional.ofNullable(terminalId);
    }

    public LongFilter terminalId() {
        if (terminalId == null) {
            setTerminalId(new LongFilter());
        }
        return terminalId;
    }

    public void setTerminalId(LongFilter terminalId) {
        this.terminalId = terminalId;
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

    public LongFilter getMemberId() {
        return memberId;
    }

    public Optional<LongFilter> optionalMemberId() {
        return Optional.ofNullable(memberId);
    }

    public LongFilter memberId() {
        if (memberId == null) {
            setMemberId(new LongFilter());
        }
        return memberId;
    }

    public void setMemberId(LongFilter memberId) {
        this.memberId = memberId;
    }

    public LongFilter getAccessControlDoorId() {
        return accessControlDoorId;
    }

    public Optional<LongFilter> optionalAccessControlDoorId() {
        return Optional.ofNullable(accessControlDoorId);
    }

    public LongFilter accessControlDoorId() {
        if (accessControlDoorId == null) {
            setAccessControlDoorId(new LongFilter());
        }
        return accessControlDoorId;
    }

    public void setAccessControlDoorId(LongFilter accessControlDoorId) {
        this.accessControlDoorId = accessControlDoorId;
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
        final RfidReadRecordCriteria that = (RfidReadRecordCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(sourceEventId, that.sourceEventId) &&
            Objects.equals(tagUid, that.tagUid) &&
            Objects.equals(eventType, that.eventType) &&
            Objects.equals(readAt, that.readAt) &&
            Objects.equals(receivedAt, that.receivedAt) &&
            Objects.equals(antennaNumber, that.antennaNumber) &&
            Objects.equals(signalStrength, that.signalStrength) &&
            Objects.equals(frequencyMhz, that.frequencyMhz) &&
            Objects.equals(processingStatus, that.processingStatus) &&
            Objects.equals(processingMessage, that.processingMessage) &&
            Objects.equals(trackingStatusSnapshot, that.trackingStatusSnapshot) &&
            Objects.equals(locationNameAtRead, that.locationNameAtRead) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(rfidTagId, that.rfidTagId) &&
            Objects.equals(functionalLocationAtReadId, that.functionalLocationAtReadId) &&
            Objects.equals(warehouseAtReadId, that.warehouseAtReadId) &&
            Objects.equals(terminalId, that.terminalId) &&
            Objects.equals(equipmentId, that.equipmentId) &&
            Objects.equals(memberId, that.memberId) &&
            Objects.equals(accessControlDoorId, that.accessControlDoorId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            sourceEventId,
            tagUid,
            eventType,
            readAt,
            receivedAt,
            antennaNumber,
            signalStrength,
            frequencyMhz,
            processingStatus,
            processingMessage,
            trackingStatusSnapshot,
            locationNameAtRead,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            rfidTagId,
            functionalLocationAtReadId,
            warehouseAtReadId,
            terminalId,
            equipmentId,
            memberId,
            accessControlDoorId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidReadRecordCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSourceEventId().map(f -> "sourceEventId=" + f + ", ").orElse("") +
            optionalTagUid().map(f -> "tagUid=" + f + ", ").orElse("") +
            optionalEventType().map(f -> "eventType=" + f + ", ").orElse("") +
            optionalReadAt().map(f -> "readAt=" + f + ", ").orElse("") +
            optionalReceivedAt().map(f -> "receivedAt=" + f + ", ").orElse("") +
            optionalAntennaNumber().map(f -> "antennaNumber=" + f + ", ").orElse("") +
            optionalSignalStrength().map(f -> "signalStrength=" + f + ", ").orElse("") +
            optionalFrequencyMhz().map(f -> "frequencyMhz=" + f + ", ").orElse("") +
            optionalProcessingStatus().map(f -> "processingStatus=" + f + ", ").orElse("") +
            optionalProcessingMessage().map(f -> "processingMessage=" + f + ", ").orElse("") +
            optionalTrackingStatusSnapshot().map(f -> "trackingStatusSnapshot=" + f + ", ").orElse("") +
            optionalLocationNameAtRead().map(f -> "locationNameAtRead=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalRfidTagId().map(f -> "rfidTagId=" + f + ", ").orElse("") +
            optionalFunctionalLocationAtReadId().map(f -> "functionalLocationAtReadId=" + f + ", ").orElse("") +
            optionalWarehouseAtReadId().map(f -> "warehouseAtReadId=" + f + ", ").orElse("") +
            optionalTerminalId().map(f -> "terminalId=" + f + ", ").orElse("") +
            optionalEquipmentId().map(f -> "equipmentId=" + f + ", ").orElse("") +
            optionalMemberId().map(f -> "memberId=" + f + ", ").orElse("") +
            optionalAccessControlDoorId().map(f -> "accessControlDoorId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
