package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkTaskPriorityCriteriaTest {

    @Test
    void newWorkTaskPriorityCriteriaHasAllFiltersNullTest() {
        var workTaskPriorityCriteria = new WorkTaskPriorityCriteria();
        assertThat(workTaskPriorityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workTaskPriorityCriteriaFluentMethodsCreatesFiltersTest() {
        var workTaskPriorityCriteria = new WorkTaskPriorityCriteria();

        setAllFilters(workTaskPriorityCriteria);

        assertThat(workTaskPriorityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workTaskPriorityCriteriaCopyCreatesNullFilterTest() {
        var workTaskPriorityCriteria = new WorkTaskPriorityCriteria();
        var copy = workTaskPriorityCriteria.copy();

        assertThat(workTaskPriorityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workTaskPriorityCriteria)
        );
    }

    @Test
    void workTaskPriorityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workTaskPriorityCriteria = new WorkTaskPriorityCriteria();
        setAllFilters(workTaskPriorityCriteria);

        var copy = workTaskPriorityCriteria.copy();

        assertThat(workTaskPriorityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workTaskPriorityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workTaskPriorityCriteria = new WorkTaskPriorityCriteria();

        assertThat(workTaskPriorityCriteria).hasToString("WorkTaskPriorityCriteria{}");
    }

    private static void setAllFilters(WorkTaskPriorityCriteria workTaskPriorityCriteria) {
        workTaskPriorityCriteria.id();
        workTaskPriorityCriteria.priority();
        workTaskPriorityCriteria.schedule();
        workTaskPriorityCriteria.complete();
        workTaskPriorityCriteria.description();
        workTaskPriorityCriteria.createdBy();
        workTaskPriorityCriteria.createdDate();
        workTaskPriorityCriteria.lastModifiedBy();
        workTaskPriorityCriteria.lastModifiedDate();
        workTaskPriorityCriteria.distinct();
    }

    private static Condition<WorkTaskPriorityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPriority()) &&
                condition.apply(criteria.getSchedule()) &&
                condition.apply(criteria.getComplete()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkTaskPriorityCriteria> copyFiltersAre(
        WorkTaskPriorityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPriority(), copy.getPriority()) &&
                condition.apply(criteria.getSchedule(), copy.getSchedule()) &&
                condition.apply(criteria.getComplete(), copy.getComplete()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
