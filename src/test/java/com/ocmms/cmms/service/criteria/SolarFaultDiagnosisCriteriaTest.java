package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SolarFaultDiagnosisCriteriaTest {

    @Test
    void newSolarFaultDiagnosisCriteriaHasAllFiltersNullTest() {
        var solarFaultDiagnosisCriteria = new SolarFaultDiagnosisCriteria();
        assertThat(solarFaultDiagnosisCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void solarFaultDiagnosisCriteriaFluentMethodsCreatesFiltersTest() {
        var solarFaultDiagnosisCriteria = new SolarFaultDiagnosisCriteria();

        setAllFilters(solarFaultDiagnosisCriteria);

        assertThat(solarFaultDiagnosisCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void solarFaultDiagnosisCriteriaCopyCreatesNullFilterTest() {
        var solarFaultDiagnosisCriteria = new SolarFaultDiagnosisCriteria();
        var copy = solarFaultDiagnosisCriteria.copy();

        assertThat(solarFaultDiagnosisCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(solarFaultDiagnosisCriteria)
        );
    }

    @Test
    void solarFaultDiagnosisCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var solarFaultDiagnosisCriteria = new SolarFaultDiagnosisCriteria();
        setAllFilters(solarFaultDiagnosisCriteria);

        var copy = solarFaultDiagnosisCriteria.copy();

        assertThat(solarFaultDiagnosisCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(solarFaultDiagnosisCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var solarFaultDiagnosisCriteria = new SolarFaultDiagnosisCriteria();

        assertThat(solarFaultDiagnosisCriteria).hasToString("SolarFaultDiagnosisCriteria{}");
    }

    private static void setAllFilters(SolarFaultDiagnosisCriteria solarFaultDiagnosisCriteria) {
        solarFaultDiagnosisCriteria.id();
        solarFaultDiagnosisCriteria.diagnosisType();
        solarFaultDiagnosisCriteria.severity();
        solarFaultDiagnosisCriteria.status();
        solarFaultDiagnosisCriteria.detectedAt();
        solarFaultDiagnosisCriteria.lastDetectedAt();
        solarFaultDiagnosisCriteria.resolvedAt();
        solarFaultDiagnosisCriteria.expectedPowerKw();
        solarFaultDiagnosisCriteria.measuredPowerKw();
        solarFaultDiagnosisCriteria.deviationPct();
        solarFaultDiagnosisCriteria.baselinePerformanceRatioPct();
        solarFaultDiagnosisCriteria.observedPerformanceRatioPct();
        solarFaultDiagnosisCriteria.confidencePct();
        solarFaultDiagnosisCriteria.summary();
        solarFaultDiagnosisCriteria.recommendation();
        solarFaultDiagnosisCriteria.createdBy();
        solarFaultDiagnosisCriteria.createdDate();
        solarFaultDiagnosisCriteria.lastModifiedBy();
        solarFaultDiagnosisCriteria.lastModifiedDate();
        solarFaultDiagnosisCriteria.inverterId();
        solarFaultDiagnosisCriteria.dcArrayId();
        solarFaultDiagnosisCriteria.distinct();
    }

    private static Condition<SolarFaultDiagnosisCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDiagnosisType()) &&
                condition.apply(criteria.getSeverity()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getDetectedAt()) &&
                condition.apply(criteria.getLastDetectedAt()) &&
                condition.apply(criteria.getResolvedAt()) &&
                condition.apply(criteria.getExpectedPowerKw()) &&
                condition.apply(criteria.getMeasuredPowerKw()) &&
                condition.apply(criteria.getDeviationPct()) &&
                condition.apply(criteria.getBaselinePerformanceRatioPct()) &&
                condition.apply(criteria.getObservedPerformanceRatioPct()) &&
                condition.apply(criteria.getConfidencePct()) &&
                condition.apply(criteria.getSummary()) &&
                condition.apply(criteria.getRecommendation()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getInverterId()) &&
                condition.apply(criteria.getDcArrayId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SolarFaultDiagnosisCriteria> copyFiltersAre(
        SolarFaultDiagnosisCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDiagnosisType(), copy.getDiagnosisType()) &&
                condition.apply(criteria.getSeverity(), copy.getSeverity()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getDetectedAt(), copy.getDetectedAt()) &&
                condition.apply(criteria.getLastDetectedAt(), copy.getLastDetectedAt()) &&
                condition.apply(criteria.getResolvedAt(), copy.getResolvedAt()) &&
                condition.apply(criteria.getExpectedPowerKw(), copy.getExpectedPowerKw()) &&
                condition.apply(criteria.getMeasuredPowerKw(), copy.getMeasuredPowerKw()) &&
                condition.apply(criteria.getDeviationPct(), copy.getDeviationPct()) &&
                condition.apply(criteria.getBaselinePerformanceRatioPct(), copy.getBaselinePerformanceRatioPct()) &&
                condition.apply(criteria.getObservedPerformanceRatioPct(), copy.getObservedPerformanceRatioPct()) &&
                condition.apply(criteria.getConfidencePct(), copy.getConfidencePct()) &&
                condition.apply(criteria.getSummary(), copy.getSummary()) &&
                condition.apply(criteria.getRecommendation(), copy.getRecommendation()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getInverterId(), copy.getInverterId()) &&
                condition.apply(criteria.getDcArrayId(), copy.getDcArrayId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
