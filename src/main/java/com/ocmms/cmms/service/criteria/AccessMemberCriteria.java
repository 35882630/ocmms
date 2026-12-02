package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.AccessMember} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.AccessMemberResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /access-members?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AccessMemberCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter orgIndexCode;

    private StringFilter orgName;

    private StringFilter personId;

    private StringFilter personName;

    private StringFilter inAndOutType;

    private ZonedDateTimeFilter lastEventTime;

    private Boolean distinct;

    public AccessMemberCriteria() {}

    public AccessMemberCriteria(AccessMemberCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.orgIndexCode = other.optionalOrgIndexCode().map(StringFilter::copy).orElse(null);
        this.orgName = other.optionalOrgName().map(StringFilter::copy).orElse(null);
        this.personId = other.optionalPersonId().map(StringFilter::copy).orElse(null);
        this.personName = other.optionalPersonName().map(StringFilter::copy).orElse(null);
        this.inAndOutType = other.optionalInAndOutType().map(StringFilter::copy).orElse(null);
        this.lastEventTime = other.optionalLastEventTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AccessMemberCriteria copy() {
        return new AccessMemberCriteria(this);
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

    public ZonedDateTimeFilter getLastEventTime() {
        return lastEventTime;
    }

    public Optional<ZonedDateTimeFilter> optionalLastEventTime() {
        return Optional.ofNullable(lastEventTime);
    }

    public ZonedDateTimeFilter lastEventTime() {
        if (lastEventTime == null) {
            setLastEventTime(new ZonedDateTimeFilter());
        }
        return lastEventTime;
    }

    public void setLastEventTime(ZonedDateTimeFilter lastEventTime) {
        this.lastEventTime = lastEventTime;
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
        final AccessMemberCriteria that = (AccessMemberCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(orgIndexCode, that.orgIndexCode) &&
            Objects.equals(orgName, that.orgName) &&
            Objects.equals(personId, that.personId) &&
            Objects.equals(personName, that.personName) &&
            Objects.equals(inAndOutType, that.inAndOutType) &&
            Objects.equals(lastEventTime, that.lastEventTime) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, orgIndexCode, orgName, personId, personName, inAndOutType, lastEventTime, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccessMemberCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalOrgIndexCode().map(f -> "orgIndexCode=" + f + ", ").orElse("") +
            optionalOrgName().map(f -> "orgName=" + f + ", ").orElse("") +
            optionalPersonId().map(f -> "personId=" + f + ", ").orElse("") +
            optionalPersonName().map(f -> "personName=" + f + ", ").orElse("") +
            optionalInAndOutType().map(f -> "inAndOutType=" + f + ", ").orElse("") +
            optionalLastEventTime().map(f -> "lastEventTime=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
