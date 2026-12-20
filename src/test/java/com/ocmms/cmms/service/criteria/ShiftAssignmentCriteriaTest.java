package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ShiftAssignmentCriteriaTest {

    @Test
    void newShiftAssignmentCriteriaHasAllFiltersNullTest() {
        var shiftAssignmentCriteria = new ShiftAssignmentCriteria();
        assertThat(shiftAssignmentCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void shiftAssignmentCriteriaFluentMethodsCreatesFiltersTest() {
        var shiftAssignmentCriteria = new ShiftAssignmentCriteria();

        setAllFilters(shiftAssignmentCriteria);

        assertThat(shiftAssignmentCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void shiftAssignmentCriteriaCopyCreatesNullFilterTest() {
        var shiftAssignmentCriteria = new ShiftAssignmentCriteria();
        var copy = shiftAssignmentCriteria.copy();

        assertThat(shiftAssignmentCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(shiftAssignmentCriteria)
        );
    }

    @Test
    void shiftAssignmentCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var shiftAssignmentCriteria = new ShiftAssignmentCriteria();
        setAllFilters(shiftAssignmentCriteria);

        var copy = shiftAssignmentCriteria.copy();

        assertThat(shiftAssignmentCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(shiftAssignmentCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var shiftAssignmentCriteria = new ShiftAssignmentCriteria();

        assertThat(shiftAssignmentCriteria).hasToString("ShiftAssignmentCriteria{}");
    }

    private static void setAllFilters(ShiftAssignmentCriteria shiftAssignmentCriteria) {
        shiftAssignmentCriteria.id();
        shiftAssignmentCriteria.assignmentCode();
        shiftAssignmentCriteria.assignmentRole();
        shiftAssignmentCriteria.status();
        shiftAssignmentCriteria.assignedAt();
        shiftAssignmentCriteria.memo();
        shiftAssignmentCriteria.createdBy();
        shiftAssignmentCriteria.createdDate();
        shiftAssignmentCriteria.lastModifiedBy();
        shiftAssignmentCriteria.lastModifiedDate();
        shiftAssignmentCriteria.scheduleId();
        shiftAssignmentCriteria.memberId();
        shiftAssignmentCriteria.distinct();
    }

    private static Condition<ShiftAssignmentCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getAssignmentCode()) &&
                condition.apply(criteria.getAssignmentRole()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getAssignedAt()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getScheduleId()) &&
                condition.apply(criteria.getMemberId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ShiftAssignmentCriteria> copyFiltersAre(
        ShiftAssignmentCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getAssignmentCode(), copy.getAssignmentCode()) &&
                condition.apply(criteria.getAssignmentRole(), copy.getAssignmentRole()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getAssignedAt(), copy.getAssignedAt()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getScheduleId(), copy.getScheduleId()) &&
                condition.apply(criteria.getMemberId(), copy.getMemberId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
