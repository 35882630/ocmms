package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DashboardPeriodTypeCriteriaTest {

    @Test
    void newDashboardPeriodTypeCriteriaHasAllFiltersNullTest() {
        var dashboardPeriodTypeCriteria = new DashboardPeriodTypeCriteria();
        assertThat(dashboardPeriodTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void dashboardPeriodTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var dashboardPeriodTypeCriteria = new DashboardPeriodTypeCriteria();

        setAllFilters(dashboardPeriodTypeCriteria);

        assertThat(dashboardPeriodTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void dashboardPeriodTypeCriteriaCopyCreatesNullFilterTest() {
        var dashboardPeriodTypeCriteria = new DashboardPeriodTypeCriteria();
        var copy = dashboardPeriodTypeCriteria.copy();

        assertThat(dashboardPeriodTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardPeriodTypeCriteria)
        );
    }

    @Test
    void dashboardPeriodTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var dashboardPeriodTypeCriteria = new DashboardPeriodTypeCriteria();
        setAllFilters(dashboardPeriodTypeCriteria);

        var copy = dashboardPeriodTypeCriteria.copy();

        assertThat(dashboardPeriodTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardPeriodTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var dashboardPeriodTypeCriteria = new DashboardPeriodTypeCriteria();

        assertThat(dashboardPeriodTypeCriteria).hasToString("DashboardPeriodTypeCriteria{}");
    }

    private static void setAllFilters(DashboardPeriodTypeCriteria dashboardPeriodTypeCriteria) {
        dashboardPeriodTypeCriteria.id();
        dashboardPeriodTypeCriteria.code();
        dashboardPeriodTypeCriteria.description();
        dashboardPeriodTypeCriteria.createdBy();
        dashboardPeriodTypeCriteria.createdDate();
        dashboardPeriodTypeCriteria.lastModifiedBy();
        dashboardPeriodTypeCriteria.lastModifiedDate();
        dashboardPeriodTypeCriteria.distinct();
    }

    private static Condition<DashboardPeriodTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<DashboardPeriodTypeCriteria> copyFiltersAre(
        DashboardPeriodTypeCriteria copy,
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
