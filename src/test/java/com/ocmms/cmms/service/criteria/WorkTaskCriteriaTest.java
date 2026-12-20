package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkTaskCriteriaTest {

    @Test
    void newWorkTaskCriteriaHasAllFiltersNullTest() {
        var workTaskCriteria = new WorkTaskCriteria();
        assertThat(workTaskCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workTaskCriteriaFluentMethodsCreatesFiltersTest() {
        var workTaskCriteria = new WorkTaskCriteria();

        setAllFilters(workTaskCriteria);

        assertThat(workTaskCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workTaskCriteriaCopyCreatesNullFilterTest() {
        var workTaskCriteria = new WorkTaskCriteria();
        var copy = workTaskCriteria.copy();

        assertThat(workTaskCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workTaskCriteria)
        );
    }

    @Test
    void workTaskCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workTaskCriteria = new WorkTaskCriteria();
        setAllFilters(workTaskCriteria);

        var copy = workTaskCriteria.copy();

        assertThat(workTaskCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workTaskCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workTaskCriteria = new WorkTaskCriteria();

        assertThat(workTaskCriteria).hasToString("WorkTaskCriteria{}");
    }

    private static void setAllFilters(WorkTaskCriteria workTaskCriteria) {
        workTaskCriteria.id();
        workTaskCriteria.taskNumber();
        workTaskCriteria.description();
        workTaskCriteria.memo();
        workTaskCriteria.plannedCompletionDate();
        workTaskCriteria.actualCompletionDate();
        workTaskCriteria.createdBy();
        workTaskCriteria.createdDate();
        workTaskCriteria.lastModifiedBy();
        workTaskCriteria.lastModifiedDate();
        workTaskCriteria.observationHazardousId();
        workTaskCriteria.workTaskPriorityId();
        workTaskCriteria.ownerId();
        workTaskCriteria.observationStatusId();
        workTaskCriteria.approverId();
        workTaskCriteria.functionalLocationId();
        workTaskCriteria.equipmentId();
        workTaskCriteria.workTaskCategoriesId();
        workTaskCriteria.distinct();
    }

    private static Condition<WorkTaskCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTaskNumber()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getPlannedCompletionDate()) &&
                condition.apply(criteria.getActualCompletionDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getObservationHazardousId()) &&
                condition.apply(criteria.getWorkTaskPriorityId()) &&
                condition.apply(criteria.getOwnerId()) &&
                condition.apply(criteria.getObservationStatusId()) &&
                condition.apply(criteria.getApproverId()) &&
                condition.apply(criteria.getFunctionalLocationId()) &&
                condition.apply(criteria.getEquipmentId()) &&
                condition.apply(criteria.getWorkTaskCategoriesId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkTaskCriteria> copyFiltersAre(WorkTaskCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTaskNumber(), copy.getTaskNumber()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getPlannedCompletionDate(), copy.getPlannedCompletionDate()) &&
                condition.apply(criteria.getActualCompletionDate(), copy.getActualCompletionDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getObservationHazardousId(), copy.getObservationHazardousId()) &&
                condition.apply(criteria.getWorkTaskPriorityId(), copy.getWorkTaskPriorityId()) &&
                condition.apply(criteria.getOwnerId(), copy.getOwnerId()) &&
                condition.apply(criteria.getObservationStatusId(), copy.getObservationStatusId()) &&
                condition.apply(criteria.getApproverId(), copy.getApproverId()) &&
                condition.apply(criteria.getFunctionalLocationId(), copy.getFunctionalLocationId()) &&
                condition.apply(criteria.getEquipmentId(), copy.getEquipmentId()) &&
                condition.apply(criteria.getWorkTaskCategoriesId(), copy.getWorkTaskCategoriesId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
