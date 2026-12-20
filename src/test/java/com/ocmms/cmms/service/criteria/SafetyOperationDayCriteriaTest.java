package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SafetyOperationDayCriteriaTest {

    @Test
    void newSafetyOperationDayCriteriaHasAllFiltersNullTest() {
        var safetyOperationDayCriteria = new SafetyOperationDayCriteria();
        assertThat(safetyOperationDayCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void safetyOperationDayCriteriaFluentMethodsCreatesFiltersTest() {
        var safetyOperationDayCriteria = new SafetyOperationDayCriteria();

        setAllFilters(safetyOperationDayCriteria);

        assertThat(safetyOperationDayCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void safetyOperationDayCriteriaCopyCreatesNullFilterTest() {
        var safetyOperationDayCriteria = new SafetyOperationDayCriteria();
        var copy = safetyOperationDayCriteria.copy();

        assertThat(safetyOperationDayCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(safetyOperationDayCriteria)
        );
    }

    @Test
    void safetyOperationDayCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var safetyOperationDayCriteria = new SafetyOperationDayCriteria();
        setAllFilters(safetyOperationDayCriteria);

        var copy = safetyOperationDayCriteria.copy();

        assertThat(safetyOperationDayCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(safetyOperationDayCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var safetyOperationDayCriteria = new SafetyOperationDayCriteria();

        assertThat(safetyOperationDayCriteria).hasToString("SafetyOperationDayCriteria{}");
    }

    private static void setAllFilters(SafetyOperationDayCriteria safetyOperationDayCriteria) {
        safetyOperationDayCriteria.id();
        safetyOperationDayCriteria.safetyDayType();
        safetyOperationDayCriteria.startDay();
        safetyOperationDayCriteria.days();
        safetyOperationDayCriteria.endDay();
        safetyOperationDayCriteria.memo();
        safetyOperationDayCriteria.createdBy();
        safetyOperationDayCriteria.createdDate();
        safetyOperationDayCriteria.lastModifiedBy();
        safetyOperationDayCriteria.lastModifiedDate();
        safetyOperationDayCriteria.distinct();
    }

    private static Condition<SafetyOperationDayCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSafetyDayType()) &&
                condition.apply(criteria.getStartDay()) &&
                condition.apply(criteria.getDays()) &&
                condition.apply(criteria.getEndDay()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SafetyOperationDayCriteria> copyFiltersAre(
        SafetyOperationDayCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSafetyDayType(), copy.getSafetyDayType()) &&
                condition.apply(criteria.getStartDay(), copy.getStartDay()) &&
                condition.apply(criteria.getDays(), copy.getDays()) &&
                condition.apply(criteria.getEndDay(), copy.getEndDay()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
