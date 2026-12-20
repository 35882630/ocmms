package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialCategoryCriteriaTest {

    @Test
    void newMaterialCategoryCriteriaHasAllFiltersNullTest() {
        var materialCategoryCriteria = new MaterialCategoryCriteria();
        assertThat(materialCategoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialCategoryCriteriaFluentMethodsCreatesFiltersTest() {
        var materialCategoryCriteria = new MaterialCategoryCriteria();

        setAllFilters(materialCategoryCriteria);

        assertThat(materialCategoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialCategoryCriteriaCopyCreatesNullFilterTest() {
        var materialCategoryCriteria = new MaterialCategoryCriteria();
        var copy = materialCategoryCriteria.copy();

        assertThat(materialCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialCategoryCriteria)
        );
    }

    @Test
    void materialCategoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialCategoryCriteria = new MaterialCategoryCriteria();
        setAllFilters(materialCategoryCriteria);

        var copy = materialCategoryCriteria.copy();

        assertThat(materialCategoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialCategoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialCategoryCriteria = new MaterialCategoryCriteria();

        assertThat(materialCategoryCriteria).hasToString("MaterialCategoryCriteria{}");
    }

    private static void setAllFilters(MaterialCategoryCriteria materialCategoryCriteria) {
        materialCategoryCriteria.id();
        materialCategoryCriteria.code();
        materialCategoryCriteria.description();
        materialCategoryCriteria.memo();
        materialCategoryCriteria.createdBy();
        materialCategoryCriteria.createdDate();
        materialCategoryCriteria.lastModifiedBy();
        materialCategoryCriteria.lastModifiedDate();
        materialCategoryCriteria.distinct();
    }

    private static Condition<MaterialCategoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<MaterialCategoryCriteria> copyFiltersAre(
        MaterialCategoryCriteria copy,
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
