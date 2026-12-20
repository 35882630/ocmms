package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EquipmentCategoryCriteriaTest {

    @Test
    void newEquipmentCategoryCriteriaHasAllFiltersNullTest() {
        var equipmentCategoryCriteria = new EquipmentCategoryCriteria();
        assertThat(equipmentCategoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void equipmentCategoryCriteriaFluentMethodsCreatesFiltersTest() {
        var equipmentCategoryCriteria = new EquipmentCategoryCriteria();

        setAllFilters(equipmentCategoryCriteria);

        assertThat(equipmentCategoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void equipmentCategoryCriteriaCopyCreatesNullFilterTest() {
        var equipmentCategoryCriteria = new EquipmentCategoryCriteria();
        var copy = equipmentCategoryCriteria.copy();

        assertThat(equipmentCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentCategoryCriteria)
        );
    }

    @Test
    void equipmentCategoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var equipmentCategoryCriteria = new EquipmentCategoryCriteria();
        setAllFilters(equipmentCategoryCriteria);

        var copy = equipmentCategoryCriteria.copy();

        assertThat(equipmentCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentCategoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var equipmentCategoryCriteria = new EquipmentCategoryCriteria();

        assertThat(equipmentCategoryCriteria).hasToString("EquipmentCategoryCriteria{}");
    }

    private static void setAllFilters(EquipmentCategoryCriteria equipmentCategoryCriteria) {
        equipmentCategoryCriteria.id();
        equipmentCategoryCriteria.description();
        equipmentCategoryCriteria.code();
        equipmentCategoryCriteria.createdBy();
        equipmentCategoryCriteria.createdDate();
        equipmentCategoryCriteria.lastModifiedBy();
        equipmentCategoryCriteria.lastModifiedDate();
        equipmentCategoryCriteria.distinct();
    }

    private static Condition<EquipmentCategoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EquipmentCategoryCriteria> copyFiltersAre(
        EquipmentCategoryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
