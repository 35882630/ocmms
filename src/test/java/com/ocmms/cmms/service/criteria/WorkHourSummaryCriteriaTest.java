package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkHourSummaryCriteriaTest {

    @Test
    void newWorkHourSummaryCriteriaHasAllFiltersNullTest() {
        var workHourSummaryCriteria = new WorkHourSummaryCriteria();
        assertThat(workHourSummaryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workHourSummaryCriteriaFluentMethodsCreatesFiltersTest() {
        var workHourSummaryCriteria = new WorkHourSummaryCriteria();

        setAllFilters(workHourSummaryCriteria);

        assertThat(workHourSummaryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workHourSummaryCriteriaCopyCreatesNullFilterTest() {
        var workHourSummaryCriteria = new WorkHourSummaryCriteria();
        var copy = workHourSummaryCriteria.copy();

        assertThat(workHourSummaryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workHourSummaryCriteria)
        );
    }

    @Test
    void workHourSummaryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workHourSummaryCriteria = new WorkHourSummaryCriteria();
        setAllFilters(workHourSummaryCriteria);

        var copy = workHourSummaryCriteria.copy();

        assertThat(workHourSummaryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workHourSummaryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workHourSummaryCriteria = new WorkHourSummaryCriteria();

        assertThat(workHourSummaryCriteria).hasToString("WorkHourSummaryCriteria{}");
    }

    private static void setAllFilters(WorkHourSummaryCriteria workHourSummaryCriteria) {
        workHourSummaryCriteria.id();
        workHourSummaryCriteria.periodType();
        workHourSummaryCriteria.periodStart();
        workHourSummaryCriteria.periodEnd();
        workHourSummaryCriteria.scheduledHours();
        workHourSummaryCriteria.actualHours();
        workHourSummaryCriteria.regularHours();
        workHourSummaryCriteria.overtimeHours();
        workHourSummaryCriteria.approvedOvertimeHours();
        workHourSummaryCriteria.leaveHours();
        workHourSummaryCriteria.absenceHours();
        workHourSummaryCriteria.lateCount();
        workHourSummaryCriteria.calculatedAt();
        workHourSummaryCriteria.createdBy();
        workHourSummaryCriteria.createdDate();
        workHourSummaryCriteria.lastModifiedBy();
        workHourSummaryCriteria.lastModifiedDate();
        workHourSummaryCriteria.memberId();
        workHourSummaryCriteria.plantSectionId();
        workHourSummaryCriteria.distinct();
    }

    private static Condition<WorkHourSummaryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPeriodType()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getScheduledHours()) &&
                condition.apply(criteria.getActualHours()) &&
                condition.apply(criteria.getRegularHours()) &&
                condition.apply(criteria.getOvertimeHours()) &&
                condition.apply(criteria.getApprovedOvertimeHours()) &&
                condition.apply(criteria.getLeaveHours()) &&
                condition.apply(criteria.getAbsenceHours()) &&
                condition.apply(criteria.getLateCount()) &&
                condition.apply(criteria.getCalculatedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMemberId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkHourSummaryCriteria> copyFiltersAre(
        WorkHourSummaryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPeriodType(), copy.getPeriodType()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getScheduledHours(), copy.getScheduledHours()) &&
                condition.apply(criteria.getActualHours(), copy.getActualHours()) &&
                condition.apply(criteria.getRegularHours(), copy.getRegularHours()) &&
                condition.apply(criteria.getOvertimeHours(), copy.getOvertimeHours()) &&
                condition.apply(criteria.getApprovedOvertimeHours(), copy.getApprovedOvertimeHours()) &&
                condition.apply(criteria.getLeaveHours(), copy.getLeaveHours()) &&
                condition.apply(criteria.getAbsenceHours(), copy.getAbsenceHours()) &&
                condition.apply(criteria.getLateCount(), copy.getLateCount()) &&
                condition.apply(criteria.getCalculatedAt(), copy.getCalculatedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMemberId(), copy.getMemberId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
