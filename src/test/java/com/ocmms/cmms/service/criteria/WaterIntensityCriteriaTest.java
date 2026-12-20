package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WaterIntensityCriteriaTest {

    @Test
    void newWaterIntensityCriteriaHasAllFiltersNullTest() {
        var waterIntensityCriteria = new WaterIntensityCriteria();
        assertThat(waterIntensityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void waterIntensityCriteriaFluentMethodsCreatesFiltersTest() {
        var waterIntensityCriteria = new WaterIntensityCriteria();

        setAllFilters(waterIntensityCriteria);

        assertThat(waterIntensityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void waterIntensityCriteriaCopyCreatesNullFilterTest() {
        var waterIntensityCriteria = new WaterIntensityCriteria();
        var copy = waterIntensityCriteria.copy();

        assertThat(waterIntensityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(waterIntensityCriteria)
        );
    }

    @Test
    void waterIntensityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var waterIntensityCriteria = new WaterIntensityCriteria();
        setAllFilters(waterIntensityCriteria);

        var copy = waterIntensityCriteria.copy();

        assertThat(waterIntensityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(waterIntensityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var waterIntensityCriteria = new WaterIntensityCriteria();

        assertThat(waterIntensityCriteria).hasToString("WaterIntensityCriteria{}");
    }

    private static void setAllFilters(WaterIntensityCriteria waterIntensityCriteria) {
        waterIntensityCriteria.id();
        waterIntensityCriteria.resultValue();
        waterIntensityCriteria.dataRecordTime();
        waterIntensityCriteria.memo();
        waterIntensityCriteria.periodStart();
        waterIntensityCriteria.periodEnd();
        waterIntensityCriteria.consumptionM3();
        waterIntensityCriteria.productionQuantity();
        waterIntensityCriteria.createdBy();
        waterIntensityCriteria.createdDate();
        waterIntensityCriteria.lastModifiedBy();
        waterIntensityCriteria.lastModifiedDate();
        waterIntensityCriteria.plantSectionId();
        waterIntensityCriteria.uomId();
        waterIntensityCriteria.dashboardSubTopicId();
        waterIntensityCriteria.distinct();
    }

    private static Condition<WaterIntensityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getResultValue()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getConsumptionM3()) &&
                condition.apply(criteria.getProductionQuantity()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WaterIntensityCriteria> copyFiltersAre(
        WaterIntensityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getResultValue(), copy.getResultValue()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getConsumptionM3(), copy.getConsumptionM3()) &&
                condition.apply(criteria.getProductionQuantity(), copy.getProductionQuantity()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getUomId(), copy.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId(), copy.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
