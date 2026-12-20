package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A DoorAccessEvent.
 */
@Entity
@Table(name = "door_access_event")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DoorAccessEvent extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "event_id")
    private String eventId;

    @Column(name = "event_name")
    private String eventName;

    @Column(name = "event_time")
    private ZonedDateTime eventTime;

    @Column(name = "person_id")
    private String personId;

    @Column(name = "card_no")
    private String cardNo;

    @Column(name = "person_name")
    private String personName;

    @Column(name = "org_index_code")
    private String orgIndexCode;

    @Column(name = "org_name")
    private String orgName;

    @Column(name = "door_name")
    private String doorName;

    @Column(name = "door_index_code")
    private String doorIndexCode;

    @Column(name = "door_region_index_code")
    private String doorRegionIndexCode;

    @Column(name = "event_type")
    private String eventType;

    @Column(name = "reader_dev_index_code")
    private String readerDevIndexCode;

    @Column(name = "reader_dev_name")
    private String readerDevName;

    @Column(name = "dev_index_code")
    private String devIndexCode;

    @Column(name = "job_no")
    private String jobNo;

    @Column(name = "alarm")
    private Boolean alarm;

    @Column(name = "receive_time")
    private ZonedDateTime receiveTime;

    @Column(name = "event_alarm")
    private Boolean eventAlarm;

    @Column(name = "in_and_out_type")
    private String inAndOutType;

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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DoorAccessEvent id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventId() {
        return this.eventId;
    }

    public DoorAccessEvent eventId(String eventId) {
        this.setEventId(eventId);
        return this;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return this.eventName;
    }

    public DoorAccessEvent eventName(String eventName) {
        this.setEventName(eventName);
        return this;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public ZonedDateTime getEventTime() {
        return this.eventTime;
    }

    public DoorAccessEvent eventTime(ZonedDateTime eventTime) {
        this.setEventTime(eventTime);
        return this;
    }

    public void setEventTime(ZonedDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public String getPersonId() {
        return this.personId;
    }

    public DoorAccessEvent personId(String personId) {
        this.setPersonId(personId);
        return this;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getCardNo() {
        return this.cardNo;
    }

    public DoorAccessEvent cardNo(String cardNo) {
        this.setCardNo(cardNo);
        return this;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getPersonName() {
        return this.personName;
    }

    public DoorAccessEvent personName(String personName) {
        this.setPersonName(personName);
        return this;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getOrgIndexCode() {
        return this.orgIndexCode;
    }

    public DoorAccessEvent orgIndexCode(String orgIndexCode) {
        this.setOrgIndexCode(orgIndexCode);
        return this;
    }

    public void setOrgIndexCode(String orgIndexCode) {
        this.orgIndexCode = orgIndexCode;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public DoorAccessEvent orgName(String orgName) {
        this.setOrgName(orgName);
        return this;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getDoorName() {
        return this.doorName;
    }

    public DoorAccessEvent doorName(String doorName) {
        this.setDoorName(doorName);
        return this;
    }

    public void setDoorName(String doorName) {
        this.doorName = doorName;
    }

    public String getDoorIndexCode() {
        return this.doorIndexCode;
    }

    public DoorAccessEvent doorIndexCode(String doorIndexCode) {
        this.setDoorIndexCode(doorIndexCode);
        return this;
    }

    public void setDoorIndexCode(String doorIndexCode) {
        this.doorIndexCode = doorIndexCode;
    }

    public String getDoorRegionIndexCode() {
        return this.doorRegionIndexCode;
    }

    public DoorAccessEvent doorRegionIndexCode(String doorRegionIndexCode) {
        this.setDoorRegionIndexCode(doorRegionIndexCode);
        return this;
    }

    public void setDoorRegionIndexCode(String doorRegionIndexCode) {
        this.doorRegionIndexCode = doorRegionIndexCode;
    }

    public String getEventType() {
        return this.eventType;
    }

    public DoorAccessEvent eventType(String eventType) {
        this.setEventType(eventType);
        return this;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getReaderDevIndexCode() {
        return this.readerDevIndexCode;
    }

    public DoorAccessEvent readerDevIndexCode(String readerDevIndexCode) {
        this.setReaderDevIndexCode(readerDevIndexCode);
        return this;
    }

    public void setReaderDevIndexCode(String readerDevIndexCode) {
        this.readerDevIndexCode = readerDevIndexCode;
    }

    public String getReaderDevName() {
        return this.readerDevName;
    }

    public DoorAccessEvent readerDevName(String readerDevName) {
        this.setReaderDevName(readerDevName);
        return this;
    }

    public void setReaderDevName(String readerDevName) {
        this.readerDevName = readerDevName;
    }

    public String getDevIndexCode() {
        return this.devIndexCode;
    }

    public DoorAccessEvent devIndexCode(String devIndexCode) {
        this.setDevIndexCode(devIndexCode);
        return this;
    }

    public void setDevIndexCode(String devIndexCode) {
        this.devIndexCode = devIndexCode;
    }

    public String getJobNo() {
        return this.jobNo;
    }

    public DoorAccessEvent jobNo(String jobNo) {
        this.setJobNo(jobNo);
        return this;
    }

    public void setJobNo(String jobNo) {
        this.jobNo = jobNo;
    }

    public Boolean getAlarm() {
        return this.alarm;
    }

    public DoorAccessEvent alarm(Boolean alarm) {
        this.setAlarm(alarm);
        return this;
    }

    public void setAlarm(Boolean alarm) {
        this.alarm = alarm;
    }

    public ZonedDateTime getReceiveTime() {
        return this.receiveTime;
    }

    public DoorAccessEvent receiveTime(ZonedDateTime receiveTime) {
        this.setReceiveTime(receiveTime);
        return this;
    }

    public void setReceiveTime(ZonedDateTime receiveTime) {
        this.receiveTime = receiveTime;
    }

    public Boolean getEventAlarm() {
        return this.eventAlarm;
    }

    public DoorAccessEvent eventAlarm(Boolean eventAlarm) {
        this.setEventAlarm(eventAlarm);
        return this;
    }

    public void setEventAlarm(Boolean eventAlarm) {
        this.eventAlarm = eventAlarm;
    }

    public String getInAndOutType() {
        return this.inAndOutType;
    }

    public DoorAccessEvent inAndOutType(String inAndOutType) {
        this.setInAndOutType(inAndOutType);
        return this;
    }

    public void setInAndOutType(String inAndOutType) {
        this.inAndOutType = inAndOutType;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public DoorAccessEvent createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public DoorAccessEvent createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public DoorAccessEvent lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public DoorAccessEvent lastModifiedDate(Instant lastModifiedDate) {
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

    public DoorAccessEvent setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DoorAccessEvent)) {
            return false;
        }
        return getId() != null && getId().equals(((DoorAccessEvent) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DoorAccessEvent{" +
            "id=" + getId() +
            ", eventId='" + getEventId() + "'" +
            ", eventName='" + getEventName() + "'" +
            ", eventTime='" + getEventTime() + "'" +
            ", personId='" + getPersonId() + "'" +
            ", cardNo='" + getCardNo() + "'" +
            ", personName='" + getPersonName() + "'" +
            ", orgIndexCode='" + getOrgIndexCode() + "'" +
            ", orgName='" + getOrgName() + "'" +
            ", doorName='" + getDoorName() + "'" +
            ", doorIndexCode='" + getDoorIndexCode() + "'" +
            ", doorRegionIndexCode='" + getDoorRegionIndexCode() + "'" +
            ", eventType='" + getEventType() + "'" +
            ", readerDevIndexCode='" + getReaderDevIndexCode() + "'" +
            ", readerDevName='" + getReaderDevName() + "'" +
            ", devIndexCode='" + getDevIndexCode() + "'" +
            ", jobNo='" + getJobNo() + "'" +
            ", alarm='" + getAlarm() + "'" +
            ", receiveTime='" + getReceiveTime() + "'" +
            ", eventAlarm='" + getEventAlarm() + "'" +
            ", inAndOutType='" + getInAndOutType() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
