package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.PersonType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.OnSiteHeadCount} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.OnSiteHeadCountResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /on-site-head-counts?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OnSiteHeadCountCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PersonType
     */
    public static class PersonTypeFilter extends Filter<PersonType> {

        public PersonTypeFilter() {}

        public PersonTypeFilter(PersonTypeFilter filter) {
            super(filter);
        }

        @Override
        public PersonTypeFilter copy() {
            return new PersonTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter orgIndexCode;

    private StringFilter orgGroupName;

    private StringFilter orgName;

    private PersonTypeFilter personType;

    private IntegerFilter orgCount;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public OnSiteHeadCountCriteria() {}

    public OnSiteHeadCountCriteria(OnSiteHeadCountCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.orgIndexCode = other.optionalOrgIndexCode().map(StringFilter::copy).orElse(null);
        this.orgGroupName = other.optionalOrgGroupName().map(StringFilter::copy).orElse(null);
        this.orgName = other.optionalOrgName().map(StringFilter::copy).orElse(null);
        this.personType = other.optionalPersonType().map(PersonTypeFilter::copy).orElse(null);
        this.orgCount = other.optionalOrgCount().map(IntegerFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public OnSiteHeadCountCriteria copy() {
        return new OnSiteHeadCountCriteria(this);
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

    public StringFilter getOrgGroupName() {
        return orgGroupName;
    }

    public Optional<StringFilter> optionalOrgGroupName() {
        return Optional.ofNullable(orgGroupName);
    }

    public StringFilter orgGroupName() {
        if (orgGroupName == null) {
            setOrgGroupName(new StringFilter());
        }
        return orgGroupName;
    }

    public void setOrgGroupName(StringFilter orgGroupName) {
        this.orgGroupName = orgGroupName;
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

    public PersonTypeFilter getPersonType() {
        return personType;
    }

    public Optional<PersonTypeFilter> optionalPersonType() {
        return Optional.ofNullable(personType);
    }

    public PersonTypeFilter personType() {
        if (personType == null) {
            setPersonType(new PersonTypeFilter());
        }
        return personType;
    }

    public void setPersonType(PersonTypeFilter personType) {
        this.personType = personType;
    }

    public IntegerFilter getOrgCount() {
        return orgCount;
    }

    public Optional<IntegerFilter> optionalOrgCount() {
        return Optional.ofNullable(orgCount);
    }

    public IntegerFilter orgCount() {
        if (orgCount == null) {
            setOrgCount(new IntegerFilter());
        }
        return orgCount;
    }

    public void setOrgCount(IntegerFilter orgCount) {
        this.orgCount = orgCount;
    }

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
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
        final OnSiteHeadCountCriteria that = (OnSiteHeadCountCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(orgIndexCode, that.orgIndexCode) &&
            Objects.equals(orgGroupName, that.orgGroupName) &&
            Objects.equals(orgName, that.orgName) &&
            Objects.equals(personType, that.personType) &&
            Objects.equals(orgCount, that.orgCount) &&
            Objects.equals(memo, that.memo) &&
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
            orgIndexCode,
            orgGroupName,
            orgName,
            personType,
            orgCount,
            memo,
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
        return "OnSiteHeadCountCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalOrgIndexCode().map(f -> "orgIndexCode=" + f + ", ").orElse("") +
            optionalOrgGroupName().map(f -> "orgGroupName=" + f + ", ").orElse("") +
            optionalOrgName().map(f -> "orgName=" + f + ", ").orElse("") +
            optionalPersonType().map(f -> "personType=" + f + ", ").orElse("") +
            optionalOrgCount().map(f -> "orgCount=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
