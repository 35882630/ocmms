package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SpecialEquipmentCriteriaTest {

    @Test
    void newSpecialEquipmentCriteriaHasAllFiltersNullTest() {
        var specialEquipmentCriteria = new SpecialEquipmentCriteria();
        assertThat(specialEquipmentCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void specialEquipmentCriteriaFluentMethodsCreatesFiltersTest() {
        var specialEquipmentCriteria = new SpecialEquipmentCriteria();

        setAllFilters(specialEquipmentCriteria);

        assertThat(specialEquipmentCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void specialEquipmentCriteriaCopyCreatesNullFilterTest() {
        var specialEquipmentCriteria = new SpecialEquipmentCriteria();
        var copy = specialEquipmentCriteria.copy();

        assertThat(specialEquipmentCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(specialEquipmentCriteria)
        );
    }

    @Test
    void specialEquipmentCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var specialEquipmentCriteria = new SpecialEquipmentCriteria();
        setAllFilters(specialEquipmentCriteria);

        var copy = specialEquipmentCriteria.copy();

        assertThat(specialEquipmentCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(specialEquipmentCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var specialEquipmentCriteria = new SpecialEquipmentCriteria();

        assertThat(specialEquipmentCriteria).hasToString("SpecialEquipmentCriteria{}");
    }

    private static void setAllFilters(SpecialEquipmentCriteria specialEquipmentCriteria) {
        specialEquipmentCriteria.id();
        specialEquipmentCriteria.buildDate();
        specialEquipmentCriteria.buildUnitName();
        specialEquipmentCriteria.buildUnitUnitCode();
        specialEquipmentCriteria.unitName();
        specialEquipmentCriteria.desUseDate();
        specialEquipmentCriteria.createdBy();
        specialEquipmentCriteria.createdDate();
        specialEquipmentCriteria.lastModifiedBy();
        specialEquipmentCriteria.lastModifiedDate();
        specialEquipmentCriteria.distinct();
    }

    private static Condition<SpecialEquipmentCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getBuildDate()) &&
                condition.apply(criteria.getBuildUnitName()) &&
                condition.apply(criteria.getBuildUnitUnitCode()) &&
                condition.apply(criteria.getUnitName()) &&
                condition.apply(criteria.getDesUseDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SpecialEquipmentCriteria> copyFiltersAre(
        SpecialEquipmentCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getBuildDate(), copy.getBuildDate()) &&
                condition.apply(criteria.getBuildUnitName(), copy.getBuildUnitName()) &&
                condition.apply(criteria.getBuildUnitUnitCode(), copy.getBuildUnitUnitCode()) &&
                condition.apply(criteria.getUnitName(), copy.getUnitName()) &&
                condition.apply(criteria.getDesUseDate(), copy.getDesUseDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
