package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialTypeCriteriaTest {

    @Test
    void newMaterialTypeCriteriaHasAllFiltersNullTest() {
        var materialTypeCriteria = new MaterialTypeCriteria();
        assertThat(materialTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var materialTypeCriteria = new MaterialTypeCriteria();

        setAllFilters(materialTypeCriteria);

        assertThat(materialTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialTypeCriteriaCopyCreatesNullFilterTest() {
        var materialTypeCriteria = new MaterialTypeCriteria();
        var copy = materialTypeCriteria.copy();

        assertThat(materialTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialTypeCriteria)
        );
    }

    @Test
    void materialTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialTypeCriteria = new MaterialTypeCriteria();
        setAllFilters(materialTypeCriteria);

        var copy = materialTypeCriteria.copy();

        assertThat(materialTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialTypeCriteria = new MaterialTypeCriteria();

        assertThat(materialTypeCriteria).hasToString("MaterialTypeCriteria{}");
    }

    private static void setAllFilters(MaterialTypeCriteria materialTypeCriteria) {
        materialTypeCriteria.id();
        materialTypeCriteria.code();
        materialTypeCriteria.description();
        materialTypeCriteria.createdBy();
        materialTypeCriteria.createdDate();
        materialTypeCriteria.lastModifiedBy();
        materialTypeCriteria.lastModifiedDate();
        materialTypeCriteria.distinct();
    }

    private static Condition<MaterialTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<MaterialTypeCriteria> copyFiltersAre(
        MaterialTypeCriteria copy,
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
