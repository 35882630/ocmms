package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ReportTemplateCriteriaTest {

    @Test
    void newReportTemplateCriteriaHasAllFiltersNullTest() {
        var reportTemplateCriteria = new ReportTemplateCriteria();
        assertThat(reportTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void reportTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var reportTemplateCriteria = new ReportTemplateCriteria();

        setAllFilters(reportTemplateCriteria);

        assertThat(reportTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void reportTemplateCriteriaCopyCreatesNullFilterTest() {
        var reportTemplateCriteria = new ReportTemplateCriteria();
        var copy = reportTemplateCriteria.copy();

        assertThat(reportTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(reportTemplateCriteria)
        );
    }

    @Test
    void reportTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var reportTemplateCriteria = new ReportTemplateCriteria();
        setAllFilters(reportTemplateCriteria);

        var copy = reportTemplateCriteria.copy();

        assertThat(reportTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(reportTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var reportTemplateCriteria = new ReportTemplateCriteria();

        assertThat(reportTemplateCriteria).hasToString("ReportTemplateCriteria{}");
    }

    private static void setAllFilters(ReportTemplateCriteria reportTemplateCriteria) {
        reportTemplateCriteria.id();
        reportTemplateCriteria.entityName();
        reportTemplateCriteria.description();
        reportTemplateCriteria.parameters();
        reportTemplateCriteria.sqlQuery();
        reportTemplateCriteria.reportTemplate();
        reportTemplateCriteria.title();
        reportTemplateCriteria.subReport();
        reportTemplateCriteria.subReportEntityName();
        reportTemplateCriteria.createdBy();
        reportTemplateCriteria.createdDate();
        reportTemplateCriteria.lastModifiedBy();
        reportTemplateCriteria.lastModifiedDate();
        reportTemplateCriteria.mailTemplateId();
        reportTemplateCriteria.reportDefineId();
        reportTemplateCriteria.distinct();
    }

    private static Condition<ReportTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getEntityName()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getParameters()) &&
                condition.apply(criteria.getSqlQuery()) &&
                condition.apply(criteria.getReportTemplate()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getSubReport()) &&
                condition.apply(criteria.getSubReportEntityName()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMailTemplateId()) &&
                condition.apply(criteria.getReportDefineId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ReportTemplateCriteria> copyFiltersAre(
        ReportTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getEntityName(), copy.getEntityName()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getParameters(), copy.getParameters()) &&
                condition.apply(criteria.getSqlQuery(), copy.getSqlQuery()) &&
                condition.apply(criteria.getReportTemplate(), copy.getReportTemplate()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getSubReport(), copy.getSubReport()) &&
                condition.apply(criteria.getSubReportEntityName(), copy.getSubReportEntityName()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMailTemplateId(), copy.getMailTemplateId()) &&
                condition.apply(criteria.getReportDefineId(), copy.getReportDefineId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
