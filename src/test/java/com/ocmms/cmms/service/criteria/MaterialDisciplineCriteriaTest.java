package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialDisciplineCriteriaTest {

    @Test
    void newMaterialDisciplineCriteriaHasAllFiltersNullTest() {
        var materialDisciplineCriteria = new MaterialDisciplineCriteria();
        assertThat(materialDisciplineCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialDisciplineCriteriaFluentMethodsCreatesFiltersTest() {
        var materialDisciplineCriteria = new MaterialDisciplineCriteria();

        setAllFilters(materialDisciplineCriteria);

        assertThat(materialDisciplineCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialDisciplineCriteriaCopyCreatesNullFilterTest() {
        var materialDisciplineCriteria = new MaterialDisciplineCriteria();
        var copy = materialDisciplineCriteria.copy();

        assertThat(materialDisciplineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialDisciplineCriteria)
        );
    }

    @Test
    void materialDisciplineCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialDisciplineCriteria = new MaterialDisciplineCriteria();
        setAllFilters(materialDisciplineCriteria);

        var copy = materialDisciplineCriteria.copy();

        assertThat(materialDisciplineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialDisciplineCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialDisciplineCriteria = new MaterialDisciplineCriteria();

        assertThat(materialDisciplineCriteria).hasToString("MaterialDisciplineCriteria{}");
    }

    private static void setAllFilters(MaterialDisciplineCriteria materialDisciplineCriteria) {
        materialDisciplineCriteria.id();
        materialDisciplineCriteria.code();
        materialDisciplineCriteria.description();
        materialDisciplineCriteria.createdBy();
        materialDisciplineCriteria.createdDate();
        materialDisciplineCriteria.lastModifiedBy();
        materialDisciplineCriteria.lastModifiedDate();
        materialDisciplineCriteria.distinct();
    }

    private static Condition<MaterialDisciplineCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<MaterialDisciplineCriteria> copyFiltersAre(
        MaterialDisciplineCriteria copy,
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
