package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkPermitRiskAnalysisCriteriaTest {

    @Test
    void newWorkPermitRiskAnalysisCriteriaHasAllFiltersNullTest() {
        var workPermitRiskAnalysisCriteria = new WorkPermitRiskAnalysisCriteria();
        assertThat(workPermitRiskAnalysisCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workPermitRiskAnalysisCriteriaFluentMethodsCreatesFiltersTest() {
        var workPermitRiskAnalysisCriteria = new WorkPermitRiskAnalysisCriteria();

        setAllFilters(workPermitRiskAnalysisCriteria);

        assertThat(workPermitRiskAnalysisCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workPermitRiskAnalysisCriteriaCopyCreatesNullFilterTest() {
        var workPermitRiskAnalysisCriteria = new WorkPermitRiskAnalysisCriteria();
        var copy = workPermitRiskAnalysisCriteria.copy();

        assertThat(workPermitRiskAnalysisCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workPermitRiskAnalysisCriteria)
        );
    }

    @Test
    void workPermitRiskAnalysisCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workPermitRiskAnalysisCriteria = new WorkPermitRiskAnalysisCriteria();
        setAllFilters(workPermitRiskAnalysisCriteria);

        var copy = workPermitRiskAnalysisCriteria.copy();

        assertThat(workPermitRiskAnalysisCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workPermitRiskAnalysisCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workPermitRiskAnalysisCriteria = new WorkPermitRiskAnalysisCriteria();

        assertThat(workPermitRiskAnalysisCriteria).hasToString("WorkPermitRiskAnalysisCriteria{}");
    }

    private static void setAllFilters(WorkPermitRiskAnalysisCriteria workPermitRiskAnalysisCriteria) {
        workPermitRiskAnalysisCriteria.id();
        workPermitRiskAnalysisCriteria.riskNumber();
        workPermitRiskAnalysisCriteria.hazard();
        workPermitRiskAnalysisCriteria.potentialConsequence();
        workPermitRiskAnalysisCriteria.likelihood();
        workPermitRiskAnalysisCriteria.severity();
        workPermitRiskAnalysisCriteria.initialRiskLevel();
        workPermitRiskAnalysisCriteria.controlMeasures();
        workPermitRiskAnalysisCriteria.residualRiskLevel();
        workPermitRiskAnalysisCriteria.responsiblePerson();
        workPermitRiskAnalysisCriteria.controlVerified();
        workPermitRiskAnalysisCriteria.reviewedAt();
        workPermitRiskAnalysisCriteria.createdBy();
        workPermitRiskAnalysisCriteria.createdDate();
        workPermitRiskAnalysisCriteria.lastModifiedBy();
        workPermitRiskAnalysisCriteria.lastModifiedDate();
        workPermitRiskAnalysisCriteria.workPermitId();
        workPermitRiskAnalysisCriteria.assessedById();
        workPermitRiskAnalysisCriteria.distinct();
    }

    private static Condition<WorkPermitRiskAnalysisCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRiskNumber()) &&
                condition.apply(criteria.getHazard()) &&
                condition.apply(criteria.getPotentialConsequence()) &&
                condition.apply(criteria.getLikelihood()) &&
                condition.apply(criteria.getSeverity()) &&
                condition.apply(criteria.getInitialRiskLevel()) &&
                condition.apply(criteria.getControlMeasures()) &&
                condition.apply(criteria.getResidualRiskLevel()) &&
                condition.apply(criteria.getResponsiblePerson()) &&
                condition.apply(criteria.getControlVerified()) &&
                condition.apply(criteria.getReviewedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkPermitId()) &&
                condition.apply(criteria.getAssessedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkPermitRiskAnalysisCriteria> copyFiltersAre(
        WorkPermitRiskAnalysisCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRiskNumber(), copy.getRiskNumber()) &&
                condition.apply(criteria.getHazard(), copy.getHazard()) &&
                condition.apply(criteria.getPotentialConsequence(), copy.getPotentialConsequence()) &&
                condition.apply(criteria.getLikelihood(), copy.getLikelihood()) &&
                condition.apply(criteria.getSeverity(), copy.getSeverity()) &&
                condition.apply(criteria.getInitialRiskLevel(), copy.getInitialRiskLevel()) &&
                condition.apply(criteria.getControlMeasures(), copy.getControlMeasures()) &&
                condition.apply(criteria.getResidualRiskLevel(), copy.getResidualRiskLevel()) &&
                condition.apply(criteria.getResponsiblePerson(), copy.getResponsiblePerson()) &&
                condition.apply(criteria.getControlVerified(), copy.getControlVerified()) &&
                condition.apply(criteria.getReviewedAt(), copy.getReviewedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkPermitId(), copy.getWorkPermitId()) &&
                condition.apply(criteria.getAssessedById(), copy.getAssessedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
