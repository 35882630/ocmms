package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.DoorAccessEvent} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.DoorAccessEventResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /door-access-events?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DoorAccessEventCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter eventId;

    private StringFilter eventName;

    private ZonedDateTimeFilter eventTime;

    private StringFilter personId;

    private StringFilter cardNo;

    private StringFilter personName;

    private StringFilter orgIndexCode;

    private StringFilter orgName;

    private StringFilter doorName;

    private StringFilter doorIndexCode;

    private StringFilter doorRegionIndexCode;

    private StringFilter eventType;

    private StringFilter readerDevIndexCode;

    private StringFilter readerDevName;

    private StringFilter devIndexCode;

    private StringFilter jobNo;

    private BooleanFilter alarm;

    private ZonedDateTimeFilter receiveTime;

    private BooleanFilter eventAlarm;

    private StringFilter inAndOutType;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public DoorAccessEventCriteria() {}

    public DoorAccessEventCriteria(DoorAccessEventCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.eventId = other.optionalEventId().map(StringFilter::copy).orElse(null);
        this.eventName = other.optionalEventName().map(StringFilter::copy).orElse(null);
        this.eventTime = other.optionalEventTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.personId = other.optionalPersonId().map(StringFilter::copy).orElse(null);
        this.cardNo = other.optionalCardNo().map(StringFilter::copy).orElse(null);
        this.personName = other.optionalPersonName().map(StringFilter::copy).orElse(null);
        this.orgIndexCode = other.optionalOrgIndexCode().map(StringFilter::copy).orElse(null);
        this.orgName = other.optionalOrgName().map(StringFilter::copy).orElse(null);
        this.doorName = other.optionalDoorName().map(StringFilter::copy).orElse(null);
        this.doorIndexCode = other.optionalDoorIndexCode().map(StringFilter::copy).orElse(null);
        this.doorRegionIndexCode = other.optionalDoorRegionIndexCode().map(StringFilter::copy).orElse(null);
        this.eventType = other.optionalEventType().map(StringFilter::copy).orElse(null);
        this.readerDevIndexCode = other.optionalReaderDevIndexCode().map(StringFilter::copy).orElse(null);
        this.readerDevName = other.optionalReaderDevName().map(StringFilter::copy).orElse(null);
        this.devIndexCode = other.optionalDevIndexCode().map(StringFilter::copy).orElse(null);
        this.jobNo = other.optionalJobNo().map(StringFilter::copy).orElse(null);
        this.alarm = other.optionalAlarm().map(BooleanFilter::copy).orElse(null);
        this.receiveTime = other.optionalReceiveTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.eventAlarm = other.optionalEventAlarm().map(BooleanFilter::copy).orElse(null);
        this.inAndOutType = other.optionalInAndOutType().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DoorAccessEventCriteria copy() {
        return new DoorAccessEventCriteria(this);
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

    public StringFilter getEventId() {
        return eventId;
    }

    public Optional<StringFilter> optionalEventId() {
        return Optional.ofNullable(eventId);
    }

    public StringFilter eventId() {
        if (eventId == null) {
            setEventId(new StringFilter());
        }
        return eventId;
    }

    public void setEventId(StringFilter eventId) {
        this.eventId = eventId;
    }

    public StringFilter getEventName() {
        return eventName;
    }

    public Optional<StringFilter> optionalEventName() {
        return Optional.ofNullable(eventName);
    }

    public StringFilter eventName() {
        if (eventName == null) {
            setEventName(new StringFilter());
        }
        return eventName;
    }

    public void setEventName(StringFilter eventName) {
        this.eventName = eventName;
    }

    public ZonedDateTimeFilter getEventTime() {
        return eventTime;
    }

    public Optional<ZonedDateTimeFilter> optionalEventTime() {
        return Optional.ofNullable(eventTime);
    }

    public ZonedDateTimeFilter eventTime() {
        if (eventTime == null) {
            setEventTime(new ZonedDateTimeFilter());
        }
        return eventTime;
    }

    public void setEventTime(ZonedDateTimeFilter eventTime) {
        this.eventTime = eventTime;
    }

    public StringFilter getPersonId() {
        return personId;
    }

    public Optional<StringFilter> optionalPersonId() {
        return Optional.ofNullable(personId);
    }

    public StringFilter personId() {
        if (personId == null) {
            setPersonId(new StringFilter());
        }
        return personId;
    }

    public void setPersonId(StringFilter personId) {
        this.personId = personId;
    }

    public StringFilter getCardNo() {
        return cardNo;
    }

    public Optional<StringFilter> optionalCardNo() {
        return Optional.ofNullable(cardNo);
    }

    public StringFilter cardNo() {
        if (cardNo == null) {
            setCardNo(new StringFilter());
        }
        return cardNo;
    }

    public void setCardNo(StringFilter cardNo) {
        this.cardNo = cardNo;
    }

    public StringFilter getPersonName() {
        return personName;
    }

    public Optional<StringFilter> optionalPersonName() {
        return Optional.ofNullable(personName);
    }

    public StringFilter personName() {
        if (personName == null) {
            setPersonName(new StringFilter());
        }
        return personName;
    }

    public void setPersonName(StringFilter personName) {
        this.personName = personName;
    }

    public StringFilter getOrgIndexCode() {
        return orgIndexCode;
    }

    public Optional<StringFilter> optionalOrgIndexCode() {
        return Optional.ofNullable(orgIndexCode);
    }

    public StringFilter orgIndexCode() {
        if (orgIndexCode == null) {
            setOrgIndexCode(new StringFilter());
        }
        return orgIndexCode;
    }

    public void setOrgIndexCode(StringFilter orgIndexCode) {
        this.orgIndexCode = orgIndexCode;
    }

    public StringFilter getOrgName() {
        return orgName;
    }

    public Optional<StringFilter> optionalOrgName() {
        return Optional.ofNullable(orgName);
    }

    public StringFilter orgName() {
        if (orgName == null) {
            setOrgName(new StringFilter());
        }
        return orgName;
    }

    public void setOrgName(StringFilter orgName) {
        this.orgName = orgName;
    }

    public StringFilter getDoorName() {
        return doorName;
    }

    public Optional<StringFilter> optionalDoorName() {
        return Optional.ofNullable(doorName);
    }

    public StringFilter doorName() {
        if (doorName == null) {
            setDoorName(new StringFilter());
        }
        return doorName;
    }

    public void setDoorName(StringFilter doorName) {
        this.doorName = doorName;
    }

    public StringFilter getDoorIndexCode() {
        return doorIndexCode;
    }

    public Optional<StringFilter> optionalDoorIndexCode() {
        return Optional.ofNullable(doorIndexCode);
    }

    public StringFilter doorIndexCode() {
        if (doorIndexCode == null) {
            setDoorIndexCode(new StringFilter());
        }
        return doorIndexCode;
    }

    public void setDoorIndexCode(StringFilter doorIndexCode) {
        this.doorIndexCode = doorIndexCode;
    }

    public StringFilter getDoorRegionIndexCode() {
        return doorRegionIndexCode;
    }

    public Optional<StringFilter> optionalDoorRegionIndexCode() {
        return Optional.ofNullable(doorRegionIndexCode);
    }

    public StringFilter doorRegionIndexCode() {
        if (doorRegionIndexCode == null) {
            setDoorRegionIndexCode(new StringFilter());
        }
        return doorRegionIndexCode;
    }

    public void setDoorRegionIndexCode(StringFilter doorRegionIndexCode) {
        this.doorRegionIndexCode = doorRegionIndexCode;
    }

    public StringFilter getEventType() {
        return eventType;
    }

    public Optional<StringFilter> optionalEventType() {
        return Optional.ofNullable(eventType);
    }

    public StringFilter eventType() {
        if (eventType == null) {
            setEventType(new StringFilter());
        }
        return eventType;
    }

    public void setEventType(StringFilter eventType) {
        this.eventType = eventType;
    }

    public StringFilter getReaderDevIndexCode() {
        return readerDevIndexCode;
    }

    public Optional<StringFilter> optionalReaderDevIndexCode() {
        return Optional.ofNullable(readerDevIndexCode);
    }

    public StringFilter readerDevIndexCode() {
        if (readerDevIndexCode == null) {
            setReaderDevIndexCode(new StringFilter());
        }
        return readerDevIndexCode;
    }

    public void setReaderDevIndexCode(StringFilter readerDevIndexCode) {
        this.readerDevIndexCode = readerDevIndexCode;
    }

    public StringFilter getReaderDevName() {
        return readerDevName;
    }

    public Optional<StringFilter> optionalReaderDevName() {
        return Optional.ofNullable(readerDevName);
    }

    public StringFilter readerDevName() {
        if (readerDevName == null) {
            setReaderDevName(new StringFilter());
        }
        return readerDevName;
    }

    public void setReaderDevName(StringFilter readerDevName) {
        this.readerDevName = readerDevName;
    }

    public StringFilter getDevIndexCode() {
        return devIndexCode;
    }

    public Optional<StringFilter> optionalDevIndexCode() {
        return Optional.ofNullable(devIndexCode);
    }

    public StringFilter devIndexCode() {
        if (devIndexCode == null) {
            setDevIndexCode(new StringFilter());
        }
        return devIndexCode;
    }

    public void setDevIndexCode(StringFilter devIndexCode) {
        this.devIndexCode = devIndexCode;
    }

    public StringFilter getJobNo() {
        return jobNo;
    }

    public Optional<StringFilter> optionalJobNo() {
        return Optional.ofNullable(jobNo);
    }

    public StringFilter jobNo() {
        if (jobNo == null) {
            setJobNo(new StringFilter());
        }
        return jobNo;
    }

    public void setJobNo(StringFilter jobNo) {
        this.jobNo = jobNo;
    }

    public BooleanFilter getAlarm() {
        return alarm;
    }

    public Optional<BooleanFilter> optionalAlarm() {
        return Optional.ofNullable(alarm);
    }

    public BooleanFilter alarm() {
        if (alarm == null) {
            setAlarm(new BooleanFilter());
        }
        return alarm;
    }

    public void setAlarm(BooleanFilter alarm) {
        this.alarm = alarm;
    }

    public ZonedDateTimeFilter getReceiveTime() {
        return receiveTime;
    }

    public Optional<ZonedDateTimeFilter> optionalReceiveTime() {
        return Optional.ofNullable(receiveTime);
    }

    public ZonedDateTimeFilter receiveTime() {
        if (receiveTime == null) {
            setReceiveTime(new ZonedDateTimeFilter());
        }
        return receiveTime;
    }

    public void setReceiveTime(ZonedDateTimeFilter receiveTime) {
        this.receiveTime = receiveTime;
    }

    public BooleanFilter getEventAlarm() {
        return eventAlarm;
    }

    public Optional<BooleanFilter> optionalEventAlarm() {
        return Optional.ofNullable(eventAlarm);
    }

    public BooleanFilter eventAlarm() {
        if (eventAlarm == null) {
            setEventAlarm(new BooleanFilter());
        }
        return eventAlarm;
    }

    public void setEventAlarm(BooleanFilter eventAlarm) {
        this.eventAlarm = eventAlarm;
    }

    public StringFilter getInAndOutType() {
        return inAndOutType;
    }

    public Optional<StringFilter> optionalInAndOutType() {
        return Optional.ofNullable(inAndOutType);
    }

    public StringFilter inAndOutType() {
        if (inAndOutType == null) {
            setInAndOutType(new StringFilter());
        }
        return inAndOutType;
    }

    public void setInAndOutType(StringFilter inAndOutType) {
        this.inAndOutType = inAndOutType;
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
        final DoorAccessEventCriteria that = (DoorAccessEventCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(eventId, that.eventId) &&
            Objects.equals(eventName, that.eventName) &&
            Objects.equals(eventTime, that.eventTime) &&
            Objects.equals(personId, that.personId) &&
            Objects.equals(cardNo, that.cardNo) &&
            Objects.equals(personName, that.personName) &&
            Objects.equals(orgIndexCode, that.orgIndexCode) &&
            Objects.equals(orgName, that.orgName) &&
            Objects.equals(doorName, that.doorName) &&
            Objects.equals(doorIndexCode, that.doorIndexCode) &&
            Objects.equals(doorRegionIndexCode, that.doorRegionIndexCode) &&
            Objects.equals(eventType, that.eventType) &&
            Objects.equals(readerDevIndexCode, that.readerDevIndexCode) &&
            Objects.equals(readerDevName, that.readerDevName) &&
            Objects.equals(devIndexCode, that.devIndexCode) &&
            Objects.equals(jobNo, that.jobNo) &&
            Objects.equals(alarm, that.alarm) &&
            Objects.equals(receiveTime, that.receiveTime) &&
            Objects.equals(eventAlarm, that.eventAlarm) &&
            Objects.equals(inAndOutType, that.inAndOutType) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            eventId,
            eventName,
            eventTime,
            personId,
            cardNo,
            personName,
            orgIndexCode,
            orgName,
            doorName,
            doorIndexCode,
            doorRegionIndexCode,
            eventType,
            readerDevIndexCode,
            readerDevName,
            devIndexCode,
            jobNo,
            alarm,
            receiveTime,
            eventAlarm,
            inAndOutType,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DoorAccessEventCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalEventId().map(f -> "eventId=" + f + ", ").orElse("") +
            optionalEventName().map(f -> "eventName=" + f + ", ").orElse("") +
            optionalEventTime().map(f -> "eventTime=" + f + ", ").orElse("") +
            optionalPersonId().map(f -> "personId=" + f + ", ").orElse("") +
            optionalCardNo().map(f -> "cardNo=" + f + ", ").orElse("") +
            optionalPersonName().map(f -> "personName=" + f + ", ").orElse("") +
            optionalOrgIndexCode().map(f -> "orgIndexCode=" + f + ", ").orElse("") +
            optionalOrgName().map(f -> "orgName=" + f + ", ").orElse("") +
            optionalDoorName().map(f -> "doorName=" + f + ", ").orElse("") +
            optionalDoorIndexCode().map(f -> "doorIndexCode=" + f + ", ").orElse("") +
            optionalDoorRegionIndexCode().map(f -> "doorRegionIndexCode=" + f + ", ").orElse("") +
            optionalEventType().map(f -> "eventType=" + f + ", ").orElse("") +
            optionalReaderDevIndexCode().map(f -> "readerDevIndexCode=" + f + ", ").orElse("") +
            optionalReaderDevName().map(f -> "readerDevName=" + f + ", ").orElse("") +
            optionalDevIndexCode().map(f -> "devIndexCode=" + f + ", ").orElse("") +
            optionalJobNo().map(f -> "jobNo=" + f + ", ").orElse("") +
            optionalAlarm().map(f -> "alarm=" + f + ", ").orElse("") +
            optionalReceiveTime().map(f -> "receiveTime=" + f + ", ").orElse("") +
            optionalEventAlarm().map(f -> "eventAlarm=" + f + ", ").orElse("") +
            optionalInAndOutType().map(f -> "inAndOutType=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
