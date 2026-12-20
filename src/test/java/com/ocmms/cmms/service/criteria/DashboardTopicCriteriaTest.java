package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DashboardTopicCriteriaTest {

    @Test
    void newDashboardTopicCriteriaHasAllFiltersNullTest() {
        var dashboardTopicCriteria = new DashboardTopicCriteria();
        assertThat(dashboardTopicCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void dashboardTopicCriteriaFluentMethodsCreatesFiltersTest() {
        var dashboardTopicCriteria = new DashboardTopicCriteria();

        setAllFilters(dashboardTopicCriteria);

        assertThat(dashboardTopicCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void dashboardTopicCriteriaCopyCreatesNullFilterTest() {
        var dashboardTopicCriteria = new DashboardTopicCriteria();
        var copy = dashboardTopicCriteria.copy();

        assertThat(dashboardTopicCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardTopicCriteria)
        );
    }

    @Test
    void dashboardTopicCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var dashboardTopicCriteria = new DashboardTopicCriteria();
        setAllFilters(dashboardTopicCriteria);

        var copy = dashboardTopicCriteria.copy();

        assertThat(dashboardTopicCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardTopicCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var dashboardTopicCriteria = new DashboardTopicCriteria();

        assertThat(dashboardTopicCriteria).hasToString("DashboardTopicCriteria{}");
    }

    private static void setAllFilters(DashboardTopicCriteria dashboardTopicCriteria) {
        dashboardTopicCriteria.id();
        dashboardTopicCriteria.title();
        dashboardTopicCriteria.department();
        dashboardTopicCriteria.description();
        dashboardTopicCriteria.topic();
        dashboardTopicCriteria.enabled();
        dashboardTopicCriteria.cronExpression();
        dashboardTopicCriteria.createdBy();
        dashboardTopicCriteria.createdDate();
        dashboardTopicCriteria.lastModifiedBy();
        dashboardTopicCriteria.lastModifiedDate();
        dashboardTopicCriteria.distinct();
    }

    private static Condition<DashboardTopicCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getDepartment()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getTopic()) &&
                condition.apply(criteria.getEnabled()) &&
                condition.apply(criteria.getCronExpression()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DashboardTopicCriteria> copyFiltersAre(
        DashboardTopicCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getDepartment(), copy.getDepartment()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getTopic(), copy.getTopic()) &&
                condition.apply(criteria.getEnabled(), copy.getEnabled()) &&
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
