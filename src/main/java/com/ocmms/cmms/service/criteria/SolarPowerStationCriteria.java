package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.SolarStationStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SolarPowerStation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SolarPowerStationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /solar-power-stations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarPowerStationCriteria implements Serializable, Criteria {

    /**
     * Class for filtering SolarStationStatus
     */
    public static class SolarStationStatusFilter extends Filter<SolarStationStatus> {

        public SolarStationStatusFilter() {}

        public SolarStationStatusFilter(SolarStationStatusFilter filter) {
            super(filter);
        }

        @Override
        public SolarStationStatusFilter copy() {
            return new SolarStationStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter stationCode;

    private StringFilter name;

    private StringFilter location;

    private BigDecimalFilter latitude;

    private BigDecimalFilter longitude;

    private BigDecimalFilter ratedAcCapacityKw;

    private BigDecimalFilter installedDcCapacityKw;

    private LocalDateFilter commissionedAt;

    private StringFilter timezone;

    private SolarStationStatusFilter status;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public SolarPowerStationCriteria() {}

    public SolarPowerStationCriteria(SolarPowerStationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.stationCode = other.optionalStationCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.location = other.optionalLocation().map(StringFilter::copy).orElse(null);
        this.latitude = other.optionalLatitude().map(BigDecimalFilter::copy).orElse(null);
        this.longitude = other.optionalLongitude().map(BigDecimalFilter::copy).orElse(null);
        this.ratedAcCapacityKw = other.optionalRatedAcCapacityKw().map(BigDecimalFilter::copy).orElse(null);
        this.installedDcCapacityKw = other.optionalInstalledDcCapacityKw().map(BigDecimalFilter::copy).orElse(null);
        this.commissionedAt = other.optionalCommissionedAt().map(LocalDateFilter::copy).orElse(null);
        this.timezone = other.optionalTimezone().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(SolarStationStatusFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SolarPowerStationCriteria copy() {
        return new SolarPowerStationCriteria(this);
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

    public StringFilter getStationCode() {
        return stationCode;
    }

    public Optional<StringFilter> optionalStationCode() {
        return Optional.ofNullable(stationCode);
    }

    public StringFilter stationCode() {
        if (stationCode == null) {
            setStationCode(new StringFilter());
        }
        return stationCode;
    }

    public void setStationCode(StringFilter stationCode) {
        this.stationCode = stationCode;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getLocation() {
        return location;
    }

    public Optional<StringFilter> optionalLocation() {
        return Optional.ofNullable(location);
    }

    public StringFilter location() {
        if (location == null) {
            setLocation(new StringFilter());
        }
        return location;
    }

    public void setLocation(StringFilter location) {
        this.location = location;
    }

    public BigDecimalFilter getLatitude() {
        return latitude;
    }

    public Optional<BigDecimalFilter> optionalLatitude() {
        return Optional.ofNullable(latitude);
    }

    public BigDecimalFilter latitude() {
        if (latitude == null) {
            setLatitude(new BigDecimalFilter());
        }
        return latitude;
    }

    public void setLatitude(BigDecimalFilter latitude) {
        this.latitude = latitude;
    }

    public BigDecimalFilter getLongitude() {
        return longitude;
    }

    public Optional<BigDecimalFilter> optionalLongitude() {
        return Optional.ofNullable(longitude);
    }

    public BigDecimalFilter longitude() {
        if (longitude == null) {
            setLongitude(new BigDecimalFilter());
        }
        return longitude;
    }

    public void setLongitude(BigDecimalFilter longitude) {
        this.longitude = longitude;
    }

    public BigDecimalFilter getRatedAcCapacityKw() {
        return ratedAcCapacityKw;
    }

    public Optional<BigDecimalFilter> optionalRatedAcCapacityKw() {
        return Optional.ofNullable(ratedAcCapacityKw);
    }

    public BigDecimalFilter ratedAcCapacityKw() {
        if (ratedAcCapacityKw == null) {
            setRatedAcCapacityKw(new BigDecimalFilter());
        }
        return ratedAcCapacityKw;
    }

    public void setRatedAcCapacityKw(BigDecimalFilter ratedAcCapacityKw) {
        this.ratedAcCapacityKw = ratedAcCapacityKw;
    }

    public BigDecimalFilter getInstalledDcCapacityKw() {
        return installedDcCapacityKw;
    }

    public Optional<BigDecimalFilter> optionalInstalledDcCapacityKw() {
        return Optional.ofNullable(installedDcCapacityKw);
    }

    public BigDecimalFilter installedDcCapacityKw() {
        if (installedDcCapacityKw == null) {
            setInstalledDcCapacityKw(new BigDecimalFilter());
        }
        return installedDcCapacityKw;
    }

    public void setInstalledDcCapacityKw(BigDecimalFilter installedDcCapacityKw) {
        this.installedDcCapacityKw = installedDcCapacityKw;
    }

    public LocalDateFilter getCommissionedAt() {
        return commissionedAt;
    }

    public Optional<LocalDateFilter> optionalCommissionedAt() {
        return Optional.ofNullable(commissionedAt);
    }

    public LocalDateFilter commissionedAt() {
        if (commissionedAt == null) {
            setCommissionedAt(new LocalDateFilter());
        }
        return commissionedAt;
    }

    public void setCommissionedAt(LocalDateFilter commissionedAt) {
        this.commissionedAt = commissionedAt;
    }

    public StringFilter getTimezone() {
        return timezone;
    }

    public Optional<StringFilter> optionalTimezone() {
        return Optional.ofNullable(timezone);
    }

    public StringFilter timezone() {
        if (timezone == null) {
            setTimezone(new StringFilter());
        }
        return timezone;
    }

    public void setTimezone(StringFilter timezone) {
        this.timezone = timezone;
    }

    public SolarStationStatusFilter getStatus() {
        return status;
    }

    public Optional<SolarStationStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public SolarStationStatusFilter status() {
        if (status == null) {
            setStatus(new SolarStationStatusFilter());
        }
        return status;
    }

    public void setStatus(SolarStationStatusFilter status) {
        this.status = status;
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
        final SolarPowerStationCriteria that = (SolarPowerStationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(stationCode, that.stationCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(location, that.location) &&
            Objects.equals(latitude, that.latitude) &&
            Objects.equals(longitude, that.longitude) &&
            Objects.equals(ratedAcCapacityKw, that.ratedAcCapacityKw) &&
            Objects.equals(installedDcCapacityKw, that.installedDcCapacityKw) &&
            Objects.equals(commissionedAt, that.commissionedAt) &&
            Objects.equals(timezone, that.timezone) &&
            Objects.equals(status, that.status) &&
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
            stationCode,
            name,
            location,
            latitude,
            longitude,
            ratedAcCapacityKw,
            installedDcCapacityKw,
            commissionedAt,
            timezone,
            status,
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
        return "SolarPowerStationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalStationCode().map(f -> "stationCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalLocation().map(f -> "location=" + f + ", ").orElse("") +
            optionalLatitude().map(f -> "latitude=" + f + ", ").orElse("") +
            optionalLongitude().map(f -> "longitude=" + f + ", ").orElse("") +
            optionalRatedAcCapacityKw().map(f -> "ratedAcCapacityKw=" + f + ", ").orElse("") +
            optionalInstalledDcCapacityKw().map(f -> "installedDcCapacityKw=" + f + ", ").orElse("") +
            optionalCommissionedAt().map(f -> "commissionedAt=" + f + ", ").orElse("") +
            optionalTimezone().map(f -> "timezone=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
