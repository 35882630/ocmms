package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.SolarAlarmSeverity;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisStatus;
import com.ocmms.cmms.domain.enumeration.SolarDiagnosisType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarFaultDiagnosis.
 */
@Entity
@Table(name = "solar_fault_diagnosis")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarFaultDiagnosis extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "diagnosis_type", nullable = false)
    private SolarDiagnosisType diagnosisType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false)
    private SolarAlarmSeverity severity;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SolarDiagnosisStatus status;

    @NotNull
    @Column(name = "detected_at", nullable = false)
    private ZonedDateTime detectedAt;

    @Column(name = "last_detected_at")
    private ZonedDateTime lastDetectedAt;

    @Column(name = "resolved_at")
    private ZonedDateTime resolvedAt;

    @Column(name = "expected_power_kw", precision = 21, scale = 2)
    private BigDecimal expectedPowerKw;

    @Column(name = "measured_power_kw", precision = 21, scale = 2)
    private BigDecimal measuredPowerKw;

    @Column(name = "deviation_pct", precision = 21, scale = 2)
    private BigDecimal deviationPct;

    @Column(name = "baseline_performance_ratio_pct", precision = 21, scale = 2)
    private BigDecimal baselinePerformanceRatioPct;

    @Column(name = "observed_performance_ratio_pct", precision = 21, scale = 2)
    private BigDecimal observedPerformanceRatioPct;

    @Column(name = "confidence_pct", precision = 21, scale = 2)
    private BigDecimal confidencePct;

    @NotNull
    @Column(name = "summary", nullable = false)
    private String summary;

    @Column(name = "recommendation")
    private String recommendation;

    @Lob
    @Column(name = "evidence")
    private String evidence;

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

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "station" }, allowSetters = true)
    private SolarInverter inverter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "inverter", "panelModel" }, allowSetters = true)
    private SolarDcArray dcArray;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SolarFaultDiagnosis id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SolarDiagnosisType getDiagnosisType() {
        return this.diagnosisType;
    }

    public SolarFaultDiagnosis diagnosisType(SolarDiagnosisType diagnosisType) {
        this.setDiagnosisType(diagnosisType);
        return this;
    }

    public void setDiagnosisType(SolarDiagnosisType diagnosisType) {
        this.diagnosisType = diagnosisType;
    }

    public SolarAlarmSeverity getSeverity() {
        return this.severity;
    }

    public SolarFaultDiagnosis severity(SolarAlarmSeverity severity) {
        this.setSeverity(severity);
        return this;
    }

    public void setSeverity(SolarAlarmSeverity severity) {
        this.severity = severity;
    }

    public SolarDiagnosisStatus getStatus() {
        return this.status;
    }

    public SolarFaultDiagnosis status(SolarDiagnosisStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(SolarDiagnosisStatus status) {
        this.status = status;
    }

    public ZonedDateTime getDetectedAt() {
        return this.detectedAt;
    }

    public SolarFaultDiagnosis detectedAt(ZonedDateTime detectedAt) {
        this.setDetectedAt(detectedAt);
        return this;
    }

    public void setDetectedAt(ZonedDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }

    public ZonedDateTime getLastDetectedAt() {
        return this.lastDetectedAt;
    }

    public SolarFaultDiagnosis lastDetectedAt(ZonedDateTime lastDetectedAt) {
        this.setLastDetectedAt(lastDetectedAt);
        return this;
    }

    public void setLastDetectedAt(ZonedDateTime lastDetectedAt) {
        this.lastDetectedAt = lastDetectedAt;
    }

    public ZonedDateTime getResolvedAt() {
        return this.resolvedAt;
    }

    public SolarFaultDiagnosis resolvedAt(ZonedDateTime resolvedAt) {
        this.setResolvedAt(resolvedAt);
        return this;
    }

    public void setResolvedAt(ZonedDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public BigDecimal getExpectedPowerKw() {
        return this.expectedPowerKw;
    }

    public SolarFaultDiagnosis expectedPowerKw(BigDecimal expectedPowerKw) {
        this.setExpectedPowerKw(expectedPowerKw);
        return this;
    }

    public void setExpectedPowerKw(BigDecimal expectedPowerKw) {
        this.expectedPowerKw = expectedPowerKw;
    }

    public BigDecimal getMeasuredPowerKw() {
        return this.measuredPowerKw;
    }

    public SolarFaultDiagnosis measuredPowerKw(BigDecimal measuredPowerKw) {
        this.setMeasuredPowerKw(measuredPowerKw);
        return this;
    }

    public void setMeasuredPowerKw(BigDecimal measuredPowerKw) {
        this.measuredPowerKw = measuredPowerKw;
    }

    public BigDecimal getDeviationPct() {
        return this.deviationPct;
    }

    public SolarFaultDiagnosis deviationPct(BigDecimal deviationPct) {
        this.setDeviationPct(deviationPct);
        return this;
    }

    public void setDeviationPct(BigDecimal deviationPct) {
        this.deviationPct = deviationPct;
    }

    public BigDecimal getBaselinePerformanceRatioPct() {
        return this.baselinePerformanceRatioPct;
    }

    public SolarFaultDiagnosis baselinePerformanceRatioPct(BigDecimal baselinePerformanceRatioPct) {
        this.setBaselinePerformanceRatioPct(baselinePerformanceRatioPct);
        return this;
    }

    public void setBaselinePerformanceRatioPct(BigDecimal baselinePerformanceRatioPct) {
        this.baselinePerformanceRatioPct = baselinePerformanceRatioPct;
    }

    public BigDecimal getObservedPerformanceRatioPct() {
        return this.observedPerformanceRatioPct;
    }

    public SolarFaultDiagnosis observedPerformanceRatioPct(BigDecimal observedPerformanceRatioPct) {
        this.setObservedPerformanceRatioPct(observedPerformanceRatioPct);
        return this;
    }

    public void setObservedPerformanceRatioPct(BigDecimal observedPerformanceRatioPct) {
        this.observedPerformanceRatioPct = observedPerformanceRatioPct;
    }

    public BigDecimal getConfidencePct() {
        return this.confidencePct;
    }

    public SolarFaultDiagnosis confidencePct(BigDecimal confidencePct) {
        this.setConfidencePct(confidencePct);
        return this;
    }

    public void setConfidencePct(BigDecimal confidencePct) {
        this.confidencePct = confidencePct;
    }

    public String getSummary() {
        return this.summary;
    }

    public SolarFaultDiagnosis summary(String summary) {
        this.setSummary(summary);
        return this;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getRecommendation() {
        return this.recommendation;
    }

    public SolarFaultDiagnosis recommendation(String recommendation) {
        this.setRecommendation(recommendation);
        return this;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public String getEvidence() {
        return this.evidence;
    }

    public SolarFaultDiagnosis evidence(String evidence) {
        this.setEvidence(evidence);
        return this;
    }

    public void setEvidence(String evidence) {
        this.evidence = evidence;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarFaultDiagnosis createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarFaultDiagnosis createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarFaultDiagnosis lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarFaultDiagnosis lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarFaultDiagnosis setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public SolarInverter getInverter() {
        return this.inverter;
    }

    public void setInverter(SolarInverter solarInverter) {
        this.inverter = solarInverter;
    }

    public SolarFaultDiagnosis inverter(SolarInverter solarInverter) {
        this.setInverter(solarInverter);
        return this;
    }

    public SolarDcArray getDcArray() {
        return this.dcArray;
    }

    public void setDcArray(SolarDcArray solarDcArray) {
        this.dcArray = solarDcArray;
    }

    public SolarFaultDiagnosis dcArray(SolarDcArray solarDcArray) {
        this.setDcArray(solarDcArray);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarFaultDiagnosis)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarFaultDiagnosis) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarFaultDiagnosis{" +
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
            "}";
    }
}
