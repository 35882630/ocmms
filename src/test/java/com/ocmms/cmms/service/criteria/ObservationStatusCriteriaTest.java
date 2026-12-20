package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ObservationStatusCriteriaTest {

    @Test
    void newObservationStatusCriteriaHasAllFiltersNullTest() {
        var observationStatusCriteria = new ObservationStatusCriteria();
        assertThat(observationStatusCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void observationStatusCriteriaFluentMethodsCreatesFiltersTest() {
        var observationStatusCriteria = new ObservationStatusCriteria();

        setAllFilters(observationStatusCriteria);

        assertThat(observationStatusCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void observationStatusCriteriaCopyCreatesNullFilterTest() {
        var observationStatusCriteria = new ObservationStatusCriteria();
        var copy = observationStatusCriteria.copy();

        assertThat(observationStatusCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(observationStatusCriteria)
        );
    }

    @Test
    void observationStatusCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var observationStatusCriteria = new ObservationStatusCriteria();
        setAllFilters(observationStatusCriteria);

        var copy = observationStatusCriteria.copy();

        assertThat(observationStatusCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(observationStatusCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var observationStatusCriteria = new ObservationStatusCriteria();

        assertThat(observationStatusCriteria).hasToString("ObservationStatusCriteria{}");
    }

    private static void setAllFilters(ObservationStatusCriteria observationStatusCriteria) {
        observationStatusCriteria.id();
        observationStatusCriteria.code();
        observationStatusCriteria.description();
        observationStatusCriteria.createdBy();
        observationStatusCriteria.createdDate();
        observationStatusCriteria.lastModifiedBy();
        observationStatusCriteria.lastModifiedDate();
        observationStatusCriteria.distinct();
    }

    private static Condition<ObservationStatusCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<ObservationStatusCriteria> copyFiltersAre(
        ObservationStatusCriteria copy,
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
