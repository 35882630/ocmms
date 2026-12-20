package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class LeaveRequestCriteriaTest {

    @Test
    void newLeaveRequestCriteriaHasAllFiltersNullTest() {
        var leaveRequestCriteria = new LeaveRequestCriteria();
        assertThat(leaveRequestCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void leaveRequestCriteriaFluentMethodsCreatesFiltersTest() {
        var leaveRequestCriteria = new LeaveRequestCriteria();

        setAllFilters(leaveRequestCriteria);

        assertThat(leaveRequestCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void leaveRequestCriteriaCopyCreatesNullFilterTest() {
        var leaveRequestCriteria = new LeaveRequestCriteria();
        var copy = leaveRequestCriteria.copy();

        assertThat(leaveRequestCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(leaveRequestCriteria)
        );
    }

    @Test
    void leaveRequestCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var leaveRequestCriteria = new LeaveRequestCriteria();
        setAllFilters(leaveRequestCriteria);

        var copy = leaveRequestCriteria.copy();

        assertThat(leaveRequestCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(leaveRequestCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var leaveRequestCriteria = new LeaveRequestCriteria();

        assertThat(leaveRequestCriteria).hasToString("LeaveRequestCriteria{}");
    }

    private static void setAllFilters(LeaveRequestCriteria leaveRequestCriteria) {
        leaveRequestCriteria.id();
        leaveRequestCriteria.requestCode();
        leaveRequestCriteria.leaveType();
        leaveRequestCriteria.startDateTime();
        leaveRequestCriteria.endDateTime();
        leaveRequestCriteria.approveDateTime();
        leaveRequestCriteria.requestDate();
        leaveRequestCriteria.durationHours();
        leaveRequestCriteria.description();
        leaveRequestCriteria.attachments();
        leaveRequestCriteria.status();
        leaveRequestCriteria.submittedAt();
        leaveRequestCriteria.decisionComment();
        leaveRequestCriteria.createdBy();
        leaveRequestCriteria.createdDate();
        leaveRequestCriteria.lastModifiedBy();
        leaveRequestCriteria.lastModifiedDate();
        leaveRequestCriteria.requestorId();
        leaveRequestCriteria.approverId();
        leaveRequestCriteria.distinct();
    }

    private static Condition<LeaveRequestCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRequestCode()) &&
                condition.apply(criteria.getLeaveType()) &&
                condition.apply(criteria.getStartDateTime()) &&
                condition.apply(criteria.getEndDateTime()) &&
                condition.apply(criteria.getApproveDateTime()) &&
                condition.apply(criteria.getRequestDate()) &&
                condition.apply(criteria.getDurationHours()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getAttachments()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getSubmittedAt()) &&
                condition.apply(criteria.getDecisionComment()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getRequestorId()) &&
                condition.apply(criteria.getApproverId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<LeaveRequestCriteria> copyFiltersAre(
        LeaveRequestCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRequestCode(), copy.getRequestCode()) &&
                condition.apply(criteria.getLeaveType(), copy.getLeaveType()) &&
                condition.apply(criteria.getStartDateTime(), copy.getStartDateTime()) &&
                condition.apply(criteria.getEndDateTime(), copy.getEndDateTime()) &&
                condition.apply(criteria.getApproveDateTime(), copy.getApproveDateTime()) &&
                condition.apply(criteria.getRequestDate(), copy.getRequestDate()) &&
                condition.apply(criteria.getDurationHours(), copy.getDurationHours()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getAttachments(), copy.getAttachments()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getSubmittedAt(), copy.getSubmittedAt()) &&
                condition.apply(criteria.getDecisionComment(), copy.getDecisionComment()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getRequestorId(), copy.getRequestorId()) &&
                condition.apply(criteria.getApproverId(), copy.getApproverId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
