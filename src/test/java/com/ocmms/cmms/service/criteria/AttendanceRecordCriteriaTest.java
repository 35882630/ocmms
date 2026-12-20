package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AttendanceRecordCriteriaTest {

    @Test
    void newAttendanceRecordCriteriaHasAllFiltersNullTest() {
        var attendanceRecordCriteria = new AttendanceRecordCriteria();
        assertThat(attendanceRecordCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void attendanceRecordCriteriaFluentMethodsCreatesFiltersTest() {
        var attendanceRecordCriteria = new AttendanceRecordCriteria();

        setAllFilters(attendanceRecordCriteria);

        assertThat(attendanceRecordCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void attendanceRecordCriteriaCopyCreatesNullFilterTest() {
        var attendanceRecordCriteria = new AttendanceRecordCriteria();
        var copy = attendanceRecordCriteria.copy();

        assertThat(attendanceRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(attendanceRecordCriteria)
        );
    }

    @Test
    void attendanceRecordCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var attendanceRecordCriteria = new AttendanceRecordCriteria();
        setAllFilters(attendanceRecordCriteria);

        var copy = attendanceRecordCriteria.copy();

        assertThat(attendanceRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(attendanceRecordCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var attendanceRecordCriteria = new AttendanceRecordCriteria();

        assertThat(attendanceRecordCriteria).hasToString("AttendanceRecordCriteria{}");
    }

    private static void setAllFilters(AttendanceRecordCriteria attendanceRecordCriteria) {
        attendanceRecordCriteria.id();
        attendanceRecordCriteria.recordCode();
        attendanceRecordCriteria.workDate();
        attendanceRecordCriteria.checkInAt();
        attendanceRecordCriteria.checkOutAt();
        attendanceRecordCriteria.breakMinutes();
        attendanceRecordCriteria.workedMinutes();
        attendanceRecordCriteria.overtimeMinutes();
        attendanceRecordCriteria.lateMinutes();
        attendanceRecordCriteria.earlyLeaveMinutes();
        attendanceRecordCriteria.status();
        attendanceRecordCriteria.source();
        attendanceRecordCriteria.correctionReason();
        attendanceRecordCriteria.createdBy();
        attendanceRecordCriteria.createdDate();
        attendanceRecordCriteria.lastModifiedBy();
        attendanceRecordCriteria.lastModifiedDate();
        attendanceRecordCriteria.memberId();
        attendanceRecordCriteria.shiftAssignmentId();
        attendanceRecordCriteria.leaveRequestId();
        attendanceRecordCriteria.checkInReadId();
        attendanceRecordCriteria.checkOutReadId();
        attendanceRecordCriteria.distinct();
    }

    private static Condition<AttendanceRecordCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRecordCode()) &&
                condition.apply(criteria.getWorkDate()) &&
                condition.apply(criteria.getCheckInAt()) &&
                condition.apply(criteria.getCheckOutAt()) &&
                condition.apply(criteria.getBreakMinutes()) &&
                condition.apply(criteria.getWorkedMinutes()) &&
                condition.apply(criteria.getOvertimeMinutes()) &&
                condition.apply(criteria.getLateMinutes()) &&
                condition.apply(criteria.getEarlyLeaveMinutes()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getSource()) &&
                condition.apply(criteria.getCorrectionReason()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMemberId()) &&
                condition.apply(criteria.getShiftAssignmentId()) &&
                condition.apply(criteria.getLeaveRequestId()) &&
                condition.apply(criteria.getCheckInReadId()) &&
                condition.apply(criteria.getCheckOutReadId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AttendanceRecordCriteria> copyFiltersAre(
        AttendanceRecordCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRecordCode(), copy.getRecordCode()) &&
                condition.apply(criteria.getWorkDate(), copy.getWorkDate()) &&
                condition.apply(criteria.getCheckInAt(), copy.getCheckInAt()) &&
                condition.apply(criteria.getCheckOutAt(), copy.getCheckOutAt()) &&
                condition.apply(criteria.getBreakMinutes(), copy.getBreakMinutes()) &&
                condition.apply(criteria.getWorkedMinutes(), copy.getWorkedMinutes()) &&
                condition.apply(criteria.getOvertimeMinutes(), copy.getOvertimeMinutes()) &&
                condition.apply(criteria.getLateMinutes(), copy.getLateMinutes()) &&
                condition.apply(criteria.getEarlyLeaveMinutes(), copy.getEarlyLeaveMinutes()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getSource(), copy.getSource()) &&
                condition.apply(criteria.getCorrectionReason(), copy.getCorrectionReason()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMemberId(), copy.getMemberId()) &&
                condition.apply(criteria.getShiftAssignmentId(), copy.getShiftAssignmentId()) &&
                condition.apply(criteria.getLeaveRequestId(), copy.getLeaveRequestId()) &&
                condition.apply(criteria.getCheckInReadId(), copy.getCheckInReadId()) &&
                condition.apply(criteria.getCheckOutReadId(), copy.getCheckOutReadId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
