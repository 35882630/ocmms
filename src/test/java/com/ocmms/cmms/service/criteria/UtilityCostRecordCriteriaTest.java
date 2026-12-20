package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class UtilityCostRecordCriteriaTest {

    @Test
    void newUtilityCostRecordCriteriaHasAllFiltersNullTest() {
        var utilityCostRecordCriteria = new UtilityCostRecordCriteria();
        assertThat(utilityCostRecordCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void utilityCostRecordCriteriaFluentMethodsCreatesFiltersTest() {
        var utilityCostRecordCriteria = new UtilityCostRecordCriteria();

        setAllFilters(utilityCostRecordCriteria);

        assertThat(utilityCostRecordCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void utilityCostRecordCriteriaCopyCreatesNullFilterTest() {
        var utilityCostRecordCriteria = new UtilityCostRecordCriteria();
        var copy = utilityCostRecordCriteria.copy();

        assertThat(utilityCostRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(utilityCostRecordCriteria)
        );
    }

    @Test
    void utilityCostRecordCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var utilityCostRecordCriteria = new UtilityCostRecordCriteria();
        setAllFilters(utilityCostRecordCriteria);

        var copy = utilityCostRecordCriteria.copy();

        assertThat(utilityCostRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(utilityCostRecordCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var utilityCostRecordCriteria = new UtilityCostRecordCriteria();

        assertThat(utilityCostRecordCriteria).hasToString("UtilityCostRecordCriteria{}");
    }

    private static void setAllFilters(UtilityCostRecordCriteria utilityCostRecordCriteria) {
        utilityCostRecordCriteria.id();
        utilityCostRecordCriteria.costRecordCode();
        utilityCostRecordCriteria.utilityType();
        utilityCostRecordCriteria.costType();
        utilityCostRecordCriteria.periodStart();
        utilityCostRecordCriteria.periodEnd();
        utilityCostRecordCriteria.usageQuantity();
        utilityCostRecordCriteria.unitPrice();
        utilityCostRecordCriteria.fixedCharge();
        utilityCostRecordCriteria.taxAmount();
        utilityCostRecordCriteria.totalAmount();
        utilityCostRecordCriteria.invoiceNumber();
        utilityCostRecordCriteria.recordedAt();
        utilityCostRecordCriteria.memo();
        utilityCostRecordCriteria.createdBy();
        utilityCostRecordCriteria.createdDate();
        utilityCostRecordCriteria.lastModifiedBy();
        utilityCostRecordCriteria.lastModifiedDate();
        utilityCostRecordCriteria.meterId();
        utilityCostRecordCriteria.currencyId();
        utilityCostRecordCriteria.distinct();
    }

    private static Condition<UtilityCostRecordCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCostRecordCode()) &&
                condition.apply(criteria.getUtilityType()) &&
                condition.apply(criteria.getCostType()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getUsageQuantity()) &&
                condition.apply(criteria.getUnitPrice()) &&
                condition.apply(criteria.getFixedCharge()) &&
                condition.apply(criteria.getTaxAmount()) &&
                condition.apply(criteria.getTotalAmount()) &&
                condition.apply(criteria.getInvoiceNumber()) &&
                condition.apply(criteria.getRecordedAt()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMeterId()) &&
                condition.apply(criteria.getCurrencyId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<UtilityCostRecordCriteria> copyFiltersAre(
        UtilityCostRecordCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCostRecordCode(), copy.getCostRecordCode()) &&
                condition.apply(criteria.getUtilityType(), copy.getUtilityType()) &&
                condition.apply(criteria.getCostType(), copy.getCostType()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getUsageQuantity(), copy.getUsageQuantity()) &&
                condition.apply(criteria.getUnitPrice(), copy.getUnitPrice()) &&
                condition.apply(criteria.getFixedCharge(), copy.getFixedCharge()) &&
                condition.apply(criteria.getTaxAmount(), copy.getTaxAmount()) &&
                condition.apply(criteria.getTotalAmount(), copy.getTotalAmount()) &&
                condition.apply(criteria.getInvoiceNumber(), copy.getInvoiceNumber()) &&
                condition.apply(criteria.getRecordedAt(), copy.getRecordedAt()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMeterId(), copy.getMeterId()) &&
                condition.apply(criteria.getCurrencyId(), copy.getCurrencyId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
