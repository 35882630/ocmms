package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidProcessingStatus;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.RfidReadRecord} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidReadRecordDTO implements Serializable {

    private Long id;

    private String sourceEventId;

    @NotNull
    private String tagUid;

    @NotNull
    private RfidEventType eventType;

    @NotNull
    private ZonedDateTime readAt;

    @NotNull
    private ZonedDateTime receivedAt;

    private Integer antennaNumber;

    private Integer signalStrength;

    private BigDecimal frequencyMhz;

    @Lob
    private String rawPayload;

    @NotNull
    private RfidProcessingStatus processingStatus;

    private String processingMessage;

    private RfidTrackingStatus trackingStatusSnapshot;

    private String locationNameAtRead;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private RfidTagDTO rfidTag;

    private FunctionalLocationDTO functionalLocationAtRead;

    private WarehouseDTO warehouseAtRead;

    @NotNull
    private RfidReaderTerminalDTO terminal;

    private EquipmentDTO equipment;

    private OrganizationMemberDTO member;

    private AccessControlDoorDTO accessControlDoor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSourceEventId() {
        return sourceEventId;
    }

    public void setSourceEventId(String sourceEventId) {
        this.sourceEventId = sourceEventId;
    }

    public String getTagUid() {
        return tagUid;
    }

    public void setTagUid(String tagUid) {
        this.tagUid = tagUid;
    }

    public RfidEventType getEventType() {
        return eventType;
    }

    public void setEventType(RfidEventType eventType) {
        this.eventType = eventType;
    }

    public ZonedDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(ZonedDateTime readAt) {
        this.readAt = readAt;
    }

    public ZonedDateTime getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(ZonedDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }

    public Integer getAntennaNumber() {
        return antennaNumber;
    }

    public void setAntennaNumber(Integer antennaNumber) {
        this.antennaNumber = antennaNumber;
    }

    public Integer getSignalStrength() {
        return signalStrength;
    }

    public void setSignalStrength(Integer signalStrength) {
        this.signalStrength = signalStrength;
    }

    public BigDecimal getFrequencyMhz() {
        return frequencyMhz;
    }

    public void setFrequencyMhz(BigDecimal frequencyMhz) {
        this.frequencyMhz = frequencyMhz;
    }

    public String getRawPayload() {
        return rawPayload;
    }

    public void setRawPayload(String rawPayload) {
        this.rawPayload = rawPayload;
    }

    public RfidProcessingStatus getProcessingStatus() {
        return processingStatus;
    }

    public void setProcessingStatus(RfidProcessingStatus processingStatus) {
        this.processingStatus = processingStatus;
    }

    public String getProcessingMessage() {
        return processingMessage;
    }

    public void setProcessingMessage(String processingMessage) {
        this.processingMessage = processingMessage;
    }

    public RfidTrackingStatus getTrackingStatusSnapshot() {
        return trackingStatusSnapshot;
    }

    public void setTrackingStatusSnapshot(RfidTrackingStatus trackingStatusSnapshot) {
        this.trackingStatusSnapshot = trackingStatusSnapshot;
    }

    public String getLocationNameAtRead() {
        return locationNameAtRead;
    }

    public void setLocationNameAtRead(String locationNameAtRead) {
        this.locationNameAtRead = locationNameAtRead;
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

    public RfidTagDTO getRfidTag() {
        return rfidTag;
    }

    public void setRfidTag(RfidTagDTO rfidTag) {
        this.rfidTag = rfidTag;
    }

    public FunctionalLocationDTO getFunctionalLocationAtRead() {
        return functionalLocationAtRead;
    }

    public void setFunctionalLocationAtRead(FunctionalLocationDTO functionalLocationAtRead) {
        this.functionalLocationAtRead = functionalLocationAtRead;
    }

    public WarehouseDTO getWarehouseAtRead() {
        return warehouseAtRead;
    }

    public void setWarehouseAtRead(WarehouseDTO warehouseAtRead) {
        this.warehouseAtRead = warehouseAtRead;
    }

    public RfidReaderTerminalDTO getTerminal() {
        return terminal;
    }

    public void setTerminal(RfidReaderTerminalDTO terminal) {
        this.terminal = terminal;
    }

    public EquipmentDTO getEquipment() {
        return equipment;
    }

    public void setEquipment(EquipmentDTO equipment) {
        this.equipment = equipment;
    }

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    public AccessControlDoorDTO getAccessControlDoor() {
        return accessControlDoor;
    }

    public void setAccessControlDoor(AccessControlDoorDTO accessControlDoor) {
        this.accessControlDoor = accessControlDoor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RfidReadRecordDTO)) {
            return false;
        }

        RfidReadRecordDTO rfidReadRecordDTO = (RfidReadRecordDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, rfidReadRecordDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidReadRecordDTO{" +
            "id=" + getId() +
            ", sourceEventId='" + getSourceEventId() + "'" +
            ", tagUid='" + getTagUid() + "'" +
            ", eventType='" + getEventType() + "'" +
            ", readAt='" + getReadAt() + "'" +
            ", receivedAt='" + getReceivedAt() + "'" +
            ", antennaNumber=" + getAntennaNumber() +
            ", signalStrength=" + getSignalStrength() +
            ", frequencyMhz=" + getFrequencyMhz() +
            ", rawPayload='" + getRawPayload() + "'" +
            ", processingStatus='" + getProcessingStatus() + "'" +
            ", processingMessage='" + getProcessingMessage() + "'" +
            ", trackingStatusSnapshot='" + getTrackingStatusSnapshot() + "'" +
            ", locationNameAtRead='" + getLocationNameAtRead() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", rfidTag=" + getRfidTag() +
            ", functionalLocationAtRead=" + getFunctionalLocationAtRead() +
            ", warehouseAtRead=" + getWarehouseAtRead() +
            ", terminal=" + getTerminal() +
            ", equipment=" + getEquipment() +
            ", member=" + getMember() +
            ", accessControlDoor=" + getAccessControlDoor() +
            "}";
    }
}
