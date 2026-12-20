package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class IncidentCategoryCriteriaTest {

    @Test
    void newIncidentCategoryCriteriaHasAllFiltersNullTest() {
        var incidentCategoryCriteria = new IncidentCategoryCriteria();
        assertThat(incidentCategoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void incidentCategoryCriteriaFluentMethodsCreatesFiltersTest() {
        var incidentCategoryCriteria = new IncidentCategoryCriteria();

        setAllFilters(incidentCategoryCriteria);

        assertThat(incidentCategoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void incidentCategoryCriteriaCopyCreatesNullFilterTest() {
        var incidentCategoryCriteria = new IncidentCategoryCriteria();
        var copy = incidentCategoryCriteria.copy();

        assertThat(incidentCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(incidentCategoryCriteria)
        );
    }

    @Test
    void incidentCategoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var incidentCategoryCriteria = new IncidentCategoryCriteria();
        setAllFilters(incidentCategoryCriteria);

        var copy = incidentCategoryCriteria.copy();

        assertThat(incidentCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(incidentCategoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var incidentCategoryCriteria = new IncidentCategoryCriteria();

        assertThat(incidentCategoryCriteria).hasToString("IncidentCategoryCriteria{}");
    }

    private static void setAllFilters(IncidentCategoryCriteria incidentCategoryCriteria) {
        incidentCategoryCriteria.id();
        incidentCategoryCriteria.code();
        incidentCategoryCriteria.description();
        incidentCategoryCriteria.createdBy();
        incidentCategoryCriteria.createdDate();
        incidentCategoryCriteria.lastModifiedBy();
        incidentCategoryCriteria.lastModifiedDate();
        incidentCategoryCriteria.distinct();
    }

    private static Condition<IncidentCategoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<IncidentCategoryCriteria> copyFiltersAre(
        IncidentCategoryCriteria copy,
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
