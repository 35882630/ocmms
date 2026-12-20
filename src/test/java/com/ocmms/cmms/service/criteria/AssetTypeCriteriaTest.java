package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AssetTypeCriteriaTest {

    @Test
    void newAssetTypeCriteriaHasAllFiltersNullTest() {
        var assetTypeCriteria = new AssetTypeCriteria();
        assertThat(assetTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void assetTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var assetTypeCriteria = new AssetTypeCriteria();

        setAllFilters(assetTypeCriteria);

        assertThat(assetTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void assetTypeCriteriaCopyCreatesNullFilterTest() {
        var assetTypeCriteria = new AssetTypeCriteria();
        var copy = assetTypeCriteria.copy();

        assertThat(assetTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(assetTypeCriteria)
        );
    }

    @Test
    void assetTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var assetTypeCriteria = new AssetTypeCriteria();
        setAllFilters(assetTypeCriteria);

        var copy = assetTypeCriteria.copy();

        assertThat(assetTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(assetTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var assetTypeCriteria = new AssetTypeCriteria();

        assertThat(assetTypeCriteria).hasToString("AssetTypeCriteria{}");
    }

    private static void setAllFilters(AssetTypeCriteria assetTypeCriteria) {
        assetTypeCriteria.id();
        assetTypeCriteria.code();
        assetTypeCriteria.description();
        assetTypeCriteria.createdBy();
        assetTypeCriteria.createdDate();
        assetTypeCriteria.lastModifiedBy();
        assetTypeCriteria.lastModifiedDate();
        assetTypeCriteria.distinct();
    }

    private static Condition<AssetTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<AssetTypeCriteria> copyFiltersAre(AssetTypeCriteria copy, BiFunction<Object, Object, Boolean> condition) {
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
