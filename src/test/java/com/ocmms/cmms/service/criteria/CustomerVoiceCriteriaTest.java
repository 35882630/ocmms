package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CustomerVoiceCriteriaTest {

    @Test
    void newCustomerVoiceCriteriaHasAllFiltersNullTest() {
        var customerVoiceCriteria = new CustomerVoiceCriteria();
        assertThat(customerVoiceCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void customerVoiceCriteriaFluentMethodsCreatesFiltersTest() {
        var customerVoiceCriteria = new CustomerVoiceCriteria();

        setAllFilters(customerVoiceCriteria);

        assertThat(customerVoiceCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void customerVoiceCriteriaCopyCreatesNullFilterTest() {
        var customerVoiceCriteria = new CustomerVoiceCriteria();
        var copy = customerVoiceCriteria.copy();

        assertThat(customerVoiceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(customerVoiceCriteria)
        );
    }

    @Test
    void customerVoiceCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var customerVoiceCriteria = new CustomerVoiceCriteria();
        setAllFilters(customerVoiceCriteria);

        var copy = customerVoiceCriteria.copy();

        assertThat(customerVoiceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(customerVoiceCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var customerVoiceCriteria = new CustomerVoiceCriteria();

        assertThat(customerVoiceCriteria).hasToString("CustomerVoiceCriteria{}");
    }

    private static void setAllFilters(CustomerVoiceCriteria customerVoiceCriteria) {
        customerVoiceCriteria.id();
        customerVoiceCriteria.dataRecordTime();
        customerVoiceCriteria.resultValue();
        customerVoiceCriteria.memo();
        customerVoiceCriteria.createdBy();
        customerVoiceCriteria.createdDate();
        customerVoiceCriteria.lastModifiedBy();
        customerVoiceCriteria.lastModifiedDate();
        customerVoiceCriteria.uomId();
        customerVoiceCriteria.dashboardSubTopicId();
        customerVoiceCriteria.distinct();
    }

    private static Condition<CustomerVoiceCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CustomerVoiceCriteria> copyFiltersAre(
        CustomerVoiceCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue(), copy.getResultValue()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getUomId(), copy.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId(), copy.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
