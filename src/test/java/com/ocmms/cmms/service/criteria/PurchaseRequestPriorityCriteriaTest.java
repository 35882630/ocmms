package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PurchaseRequestPriorityCriteriaTest {

    @Test
    void newPurchaseRequestPriorityCriteriaHasAllFiltersNullTest() {
        var purchaseRequestPriorityCriteria = new PurchaseRequestPriorityCriteria();
        assertThat(purchaseRequestPriorityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void purchaseRequestPriorityCriteriaFluentMethodsCreatesFiltersTest() {
        var purchaseRequestPriorityCriteria = new PurchaseRequestPriorityCriteria();

        setAllFilters(purchaseRequestPriorityCriteria);

        assertThat(purchaseRequestPriorityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void purchaseRequestPriorityCriteriaCopyCreatesNullFilterTest() {
        var purchaseRequestPriorityCriteria = new PurchaseRequestPriorityCriteria();
        var copy = purchaseRequestPriorityCriteria.copy();

        assertThat(purchaseRequestPriorityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(purchaseRequestPriorityCriteria)
        );
    }

    @Test
    void purchaseRequestPriorityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var purchaseRequestPriorityCriteria = new PurchaseRequestPriorityCriteria();
        setAllFilters(purchaseRequestPriorityCriteria);

        var copy = purchaseRequestPriorityCriteria.copy();

        assertThat(purchaseRequestPriorityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(purchaseRequestPriorityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var purchaseRequestPriorityCriteria = new PurchaseRequestPriorityCriteria();

        assertThat(purchaseRequestPriorityCriteria).hasToString("PurchaseRequestPriorityCriteria{}");
    }

    private static void setAllFilters(PurchaseRequestPriorityCriteria purchaseRequestPriorityCriteria) {
        purchaseRequestPriorityCriteria.id();
        purchaseRequestPriorityCriteria.code();
        purchaseRequestPriorityCriteria.description();
        purchaseRequestPriorityCriteria.createdBy();
        purchaseRequestPriorityCriteria.createdDate();
        purchaseRequestPriorityCriteria.lastModifiedBy();
        purchaseRequestPriorityCriteria.lastModifiedDate();
        purchaseRequestPriorityCriteria.distinct();
    }

    private static Condition<PurchaseRequestPriorityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PurchaseRequestPriorityCriteria> copyFiltersAre(
        PurchaseRequestPriorityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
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
