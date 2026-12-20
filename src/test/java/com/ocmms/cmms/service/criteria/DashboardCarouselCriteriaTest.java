package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DashboardCarouselCriteriaTest {

    @Test
    void newDashboardCarouselCriteriaHasAllFiltersNullTest() {
        var dashboardCarouselCriteria = new DashboardCarouselCriteria();
        assertThat(dashboardCarouselCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void dashboardCarouselCriteriaFluentMethodsCreatesFiltersTest() {
        var dashboardCarouselCriteria = new DashboardCarouselCriteria();

        setAllFilters(dashboardCarouselCriteria);

        assertThat(dashboardCarouselCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void dashboardCarouselCriteriaCopyCreatesNullFilterTest() {
        var dashboardCarouselCriteria = new DashboardCarouselCriteria();
        var copy = dashboardCarouselCriteria.copy();

        assertThat(dashboardCarouselCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardCarouselCriteria)
        );
    }

    @Test
    void dashboardCarouselCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var dashboardCarouselCriteria = new DashboardCarouselCriteria();
        setAllFilters(dashboardCarouselCriteria);

        var copy = dashboardCarouselCriteria.copy();

        assertThat(dashboardCarouselCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardCarouselCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var dashboardCarouselCriteria = new DashboardCarouselCriteria();

        assertThat(dashboardCarouselCriteria).hasToString("DashboardCarouselCriteria{}");
    }

    private static void setAllFilters(DashboardCarouselCriteria dashboardCarouselCriteria) {
        dashboardCarouselCriteria.id();
        dashboardCarouselCriteria.intervalSeconds();
        dashboardCarouselCriteria.itemOrder();
        dashboardCarouselCriteria.route();
        dashboardCarouselCriteria.cronExpression();
        dashboardCarouselCriteria.createdBy();
        dashboardCarouselCriteria.createdDate();
        dashboardCarouselCriteria.lastModifiedBy();
        dashboardCarouselCriteria.lastModifiedDate();
        dashboardCarouselCriteria.distinct();
    }

    private static Condition<DashboardCarouselCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getIntervalSeconds()) &&
                condition.apply(criteria.getItemOrder()) &&
                condition.apply(criteria.getRoute()) &&
                condition.apply(criteria.getCronExpression()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DashboardCarouselCriteria> copyFiltersAre(
        DashboardCarouselCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getIntervalSeconds(), copy.getIntervalSeconds()) &&
                condition.apply(criteria.getItemOrder(), copy.getItemOrder()) &&
                condition.apply(criteria.getRoute(), copy.getRoute()) &&
                condition.apply(criteria.getCronExpression(), copy.getCronExpression()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
