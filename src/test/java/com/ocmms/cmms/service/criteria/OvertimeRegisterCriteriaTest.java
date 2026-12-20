package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OvertimeRegisterCriteriaTest {

    @Test
    void newOvertimeRegisterCriteriaHasAllFiltersNullTest() {
        var overtimeRegisterCriteria = new OvertimeRegisterCriteria();
        assertThat(overtimeRegisterCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void overtimeRegisterCriteriaFluentMethodsCreatesFiltersTest() {
        var overtimeRegisterCriteria = new OvertimeRegisterCriteria();

        setAllFilters(overtimeRegisterCriteria);

        assertThat(overtimeRegisterCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void overtimeRegisterCriteriaCopyCreatesNullFilterTest() {
        var overtimeRegisterCriteria = new OvertimeRegisterCriteria();
        var copy = overtimeRegisterCriteria.copy();

        assertThat(overtimeRegisterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(overtimeRegisterCriteria)
        );
    }

    @Test
    void overtimeRegisterCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var overtimeRegisterCriteria = new OvertimeRegisterCriteria();
        setAllFilters(overtimeRegisterCriteria);

        var copy = overtimeRegisterCriteria.copy();

        assertThat(overtimeRegisterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(overtimeRegisterCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var overtimeRegisterCriteria = new OvertimeRegisterCriteria();

        assertThat(overtimeRegisterCriteria).hasToString("OvertimeRegisterCriteria{}");
    }

    private static void setAllFilters(OvertimeRegisterCriteria overtimeRegisterCriteria) {
        overtimeRegisterCriteria.id();
        overtimeRegisterCriteria.requestCode();
        overtimeRegisterCriteria.startDateTime();
        overtimeRegisterCriteria.endDateTime();
        overtimeRegisterCriteria.description();
        overtimeRegisterCriteria.overtimeHours();
        overtimeRegisterCriteria.approvedHours();
        overtimeRegisterCriteria.confirmedHours();
        overtimeRegisterCriteria.payroll();
        overtimeRegisterCriteria.overtimeType();
        overtimeRegisterCriteria.compensationType();
        overtimeRegisterCriteria.status();
        overtimeRegisterCriteria.submittedAt();
        overtimeRegisterCriteria.requestDate();
        overtimeRegisterCriteria.requestApproveDate();
        overtimeRegisterCriteria.confirmApproveDate();
        overtimeRegisterCriteria.memo();
        overtimeRegisterCriteria.createdBy();
        overtimeRegisterCriteria.createdDate();
        overtimeRegisterCriteria.lastModifiedBy();
        overtimeRegisterCriteria.lastModifiedDate();
        overtimeRegisterCriteria.requesterId();
        overtimeRegisterCriteria.approvedById();
        overtimeRegisterCriteria.confirmedById();
        overtimeRegisterCriteria.distinct();
    }

    private static Condition<OvertimeRegisterCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRequestCode()) &&
                condition.apply(criteria.getStartDateTime()) &&
                condition.apply(criteria.getEndDateTime()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getOvertimeHours()) &&
                condition.apply(criteria.getApprovedHours()) &&
                condition.apply(criteria.getConfirmedHours()) &&
                condition.apply(criteria.getPayroll()) &&
                condition.apply(criteria.getOvertimeType()) &&
                condition.apply(criteria.getCompensationType()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getSubmittedAt()) &&
                condition.apply(criteria.getRequestDate()) &&
                condition.apply(criteria.getRequestApproveDate()) &&
                condition.apply(criteria.getConfirmApproveDate()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getRequesterId()) &&
                condition.apply(criteria.getApprovedById()) &&
                condition.apply(criteria.getConfirmedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OvertimeRegisterCriteria> copyFiltersAre(
        OvertimeRegisterCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRequestCode(), copy.getRequestCode()) &&
                condition.apply(criteria.getStartDateTime(), copy.getStartDateTime()) &&
                condition.apply(criteria.getEndDateTime(), copy.getEndDateTime()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getOvertimeHours(), copy.getOvertimeHours()) &&
                condition.apply(criteria.getApprovedHours(), copy.getApprovedHours()) &&
                condition.apply(criteria.getConfirmedHours(), copy.getConfirmedHours()) &&
                condition.apply(criteria.getPayroll(), copy.getPayroll()) &&
                condition.apply(criteria.getOvertimeType(), copy.getOvertimeType()) &&
                condition.apply(criteria.getCompensationType(), copy.getCompensationType()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getSubmittedAt(), copy.getSubmittedAt()) &&
                condition.apply(criteria.getRequestDate(), copy.getRequestDate()) &&
                condition.apply(criteria.getRequestApproveDate(), copy.getRequestApproveDate()) &&
                condition.apply(criteria.getConfirmApproveDate(), copy.getConfirmApproveDate()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getRequesterId(), copy.getRequesterId()) &&
                condition.apply(criteria.getApprovedById(), copy.getApprovedById()) &&
                condition.apply(criteria.getConfirmedById(), copy.getConfirmedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
