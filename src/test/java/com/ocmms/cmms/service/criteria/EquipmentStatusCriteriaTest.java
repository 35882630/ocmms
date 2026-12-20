package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EquipmentStatusCriteriaTest {

    @Test
    void newEquipmentStatusCriteriaHasAllFiltersNullTest() {
        var equipmentStatusCriteria = new EquipmentStatusCriteria();
        assertThat(equipmentStatusCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void equipmentStatusCriteriaFluentMethodsCreatesFiltersTest() {
        var equipmentStatusCriteria = new EquipmentStatusCriteria();

        setAllFilters(equipmentStatusCriteria);

        assertThat(equipmentStatusCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void equipmentStatusCriteriaCopyCreatesNullFilterTest() {
        var equipmentStatusCriteria = new EquipmentStatusCriteria();
        var copy = equipmentStatusCriteria.copy();

        assertThat(equipmentStatusCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentStatusCriteria)
        );
    }

    @Test
    void equipmentStatusCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var equipmentStatusCriteria = new EquipmentStatusCriteria();
        setAllFilters(equipmentStatusCriteria);

        var copy = equipmentStatusCriteria.copy();

        assertThat(equipmentStatusCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(equipmentStatusCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var equipmentStatusCriteria = new EquipmentStatusCriteria();

        assertThat(equipmentStatusCriteria).hasToString("EquipmentStatusCriteria{}");
    }

    private static void setAllFilters(EquipmentStatusCriteria equipmentStatusCriteria) {
        equipmentStatusCriteria.id();
        equipmentStatusCriteria.code();
        equipmentStatusCriteria.description();
        equipmentStatusCriteria.memo();
        equipmentStatusCriteria.createdBy();
        equipmentStatusCriteria.createdDate();
        equipmentStatusCriteria.lastModifiedBy();
        equipmentStatusCriteria.lastModifiedDate();
        equipmentStatusCriteria.distinct();
    }

    private static Condition<EquipmentStatusCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EquipmentStatusCriteria> copyFiltersAre(
        EquipmentStatusCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
