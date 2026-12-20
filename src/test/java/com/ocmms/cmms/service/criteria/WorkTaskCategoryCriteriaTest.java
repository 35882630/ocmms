package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkTaskCategoryCriteriaTest {

    @Test
    void newWorkTaskCategoryCriteriaHasAllFiltersNullTest() {
        var workTaskCategoryCriteria = new WorkTaskCategoryCriteria();
        assertThat(workTaskCategoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workTaskCategoryCriteriaFluentMethodsCreatesFiltersTest() {
        var workTaskCategoryCriteria = new WorkTaskCategoryCriteria();

        setAllFilters(workTaskCategoryCriteria);

        assertThat(workTaskCategoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workTaskCategoryCriteriaCopyCreatesNullFilterTest() {
        var workTaskCategoryCriteria = new WorkTaskCategoryCriteria();
        var copy = workTaskCategoryCriteria.copy();

        assertThat(workTaskCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workTaskCategoryCriteria)
        );
    }

    @Test
    void workTaskCategoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workTaskCategoryCriteria = new WorkTaskCategoryCriteria();
        setAllFilters(workTaskCategoryCriteria);

        var copy = workTaskCategoryCriteria.copy();

        assertThat(workTaskCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workTaskCategoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workTaskCategoryCriteria = new WorkTaskCategoryCriteria();

        assertThat(workTaskCategoryCriteria).hasToString("WorkTaskCategoryCriteria{}");
    }

    private static void setAllFilters(WorkTaskCategoryCriteria workTaskCategoryCriteria) {
        workTaskCategoryCriteria.id();
        workTaskCategoryCriteria.code();
        workTaskCategoryCriteria.description();
        workTaskCategoryCriteria.showInDropdown();
        workTaskCategoryCriteria.createdBy();
        workTaskCategoryCriteria.createdDate();
        workTaskCategoryCriteria.lastModifiedBy();
        workTaskCategoryCriteria.lastModifiedDate();
        workTaskCategoryCriteria.workTaskId();
        workTaskCategoryCriteria.distinct();
    }

    private static Condition<WorkTaskCategoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getShowInDropdown()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkTaskId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkTaskCategoryCriteria> copyFiltersAre(
        WorkTaskCategoryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getShowInDropdown(), copy.getShowInDropdown()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkTaskId(), copy.getWorkTaskId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
