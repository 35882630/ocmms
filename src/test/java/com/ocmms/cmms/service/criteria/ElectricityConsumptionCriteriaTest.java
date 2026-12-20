package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ElectricityConsumptionCriteriaTest {

    @Test
    void newElectricityConsumptionCriteriaHasAllFiltersNullTest() {
        var electricityConsumptionCriteria = new ElectricityConsumptionCriteria();
        assertThat(electricityConsumptionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void electricityConsumptionCriteriaFluentMethodsCreatesFiltersTest() {
        var electricityConsumptionCriteria = new ElectricityConsumptionCriteria();

        setAllFilters(electricityConsumptionCriteria);

        assertThat(electricityConsumptionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void electricityConsumptionCriteriaCopyCreatesNullFilterTest() {
        var electricityConsumptionCriteria = new ElectricityConsumptionCriteria();
        var copy = electricityConsumptionCriteria.copy();

        assertThat(electricityConsumptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(electricityConsumptionCriteria)
        );
    }

    @Test
    void electricityConsumptionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var electricityConsumptionCriteria = new ElectricityConsumptionCriteria();
        setAllFilters(electricityConsumptionCriteria);

        var copy = electricityConsumptionCriteria.copy();

        assertThat(electricityConsumptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(electricityConsumptionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var electricityConsumptionCriteria = new ElectricityConsumptionCriteria();

        assertThat(electricityConsumptionCriteria).hasToString("ElectricityConsumptionCriteria{}");
    }

    private static void setAllFilters(ElectricityConsumptionCriteria electricityConsumptionCriteria) {
        electricityConsumptionCriteria.id();
        electricityConsumptionCriteria.dataRecordTime();
        electricityConsumptionCriteria.resultValue();
        electricityConsumptionCriteria.memo();
        electricityConsumptionCriteria.electricityType();
        electricityConsumptionCriteria.periodStart();
        electricityConsumptionCriteria.periodEnd();
        electricityConsumptionCriteria.previousReading();
        electricityConsumptionCriteria.currentReading();
        electricityConsumptionCriteria.consumptionKwh();
        electricityConsumptionCriteria.recordQuality();
        electricityConsumptionCriteria.createdBy();
        electricityConsumptionCriteria.createdDate();
        electricityConsumptionCriteria.lastModifiedBy();
        electricityConsumptionCriteria.lastModifiedDate();
        electricityConsumptionCriteria.meterId();
        electricityConsumptionCriteria.plantSectionId();
        electricityConsumptionCriteria.uomId();
        electricityConsumptionCriteria.dashboardSubTopicId();
        electricityConsumptionCriteria.distinct();
    }

    private static Condition<ElectricityConsumptionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getElectricityType()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getPreviousReading()) &&
                condition.apply(criteria.getCurrentReading()) &&
                condition.apply(criteria.getConsumptionKwh()) &&
                condition.apply(criteria.getRecordQuality()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMeterId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ElectricityConsumptionCriteria> copyFiltersAre(
        ElectricityConsumptionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue(), copy.getResultValue()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getElectricityType(), copy.getElectricityType()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getPreviousReading(), copy.getPreviousReading()) &&
                condition.apply(criteria.getCurrentReading(), copy.getCurrentReading()) &&
                condition.apply(criteria.getConsumptionKwh(), copy.getConsumptionKwh()) &&
                condition.apply(criteria.getRecordQuality(), copy.getRecordQuality()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMeterId(), copy.getMeterId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getUomId(), copy.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId(), copy.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
