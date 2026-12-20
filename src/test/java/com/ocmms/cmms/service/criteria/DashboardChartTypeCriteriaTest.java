package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DashboardChartTypeCriteriaTest {

    @Test
    void newDashboardChartTypeCriteriaHasAllFiltersNullTest() {
        var dashboardChartTypeCriteria = new DashboardChartTypeCriteria();
        assertThat(dashboardChartTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void dashboardChartTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var dashboardChartTypeCriteria = new DashboardChartTypeCriteria();

        setAllFilters(dashboardChartTypeCriteria);

        assertThat(dashboardChartTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void dashboardChartTypeCriteriaCopyCreatesNullFilterTest() {
        var dashboardChartTypeCriteria = new DashboardChartTypeCriteria();
        var copy = dashboardChartTypeCriteria.copy();

        assertThat(dashboardChartTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardChartTypeCriteria)
        );
    }

    @Test
    void dashboardChartTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var dashboardChartTypeCriteria = new DashboardChartTypeCriteria();
        setAllFilters(dashboardChartTypeCriteria);

        var copy = dashboardChartTypeCriteria.copy();

        assertThat(dashboardChartTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardChartTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var dashboardChartTypeCriteria = new DashboardChartTypeCriteria();

        assertThat(dashboardChartTypeCriteria).hasToString("DashboardChartTypeCriteria{}");
    }

    private static void setAllFilters(DashboardChartTypeCriteria dashboardChartTypeCriteria) {
        dashboardChartTypeCriteria.id();
        dashboardChartTypeCriteria.code();
        dashboardChartTypeCriteria.description();
        dashboardChartTypeCriteria.createdBy();
        dashboardChartTypeCriteria.createdDate();
        dashboardChartTypeCriteria.lastModifiedBy();
        dashboardChartTypeCriteria.lastModifiedDate();
        dashboardChartTypeCriteria.distinct();
    }

    private static Condition<DashboardChartTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<DashboardChartTypeCriteria> copyFiltersAre(
        DashboardChartTypeCriteria copy,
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
