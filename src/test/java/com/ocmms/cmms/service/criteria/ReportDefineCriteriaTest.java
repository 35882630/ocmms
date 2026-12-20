package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ReportDefineCriteriaTest {

    @Test
    void newReportDefineCriteriaHasAllFiltersNullTest() {
        var reportDefineCriteria = new ReportDefineCriteria();
        assertThat(reportDefineCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void reportDefineCriteriaFluentMethodsCreatesFiltersTest() {
        var reportDefineCriteria = new ReportDefineCriteria();

        setAllFilters(reportDefineCriteria);

        assertThat(reportDefineCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void reportDefineCriteriaCopyCreatesNullFilterTest() {
        var reportDefineCriteria = new ReportDefineCriteria();
        var copy = reportDefineCriteria.copy();

        assertThat(reportDefineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(reportDefineCriteria)
        );
    }

    @Test
    void reportDefineCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var reportDefineCriteria = new ReportDefineCriteria();
        setAllFilters(reportDefineCriteria);

        var copy = reportDefineCriteria.copy();

        assertThat(reportDefineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(reportDefineCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var reportDefineCriteria = new ReportDefineCriteria();

        assertThat(reportDefineCriteria).hasToString("ReportDefineCriteria{}");
    }

    private static void setAllFilters(ReportDefineCriteria reportDefineCriteria) {
        reportDefineCriteria.id();
        reportDefineCriteria.name();
        reportDefineCriteria.parameters();
        reportDefineCriteria.title();
        reportDefineCriteria.entityName();
        reportDefineCriteria.createdBy();
        reportDefineCriteria.createdDate();
        reportDefineCriteria.lastModifiedBy();
        reportDefineCriteria.lastModifiedDate();
        reportDefineCriteria.reportTemplateId();
        reportDefineCriteria.distinct();
    }

    private static Condition<ReportDefineCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getParameters()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getEntityName()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getReportTemplateId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ReportDefineCriteria> copyFiltersAre(
        ReportDefineCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getParameters(), copy.getParameters()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getEntityName(), copy.getEntityName()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getReportTemplateId(), copy.getReportTemplateId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
