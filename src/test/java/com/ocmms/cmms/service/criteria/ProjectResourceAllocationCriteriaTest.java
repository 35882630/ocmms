package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProjectResourceAllocationCriteriaTest {

    @Test
    void newProjectResourceAllocationCriteriaHasAllFiltersNullTest() {
        var projectResourceAllocationCriteria = new ProjectResourceAllocationCriteria();
        assertThat(projectResourceAllocationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void projectResourceAllocationCriteriaFluentMethodsCreatesFiltersTest() {
        var projectResourceAllocationCriteria = new ProjectResourceAllocationCriteria();

        setAllFilters(projectResourceAllocationCriteria);

        assertThat(projectResourceAllocationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void projectResourceAllocationCriteriaCopyCreatesNullFilterTest() {
        var projectResourceAllocationCriteria = new ProjectResourceAllocationCriteria();
        var copy = projectResourceAllocationCriteria.copy();

        assertThat(projectResourceAllocationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(projectResourceAllocationCriteria)
        );
    }

    @Test
    void projectResourceAllocationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var projectResourceAllocationCriteria = new ProjectResourceAllocationCriteria();
        setAllFilters(projectResourceAllocationCriteria);

        var copy = projectResourceAllocationCriteria.copy();

        assertThat(projectResourceAllocationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(projectResourceAllocationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var projectResourceAllocationCriteria = new ProjectResourceAllocationCriteria();

        assertThat(projectResourceAllocationCriteria).hasToString("ProjectResourceAllocationCriteria{}");
    }

    private static void setAllFilters(ProjectResourceAllocationCriteria projectResourceAllocationCriteria) {
        projectResourceAllocationCriteria.id();
        projectResourceAllocationCriteria.allocationCode();
        projectResourceAllocationCriteria.resourceType();
        projectResourceAllocationCriteria.resourceName();
        projectResourceAllocationCriteria.plannedQuantity();
        projectResourceAllocationCriteria.actualQuantity();
        projectResourceAllocationCriteria.unit();
        projectResourceAllocationCriteria.plannedHours();
        projectResourceAllocationCriteria.actualHours();
        projectResourceAllocationCriteria.plannedCost();
        projectResourceAllocationCriteria.actualCost();
        projectResourceAllocationCriteria.assignedFrom();
        projectResourceAllocationCriteria.assignedTo();
        projectResourceAllocationCriteria.status();
        projectResourceAllocationCriteria.createdBy();
        projectResourceAllocationCriteria.createdDate();
        projectResourceAllocationCriteria.lastModifiedBy();
        projectResourceAllocationCriteria.lastModifiedDate();
        projectResourceAllocationCriteria.projectId();
        projectResourceAllocationCriteria.projectTaskId();
        projectResourceAllocationCriteria.memberId();
        projectResourceAllocationCriteria.equipmentId();
        projectResourceAllocationCriteria.materialInventoryId();
        projectResourceAllocationCriteria.distinct();
    }

    private static Condition<ProjectResourceAllocationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getAllocationCode()) &&
                condition.apply(criteria.getResourceType()) &&
                condition.apply(criteria.getResourceName()) &&
                condition.apply(criteria.getPlannedQuantity()) &&
                condition.apply(criteria.getActualQuantity()) &&
                condition.apply(criteria.getUnit()) &&
                condition.apply(criteria.getPlannedHours()) &&
                condition.apply(criteria.getActualHours()) &&
                condition.apply(criteria.getPlannedCost()) &&
                condition.apply(criteria.getActualCost()) &&
                condition.apply(criteria.getAssignedFrom()) &&
                condition.apply(criteria.getAssignedTo()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId()) &&
                condition.apply(criteria.getProjectTaskId()) &&
                condition.apply(criteria.getMemberId()) &&
                condition.apply(criteria.getEquipmentId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProjectResourceAllocationCriteria> copyFiltersAre(
        ProjectResourceAllocationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getAllocationCode(), copy.getAllocationCode()) &&
                condition.apply(criteria.getResourceType(), copy.getResourceType()) &&
                condition.apply(criteria.getResourceName(), copy.getResourceName()) &&
                condition.apply(criteria.getPlannedQuantity(), copy.getPlannedQuantity()) &&
                condition.apply(criteria.getActualQuantity(), copy.getActualQuantity()) &&
                condition.apply(criteria.getUnit(), copy.getUnit()) &&
                condition.apply(criteria.getPlannedHours(), copy.getPlannedHours()) &&
                condition.apply(criteria.getActualHours(), copy.getActualHours()) &&
                condition.apply(criteria.getPlannedCost(), copy.getPlannedCost()) &&
                condition.apply(criteria.getActualCost(), copy.getActualCost()) &&
                condition.apply(criteria.getAssignedFrom(), copy.getAssignedFrom()) &&
                condition.apply(criteria.getAssignedTo(), copy.getAssignedTo()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId(), copy.getProjectId()) &&
                condition.apply(criteria.getProjectTaskId(), copy.getProjectTaskId()) &&
                condition.apply(criteria.getMemberId(), copy.getMemberId()) &&
                condition.apply(criteria.getEquipmentId(), copy.getEquipmentId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
