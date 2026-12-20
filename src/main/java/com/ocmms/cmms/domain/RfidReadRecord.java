package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.RfidEventType;
import com.ocmms.cmms.domain.enumeration.RfidProcessingStatus;
import com.ocmms.cmms.domain.enumeration.RfidTrackingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A RfidReadRecord.
 */
@Entity
@Table(name = "rfid_read_record")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RfidReadRecord extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "source_event_id")
    private String sourceEventId;

    @NotNull
    @Column(name = "tag_uid", nullable = false)
    private String tagUid;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private RfidEventType eventType;

    @NotNull
    @Column(name = "read_at", nullable = false)
    private ZonedDateTime readAt;

    @NotNull
    @Column(name = "received_at", nullable = false)
    private ZonedDateTime receivedAt;

    @Column(name = "antenna_number")
    private Integer antennaNumber;

    @Column(name = "signal_strength")
    private Integer signalStrength;

    @Column(name = "frequency_mhz", precision = 21, scale = 2)
    private BigDecimal frequencyMhz;

    @Lob
    @Column(name = "raw_payload")
    private String rawPayload;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "processing_status", nullable = false)
    private RfidProcessingStatus processingStatus;

    @Column(name = "processing_message")
    private String processingMessage;

    @Enumerated(EnumType.STRING)
    @Column(name = "tracking_status_snapshot")
    private RfidTrackingStatus trackingStatusSnapshot;

    @Column(name = "location_name_at_read")
    private String locationNameAtRead;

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
        value = { "equipment", "materialInventory", "fixedAsset", "lastKnownFunctionalLocation", "lastKnownWarehouse" },
        allowSetters = true
    )
    private RfidTag rfidTag;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation", "workTasks" },
        allowSetters = true
    )
    private FunctionalLocation functionalLocationAtRead;

    @ManyToOne(fetch = FetchType.LAZY)
    private Warehouse warehouseAtRead;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "warehouse", "functionalLocation" }, allowSetters = true)
    private RfidReaderTerminal terminal;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember member;

    @ManyToOne(fetch = FetchType.LAZY)
    private AccessControlDoor accessControlDoor;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RfidReadRecord id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSourceEventId() {
        return this.sourceEventId;
    }

    public RfidReadRecord sourceEventId(String sourceEventId) {
        this.setSourceEventId(sourceEventId);
        return this;
    }

    public void setSourceEventId(String sourceEventId) {
        this.sourceEventId = sourceEventId;
    }

    public String getTagUid() {
        return this.tagUid;
    }

    public RfidReadRecord tagUid(String tagUid) {
        this.setTagUid(tagUid);
        return this;
    }

    public void setTagUid(String tagUid) {
        this.tagUid = tagUid;
    }

    public RfidEventType getEventType() {
        return this.eventType;
    }

    public RfidReadRecord eventType(RfidEventType eventType) {
        this.setEventType(eventType);
        return this;
    }

    public void setEventType(RfidEventType eventType) {
        this.eventType = eventType;
    }

    public ZonedDateTime getReadAt() {
        return this.readAt;
    }

    public RfidReadRecord readAt(ZonedDateTime readAt) {
        this.setReadAt(readAt);
        return this;
    }

    public void setReadAt(ZonedDateTime readAt) {
        this.readAt = readAt;
    }

    public ZonedDateTime getReceivedAt() {
        return this.receivedAt;
    }

    public RfidReadRecord receivedAt(ZonedDateTime receivedAt) {
        this.setReceivedAt(receivedAt);
        return this;
    }

    public void setReceivedAt(ZonedDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }

    public Integer getAntennaNumber() {
        return this.antennaNumber;
    }

    public RfidReadRecord antennaNumber(Integer antennaNumber) {
        this.setAntennaNumber(antennaNumber);
        return this;
    }

    public void setAntennaNumber(Integer antennaNumber) {
        this.antennaNumber = antennaNumber;
    }

    public Integer getSignalStrength() {
        return this.signalStrength;
    }

    public RfidReadRecord signalStrength(Integer signalStrength) {
        this.setSignalStrength(signalStrength);
        return this;
    }

    public void setSignalStrength(Integer signalStrength) {
        this.signalStrength = signalStrength;
    }

    public BigDecimal getFrequencyMhz() {
        return this.frequencyMhz;
    }

    public RfidReadRecord frequencyMhz(BigDecimal frequencyMhz) {
        this.setFrequencyMhz(frequencyMhz);
        return this;
    }

    public void setFrequencyMhz(BigDecimal frequencyMhz) {
        this.frequencyMhz = frequencyMhz;
    }

    public String getRawPayload() {
        return this.rawPayload;
    }

    public RfidReadRecord rawPayload(String rawPayload) {
        this.setRawPayload(rawPayload);
        return this;
    }

    public void setRawPayload(String rawPayload) {
        this.rawPayload = rawPayload;
    }

    public RfidProcessingStatus getProcessingStatus() {
        return this.processingStatus;
    }

    public RfidReadRecord processingStatus(RfidProcessingStatus processingStatus) {
        this.setProcessingStatus(processingStatus);
        return this;
    }

    public void setProcessingStatus(RfidProcessingStatus processingStatus) {
        this.processingStatus = processingStatus;
    }

    public String getProcessingMessage() {
        return this.processingMessage;
    }

    public RfidReadRecord processingMessage(String processingMessage) {
        this.setProcessingMessage(processingMessage);
        return this;
    }

    public void setProcessingMessage(String processingMessage) {
        this.processingMessage = processingMessage;
    }

    public RfidTrackingStatus getTrackingStatusSnapshot() {
        return this.trackingStatusSnapshot;
    }

    public RfidReadRecord trackingStatusSnapshot(RfidTrackingStatus trackingStatusSnapshot) {
        this.setTrackingStatusSnapshot(trackingStatusSnapshot);
        return this;
    }

    public void setTrackingStatusSnapshot(RfidTrackingStatus trackingStatusSnapshot) {
        this.trackingStatusSnapshot = trackingStatusSnapshot;
    }

    public String getLocationNameAtRead() {
        return this.locationNameAtRead;
    }

    public RfidReadRecord locationNameAtRead(String locationNameAtRead) {
        this.setLocationNameAtRead(locationNameAtRead);
        return this;
    }

    public void setLocationNameAtRead(String locationNameAtRead) {
        this.locationNameAtRead = locationNameAtRead;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public RfidReadRecord createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public RfidReadRecord createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public RfidReadRecord lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public RfidReadRecord lastModifiedDate(Instant lastModifiedDate) {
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

    public RfidReadRecord setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public RfidTag getRfidTag() {
        return this.rfidTag;
    }

    public void setRfidTag(RfidTag rfidTag) {
        this.rfidTag = rfidTag;
    }

    public RfidReadRecord rfidTag(RfidTag rfidTag) {
        this.setRfidTag(rfidTag);
        return this;
    }

    public FunctionalLocation getFunctionalLocationAtRead() {
        return this.functionalLocationAtRead;
    }

    public void setFunctionalLocationAtRead(FunctionalLocation functionalLocation) {
        this.functionalLocationAtRead = functionalLocation;
    }

    public RfidReadRecord functionalLocationAtRead(FunctionalLocation functionalLocation) {
        this.setFunctionalLocationAtRead(functionalLocation);
        return this;
    }

    public Warehouse getWarehouseAtRead() {
        return this.warehouseAtRead;
    }

    public void setWarehouseAtRead(Warehouse warehouse) {
        this.warehouseAtRead = warehouse;
    }

    public RfidReadRecord warehouseAtRead(Warehouse warehouse) {
        this.setWarehouseAtRead(warehouse);
        return this;
    }

    public RfidReaderTerminal getTerminal() {
        return this.terminal;
    }

    public void setTerminal(RfidReaderTerminal rfidReaderTerminal) {
        this.terminal = rfidReaderTerminal;
    }

    public RfidReadRecord terminal(RfidReaderTerminal rfidReaderTerminal) {
        this.setTerminal(rfidReaderTerminal);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public RfidReadRecord equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public OrganizationMember getMember() {
        return this.member;
    }

    public void setMember(OrganizationMember organizationMember) {
        this.member = organizationMember;
    }

    public RfidReadRecord member(OrganizationMember organizationMember) {
        this.setMember(organizationMember);
        return this;
    }

    public AccessControlDoor getAccessControlDoor() {
        return this.accessControlDoor;
    }

    public void setAccessControlDoor(AccessControlDoor accessControlDoor) {
        this.accessControlDoor = accessControlDoor;
    }

    public RfidReadRecord accessControlDoor(AccessControlDoor accessControlDoor) {
        this.setAccessControlDoor(accessControlDoor);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RfidReadRecord)) {
            return false;
        }
        return getId() != null && getId().equals(((RfidReadRecord) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RfidReadRecord{" +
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
            "}";
    }
}
