package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AlarmPriorityCriteriaTest {

    @Test
    void newAlarmPriorityCriteriaHasAllFiltersNullTest() {
        var alarmPriorityCriteria = new AlarmPriorityCriteria();
        assertThat(alarmPriorityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void alarmPriorityCriteriaFluentMethodsCreatesFiltersTest() {
        var alarmPriorityCriteria = new AlarmPriorityCriteria();

        setAllFilters(alarmPriorityCriteria);

        assertThat(alarmPriorityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void alarmPriorityCriteriaCopyCreatesNullFilterTest() {
        var alarmPriorityCriteria = new AlarmPriorityCriteria();
        var copy = alarmPriorityCriteria.copy();

        assertThat(alarmPriorityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(alarmPriorityCriteria)
        );
    }

    @Test
    void alarmPriorityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var alarmPriorityCriteria = new AlarmPriorityCriteria();
        setAllFilters(alarmPriorityCriteria);

        var copy = alarmPriorityCriteria.copy();

        assertThat(alarmPriorityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(alarmPriorityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var alarmPriorityCriteria = new AlarmPriorityCriteria();

        assertThat(alarmPriorityCriteria).hasToString("AlarmPriorityCriteria{}");
    }

    private static void setAllFilters(AlarmPriorityCriteria alarmPriorityCriteria) {
        alarmPriorityCriteria.id();
        alarmPriorityCriteria.code();
        alarmPriorityCriteria.description();
        alarmPriorityCriteria.createdBy();
        alarmPriorityCriteria.createdDate();
        alarmPriorityCriteria.lastModifiedBy();
        alarmPriorityCriteria.lastModifiedDate();
        alarmPriorityCriteria.distinct();
    }

    private static Condition<AlarmPriorityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AlarmPriorityCriteria> copyFiltersAre(
        AlarmPriorityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
