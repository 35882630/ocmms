package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProjectSummaryCriteriaTest {

    @Test
    void newProjectSummaryCriteriaHasAllFiltersNullTest() {
        var projectSummaryCriteria = new ProjectSummaryCriteria();
        assertThat(projectSummaryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void projectSummaryCriteriaFluentMethodsCreatesFiltersTest() {
        var projectSummaryCriteria = new ProjectSummaryCriteria();

        setAllFilters(projectSummaryCriteria);

        assertThat(projectSummaryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void projectSummaryCriteriaCopyCreatesNullFilterTest() {
        var projectSummaryCriteria = new ProjectSummaryCriteria();
        var copy = projectSummaryCriteria.copy();

        assertThat(projectSummaryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(projectSummaryCriteria)
        );
    }

    @Test
    void projectSummaryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var projectSummaryCriteria = new ProjectSummaryCriteria();
        setAllFilters(projectSummaryCriteria);

        var copy = projectSummaryCriteria.copy();

        assertThat(projectSummaryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(projectSummaryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var projectSummaryCriteria = new ProjectSummaryCriteria();

        assertThat(projectSummaryCriteria).hasToString("ProjectSummaryCriteria{}");
    }

    private static void setAllFilters(ProjectSummaryCriteria projectSummaryCriteria) {
        projectSummaryCriteria.id();
        projectSummaryCriteria.summaryCode();
        projectSummaryCriteria.summaryType();
        projectSummaryCriteria.periodStart();
        projectSummaryCriteria.periodEnd();
        projectSummaryCriteria.overallStatus();
        projectSummaryCriteria.finalCost();
        projectSummaryCriteria.reportedAt();
        projectSummaryCriteria.createdBy();
        projectSummaryCriteria.createdDate();
        projectSummaryCriteria.lastModifiedBy();
        projectSummaryCriteria.lastModifiedDate();
        projectSummaryCriteria.projectId();
        projectSummaryCriteria.reportedById();
        projectSummaryCriteria.distinct();
    }

    private static Condition<ProjectSummaryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSummaryCode()) &&
                condition.apply(criteria.getSummaryType()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getOverallStatus()) &&
                condition.apply(criteria.getFinalCost()) &&
                condition.apply(criteria.getReportedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId()) &&
                condition.apply(criteria.getReportedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProjectSummaryCriteria> copyFiltersAre(
        ProjectSummaryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSummaryCode(), copy.getSummaryCode()) &&
                condition.apply(criteria.getSummaryType(), copy.getSummaryType()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getOverallStatus(), copy.getOverallStatus()) &&
                condition.apply(criteria.getFinalCost(), copy.getFinalCost()) &&
                condition.apply(criteria.getReportedAt(), copy.getReportedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId(), copy.getProjectId()) &&
                condition.apply(criteria.getReportedById(), copy.getReportedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
