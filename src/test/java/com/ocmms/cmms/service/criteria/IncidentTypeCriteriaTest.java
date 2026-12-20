package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class IncidentTypeCriteriaTest {

    @Test
    void newIncidentTypeCriteriaHasAllFiltersNullTest() {
        var incidentTypeCriteria = new IncidentTypeCriteria();
        assertThat(incidentTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void incidentTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var incidentTypeCriteria = new IncidentTypeCriteria();

        setAllFilters(incidentTypeCriteria);

        assertThat(incidentTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void incidentTypeCriteriaCopyCreatesNullFilterTest() {
        var incidentTypeCriteria = new IncidentTypeCriteria();
        var copy = incidentTypeCriteria.copy();

        assertThat(incidentTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(incidentTypeCriteria)
        );
    }

    @Test
    void incidentTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var incidentTypeCriteria = new IncidentTypeCriteria();
        setAllFilters(incidentTypeCriteria);

        var copy = incidentTypeCriteria.copy();

        assertThat(incidentTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(incidentTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var incidentTypeCriteria = new IncidentTypeCriteria();

        assertThat(incidentTypeCriteria).hasToString("IncidentTypeCriteria{}");
    }

    private static void setAllFilters(IncidentTypeCriteria incidentTypeCriteria) {
        incidentTypeCriteria.id();
        incidentTypeCriteria.code();
        incidentTypeCriteria.description();
        incidentTypeCriteria.createdBy();
        incidentTypeCriteria.createdDate();
        incidentTypeCriteria.lastModifiedBy();
        incidentTypeCriteria.lastModifiedDate();
        incidentTypeCriteria.distinct();
    }

    private static Condition<IncidentTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<IncidentTypeCriteria> copyFiltersAre(
        IncidentTypeCriteria copy,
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
