package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.SolarAlarmSeverity;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisStatus;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SolarFaultDiagnosis} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SolarFaultDiagnosisResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /solar-fault-diagnoses?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarFaultDiagnosisCriteria implements Serializable, Criteria {

    /**
     * Class for filtering SolarDiagnosisType
     */
    public static class SolarDiagnosisTypeFilter extends Filter<SolarDiagnosisType> {

        public SolarDiagnosisTypeFilter() {}

        public SolarDiagnosisTypeFilter(SolarDiagnosisTypeFilter filter) {
            super(filter);
        }

        @Override
        public SolarDiagnosisTypeFilter copy() {
            return new SolarDiagnosisTypeFilter(this);
        }
    }

    /**
     * Class for filtering SolarAlarmSeverity
     */
    public static class SolarAlarmSeverityFilter extends Filter<SolarAlarmSeverity> {

        public SolarAlarmSeverityFilter() {}

        public SolarAlarmSeverityFilter(SolarAlarmSeverityFilter filter) {
            super(filter);
        }

        @Override
        public SolarAlarmSeverityFilter copy() {
            return new SolarAlarmSeverityFilter(this);
        }
    }

    /**
     * Class for filtering SolarDiagnosisStatus
     */
    public static class SolarDiagnosisStatusFilter extends Filter<SolarDiagnosisStatus> {

        public SolarDiagnosisStatusFilter() {}

        public SolarDiagnosisStatusFilter(SolarDiagnosisStatusFilter filter) {
            super(filter);
        }

        @Override
        public SolarDiagnosisStatusFilter copy() {
            return new SolarDiagnosisStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private SolarDiagnosisTypeFilter diagnosisType;

    private SolarAlarmSeverityFilter severity;

    private SolarDiagnosisStatusFilter status;

    private ZonedDateTimeFilter detectedAt;

    private ZonedDateTimeFilter lastDetectedAt;

    private ZonedDateTimeFilter resolvedAt;

    private BigDecimalFilter expectedPowerKw;

    private BigDecimalFilter measuredPowerKw;

    private BigDecimalFilter deviationPct;

    private BigDecimalFilter baselinePerformanceRatioPct;

    private BigDecimalFilter observedPerformanceRatioPct;

    private BigDecimalFilter confidencePct;

    private StringFilter summary;

    private StringFilter recommendation;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter inverterId;

    private LongFilter dcArrayId;

    private Boolean distinct;

    public SolarFaultDiagnosisCriteria() {}

    public SolarFaultDiagnosisCriteria(SolarFaultDiagnosisCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.diagnosisType = other.optionalDiagnosisType().map(SolarDiagnosisTypeFilter::copy).orElse(null);
        this.severity = other.optionalSeverity().map(SolarAlarmSeverityFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(SolarDiagnosisStatusFilter::copy).orElse(null);
        this.detectedAt = other.optionalDetectedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.lastDetectedAt = other.optionalLastDetectedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.resolvedAt = other.optionalResolvedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.expectedPowerKw = other.optionalExpectedPowerKw().map(BigDecimalFilter::copy).orElse(null);
        this.measuredPowerKw = other.optionalMeasuredPowerKw().map(BigDecimalFilter::copy).orElse(null);
        this.deviationPct = other.optionalDeviationPct().map(BigDecimalFilter::copy).orElse(null);
        this.baselinePerformanceRatioPct = other.optionalBaselinePerformanceRatioPct().map(BigDecimalFilter::copy).orElse(null);
        this.observedPerformanceRatioPct = other.optionalObservedPerformanceRatioPct().map(BigDecimalFilter::copy).orElse(null);
        this.confidencePct = other.optionalConfidencePct().map(BigDecimalFilter::copy).orElse(null);
        this.summary = other.optionalSummary().map(StringFilter::copy).orElse(null);
        this.recommendation = other.optionalRecommendation().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.inverterId = other.optionalInverterId().map(LongFilter::copy).orElse(null);
        this.dcArrayId = other.optionalDcArrayId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SolarFaultDiagnosisCriteria copy() {
        return new SolarFaultDiagnosisCriteria(this);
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

    public SolarDiagnosisTypeFilter getDiagnosisType() {
        return diagnosisType;
    }

    public Optional<SolarDiagnosisTypeFilter> optionalDiagnosisType() {
        return Optional.ofNullable(diagnosisType);
    }

    public SolarDiagnosisTypeFilter diagnosisType() {
        if (diagnosisType == null) {
            setDiagnosisType(new SolarDiagnosisTypeFilter());
        }
        return diagnosisType;
    }

    public void setDiagnosisType(SolarDiagnosisTypeFilter diagnosisType) {
        this.diagnosisType = diagnosisType;
    }

    public SolarAlarmSeverityFilter getSeverity() {
        return severity;
    }

    public Optional<SolarAlarmSeverityFilter> optionalSeverity() {
        return Optional.ofNullable(severity);
    }

    public SolarAlarmSeverityFilter severity() {
        if (severity == null) {
            setSeverity(new SolarAlarmSeverityFilter());
        }
        return severity;
    }

    public void setSeverity(SolarAlarmSeverityFilter severity) {
        this.severity = severity;
    }

    public SolarDiagnosisStatusFilter getStatus() {
        return status;
    }

    public Optional<SolarDiagnosisStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public SolarDiagnosisStatusFilter status() {
        if (status == null) {
            setStatus(new SolarDiagnosisStatusFilter());
        }
        return status;
    }

    public void setStatus(SolarDiagnosisStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getDetectedAt() {
        return detectedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalDetectedAt() {
        return Optional.ofNullable(detectedAt);
    }

    public ZonedDateTimeFilter detectedAt() {
        if (detectedAt == null) {
            setDetectedAt(new ZonedDateTimeFilter());
        }
        return detectedAt;
    }

    public void setDetectedAt(ZonedDateTimeFilter detectedAt) {
        this.detectedAt = detectedAt;
    }

    public ZonedDateTimeFilter getLastDetectedAt() {
        return lastDetectedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalLastDetectedAt() {
        return Optional.ofNullable(lastDetectedAt);
    }

    public ZonedDateTimeFilter lastDetectedAt() {
        if (lastDetectedAt == null) {
            setLastDetectedAt(new ZonedDateTimeFilter());
        }
        return lastDetectedAt;
    }

    public void setLastDetectedAt(ZonedDateTimeFilter lastDetectedAt) {
        this.lastDetectedAt = lastDetectedAt;
    }

    public ZonedDateTimeFilter getResolvedAt() {
        return resolvedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalResolvedAt() {
        return Optional.ofNullable(resolvedAt);
    }

    public ZonedDateTimeFilter resolvedAt() {
        if (resolvedAt == null) {
            setResolvedAt(new ZonedDateTimeFilter());
        }
        return resolvedAt;
    }

    public void setResolvedAt(ZonedDateTimeFilter resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public BigDecimalFilter getExpectedPowerKw() {
        return expectedPowerKw;
    }

    public Optional<BigDecimalFilter> optionalExpectedPowerKw() {
        return Optional.ofNullable(expectedPowerKw);
    }

    public BigDecimalFilter expectedPowerKw() {
        if (expectedPowerKw == null) {
            setExpectedPowerKw(new BigDecimalFilter());
        }
        return expectedPowerKw;
    }

    public void setExpectedPowerKw(BigDecimalFilter expectedPowerKw) {
        this.expectedPowerKw = expectedPowerKw;
    }

    public BigDecimalFilter getMeasuredPowerKw() {
        return measuredPowerKw;
    }

    public Optional<BigDecimalFilter> optionalMeasuredPowerKw() {
        return Optional.ofNullable(measuredPowerKw);
    }

    public BigDecimalFilter measuredPowerKw() {
        if (measuredPowerKw == null) {
            setMeasuredPowerKw(new BigDecimalFilter());
        }
        return measuredPowerKw;
    }

    public void setMeasuredPowerKw(BigDecimalFilter measuredPowerKw) {
        this.measuredPowerKw = measuredPowerKw;
    }

    public BigDecimalFilter getDeviationPct() {
        return deviationPct;
    }

    public Optional<BigDecimalFilter> optionalDeviationPct() {
        return Optional.ofNullable(deviationPct);
    }

    public BigDecimalFilter deviationPct() {
        if (deviationPct == null) {
            setDeviationPct(new BigDecimalFilter());
        }
        return deviationPct;
    }

    public void setDeviationPct(BigDecimalFilter deviationPct) {
        this.deviationPct = deviationPct;
    }

    public BigDecimalFilter getBaselinePerformanceRatioPct() {
        return baselinePerformanceRatioPct;
    }

    public Optional<BigDecimalFilter> optionalBaselinePerformanceRatioPct() {
        return Optional.ofNullable(baselinePerformanceRatioPct);
    }

    public BigDecimalFilter baselinePerformanceRatioPct() {
        if (baselinePerformanceRatioPct == null) {
            setBaselinePerformanceRatioPct(new BigDecimalFilter());
        }
        return baselinePerformanceRatioPct;
    }

    public void setBaselinePerformanceRatioPct(BigDecimalFilter baselinePerformanceRatioPct) {
        this.baselinePerformanceRatioPct = baselinePerformanceRatioPct;
    }

    public BigDecimalFilter getObservedPerformanceRatioPct() {
        return observedPerformanceRatioPct;
    }

    public Optional<BigDecimalFilter> optionalObservedPerformanceRatioPct() {
        return Optional.ofNullable(observedPerformanceRatioPct);
    }

    public BigDecimalFilter observedPerformanceRatioPct() {
        if (observedPerformanceRatioPct == null) {
            setObservedPerformanceRatioPct(new BigDecimalFilter());
        }
        return observedPerformanceRatioPct;
    }

    public void setObservedPerformanceRatioPct(BigDecimalFilter observedPerformanceRatioPct) {
        this.observedPerformanceRatioPct = observedPerformanceRatioPct;
    }

    public BigDecimalFilter getConfidencePct() {
        return confidencePct;
    }

    public Optional<BigDecimalFilter> optionalConfidencePct() {
        return Optional.ofNullable(confidencePct);
    }

    public BigDecimalFilter confidencePct() {
        if (confidencePct == null) {
            setConfidencePct(new BigDecimalFilter());
        }
        return confidencePct;
    }

    public void setConfidencePct(BigDecimalFilter confidencePct) {
        this.confidencePct = confidencePct;
    }

    public StringFilter getSummary() {
        return summary;
    }

    public Optional<StringFilter> optionalSummary() {
        return Optional.ofNullable(summary);
    }

    public StringFilter summary() {
        if (summary == null) {
            setSummary(new StringFilter());
        }
        return summary;
    }

    public void setSummary(StringFilter summary) {
        this.summary = summary;
    }

    public StringFilter getRecommendation() {
        return recommendation;
    }

    public Optional<StringFilter> optionalRecommendation() {
        return Optional.ofNullable(recommendation);
    }

    public StringFilter recommendation() {
        if (recommendation == null) {
            setRecommendation(new StringFilter());
        }
        return recommendation;
    }

    public void setRecommendation(StringFilter recommendation) {
        this.recommendation = recommendation;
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

    public LongFilter getInverterId() {
        return inverterId;
    }

    public Optional<LongFilter> optionalInverterId() {
        return Optional.ofNullable(inverterId);
    }

    public LongFilter inverterId() {
        if (inverterId == null) {
            setInverterId(new LongFilter());
        }
        return inverterId;
    }

    public void setInverterId(LongFilter inverterId) {
        this.inverterId = inverterId;
    }

    public LongFilter getDcArrayId() {
        return dcArrayId;
    }

    public Optional<LongFilter> optionalDcArrayId() {
        return Optional.ofNullable(dcArrayId);
    }

    public LongFilter dcArrayId() {
        if (dcArrayId == null) {
            setDcArrayId(new LongFilter());
        }
        return dcArrayId;
    }

    public void setDcArrayId(LongFilter dcArrayId) {
        this.dcArrayId = dcArrayId;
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
        final SolarFaultDiagnosisCriteria that = (SolarFaultDiagnosisCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(diagnosisType, that.diagnosisType) &&
            Objects.equals(severity, that.severity) &&
            Objects.equals(status, that.status) &&
            Objects.equals(detectedAt, that.detectedAt) &&
            Objects.equals(lastDetectedAt, that.lastDetectedAt) &&
            Objects.equals(resolvedAt, that.resolvedAt) &&
            Objects.equals(expectedPowerKw, that.expectedPowerKw) &&
            Objects.equals(measuredPowerKw, that.measuredPowerKw) &&
            Objects.equals(deviationPct, that.deviationPct) &&
            Objects.equals(baselinePerformanceRatioPct, that.baselinePerformanceRatioPct) &&
            Objects.equals(observedPerformanceRatioPct, that.observedPerformanceRatioPct) &&
            Objects.equals(confidencePct, that.confidencePct) &&
            Objects.equals(summary, that.summary) &&
            Objects.equals(recommendation, that.recommendation) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(inverterId, that.inverterId) &&
            Objects.equals(dcArrayId, that.dcArrayId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            diagnosisType,
            severity,
            status,
            detectedAt,
            lastDetectedAt,
            resolvedAt,
            expectedPowerKw,
            measuredPowerKw,
            deviationPct,
            baselinePerformanceRatioPct,
            observedPerformanceRatioPct,
            confidencePct,
            summary,
            recommendation,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            inverterId,
            dcArrayId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarFaultDiagnosisCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDiagnosisType().map(f -> "diagnosisType=" + f + ", ").orElse("") +
            optionalSeverity().map(f -> "severity=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalDetectedAt().map(f -> "detectedAt=" + f + ", ").orElse("") +
            optionalLastDetectedAt().map(f -> "lastDetectedAt=" + f + ", ").orElse("") +
            optionalResolvedAt().map(f -> "resolvedAt=" + f + ", ").orElse("") +
            optionalExpectedPowerKw().map(f -> "expectedPowerKw=" + f + ", ").orElse("") +
            optionalMeasuredPowerKw().map(f -> "measuredPowerKw=" + f + ", ").orElse("") +
            optionalDeviationPct().map(f -> "deviationPct=" + f + ", ").orElse("") +
            optionalBaselinePerformanceRatioPct().map(f -> "baselinePerformanceRatioPct=" + f + ", ").orElse("") +
            optionalObservedPerformanceRatioPct().map(f -> "observedPerformanceRatioPct=" + f + ", ").orElse("") +
            optionalConfidencePct().map(f -> "confidencePct=" + f + ", ").orElse("") +
            optionalSummary().map(f -> "summary=" + f + ", ").orElse("") +
            optionalRecommendation().map(f -> "recommendation=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalInverterId().map(f -> "inverterId=" + f + ", ").orElse("") +
            optionalDcArrayId().map(f -> "dcArrayId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
