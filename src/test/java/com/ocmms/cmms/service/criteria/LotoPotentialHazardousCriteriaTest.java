package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class LotoPotentialHazardousCriteriaTest {

    @Test
    void newLotoPotentialHazardousCriteriaHasAllFiltersNullTest() {
        var lotoPotentialHazardousCriteria = new LotoPotentialHazardousCriteria();
        assertThat(lotoPotentialHazardousCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void lotoPotentialHazardousCriteriaFluentMethodsCreatesFiltersTest() {
        var lotoPotentialHazardousCriteria = new LotoPotentialHazardousCriteria();

        setAllFilters(lotoPotentialHazardousCriteria);

        assertThat(lotoPotentialHazardousCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void lotoPotentialHazardousCriteriaCopyCreatesNullFilterTest() {
        var lotoPotentialHazardousCriteria = new LotoPotentialHazardousCriteria();
        var copy = lotoPotentialHazardousCriteria.copy();

        assertThat(lotoPotentialHazardousCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoPotentialHazardousCriteria)
        );
    }

    @Test
    void lotoPotentialHazardousCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var lotoPotentialHazardousCriteria = new LotoPotentialHazardousCriteria();
        setAllFilters(lotoPotentialHazardousCriteria);

        var copy = lotoPotentialHazardousCriteria.copy();

        assertThat(lotoPotentialHazardousCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoPotentialHazardousCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var lotoPotentialHazardousCriteria = new LotoPotentialHazardousCriteria();

        assertThat(lotoPotentialHazardousCriteria).hasToString("LotoPotentialHazardousCriteria{}");
    }

    private static void setAllFilters(LotoPotentialHazardousCriteria lotoPotentialHazardousCriteria) {
        lotoPotentialHazardousCriteria.id();
        lotoPotentialHazardousCriteria.code();
        lotoPotentialHazardousCriteria.description();
        lotoPotentialHazardousCriteria.createdBy();
        lotoPotentialHazardousCriteria.createdDate();
        lotoPotentialHazardousCriteria.lastModifiedBy();
        lotoPotentialHazardousCriteria.lastModifiedDate();
        lotoPotentialHazardousCriteria.distinct();
    }

    private static Condition<LotoPotentialHazardousCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<LotoPotentialHazardousCriteria> copyFiltersAre(
        LotoPotentialHazardousCriteria copy,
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
