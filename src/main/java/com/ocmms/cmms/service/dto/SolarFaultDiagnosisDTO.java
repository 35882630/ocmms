package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.SolarAlarmSeverity;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisStatus;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.SolarFaultDiagnosis} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarFaultDiagnosisDTO implements Serializable {

    private Long id;

    @NotNull
    private SolarDiagnosisType diagnosisType;

    @NotNull
    private SolarAlarmSeverity severity;

    @NotNull
    private SolarDiagnosisStatus status;

    @NotNull
    private ZonedDateTime detectedAt;

    private ZonedDateTime lastDetectedAt;

    private ZonedDateTime resolvedAt;

    private BigDecimal expectedPowerKw;

    private BigDecimal measuredPowerKw;

    private BigDecimal deviationPct;

    private BigDecimal baselinePerformanceRatioPct;

    private BigDecimal observedPerformanceRatioPct;

    private BigDecimal confidencePct;

    @NotNull
    private String summary;

    private String recommendation;

    @Lob
    private String evidence;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private SolarInverterDTO inverter;

    private SolarDcArrayDTO dcArray;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SolarDiagnosisType getDiagnosisType() {
        return diagnosisType;
    }

    public void setDiagnosisType(SolarDiagnosisType diagnosisType) {
        this.diagnosisType = diagnosisType;
    }

    public SolarAlarmSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(SolarAlarmSeverity severity) {
        this.severity = severity;
    }

    public SolarDiagnosisStatus getStatus() {
        return status;
    }

    public void setStatus(SolarDiagnosisStatus status) {
        this.status = status;
    }

    public ZonedDateTime getDetectedAt() {
        return detectedAt;
    }

    public void setDetectedAt(ZonedDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }

    public ZonedDateTime getLastDetectedAt() {
        return lastDetectedAt;
    }

    public void setLastDetectedAt(ZonedDateTime lastDetectedAt) {
        this.lastDetectedAt = lastDetectedAt;
    }

    public ZonedDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(ZonedDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public BigDecimal getExpectedPowerKw() {
        return expectedPowerKw;
    }

    public void setExpectedPowerKw(BigDecimal expectedPowerKw) {
        this.expectedPowerKw = expectedPowerKw;
    }

    public BigDecimal getMeasuredPowerKw() {
        return measuredPowerKw;
    }

    public void setMeasuredPowerKw(BigDecimal measuredPowerKw) {
        this.measuredPowerKw = measuredPowerKw;
    }

    public BigDecimal getDeviationPct() {
        return deviationPct;
    }

    public void setDeviationPct(BigDecimal deviationPct) {
        this.deviationPct = deviationPct;
    }

    public BigDecimal getBaselinePerformanceRatioPct() {
        return baselinePerformanceRatioPct;
    }

    public void setBaselinePerformanceRatioPct(BigDecimal baselinePerformanceRatioPct) {
        this.baselinePerformanceRatioPct = baselinePerformanceRatioPct;
    }

    public BigDecimal getObservedPerformanceRatioPct() {
        return observedPerformanceRatioPct;
    }

    public void setObservedPerformanceRatioPct(BigDecimal observedPerformanceRatioPct) {
        this.observedPerformanceRatioPct = observedPerformanceRatioPct;
    }

    public BigDecimal getConfidencePct() {
        return confidencePct;
    }

    public void setConfidencePct(BigDecimal confidencePct) {
        this.confidencePct = confidencePct;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public String getEvidence() {
        return evidence;
    }

    public void setEvidence(String evidence) {
        this.evidence = evidence;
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

    public SolarInverterDTO getInverter() {
        return inverter;
    }

    public void setInverter(SolarInverterDTO inverter) {
        this.inverter = inverter;
    }

    public SolarDcArrayDTO getDcArray() {
        return dcArray;
    }

    public void setDcArray(SolarDcArrayDTO dcArray) {
        this.dcArray = dcArray;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarFaultDiagnosisDTO)) {
            return false;
        }

        SolarFaultDiagnosisDTO solarFaultDiagnosisDTO = (SolarFaultDiagnosisDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, solarFaultDiagnosisDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarFaultDiagnosisDTO{" +
            "id=" + getId() +
            ", diagnosisType='" + getDiagnosisType() + "'" +
            ", severity='" + getSeverity() + "'" +
            ", status='" + getStatus() + "'" +
            ", detectedAt='" + getDetectedAt() + "'" +
            ", lastDetectedAt='" + getLastDetectedAt() + "'" +
            ", resolvedAt='" + getResolvedAt() + "'" +
            ", expectedPowerKw=" + getExpectedPowerKw() +
            ", measuredPowerKw=" + getMeasuredPowerKw() +
            ", deviationPct=" + getDeviationPct() +
            ", baselinePerformanceRatioPct=" + getBaselinePerformanceRatioPct() +
            ", observedPerformanceRatioPct=" + getObservedPerformanceRatioPct() +
            ", confidencePct=" + getConfidencePct() +
            ", summary='" + getSummary() + "'" +
            ", recommendation='" + getRecommendation() + "'" +
            ", evidence='" + getEvidence() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", inverter=" + getInverter() +
            ", dcArray=" + getDcArray() +
            "}";
    }
}
