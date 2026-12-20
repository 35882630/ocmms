package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.SolarInverterStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SolarInverter} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SolarInverterResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /solar-inverters?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarInverterCriteria implements Serializable, Criteria {

    /**
     * Class for filtering SolarInverterStatus
     */
    public static class SolarInverterStatusFilter extends Filter<SolarInverterStatus> {

        public SolarInverterStatusFilter() {}

        public SolarInverterStatusFilter(SolarInverterStatusFilter filter) {
            super(filter);
        }

        @Override
        public SolarInverterStatusFilter copy() {
            return new SolarInverterStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter inverterCode;

    private StringFilter serialNumber;

    private StringFilter manufacturer;

    private StringFilter model;

    private BigDecimalFilter ratedAcPowerKw;

    private BigDecimalFilter maxDcInputPowerKw;

    private BigDecimalFilter ratedEfficiencyPct;

    private IntegerFilter mpptCount;

    private LocalDateFilter commissionedAt;

    private SolarInverterStatusFilter status;

    private ZonedDateTimeFilter lastCommunicationAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter stationId;

    private Boolean distinct;

    public SolarInverterCriteria() {}

    public SolarInverterCriteria(SolarInverterCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.inverterCode = other.optionalInverterCode().map(StringFilter::copy).orElse(null);
        this.serialNumber = other.optionalSerialNumber().map(StringFilter::copy).orElse(null);
        this.manufacturer = other.optionalManufacturer().map(StringFilter::copy).orElse(null);
        this.model = other.optionalModel().map(StringFilter::copy).orElse(null);
        this.ratedAcPowerKw = other.optionalRatedAcPowerKw().map(BigDecimalFilter::copy).orElse(null);
        this.maxDcInputPowerKw = other.optionalMaxDcInputPowerKw().map(BigDecimalFilter::copy).orElse(null);
        this.ratedEfficiencyPct = other.optionalRatedEfficiencyPct().map(BigDecimalFilter::copy).orElse(null);
        this.mpptCount = other.optionalMpptCount().map(IntegerFilter::copy).orElse(null);
        this.commissionedAt = other.optionalCommissionedAt().map(LocalDateFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(SolarInverterStatusFilter::copy).orElse(null);
        this.lastCommunicationAt = other.optionalLastCommunicationAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.stationId = other.optionalStationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SolarInverterCriteria copy() {
        return new SolarInverterCriteria(this);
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

    public StringFilter getInverterCode() {
        return inverterCode;
    }

    public Optional<StringFilter> optionalInverterCode() {
        return Optional.ofNullable(inverterCode);
    }

    public StringFilter inverterCode() {
        if (inverterCode == null) {
            setInverterCode(new StringFilter());
        }
        return inverterCode;
    }

    public void setInverterCode(StringFilter inverterCode) {
        this.inverterCode = inverterCode;
    }

    public StringFilter getSerialNumber() {
        return serialNumber;
    }

    public Optional<StringFilter> optionalSerialNumber() {
        return Optional.ofNullable(serialNumber);
    }

    public StringFilter serialNumber() {
        if (serialNumber == null) {
            setSerialNumber(new StringFilter());
        }
        return serialNumber;
    }

    public void setSerialNumber(StringFilter serialNumber) {
        this.serialNumber = serialNumber;
    }

    public StringFilter getManufacturer() {
        return manufacturer;
    }

    public Optional<StringFilter> optionalManufacturer() {
        return Optional.ofNullable(manufacturer);
    }

    public StringFilter manufacturer() {
        if (manufacturer == null) {
            setManufacturer(new StringFilter());
        }
        return manufacturer;
    }

    public void setManufacturer(StringFilter manufacturer) {
        this.manufacturer = manufacturer;
    }

    public StringFilter getModel() {
        return model;
    }

    public Optional<StringFilter> optionalModel() {
        return Optional.ofNullable(model);
    }

    public StringFilter model() {
        if (model == null) {
            setModel(new StringFilter());
        }
        return model;
    }

    public void setModel(StringFilter model) {
        this.model = model;
    }

    public BigDecimalFilter getRatedAcPowerKw() {
        return ratedAcPowerKw;
    }

    public Optional<BigDecimalFilter> optionalRatedAcPowerKw() {
        return Optional.ofNullable(ratedAcPowerKw);
    }

    public BigDecimalFilter ratedAcPowerKw() {
        if (ratedAcPowerKw == null) {
            setRatedAcPowerKw(new BigDecimalFilter());
        }
        return ratedAcPowerKw;
    }

    public void setRatedAcPowerKw(BigDecimalFilter ratedAcPowerKw) {
        this.ratedAcPowerKw = ratedAcPowerKw;
    }

    public BigDecimalFilter getMaxDcInputPowerKw() {
        return maxDcInputPowerKw;
    }

    public Optional<BigDecimalFilter> optionalMaxDcInputPowerKw() {
        return Optional.ofNullable(maxDcInputPowerKw);
    }

    public BigDecimalFilter maxDcInputPowerKw() {
        if (maxDcInputPowerKw == null) {
            setMaxDcInputPowerKw(new BigDecimalFilter());
        }
        return maxDcInputPowerKw;
    }

    public void setMaxDcInputPowerKw(BigDecimalFilter maxDcInputPowerKw) {
        this.maxDcInputPowerKw = maxDcInputPowerKw;
    }

    public BigDecimalFilter getRatedEfficiencyPct() {
        return ratedEfficiencyPct;
    }

    public Optional<BigDecimalFilter> optionalRatedEfficiencyPct() {
        return Optional.ofNullable(ratedEfficiencyPct);
    }

    public BigDecimalFilter ratedEfficiencyPct() {
        if (ratedEfficiencyPct == null) {
            setRatedEfficiencyPct(new BigDecimalFilter());
        }
        return ratedEfficiencyPct;
    }

    public void setRatedEfficiencyPct(BigDecimalFilter ratedEfficiencyPct) {
        this.ratedEfficiencyPct = ratedEfficiencyPct;
    }

    public IntegerFilter getMpptCount() {
        return mpptCount;
    }

    public Optional<IntegerFilter> optionalMpptCount() {
        return Optional.ofNullable(mpptCount);
    }

    public IntegerFilter mpptCount() {
        if (mpptCount == null) {
            setMpptCount(new IntegerFilter());
        }
        return mpptCount;
    }

    public void setMpptCount(IntegerFilter mpptCount) {
        this.mpptCount = mpptCount;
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

    public SolarInverterStatusFilter getStatus() {
        return status;
    }

    public Optional<SolarInverterStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public SolarInverterStatusFilter status() {
        if (status == null) {
            setStatus(new SolarInverterStatusFilter());
        }
        return status;
    }

    public void setStatus(SolarInverterStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getLastCommunicationAt() {
        return lastCommunicationAt;
    }

    public Optional<ZonedDateTimeFilter> optionalLastCommunicationAt() {
        return Optional.ofNullable(lastCommunicationAt);
    }

    public ZonedDateTimeFilter lastCommunicationAt() {
        if (lastCommunicationAt == null) {
            setLastCommunicationAt(new ZonedDateTimeFilter());
        }
        return lastCommunicationAt;
    }

    public void setLastCommunicationAt(ZonedDateTimeFilter lastCommunicationAt) {
        this.lastCommunicationAt = lastCommunicationAt;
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

    public LongFilter getStationId() {
        return stationId;
    }

    public Optional<LongFilter> optionalStationId() {
        return Optional.ofNullable(stationId);
    }

    public LongFilter stationId() {
        if (stationId == null) {
            setStationId(new LongFilter());
        }
        return stationId;
    }

    public void setStationId(LongFilter stationId) {
        this.stationId = stationId;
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
        final SolarInverterCriteria that = (SolarInverterCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(inverterCode, that.inverterCode) &&
            Objects.equals(serialNumber, that.serialNumber) &&
            Objects.equals(manufacturer, that.manufacturer) &&
            Objects.equals(model, that.model) &&
            Objects.equals(ratedAcPowerKw, that.ratedAcPowerKw) &&
            Objects.equals(maxDcInputPowerKw, that.maxDcInputPowerKw) &&
            Objects.equals(ratedEfficiencyPct, that.ratedEfficiencyPct) &&
            Objects.equals(mpptCount, that.mpptCount) &&
            Objects.equals(commissionedAt, that.commissionedAt) &&
            Objects.equals(status, that.status) &&
            Objects.equals(lastCommunicationAt, that.lastCommunicationAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(stationId, that.stationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            inverterCode,
            serialNumber,
            manufacturer,
            model,
            ratedAcPowerKw,
            maxDcInputPowerKw,
            ratedEfficiencyPct,
            mpptCount,
            commissionedAt,
            status,
            lastCommunicationAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            stationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarInverterCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalInverterCode().map(f -> "inverterCode=" + f + ", ").orElse("") +
            optionalSerialNumber().map(f -> "serialNumber=" + f + ", ").orElse("") +
            optionalManufacturer().map(f -> "manufacturer=" + f + ", ").orElse("") +
            optionalModel().map(f -> "model=" + f + ", ").orElse("") +
            optionalRatedAcPowerKw().map(f -> "ratedAcPowerKw=" + f + ", ").orElse("") +
            optionalMaxDcInputPowerKw().map(f -> "maxDcInputPowerKw=" + f + ", ").orElse("") +
            optionalRatedEfficiencyPct().map(f -> "ratedEfficiencyPct=" + f + ", ").orElse("") +
            optionalMpptCount().map(f -> "mpptCount=" + f + ", ").orElse("") +
            optionalCommissionedAt().map(f -> "commissionedAt=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalLastCommunicationAt().map(f -> "lastCommunicationAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalStationId().map(f -> "stationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
