package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class UnspscCodeCriteriaTest {

    @Test
    void newUnspscCodeCriteriaHasAllFiltersNullTest() {
        var unspscCodeCriteria = new UnspscCodeCriteria();
        assertThat(unspscCodeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void unspscCodeCriteriaFluentMethodsCreatesFiltersTest() {
        var unspscCodeCriteria = new UnspscCodeCriteria();

        setAllFilters(unspscCodeCriteria);

        assertThat(unspscCodeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void unspscCodeCriteriaCopyCreatesNullFilterTest() {
        var unspscCodeCriteria = new UnspscCodeCriteria();
        var copy = unspscCodeCriteria.copy();

        assertThat(unspscCodeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(unspscCodeCriteria)
        );
    }

    @Test
    void unspscCodeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var unspscCodeCriteria = new UnspscCodeCriteria();
        setAllFilters(unspscCodeCriteria);

        var copy = unspscCodeCriteria.copy();

        assertThat(unspscCodeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(unspscCodeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var unspscCodeCriteria = new UnspscCodeCriteria();

        assertThat(unspscCodeCriteria).hasToString("UnspscCodeCriteria{}");
    }

    private static void setAllFilters(UnspscCodeCriteria unspscCodeCriteria) {
        unspscCodeCriteria.id();
        unspscCodeCriteria.code();
        unspscCodeCriteria.chineseDescription();
        unspscCodeCriteria.englishDescription();
        unspscCodeCriteria.memo();
        unspscCodeCriteria.root();
        unspscCodeCriteria.createdBy();
        unspscCodeCriteria.createdDate();
        unspscCodeCriteria.lastModifiedBy();
        unspscCodeCriteria.lastModifiedDate();
        unspscCodeCriteria.distinct();
    }

    private static Condition<UnspscCodeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getChineseDescription()) &&
                condition.apply(criteria.getEnglishDescription()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getRoot()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<UnspscCodeCriteria> copyFiltersAre(UnspscCodeCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getChineseDescription(), copy.getChineseDescription()) &&
                condition.apply(criteria.getEnglishDescription(), copy.getEnglishDescription()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getRoot(), copy.getRoot()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
