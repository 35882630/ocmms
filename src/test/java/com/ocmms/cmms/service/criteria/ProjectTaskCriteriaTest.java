package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProjectTaskCriteriaTest {

    @Test
    void newProjectTaskCriteriaHasAllFiltersNullTest() {
        var projectTaskCriteria = new ProjectTaskCriteria();
        assertThat(projectTaskCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void projectTaskCriteriaFluentMethodsCreatesFiltersTest() {
        var projectTaskCriteria = new ProjectTaskCriteria();

        setAllFilters(projectTaskCriteria);

        assertThat(projectTaskCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void projectTaskCriteriaCopyCreatesNullFilterTest() {
        var projectTaskCriteria = new ProjectTaskCriteria();
        var copy = projectTaskCriteria.copy();

        assertThat(projectTaskCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(projectTaskCriteria)
        );
    }

    @Test
    void projectTaskCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var projectTaskCriteria = new ProjectTaskCriteria();
        setAllFilters(projectTaskCriteria);

        var copy = projectTaskCriteria.copy();

        assertThat(projectTaskCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(projectTaskCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var projectTaskCriteria = new ProjectTaskCriteria();

        assertThat(projectTaskCriteria).hasToString("ProjectTaskCriteria{}");
    }

    private static void setAllFilters(ProjectTaskCriteria projectTaskCriteria) {
        projectTaskCriteria.id();
        projectTaskCriteria.taskCode();
        projectTaskCriteria.wbsCode();
        projectTaskCriteria.name();
        projectTaskCriteria.taskType();
        projectTaskCriteria.status();
        projectTaskCriteria.priority();
        projectTaskCriteria.sortOrder();
        projectTaskCriteria.plannedStart();
        projectTaskCriteria.plannedFinish();
        projectTaskCriteria.baselineStart();
        projectTaskCriteria.baselineFinish();
        projectTaskCriteria.actualStart();
        projectTaskCriteria.actualFinish();
        projectTaskCriteria.progressPct();
        projectTaskCriteria.estimatedHours();
        projectTaskCriteria.actualHours();
        projectTaskCriteria.plannedCost();
        projectTaskCriteria.actualCost();
        projectTaskCriteria.createdBy();
        projectTaskCriteria.createdDate();
        projectTaskCriteria.lastModifiedBy();
        projectTaskCriteria.lastModifiedDate();
        projectTaskCriteria.projectId();
        projectTaskCriteria.planId();
        projectTaskCriteria.parentId();
        projectTaskCriteria.assigneeId();
        projectTaskCriteria.childrenId();
        projectTaskCriteria.distinct();
    }

    private static Condition<ProjectTaskCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTaskCode()) &&
                condition.apply(criteria.getWbsCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getTaskType()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getPriority()) &&
                condition.apply(criteria.getSortOrder()) &&
                condition.apply(criteria.getPlannedStart()) &&
                condition.apply(criteria.getPlannedFinish()) &&
                condition.apply(criteria.getBaselineStart()) &&
                condition.apply(criteria.getBaselineFinish()) &&
                condition.apply(criteria.getActualStart()) &&
                condition.apply(criteria.getActualFinish()) &&
                condition.apply(criteria.getProgressPct()) &&
                condition.apply(criteria.getEstimatedHours()) &&
                condition.apply(criteria.getActualHours()) &&
                condition.apply(criteria.getPlannedCost()) &&
                condition.apply(criteria.getActualCost()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId()) &&
                condition.apply(criteria.getPlanId()) &&
                condition.apply(criteria.getParentId()) &&
                condition.apply(criteria.getAssigneeId()) &&
                condition.apply(criteria.getChildrenId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProjectTaskCriteria> copyFiltersAre(ProjectTaskCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTaskCode(), copy.getTaskCode()) &&
                condition.apply(criteria.getWbsCode(), copy.getWbsCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getTaskType(), copy.getTaskType()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getPriority(), copy.getPriority()) &&
                condition.apply(criteria.getSortOrder(), copy.getSortOrder()) &&
                condition.apply(criteria.getPlannedStart(), copy.getPlannedStart()) &&
                condition.apply(criteria.getPlannedFinish(), copy.getPlannedFinish()) &&
                condition.apply(criteria.getBaselineStart(), copy.getBaselineStart()) &&
                condition.apply(criteria.getBaselineFinish(), copy.getBaselineFinish()) &&
                condition.apply(criteria.getActualStart(), copy.getActualStart()) &&
                condition.apply(criteria.getActualFinish(), copy.getActualFinish()) &&
                condition.apply(criteria.getProgressPct(), copy.getProgressPct()) &&
                condition.apply(criteria.getEstimatedHours(), copy.getEstimatedHours()) &&
                condition.apply(criteria.getActualHours(), copy.getActualHours()) &&
                condition.apply(criteria.getPlannedCost(), copy.getPlannedCost()) &&
                condition.apply(criteria.getActualCost(), copy.getActualCost()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId(), copy.getProjectId()) &&
                condition.apply(criteria.getPlanId(), copy.getPlanId()) &&
                condition.apply(criteria.getParentId(), copy.getParentId()) &&
                condition.apply(criteria.getAssigneeId(), copy.getAssigneeId()) &&
                condition.apply(criteria.getChildrenId(), copy.getChildrenId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
