package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class UnitOfMeasureCriteriaTest {

    @Test
    void newUnitOfMeasureCriteriaHasAllFiltersNullTest() {
        var unitOfMeasureCriteria = new UnitOfMeasureCriteria();
        assertThat(unitOfMeasureCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void unitOfMeasureCriteriaFluentMethodsCreatesFiltersTest() {
        var unitOfMeasureCriteria = new UnitOfMeasureCriteria();

        setAllFilters(unitOfMeasureCriteria);

        assertThat(unitOfMeasureCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void unitOfMeasureCriteriaCopyCreatesNullFilterTest() {
        var unitOfMeasureCriteria = new UnitOfMeasureCriteria();
        var copy = unitOfMeasureCriteria.copy();

        assertThat(unitOfMeasureCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(unitOfMeasureCriteria)
        );
    }

    @Test
    void unitOfMeasureCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var unitOfMeasureCriteria = new UnitOfMeasureCriteria();
        setAllFilters(unitOfMeasureCriteria);

        var copy = unitOfMeasureCriteria.copy();

        assertThat(unitOfMeasureCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(unitOfMeasureCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var unitOfMeasureCriteria = new UnitOfMeasureCriteria();

        assertThat(unitOfMeasureCriteria).hasToString("UnitOfMeasureCriteria{}");
    }

    private static void setAllFilters(UnitOfMeasureCriteria unitOfMeasureCriteria) {
        unitOfMeasureCriteria.id();
        unitOfMeasureCriteria.symbol();
        unitOfMeasureCriteria.unit();
        unitOfMeasureCriteria.system();
        unitOfMeasureCriteria.type();
        unitOfMeasureCriteria.description();
        unitOfMeasureCriteria.measurement();
        unitOfMeasureCriteria.createdBy();
        unitOfMeasureCriteria.createdDate();
        unitOfMeasureCriteria.lastModifiedBy();
        unitOfMeasureCriteria.lastModifiedDate();
        unitOfMeasureCriteria.distinct();
    }

    private static Condition<UnitOfMeasureCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSymbol()) &&
                condition.apply(criteria.getUnit()) &&
                condition.apply(criteria.getSystem()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getMeasurement()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<UnitOfMeasureCriteria> copyFiltersAre(
        UnitOfMeasureCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSymbol(), copy.getSymbol()) &&
                condition.apply(criteria.getUnit(), copy.getUnit()) &&
                condition.apply(criteria.getSystem(), copy.getSystem()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getMeasurement(), copy.getMeasurement()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
