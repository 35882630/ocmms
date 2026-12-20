package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CurrencyCriteriaTest {

    @Test
    void newCurrencyCriteriaHasAllFiltersNullTest() {
        var currencyCriteria = new CurrencyCriteria();
        assertThat(currencyCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void currencyCriteriaFluentMethodsCreatesFiltersTest() {
        var currencyCriteria = new CurrencyCriteria();

        setAllFilters(currencyCriteria);

        assertThat(currencyCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void currencyCriteriaCopyCreatesNullFilterTest() {
        var currencyCriteria = new CurrencyCriteria();
        var copy = currencyCriteria.copy();

        assertThat(currencyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(currencyCriteria)
        );
    }

    @Test
    void currencyCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var currencyCriteria = new CurrencyCriteria();
        setAllFilters(currencyCriteria);

        var copy = currencyCriteria.copy();

        assertThat(currencyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(currencyCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var currencyCriteria = new CurrencyCriteria();

        assertThat(currencyCriteria).hasToString("CurrencyCriteria{}");
    }

    private static void setAllFilters(CurrencyCriteria currencyCriteria) {
        currencyCriteria.id();
        currencyCriteria.code();
        currencyCriteria.showabled();
        currencyCriteria.description();
        currencyCriteria.createdBy();
        currencyCriteria.createdDate();
        currencyCriteria.lastModifiedBy();
        currencyCriteria.lastModifiedDate();
        currencyCriteria.distinct();
    }

    private static Condition<CurrencyCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getShowabled()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CurrencyCriteria> copyFiltersAre(CurrencyCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getShowabled(), copy.getShowabled()) &&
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
