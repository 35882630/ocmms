package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EquipmentTypeCriteriaTest {

    @Test
    void newEquipmentTypeCriteriaHasAllFiltersNullTest() {
        var equipmentTypeCriteria = new EquipmentTypeCriteria();
        assertThat(equipmentTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void equipmentTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var equipmentTypeCriteria = new EquipmentTypeCriteria();

        setAllFilters(equipmentTypeCriteria);

        assertThat(equipmentTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void equipmentTypeCriteriaCopyCreatesNullFilterTest() {
        var equipmentTypeCriteria = new EquipmentTypeCriteria();
        var copy = equipmentTypeCriteria.copy();

        assertThat(equipmentTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentTypeCriteria)
        );
    }

    @Test
    void equipmentTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var equipmentTypeCriteria = new EquipmentTypeCriteria();
        setAllFilters(equipmentTypeCriteria);

        var copy = equipmentTypeCriteria.copy();

        assertThat(equipmentTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var equipmentTypeCriteria = new EquipmentTypeCriteria();

        assertThat(equipmentTypeCriteria).hasToString("EquipmentTypeCriteria{}");
    }

    private static void setAllFilters(EquipmentTypeCriteria equipmentTypeCriteria) {
        equipmentTypeCriteria.id();
        equipmentTypeCriteria.code();
        equipmentTypeCriteria.description();
        equipmentTypeCriteria.root();
        equipmentTypeCriteria.memo();
        equipmentTypeCriteria.createdBy();
        equipmentTypeCriteria.createdDate();
        equipmentTypeCriteria.lastModifiedBy();
        equipmentTypeCriteria.lastModifiedDate();
        equipmentTypeCriteria.parentEquipmentTypeId();
        equipmentTypeCriteria.distinct();
    }

    private static Condition<EquipmentTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getRoot()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getParentEquipmentTypeId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EquipmentTypeCriteria> copyFiltersAre(
        EquipmentTypeCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getRoot(), copy.getRoot()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getParentEquipmentTypeId(), copy.getParentEquipmentTypeId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
