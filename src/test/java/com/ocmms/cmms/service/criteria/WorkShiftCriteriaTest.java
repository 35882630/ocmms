package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkShiftCriteriaTest {

    @Test
    void newWorkShiftCriteriaHasAllFiltersNullTest() {
        var workShiftCriteria = new WorkShiftCriteria();
        assertThat(workShiftCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workShiftCriteriaFluentMethodsCreatesFiltersTest() {
        var workShiftCriteria = new WorkShiftCriteria();

        setAllFilters(workShiftCriteria);

        assertThat(workShiftCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workShiftCriteriaCopyCreatesNullFilterTest() {
        var workShiftCriteria = new WorkShiftCriteria();
        var copy = workShiftCriteria.copy();

        assertThat(workShiftCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workShiftCriteria)
        );
    }

    @Test
    void workShiftCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workShiftCriteria = new WorkShiftCriteria();
        setAllFilters(workShiftCriteria);

        var copy = workShiftCriteria.copy();

        assertThat(workShiftCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workShiftCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workShiftCriteria = new WorkShiftCriteria();

        assertThat(workShiftCriteria).hasToString("WorkShiftCriteria{}");
    }

    private static void setAllFilters(WorkShiftCriteria workShiftCriteria) {
        workShiftCriteria.id();
        workShiftCriteria.shiftCode();
        workShiftCriteria.name();
        workShiftCriteria.shiftType();
        workShiftCriteria.startTime();
        workShiftCriteria.endTime();
        workShiftCriteria.breakMinutes();
        workShiftCriteria.crossesMidnight();
        workShiftCriteria.active();
        workShiftCriteria.createdBy();
        workShiftCriteria.createdDate();
        workShiftCriteria.lastModifiedBy();
        workShiftCriteria.lastModifiedDate();
        workShiftCriteria.distinct();
    }

    private static Condition<WorkShiftCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getShiftCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getShiftType()) &&
                condition.apply(criteria.getStartTime()) &&
                condition.apply(criteria.getEndTime()) &&
                condition.apply(criteria.getBreakMinutes()) &&
                condition.apply(criteria.getCrossesMidnight()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkShiftCriteria> copyFiltersAre(WorkShiftCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getShiftCode(), copy.getShiftCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getShiftType(), copy.getShiftType()) &&
                condition.apply(criteria.getStartTime(), copy.getStartTime()) &&
                condition.apply(criteria.getEndTime(), copy.getEndTime()) &&
                condition.apply(criteria.getBreakMinutes(), copy.getBreakMinutes()) &&
                condition.apply(criteria.getCrossesMidnight(), copy.getCrossesMidnight()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
