package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AbcIndicatorCriteriaTest {

    @Test
    void newAbcIndicatorCriteriaHasAllFiltersNullTest() {
        var abcIndicatorCriteria = new AbcIndicatorCriteria();
        assertThat(abcIndicatorCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void abcIndicatorCriteriaFluentMethodsCreatesFiltersTest() {
        var abcIndicatorCriteria = new AbcIndicatorCriteria();

        setAllFilters(abcIndicatorCriteria);

        assertThat(abcIndicatorCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void abcIndicatorCriteriaCopyCreatesNullFilterTest() {
        var abcIndicatorCriteria = new AbcIndicatorCriteria();
        var copy = abcIndicatorCriteria.copy();

        assertThat(abcIndicatorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(abcIndicatorCriteria)
        );
    }

    @Test
    void abcIndicatorCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var abcIndicatorCriteria = new AbcIndicatorCriteria();
        setAllFilters(abcIndicatorCriteria);

        var copy = abcIndicatorCriteria.copy();

        assertThat(abcIndicatorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(abcIndicatorCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var abcIndicatorCriteria = new AbcIndicatorCriteria();

        assertThat(abcIndicatorCriteria).hasToString("AbcIndicatorCriteria{}");
    }

    private static void setAllFilters(AbcIndicatorCriteria abcIndicatorCriteria) {
        abcIndicatorCriteria.id();
        abcIndicatorCriteria.riskLevel();
        abcIndicatorCriteria.description();
        abcIndicatorCriteria.status();
        abcIndicatorCriteria.indicator();
        abcIndicatorCriteria.createdBy();
        abcIndicatorCriteria.createdDate();
        abcIndicatorCriteria.lastModifiedBy();
        abcIndicatorCriteria.lastModifiedDate();
        abcIndicatorCriteria.distinct();
    }

    private static Condition<AbcIndicatorCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRiskLevel()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getIndicator()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AbcIndicatorCriteria> copyFiltersAre(
        AbcIndicatorCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRiskLevel(), copy.getRiskLevel()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getIndicator(), copy.getIndicator()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
