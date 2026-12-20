package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DashboardSubTopicCriteriaTest {

    @Test
    void newDashboardSubTopicCriteriaHasAllFiltersNullTest() {
        var dashboardSubTopicCriteria = new DashboardSubTopicCriteria();
        assertThat(dashboardSubTopicCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void dashboardSubTopicCriteriaFluentMethodsCreatesFiltersTest() {
        var dashboardSubTopicCriteria = new DashboardSubTopicCriteria();

        setAllFilters(dashboardSubTopicCriteria);

        assertThat(dashboardSubTopicCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void dashboardSubTopicCriteriaCopyCreatesNullFilterTest() {
        var dashboardSubTopicCriteria = new DashboardSubTopicCriteria();
        var copy = dashboardSubTopicCriteria.copy();

        assertThat(dashboardSubTopicCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardSubTopicCriteria)
        );
    }

    @Test
    void dashboardSubTopicCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var dashboardSubTopicCriteria = new DashboardSubTopicCriteria();
        setAllFilters(dashboardSubTopicCriteria);

        var copy = dashboardSubTopicCriteria.copy();

        assertThat(dashboardSubTopicCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(dashboardSubTopicCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var dashboardSubTopicCriteria = new DashboardSubTopicCriteria();

        assertThat(dashboardSubTopicCriteria).hasToString("DashboardSubTopicCriteria{}");
    }

    private static void setAllFilters(DashboardSubTopicCriteria dashboardSubTopicCriteria) {
        dashboardSubTopicCriteria.id();
        dashboardSubTopicCriteria.department();
        dashboardSubTopicCriteria.title();
        dashboardSubTopicCriteria.subTopic();
        dashboardSubTopicCriteria.description();
        dashboardSubTopicCriteria.sequence();
        dashboardSubTopicCriteria.periodCount();
        dashboardSubTopicCriteria.uom();
        dashboardSubTopicCriteria.format();
        dashboardSubTopicCriteria.legend();
        dashboardSubTopicCriteria.enabled();
        dashboardSubTopicCriteria.serviceClass();
        dashboardSubTopicCriteria.periodType();
        dashboardSubTopicCriteria.chartType();
        dashboardSubTopicCriteria.createdBy();
        dashboardSubTopicCriteria.createdDate();
        dashboardSubTopicCriteria.lastModifiedBy();
        dashboardSubTopicCriteria.lastModifiedDate();
        dashboardSubTopicCriteria.dashboardTopicId();
        dashboardSubTopicCriteria.ownerId();
        dashboardSubTopicCriteria.otTagNameId();
        dashboardSubTopicCriteria.distinct();
    }

    private static Condition<DashboardSubTopicCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDepartment()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getSubTopic()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getSequence()) &&
                condition.apply(criteria.getPeriodCount()) &&
                condition.apply(criteria.getUom()) &&
                condition.apply(criteria.getFormat()) &&
                condition.apply(criteria.getLegend()) &&
                condition.apply(criteria.getEnabled()) &&
                condition.apply(criteria.getServiceClass()) &&
                condition.apply(criteria.getPeriodType()) &&
                condition.apply(criteria.getChartType()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDashboardTopicId()) &&
                condition.apply(criteria.getOwnerId()) &&
                condition.apply(criteria.getOtTagNameId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DashboardSubTopicCriteria> copyFiltersAre(
        DashboardSubTopicCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDepartment(), copy.getDepartment()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getSubTopic(), copy.getSubTopic()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getSequence(), copy.getSequence()) &&
                condition.apply(criteria.getPeriodCount(), copy.getPeriodCount()) &&
                condition.apply(criteria.getUom(), copy.getUom()) &&
                condition.apply(criteria.getFormat(), copy.getFormat()) &&
                condition.apply(criteria.getLegend(), copy.getLegend()) &&
                condition.apply(criteria.getEnabled(), copy.getEnabled()) &&
                condition.apply(criteria.getServiceClass(), copy.getServiceClass()) &&
                condition.apply(criteria.getPeriodType(), copy.getPeriodType()) &&
                condition.apply(criteria.getChartType(), copy.getChartType()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDashboardTopicId(), copy.getDashboardTopicId()) &&
                condition.apply(criteria.getOwnerId(), copy.getOwnerId()) &&
                condition.apply(criteria.getOtTagNameId(), copy.getOtTagNameId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
