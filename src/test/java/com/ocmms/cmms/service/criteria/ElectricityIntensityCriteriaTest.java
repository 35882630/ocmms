package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ElectricityIntensityCriteriaTest {

    @Test
    void newElectricityIntensityCriteriaHasAllFiltersNullTest() {
        var electricityIntensityCriteria = new ElectricityIntensityCriteria();
        assertThat(electricityIntensityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void electricityIntensityCriteriaFluentMethodsCreatesFiltersTest() {
        var electricityIntensityCriteria = new ElectricityIntensityCriteria();

        setAllFilters(electricityIntensityCriteria);

        assertThat(electricityIntensityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void electricityIntensityCriteriaCopyCreatesNullFilterTest() {
        var electricityIntensityCriteria = new ElectricityIntensityCriteria();
        var copy = electricityIntensityCriteria.copy();

        assertThat(electricityIntensityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(electricityIntensityCriteria)
        );
    }

    @Test
    void electricityIntensityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var electricityIntensityCriteria = new ElectricityIntensityCriteria();
        setAllFilters(electricityIntensityCriteria);

        var copy = electricityIntensityCriteria.copy();

        assertThat(electricityIntensityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(electricityIntensityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var electricityIntensityCriteria = new ElectricityIntensityCriteria();

        assertThat(electricityIntensityCriteria).hasToString("ElectricityIntensityCriteria{}");
    }

    private static void setAllFilters(ElectricityIntensityCriteria electricityIntensityCriteria) {
        electricityIntensityCriteria.id();
        electricityIntensityCriteria.dataRecordTime();
        electricityIntensityCriteria.resultValue();
        electricityIntensityCriteria.memo();
        electricityIntensityCriteria.periodStart();
        electricityIntensityCriteria.periodEnd();
        electricityIntensityCriteria.consumptionKwh();
        electricityIntensityCriteria.productionQuantity();
        electricityIntensityCriteria.createdBy();
        electricityIntensityCriteria.createdDate();
        electricityIntensityCriteria.lastModifiedBy();
        electricityIntensityCriteria.lastModifiedDate();
        electricityIntensityCriteria.plantSectionId();
        electricityIntensityCriteria.uomId();
        electricityIntensityCriteria.dashboardSubTopicId();
        electricityIntensityCriteria.distinct();
    }

    private static Condition<ElectricityIntensityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getConsumptionKwh()) &&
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

    private static Condition<ElectricityIntensityCriteria> copyFiltersAre(
        ElectricityIntensityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue(), copy.getResultValue()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getConsumptionKwh(), copy.getConsumptionKwh()) &&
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
