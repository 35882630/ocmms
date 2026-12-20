package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PurchaseRequestCategoryCriteriaTest {

    @Test
    void newPurchaseRequestCategoryCriteriaHasAllFiltersNullTest() {
        var purchaseRequestCategoryCriteria = new PurchaseRequestCategoryCriteria();
        assertThat(purchaseRequestCategoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void purchaseRequestCategoryCriteriaFluentMethodsCreatesFiltersTest() {
        var purchaseRequestCategoryCriteria = new PurchaseRequestCategoryCriteria();

        setAllFilters(purchaseRequestCategoryCriteria);

        assertThat(purchaseRequestCategoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void purchaseRequestCategoryCriteriaCopyCreatesNullFilterTest() {
        var purchaseRequestCategoryCriteria = new PurchaseRequestCategoryCriteria();
        var copy = purchaseRequestCategoryCriteria.copy();

        assertThat(purchaseRequestCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(purchaseRequestCategoryCriteria)
        );
    }

    @Test
    void purchaseRequestCategoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var purchaseRequestCategoryCriteria = new PurchaseRequestCategoryCriteria();
        setAllFilters(purchaseRequestCategoryCriteria);

        var copy = purchaseRequestCategoryCriteria.copy();

        assertThat(purchaseRequestCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(purchaseRequestCategoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var purchaseRequestCategoryCriteria = new PurchaseRequestCategoryCriteria();

        assertThat(purchaseRequestCategoryCriteria).hasToString("PurchaseRequestCategoryCriteria{}");
    }

    private static void setAllFilters(PurchaseRequestCategoryCriteria purchaseRequestCategoryCriteria) {
        purchaseRequestCategoryCriteria.id();
        purchaseRequestCategoryCriteria.code();
        purchaseRequestCategoryCriteria.description();
        purchaseRequestCategoryCriteria.createdBy();
        purchaseRequestCategoryCriteria.createdDate();
        purchaseRequestCategoryCriteria.lastModifiedBy();
        purchaseRequestCategoryCriteria.lastModifiedDate();
        purchaseRequestCategoryCriteria.distinct();
    }

    private static Condition<PurchaseRequestCategoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<PurchaseRequestCategoryCriteria> copyFiltersAre(
        PurchaseRequestCategoryCriteria copy,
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
