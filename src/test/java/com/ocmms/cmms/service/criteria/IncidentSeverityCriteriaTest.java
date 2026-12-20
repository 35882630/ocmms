package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class IncidentSeverityCriteriaTest {

    @Test
    void newIncidentSeverityCriteriaHasAllFiltersNullTest() {
        var incidentSeverityCriteria = new IncidentSeverityCriteria();
        assertThat(incidentSeverityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void incidentSeverityCriteriaFluentMethodsCreatesFiltersTest() {
        var incidentSeverityCriteria = new IncidentSeverityCriteria();

        setAllFilters(incidentSeverityCriteria);

        assertThat(incidentSeverityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void incidentSeverityCriteriaCopyCreatesNullFilterTest() {
        var incidentSeverityCriteria = new IncidentSeverityCriteria();
        var copy = incidentSeverityCriteria.copy();

        assertThat(incidentSeverityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(incidentSeverityCriteria)
        );
    }

    @Test
    void incidentSeverityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var incidentSeverityCriteria = new IncidentSeverityCriteria();
        setAllFilters(incidentSeverityCriteria);

        var copy = incidentSeverityCriteria.copy();

        assertThat(incidentSeverityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(incidentSeverityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var incidentSeverityCriteria = new IncidentSeverityCriteria();

        assertThat(incidentSeverityCriteria).hasToString("IncidentSeverityCriteria{}");
    }

    private static void setAllFilters(IncidentSeverityCriteria incidentSeverityCriteria) {
        incidentSeverityCriteria.id();
        incidentSeverityCriteria.code();
        incidentSeverityCriteria.description();
        incidentSeverityCriteria.createdBy();
        incidentSeverityCriteria.createdDate();
        incidentSeverityCriteria.lastModifiedBy();
        incidentSeverityCriteria.lastModifiedDate();
        incidentSeverityCriteria.distinct();
    }

    private static Condition<IncidentSeverityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<IncidentSeverityCriteria> copyFiltersAre(
        IncidentSeverityCriteria copy,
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
