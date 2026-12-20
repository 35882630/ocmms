package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SolarGenerationHistoryCriteriaTest {

    @Test
    void newSolarGenerationHistoryCriteriaHasAllFiltersNullTest() {
        var solarGenerationHistoryCriteria = new SolarGenerationHistoryCriteria();
        assertThat(solarGenerationHistoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void solarGenerationHistoryCriteriaFluentMethodsCreatesFiltersTest() {
        var solarGenerationHistoryCriteria = new SolarGenerationHistoryCriteria();

        setAllFilters(solarGenerationHistoryCriteria);

        assertThat(solarGenerationHistoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void solarGenerationHistoryCriteriaCopyCreatesNullFilterTest() {
        var solarGenerationHistoryCriteria = new SolarGenerationHistoryCriteria();
        var copy = solarGenerationHistoryCriteria.copy();

        assertThat(solarGenerationHistoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(solarGenerationHistoryCriteria)
        );
    }

    @Test
    void solarGenerationHistoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var solarGenerationHistoryCriteria = new SolarGenerationHistoryCriteria();
        setAllFilters(solarGenerationHistoryCriteria);

        var copy = solarGenerationHistoryCriteria.copy();

        assertThat(solarGenerationHistoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(solarGenerationHistoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var solarGenerationHistoryCriteria = new SolarGenerationHistoryCriteria();

        assertThat(solarGenerationHistoryCriteria).hasToString("SolarGenerationHistoryCriteria{}");
    }

    private static void setAllFilters(SolarGenerationHistoryCriteria solarGenerationHistoryCriteria) {
        solarGenerationHistoryCriteria.id();
        solarGenerationHistoryCriteria.periodType();
        solarGenerationHistoryCriteria.periodStart();
        solarGenerationHistoryCriteria.periodEnd();
        solarGenerationHistoryCriteria.energyKwh();
        solarGenerationHistoryCriteria.maxPowerKw();
        solarGenerationHistoryCriteria.averagePowerKw();
        solarGenerationHistoryCriteria.installedDcCapacityKwSnapshot();
        solarGenerationHistoryCriteria.specificYieldKwhPerKw();
        solarGenerationHistoryCriteria.performanceRatioPct();
        solarGenerationHistoryCriteria.availabilityPct();
        solarGenerationHistoryCriteria.faultCount();
        solarGenerationHistoryCriteria.createdBy();
        solarGenerationHistoryCriteria.createdDate();
        solarGenerationHistoryCriteria.lastModifiedBy();
        solarGenerationHistoryCriteria.lastModifiedDate();
        solarGenerationHistoryCriteria.inverterId();
        solarGenerationHistoryCriteria.distinct();
    }

    private static Condition<SolarGenerationHistoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPeriodType()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getEnergyKwh()) &&
                condition.apply(criteria.getMaxPowerKw()) &&
                condition.apply(criteria.getAveragePowerKw()) &&
                condition.apply(criteria.getInstalledDcCapacityKwSnapshot()) &&
                condition.apply(criteria.getSpecificYieldKwhPerKw()) &&
                condition.apply(criteria.getPerformanceRatioPct()) &&
                condition.apply(criteria.getAvailabilityPct()) &&
                condition.apply(criteria.getFaultCount()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getInverterId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SolarGenerationHistoryCriteria> copyFiltersAre(
        SolarGenerationHistoryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPeriodType(), copy.getPeriodType()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getEnergyKwh(), copy.getEnergyKwh()) &&
                condition.apply(criteria.getMaxPowerKw(), copy.getMaxPowerKw()) &&
                condition.apply(criteria.getAveragePowerKw(), copy.getAveragePowerKw()) &&
                condition.apply(criteria.getInstalledDcCapacityKwSnapshot(), copy.getInstalledDcCapacityKwSnapshot()) &&
                condition.apply(criteria.getSpecificYieldKwhPerKw(), copy.getSpecificYieldKwhPerKw()) &&
                condition.apply(criteria.getPerformanceRatioPct(), copy.getPerformanceRatioPct()) &&
                condition.apply(criteria.getAvailabilityPct(), copy.getAvailabilityPct()) &&
                condition.apply(criteria.getFaultCount(), copy.getFaultCount()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getInverterId(), copy.getInverterId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
