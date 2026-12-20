package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLikelihood;
import com.ocmms.cmms.domain.enumeration.RiskSeverity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A WorkPermitRiskAnalysis.
 */
@Entity
@Table(name = "work_permit_risk_analysis")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitRiskAnalysis extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "risk_number", nullable = false)
    private Integer riskNumber;

    @NotNull
    @Column(name = "hazard", nullable = false)
    private String hazard;

    @NotNull
    @Column(name = "potential_consequence", nullable = false)
    private String potentialConsequence;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "likelihood", nullable = false)
    private RiskLikelihood likelihood;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false)
    private RiskSeverity severity;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "initial_risk_level", nullable = false)
    private RiskLevel initialRiskLevel;

    @NotNull
    @Column(name = "control_measures", nullable = false)
    private String controlMeasures;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "residual_risk_level", nullable = false)
    private RiskLevel residualRiskLevel;

    @Column(name = "responsible_person")
    private String responsiblePerson;

    @NotNull
    @Column(name = "control_verified", nullable = false)
    private Boolean controlVerified;

    @Column(name = "reviewed_at")
    private ZonedDateTime reviewedAt;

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
    @JsonIgnoreProperties(
        value = {
            "requester",
            "functionalLocation",
            "equipment",
            "supportingDocumentses",
            "hotWorkPermit",
            "confinedSpacePermit",
            "workAtHeightPermit",
            "electricalWorkPermit",
            "excavationPermit",
            "lowTemperatureWorkPermit",
            "radiationWorkPermit",
            "liftingWorkPermit",
        },
        allowSetters = true
    )
    private WorkPermit workPermit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember assessedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkPermitRiskAnalysis id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRiskNumber() {
        return this.riskNumber;
    }

    public WorkPermitRiskAnalysis riskNumber(Integer riskNumber) {
        this.setRiskNumber(riskNumber);
        return this;
    }

    public void setRiskNumber(Integer riskNumber) {
        this.riskNumber = riskNumber;
    }

    public String getHazard() {
        return this.hazard;
    }

    public WorkPermitRiskAnalysis hazard(String hazard) {
        this.setHazard(hazard);
        return this;
    }

    public void setHazard(String hazard) {
        this.hazard = hazard;
    }

    public String getPotentialConsequence() {
        return this.potentialConsequence;
    }

    public WorkPermitRiskAnalysis potentialConsequence(String potentialConsequence) {
        this.setPotentialConsequence(potentialConsequence);
        return this;
    }

    public void setPotentialConsequence(String potentialConsequence) {
        this.potentialConsequence = potentialConsequence;
    }

    public RiskLikelihood getLikelihood() {
        return this.likelihood;
    }

    public WorkPermitRiskAnalysis likelihood(RiskLikelihood likelihood) {
        this.setLikelihood(likelihood);
        return this;
    }

    public void setLikelihood(RiskLikelihood likelihood) {
        this.likelihood = likelihood;
    }

    public RiskSeverity getSeverity() {
        return this.severity;
    }

    public WorkPermitRiskAnalysis severity(RiskSeverity severity) {
        this.setSeverity(severity);
        return this;
    }

    public void setSeverity(RiskSeverity severity) {
        this.severity = severity;
    }

    public RiskLevel getInitialRiskLevel() {
        return this.initialRiskLevel;
    }

    public WorkPermitRiskAnalysis initialRiskLevel(RiskLevel initialRiskLevel) {
        this.setInitialRiskLevel(initialRiskLevel);
        return this;
    }

    public void setInitialRiskLevel(RiskLevel initialRiskLevel) {
        this.initialRiskLevel = initialRiskLevel;
    }

    public String getControlMeasures() {
        return this.controlMeasures;
    }

    public WorkPermitRiskAnalysis controlMeasures(String controlMeasures) {
        this.setControlMeasures(controlMeasures);
        return this;
    }

    public void setControlMeasures(String controlMeasures) {
        this.controlMeasures = controlMeasures;
    }

    public RiskLevel getResidualRiskLevel() {
        return this.residualRiskLevel;
    }

    public WorkPermitRiskAnalysis residualRiskLevel(RiskLevel residualRiskLevel) {
        this.setResidualRiskLevel(residualRiskLevel);
        return this;
    }

    public void setResidualRiskLevel(RiskLevel residualRiskLevel) {
        this.residualRiskLevel = residualRiskLevel;
    }

    public String getResponsiblePerson() {
        return this.responsiblePerson;
    }

    public WorkPermitRiskAnalysis responsiblePerson(String responsiblePerson) {
        this.setResponsiblePerson(responsiblePerson);
        return this;
    }

    public void setResponsiblePerson(String responsiblePerson) {
        this.responsiblePerson = responsiblePerson;
    }

    public Boolean getControlVerified() {
        return this.controlVerified;
    }

    public WorkPermitRiskAnalysis controlVerified(Boolean controlVerified) {
        this.setControlVerified(controlVerified);
        return this;
    }

    public void setControlVerified(Boolean controlVerified) {
        this.controlVerified = controlVerified;
    }

    public ZonedDateTime getReviewedAt() {
        return this.reviewedAt;
    }

    public WorkPermitRiskAnalysis reviewedAt(ZonedDateTime reviewedAt) {
        this.setReviewedAt(reviewedAt);
        return this;
    }

    public void setReviewedAt(ZonedDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public WorkPermitRiskAnalysis createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public WorkPermitRiskAnalysis createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public WorkPermitRiskAnalysis lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public WorkPermitRiskAnalysis lastModifiedDate(Instant lastModifiedDate) {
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

    public WorkPermitRiskAnalysis setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public WorkPermitRiskAnalysis workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    public OrganizationMember getAssessedBy() {
        return this.assessedBy;
    }

    public void setAssessedBy(OrganizationMember organizationMember) {
        this.assessedBy = organizationMember;
    }

    public WorkPermitRiskAnalysis assessedBy(OrganizationMember organizationMember) {
        this.setAssessedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermitRiskAnalysis)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkPermitRiskAnalysis) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitRiskAnalysis{" +
            "id=" + getId() +
            ", riskNumber=" + getRiskNumber() +
            ", hazard='" + getHazard() + "'" +
            ", potentialConsequence='" + getPotentialConsequence() + "'" +
            ", likelihood='" + getLikelihood() + "'" +
            ", severity='" + getSeverity() + "'" +
            ", initialRiskLevel='" + getInitialRiskLevel() + "'" +
            ", controlMeasures='" + getControlMeasures() + "'" +
            ", residualRiskLevel='" + getResidualRiskLevel() + "'" +
            ", responsiblePerson='" + getResponsiblePerson() + "'" +
            ", controlVerified='" + getControlVerified() + "'" +
            ", reviewedAt='" + getReviewedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
