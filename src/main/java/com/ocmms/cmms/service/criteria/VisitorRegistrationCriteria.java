package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.VisitorRegistration} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.VisitorRegistrationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /visitor-registrations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VisitorRegistrationCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter visitorPhone;

    private StringFilter visitorName;

    private StringFilter purpose;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter baggeNumberId;

    private LongFilter hostId;

    private Boolean distinct;

    public VisitorRegistrationCriteria() {}

    public VisitorRegistrationCriteria(VisitorRegistrationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.visitorPhone = other.optionalVisitorPhone().map(StringFilter::copy).orElse(null);
        this.visitorName = other.optionalVisitorName().map(StringFilter::copy).orElse(null);
        this.purpose = other.optionalPurpose().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.baggeNumberId = other.optionalBaggeNumberId().map(LongFilter::copy).orElse(null);
        this.hostId = other.optionalHostId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public VisitorRegistrationCriteria copy() {
        return new VisitorRegistrationCriteria(this);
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

    public StringFilter getVisitorPhone() {
        return visitorPhone;
    }

    public Optional<StringFilter> optionalVisitorPhone() {
        return Optional.ofNullable(visitorPhone);
    }

    public StringFilter visitorPhone() {
        if (visitorPhone == null) {
            setVisitorPhone(new StringFilter());
        }
        return visitorPhone;
    }

    public void setVisitorPhone(StringFilter visitorPhone) {
        this.visitorPhone = visitorPhone;
    }

    public StringFilter getVisitorName() {
        return visitorName;
    }

    public Optional<StringFilter> optionalVisitorName() {
        return Optional.ofNullable(visitorName);
    }

    public StringFilter visitorName() {
        if (visitorName == null) {
            setVisitorName(new StringFilter());
        }
        return visitorName;
    }

    public void setVisitorName(StringFilter visitorName) {
        this.visitorName = visitorName;
    }

    public StringFilter getPurpose() {
        return purpose;
    }

    public Optional<StringFilter> optionalPurpose() {
        return Optional.ofNullable(purpose);
    }

    public StringFilter purpose() {
        if (purpose == null) {
            setPurpose(new StringFilter());
        }
        return purpose;
    }

    public void setPurpose(StringFilter purpose) {
        this.purpose = purpose;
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

    public LongFilter getBaggeNumberId() {
        return baggeNumberId;
    }

    public Optional<LongFilter> optionalBaggeNumberId() {
        return Optional.ofNullable(baggeNumberId);
    }

    public LongFilter baggeNumberId() {
        if (baggeNumberId == null) {
            setBaggeNumberId(new LongFilter());
        }
        return baggeNumberId;
    }

    public void setBaggeNumberId(LongFilter baggeNumberId) {
        this.baggeNumberId = baggeNumberId;
    }

    public LongFilter getHostId() {
        return hostId;
    }

    public Optional<LongFilter> optionalHostId() {
        return Optional.ofNullable(hostId);
    }

    public LongFilter hostId() {
        if (hostId == null) {
            setHostId(new LongFilter());
        }
        return hostId;
    }

    public void setHostId(LongFilter hostId) {
        this.hostId = hostId;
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
        final VisitorRegistrationCriteria that = (VisitorRegistrationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(visitorPhone, that.visitorPhone) &&
            Objects.equals(visitorName, that.visitorName) &&
            Objects.equals(purpose, that.purpose) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(baggeNumberId, that.baggeNumberId) &&
            Objects.equals(hostId, that.hostId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            visitorPhone,
            visitorName,
            purpose,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            baggeNumberId,
            hostId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VisitorRegistrationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalVisitorPhone().map(f -> "visitorPhone=" + f + ", ").orElse("") +
            optionalVisitorName().map(f -> "visitorName=" + f + ", ").orElse("") +
            optionalPurpose().map(f -> "purpose=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalBaggeNumberId().map(f -> "baggeNumberId=" + f + ", ").orElse("") +
            optionalHostId().map(f -> "hostId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
