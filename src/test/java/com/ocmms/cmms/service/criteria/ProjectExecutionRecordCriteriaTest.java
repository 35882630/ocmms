package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProjectExecutionRecordCriteriaTest {

    @Test
    void newProjectExecutionRecordCriteriaHasAllFiltersNullTest() {
        var projectExecutionRecordCriteria = new ProjectExecutionRecordCriteria();
        assertThat(projectExecutionRecordCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void projectExecutionRecordCriteriaFluentMethodsCreatesFiltersTest() {
        var projectExecutionRecordCriteria = new ProjectExecutionRecordCriteria();

        setAllFilters(projectExecutionRecordCriteria);

        assertThat(projectExecutionRecordCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void projectExecutionRecordCriteriaCopyCreatesNullFilterTest() {
        var projectExecutionRecordCriteria = new ProjectExecutionRecordCriteria();
        var copy = projectExecutionRecordCriteria.copy();

        assertThat(projectExecutionRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(projectExecutionRecordCriteria)
        );
    }

    @Test
    void projectExecutionRecordCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var projectExecutionRecordCriteria = new ProjectExecutionRecordCriteria();
        setAllFilters(projectExecutionRecordCriteria);

        var copy = projectExecutionRecordCriteria.copy();

        assertThat(projectExecutionRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(projectExecutionRecordCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var projectExecutionRecordCriteria = new ProjectExecutionRecordCriteria();

        assertThat(projectExecutionRecordCriteria).hasToString("ProjectExecutionRecordCriteria{}");
    }

    private static void setAllFilters(ProjectExecutionRecordCriteria projectExecutionRecordCriteria) {
        projectExecutionRecordCriteria.id();
        projectExecutionRecordCriteria.executionDate();
        projectExecutionRecordCriteria.progressPct();
        projectExecutionRecordCriteria.workedHours();
        projectExecutionRecordCriteria.status();
        projectExecutionRecordCriteria.recordedAt();
        projectExecutionRecordCriteria.createdBy();
        projectExecutionRecordCriteria.createdDate();
        projectExecutionRecordCriteria.lastModifiedBy();
        projectExecutionRecordCriteria.lastModifiedDate();
        projectExecutionRecordCriteria.projectTaskId();
        projectExecutionRecordCriteria.recordedById();
        projectExecutionRecordCriteria.distinct();
    }

    private static Condition<ProjectExecutionRecordCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getExecutionDate()) &&
                condition.apply(criteria.getProgressPct()) &&
                condition.apply(criteria.getWorkedHours()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getRecordedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectTaskId()) &&
                condition.apply(criteria.getRecordedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProjectExecutionRecordCriteria> copyFiltersAre(
        ProjectExecutionRecordCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getExecutionDate(), copy.getExecutionDate()) &&
                condition.apply(criteria.getProgressPct(), copy.getProgressPct()) &&
                condition.apply(criteria.getWorkedHours(), copy.getWorkedHours()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getRecordedAt(), copy.getRecordedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectTaskId(), copy.getProjectTaskId()) &&
                condition.apply(criteria.getRecordedById(), copy.getRecordedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
