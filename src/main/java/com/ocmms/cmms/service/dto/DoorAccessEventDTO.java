package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DoorAccessEvent} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DoorAccessEventDTO implements Serializable {

    private Long id;

    private String eventId;

    private String eventName;

    private ZonedDateTime eventTime;

    private String personId;

    private String cardNo;

    private String personName;

    private String orgIndexCode;

    private String orgName;

    private String doorName;

    private String doorIndexCode;

    private String doorRegionIndexCode;

    private String eventType;

    private String readerDevIndexCode;

    private String readerDevName;

    private String devIndexCode;

    private String jobNo;

    private Boolean alarm;

    private ZonedDateTime receiveTime;

    private Boolean eventAlarm;

    private String inAndOutType;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public ZonedDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(ZonedDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getOrgIndexCode() {
        return orgIndexCode;
    }

    public void setOrgIndexCode(String orgIndexCode) {
        this.orgIndexCode = orgIndexCode;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getDoorName() {
        return doorName;
    }

    public void setDoorName(String doorName) {
        this.doorName = doorName;
    }

    public String getDoorIndexCode() {
        return doorIndexCode;
    }

    public void setDoorIndexCode(String doorIndexCode) {
        this.doorIndexCode = doorIndexCode;
    }

    public String getDoorRegionIndexCode() {
        return doorRegionIndexCode;
    }

    public void setDoorRegionIndexCode(String doorRegionIndexCode) {
        this.doorRegionIndexCode = doorRegionIndexCode;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getReaderDevIndexCode() {
        return readerDevIndexCode;
    }

    public void setReaderDevIndexCode(String readerDevIndexCode) {
        this.readerDevIndexCode = readerDevIndexCode;
    }

    public String getReaderDevName() {
        return readerDevName;
    }

    public void setReaderDevName(String readerDevName) {
        this.readerDevName = readerDevName;
    }

    public String getDevIndexCode() {
        return devIndexCode;
    }

    public void setDevIndexCode(String devIndexCode) {
        this.devIndexCode = devIndexCode;
    }

    public String getJobNo() {
        return jobNo;
    }

    public void setJobNo(String jobNo) {
        this.jobNo = jobNo;
    }

    public Boolean getAlarm() {
        return alarm;
    }

    public void setAlarm(Boolean alarm) {
        this.alarm = alarm;
    }

    public ZonedDateTime getReceiveTime() {
        return receiveTime;
    }

    public void setReceiveTime(ZonedDateTime receiveTime) {
        this.receiveTime = receiveTime;
    }

    public Boolean getEventAlarm() {
        return eventAlarm;
    }

    public void setEventAlarm(Boolean eventAlarm) {
        this.eventAlarm = eventAlarm;
    }

    public String getInAndOutType() {
        return inAndOutType;
    }

    public void setInAndOutType(String inAndOutType) {
        this.inAndOutType = inAndOutType;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DoorAccessEventDTO)) {
            return false;
        }

        DoorAccessEventDTO doorAccessEventDTO = (DoorAccessEventDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, doorAccessEventDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DoorAccessEventDTO{" +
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
