package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WaterConsumptionCriteriaTest {

    @Test
    void newWaterConsumptionCriteriaHasAllFiltersNullTest() {
        var waterConsumptionCriteria = new WaterConsumptionCriteria();
        assertThat(waterConsumptionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void waterConsumptionCriteriaFluentMethodsCreatesFiltersTest() {
        var waterConsumptionCriteria = new WaterConsumptionCriteria();

        setAllFilters(waterConsumptionCriteria);

        assertThat(waterConsumptionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void waterConsumptionCriteriaCopyCreatesNullFilterTest() {
        var waterConsumptionCriteria = new WaterConsumptionCriteria();
        var copy = waterConsumptionCriteria.copy();

        assertThat(waterConsumptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(waterConsumptionCriteria)
        );
    }

    @Test
    void waterConsumptionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var waterConsumptionCriteria = new WaterConsumptionCriteria();
        setAllFilters(waterConsumptionCriteria);

        var copy = waterConsumptionCriteria.copy();

        assertThat(waterConsumptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(waterConsumptionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var waterConsumptionCriteria = new WaterConsumptionCriteria();

        assertThat(waterConsumptionCriteria).hasToString("WaterConsumptionCriteria{}");
    }

    private static void setAllFilters(WaterConsumptionCriteria waterConsumptionCriteria) {
        waterConsumptionCriteria.id();
        waterConsumptionCriteria.dataRecordTime();
        waterConsumptionCriteria.periodStart();
        waterConsumptionCriteria.periodEnd();
        waterConsumptionCriteria.previousReading();
        waterConsumptionCriteria.currentReading();
        waterConsumptionCriteria.consumptionM3();
        waterConsumptionCriteria.recordQuality();
        waterConsumptionCriteria.memo();
        waterConsumptionCriteria.createdBy();
        waterConsumptionCriteria.createdDate();
        waterConsumptionCriteria.lastModifiedBy();
        waterConsumptionCriteria.lastModifiedDate();
        waterConsumptionCriteria.meterId();
        waterConsumptionCriteria.unitId();
        waterConsumptionCriteria.distinct();
    }

    private static Condition<WaterConsumptionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getPreviousReading()) &&
                condition.apply(criteria.getCurrentReading()) &&
                condition.apply(criteria.getConsumptionM3()) &&
                condition.apply(criteria.getRecordQuality()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMeterId()) &&
                condition.apply(criteria.getUnitId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WaterConsumptionCriteria> copyFiltersAre(
        WaterConsumptionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getPreviousReading(), copy.getPreviousReading()) &&
                condition.apply(criteria.getCurrentReading(), copy.getCurrentReading()) &&
                condition.apply(criteria.getConsumptionM3(), copy.getConsumptionM3()) &&
                condition.apply(criteria.getRecordQuality(), copy.getRecordQuality()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMeterId(), copy.getMeterId()) &&
                condition.apply(criteria.getUnitId(), copy.getUnitId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
