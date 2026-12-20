package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLikelihood;
import com.ocmms.cmms.domain.enumeration.RiskSeverity;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkPermitRiskAnalysis} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitRiskAnalysisDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer riskNumber;

    @NotNull
    private String hazard;

    @NotNull
    private String potentialConsequence;

    @NotNull
    private RiskLikelihood likelihood;

    @NotNull
    private RiskSeverity severity;

    @NotNull
    private RiskLevel initialRiskLevel;

    @NotNull
    private String controlMeasures;

    @NotNull
    private RiskLevel residualRiskLevel;

    private String responsiblePerson;

    @NotNull
    private Boolean controlVerified;

    private ZonedDateTime reviewedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private WorkPermitDTO workPermit;

    private OrganizationMemberDTO assessedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRiskNumber() {
        return riskNumber;
    }

    public void setRiskNumber(Integer riskNumber) {
        this.riskNumber = riskNumber;
    }

    public String getHazard() {
        return hazard;
    }

    public void setHazard(String hazard) {
        this.hazard = hazard;
    }

    public String getPotentialConsequence() {
        return potentialConsequence;
    }

    public void setPotentialConsequence(String potentialConsequence) {
        this.potentialConsequence = potentialConsequence;
    }

    public RiskLikelihood getLikelihood() {
        return likelihood;
    }

    public void setLikelihood(RiskLikelihood likelihood) {
        this.likelihood = likelihood;
    }

    public RiskSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(RiskSeverity severity) {
        this.severity = severity;
    }

    public RiskLevel getInitialRiskLevel() {
        return initialRiskLevel;
    }

    public void setInitialRiskLevel(RiskLevel initialRiskLevel) {
        this.initialRiskLevel = initialRiskLevel;
    }

    public String getControlMeasures() {
        return controlMeasures;
    }

    public void setControlMeasures(String controlMeasures) {
        this.controlMeasures = controlMeasures;
    }

    public RiskLevel getResidualRiskLevel() {
        return residualRiskLevel;
    }

    public void setResidualRiskLevel(RiskLevel residualRiskLevel) {
        this.residualRiskLevel = residualRiskLevel;
    }

    public String getResponsiblePerson() {
        return responsiblePerson;
    }

    public void setResponsiblePerson(String responsiblePerson) {
        this.responsiblePerson = responsiblePerson;
    }

    public Boolean getControlVerified() {
        return controlVerified;
    }

    public void setControlVerified(Boolean controlVerified) {
        this.controlVerified = controlVerified;
    }

    public ZonedDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(ZonedDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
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

    public WorkPermitDTO getWorkPermit() {
        return workPermit;
    }

    public void setWorkPermit(WorkPermitDTO workPermit) {
        this.workPermit = workPermit;
    }

    public OrganizationMemberDTO getAssessedBy() {
        return assessedBy;
    }

    public void setAssessedBy(OrganizationMemberDTO assessedBy) {
        this.assessedBy = assessedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermitRiskAnalysisDTO)) {
            return false;
        }

        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = (WorkPermitRiskAnalysisDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workPermitRiskAnalysisDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitRiskAnalysisDTO{" +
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
            ", workPermit=" + getWorkPermit() +
            ", assessedBy=" + getAssessedBy() +
            "}";
    }
}
