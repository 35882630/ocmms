package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProductionShiftScheduleCriteriaTest {

    @Test
    void newProductionShiftScheduleCriteriaHasAllFiltersNullTest() {
        var productionShiftScheduleCriteria = new ProductionShiftScheduleCriteria();
        assertThat(productionShiftScheduleCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void productionShiftScheduleCriteriaFluentMethodsCreatesFiltersTest() {
        var productionShiftScheduleCriteria = new ProductionShiftScheduleCriteria();

        setAllFilters(productionShiftScheduleCriteria);

        assertThat(productionShiftScheduleCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void productionShiftScheduleCriteriaCopyCreatesNullFilterTest() {
        var productionShiftScheduleCriteria = new ProductionShiftScheduleCriteria();
        var copy = productionShiftScheduleCriteria.copy();

        assertThat(productionShiftScheduleCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(productionShiftScheduleCriteria)
        );
    }

    @Test
    void productionShiftScheduleCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var productionShiftScheduleCriteria = new ProductionShiftScheduleCriteria();
        setAllFilters(productionShiftScheduleCriteria);

        var copy = productionShiftScheduleCriteria.copy();

        assertThat(productionShiftScheduleCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(productionShiftScheduleCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var productionShiftScheduleCriteria = new ProductionShiftScheduleCriteria();

        assertThat(productionShiftScheduleCriteria).hasToString("ProductionShiftScheduleCriteria{}");
    }

    private static void setAllFilters(ProductionShiftScheduleCriteria productionShiftScheduleCriteria) {
        productionShiftScheduleCriteria.id();
        productionShiftScheduleCriteria.scheduleCode();
        productionShiftScheduleCriteria.workDate();
        productionShiftScheduleCriteria.plannedStart();
        productionShiftScheduleCriteria.plannedEnd();
        productionShiftScheduleCriteria.plannedQuantity();
        productionShiftScheduleCriteria.status();
        productionShiftScheduleCriteria.memo();
        productionShiftScheduleCriteria.createdBy();
        productionShiftScheduleCriteria.createdDate();
        productionShiftScheduleCriteria.lastModifiedBy();
        productionShiftScheduleCriteria.lastModifiedDate();
        productionShiftScheduleCriteria.workShiftId();
        productionShiftScheduleCriteria.plantSectionId();
        productionShiftScheduleCriteria.processOrderId();
        productionShiftScheduleCriteria.distinct();
    }

    private static Condition<ProductionShiftScheduleCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getScheduleCode()) &&
                condition.apply(criteria.getWorkDate()) &&
                condition.apply(criteria.getPlannedStart()) &&
                condition.apply(criteria.getPlannedEnd()) &&
                condition.apply(criteria.getPlannedQuantity()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkShiftId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getProcessOrderId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProductionShiftScheduleCriteria> copyFiltersAre(
        ProductionShiftScheduleCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getScheduleCode(), copy.getScheduleCode()) &&
                condition.apply(criteria.getWorkDate(), copy.getWorkDate()) &&
                condition.apply(criteria.getPlannedStart(), copy.getPlannedStart()) &&
                condition.apply(criteria.getPlannedEnd(), copy.getPlannedEnd()) &&
                condition.apply(criteria.getPlannedQuantity(), copy.getPlannedQuantity()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkShiftId(), copy.getWorkShiftId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getProcessOrderId(), copy.getProcessOrderId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
