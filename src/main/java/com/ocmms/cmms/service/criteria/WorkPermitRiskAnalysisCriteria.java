package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLikelihood;
import com.ocmms.cmms.domain.enumeration.RiskSeverity;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.WorkPermitRiskAnalysis} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.WorkPermitRiskAnalysisResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /work-permit-risk-analyses?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitRiskAnalysisCriteria implements Serializable, Criteria {

    /**
     * Class for filtering RiskLikelihood
     */
    public static class RiskLikelihoodFilter extends Filter<RiskLikelihood> {

        public RiskLikelihoodFilter() {}

        public RiskLikelihoodFilter(RiskLikelihoodFilter filter) {
            super(filter);
        }

        @Override
        public RiskLikelihoodFilter copy() {
            return new RiskLikelihoodFilter(this);
        }
    }

    /**
     * Class for filtering RiskSeverity
     */
    public static class RiskSeverityFilter extends Filter<RiskSeverity> {

        public RiskSeverityFilter() {}

        public RiskSeverityFilter(RiskSeverityFilter filter) {
            super(filter);
        }

        @Override
        public RiskSeverityFilter copy() {
            return new RiskSeverityFilter(this);
        }
    }

    /**
     * Class for filtering RiskLevel
     */
    public static class RiskLevelFilter extends Filter<RiskLevel> {

        public RiskLevelFilter() {}

        public RiskLevelFilter(RiskLevelFilter filter) {
            super(filter);
        }

        @Override
        public RiskLevelFilter copy() {
            return new RiskLevelFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter riskNumber;

    private StringFilter hazard;

    private StringFilter potentialConsequence;

    private RiskLikelihoodFilter likelihood;

    private RiskSeverityFilter severity;

    private RiskLevelFilter initialRiskLevel;

    private StringFilter controlMeasures;

    private RiskLevelFilter residualRiskLevel;

    private StringFilter responsiblePerson;

    private BooleanFilter controlVerified;

    private ZonedDateTimeFilter reviewedAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter workPermitId;

    private LongFilter assessedById;

    private Boolean distinct;

    public WorkPermitRiskAnalysisCriteria() {}

    public WorkPermitRiskAnalysisCriteria(WorkPermitRiskAnalysisCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.riskNumber = other.optionalRiskNumber().map(IntegerFilter::copy).orElse(null);
        this.hazard = other.optionalHazard().map(StringFilter::copy).orElse(null);
        this.potentialConsequence = other.optionalPotentialConsequence().map(StringFilter::copy).orElse(null);
        this.likelihood = other.optionalLikelihood().map(RiskLikelihoodFilter::copy).orElse(null);
        this.severity = other.optionalSeverity().map(RiskSeverityFilter::copy).orElse(null);
        this.initialRiskLevel = other.optionalInitialRiskLevel().map(RiskLevelFilter::copy).orElse(null);
        this.controlMeasures = other.optionalControlMeasures().map(StringFilter::copy).orElse(null);
        this.residualRiskLevel = other.optionalResidualRiskLevel().map(RiskLevelFilter::copy).orElse(null);
        this.responsiblePerson = other.optionalResponsiblePerson().map(StringFilter::copy).orElse(null);
        this.controlVerified = other.optionalControlVerified().map(BooleanFilter::copy).orElse(null);
        this.reviewedAt = other.optionalReviewedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.workPermitId = other.optionalWorkPermitId().map(LongFilter::copy).orElse(null);
        this.assessedById = other.optionalAssessedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public WorkPermitRiskAnalysisCriteria copy() {
        return new WorkPermitRiskAnalysisCriteria(this);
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

    public IntegerFilter getRiskNumber() {
        return riskNumber;
    }

    public Optional<IntegerFilter> optionalRiskNumber() {
        return Optional.ofNullable(riskNumber);
    }

    public IntegerFilter riskNumber() {
        if (riskNumber == null) {
            setRiskNumber(new IntegerFilter());
        }
        return riskNumber;
    }

    public void setRiskNumber(IntegerFilter riskNumber) {
        this.riskNumber = riskNumber;
    }

    public StringFilter getHazard() {
        return hazard;
    }

    public Optional<StringFilter> optionalHazard() {
        return Optional.ofNullable(hazard);
    }

    public StringFilter hazard() {
        if (hazard == null) {
            setHazard(new StringFilter());
        }
        return hazard;
    }

    public void setHazard(StringFilter hazard) {
        this.hazard = hazard;
    }

    public StringFilter getPotentialConsequence() {
        return potentialConsequence;
    }

    public Optional<StringFilter> optionalPotentialConsequence() {
        return Optional.ofNullable(potentialConsequence);
    }

    public StringFilter potentialConsequence() {
        if (potentialConsequence == null) {
            setPotentialConsequence(new StringFilter());
        }
        return potentialConsequence;
    }

    public void setPotentialConsequence(StringFilter potentialConsequence) {
        this.potentialConsequence = potentialConsequence;
    }

    public RiskLikelihoodFilter getLikelihood() {
        return likelihood;
    }

    public Optional<RiskLikelihoodFilter> optionalLikelihood() {
        return Optional.ofNullable(likelihood);
    }

    public RiskLikelihoodFilter likelihood() {
        if (likelihood == null) {
            setLikelihood(new RiskLikelihoodFilter());
        }
        return likelihood;
    }

    public void setLikelihood(RiskLikelihoodFilter likelihood) {
        this.likelihood = likelihood;
    }

    public RiskSeverityFilter getSeverity() {
        return severity;
    }

    public Optional<RiskSeverityFilter> optionalSeverity() {
        return Optional.ofNullable(severity);
    }

    public RiskSeverityFilter severity() {
        if (severity == null) {
            setSeverity(new RiskSeverityFilter());
        }
        return severity;
    }

    public void setSeverity(RiskSeverityFilter severity) {
        this.severity = severity;
    }

    public RiskLevelFilter getInitialRiskLevel() {
        return initialRiskLevel;
    }

    public Optional<RiskLevelFilter> optionalInitialRiskLevel() {
        return Optional.ofNullable(initialRiskLevel);
    }

    public RiskLevelFilter initialRiskLevel() {
        if (initialRiskLevel == null) {
            setInitialRiskLevel(new RiskLevelFilter());
        }
        return initialRiskLevel;
    }

    public void setInitialRiskLevel(RiskLevelFilter initialRiskLevel) {
        this.initialRiskLevel = initialRiskLevel;
    }

    public StringFilter getControlMeasures() {
        return controlMeasures;
    }

    public Optional<StringFilter> optionalControlMeasures() {
        return Optional.ofNullable(controlMeasures);
    }

    public StringFilter controlMeasures() {
        if (controlMeasures == null) {
            setControlMeasures(new StringFilter());
        }
        return controlMeasures;
    }

    public void setControlMeasures(StringFilter controlMeasures) {
        this.controlMeasures = controlMeasures;
    }

    public RiskLevelFilter getResidualRiskLevel() {
        return residualRiskLevel;
    }

    public Optional<RiskLevelFilter> optionalResidualRiskLevel() {
        return Optional.ofNullable(residualRiskLevel);
    }

    public RiskLevelFilter residualRiskLevel() {
        if (residualRiskLevel == null) {
            setResidualRiskLevel(new RiskLevelFilter());
        }
        return residualRiskLevel;
    }

    public void setResidualRiskLevel(RiskLevelFilter residualRiskLevel) {
        this.residualRiskLevel = residualRiskLevel;
    }

    public StringFilter getResponsiblePerson() {
        return responsiblePerson;
    }

    public Optional<StringFilter> optionalResponsiblePerson() {
        return Optional.ofNullable(responsiblePerson);
    }

    public StringFilter responsiblePerson() {
        if (responsiblePerson == null) {
            setResponsiblePerson(new StringFilter());
        }
        return responsiblePerson;
    }

    public void setResponsiblePerson(StringFilter responsiblePerson) {
        this.responsiblePerson = responsiblePerson;
    }

    public BooleanFilter getControlVerified() {
        return controlVerified;
    }

    public Optional<BooleanFilter> optionalControlVerified() {
        return Optional.ofNullable(controlVerified);
    }

    public BooleanFilter controlVerified() {
        if (controlVerified == null) {
            setControlVerified(new BooleanFilter());
        }
        return controlVerified;
    }

    public void setControlVerified(BooleanFilter controlVerified) {
        this.controlVerified = controlVerified;
    }

    public ZonedDateTimeFilter getReviewedAt() {
        return reviewedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalReviewedAt() {
        return Optional.ofNullable(reviewedAt);
    }

    public ZonedDateTimeFilter reviewedAt() {
        if (reviewedAt == null) {
            setReviewedAt(new ZonedDateTimeFilter());
        }
        return reviewedAt;
    }

    public void setReviewedAt(ZonedDateTimeFilter reviewedAt) {
        this.reviewedAt = reviewedAt;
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

    public LongFilter getWorkPermitId() {
        return workPermitId;
    }

    public Optional<LongFilter> optionalWorkPermitId() {
        return Optional.ofNullable(workPermitId);
    }

    public LongFilter workPermitId() {
        if (workPermitId == null) {
            setWorkPermitId(new LongFilter());
        }
        return workPermitId;
    }

    public void setWorkPermitId(LongFilter workPermitId) {
        this.workPermitId = workPermitId;
    }

    public LongFilter getAssessedById() {
        return assessedById;
    }

    public Optional<LongFilter> optionalAssessedById() {
        return Optional.ofNullable(assessedById);
    }

    public LongFilter assessedById() {
        if (assessedById == null) {
            setAssessedById(new LongFilter());
        }
        return assessedById;
    }

    public void setAssessedById(LongFilter assessedById) {
        this.assessedById = assessedById;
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
        final WorkPermitRiskAnalysisCriteria that = (WorkPermitRiskAnalysisCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(riskNumber, that.riskNumber) &&
            Objects.equals(hazard, that.hazard) &&
            Objects.equals(potentialConsequence, that.potentialConsequence) &&
            Objects.equals(likelihood, that.likelihood) &&
            Objects.equals(severity, that.severity) &&
            Objects.equals(initialRiskLevel, that.initialRiskLevel) &&
            Objects.equals(controlMeasures, that.controlMeasures) &&
            Objects.equals(residualRiskLevel, that.residualRiskLevel) &&
            Objects.equals(responsiblePerson, that.responsiblePerson) &&
            Objects.equals(controlVerified, that.controlVerified) &&
            Objects.equals(reviewedAt, that.reviewedAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(workPermitId, that.workPermitId) &&
            Objects.equals(assessedById, that.assessedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            riskNumber,
            hazard,
            potentialConsequence,
            likelihood,
            severity,
            initialRiskLevel,
            controlMeasures,
            residualRiskLevel,
            responsiblePerson,
            controlVerified,
            reviewedAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            workPermitId,
            assessedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitRiskAnalysisCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRiskNumber().map(f -> "riskNumber=" + f + ", ").orElse("") +
            optionalHazard().map(f -> "hazard=" + f + ", ").orElse("") +
            optionalPotentialConsequence().map(f -> "potentialConsequence=" + f + ", ").orElse("") +
            optionalLikelihood().map(f -> "likelihood=" + f + ", ").orElse("") +
            optionalSeverity().map(f -> "severity=" + f + ", ").orElse("") +
            optionalInitialRiskLevel().map(f -> "initialRiskLevel=" + f + ", ").orElse("") +
            optionalControlMeasures().map(f -> "controlMeasures=" + f + ", ").orElse("") +
            optionalResidualRiskLevel().map(f -> "residualRiskLevel=" + f + ", ").orElse("") +
            optionalResponsiblePerson().map(f -> "responsiblePerson=" + f + ", ").orElse("") +
            optionalControlVerified().map(f -> "controlVerified=" + f + ", ").orElse("") +
            optionalReviewedAt().map(f -> "reviewedAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalWorkPermitId().map(f -> "workPermitId=" + f + ", ").orElse("") +
            optionalAssessedById().map(f -> "assessedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
