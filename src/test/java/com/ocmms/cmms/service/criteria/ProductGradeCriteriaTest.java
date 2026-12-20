package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProductGradeCriteriaTest {

    @Test
    void newProductGradeCriteriaHasAllFiltersNullTest() {
        var productGradeCriteria = new ProductGradeCriteria();
        assertThat(productGradeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void productGradeCriteriaFluentMethodsCreatesFiltersTest() {
        var productGradeCriteria = new ProductGradeCriteria();

        setAllFilters(productGradeCriteria);

        assertThat(productGradeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void productGradeCriteriaCopyCreatesNullFilterTest() {
        var productGradeCriteria = new ProductGradeCriteria();
        var copy = productGradeCriteria.copy();

        assertThat(productGradeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(productGradeCriteria)
        );
    }

    @Test
    void productGradeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var productGradeCriteria = new ProductGradeCriteria();
        setAllFilters(productGradeCriteria);

        var copy = productGradeCriteria.copy();

        assertThat(productGradeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(productGradeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var productGradeCriteria = new ProductGradeCriteria();

        assertThat(productGradeCriteria).hasToString("ProductGradeCriteria{}");
    }

    private static void setAllFilters(ProductGradeCriteria productGradeCriteria) {
        productGradeCriteria.id();
        productGradeCriteria.dataRecordTime();
        productGradeCriteria.resultValue();
        productGradeCriteria.memo();
        productGradeCriteria.createdBy();
        productGradeCriteria.createdDate();
        productGradeCriteria.lastModifiedBy();
        productGradeCriteria.lastModifiedDate();
        productGradeCriteria.uomId();
        productGradeCriteria.dashboardSubTopicId();
        productGradeCriteria.distinct();
    }

    private static Condition<ProductGradeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProductGradeCriteria> copyFiltersAre(
        ProductGradeCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue(), copy.getResultValue()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getUomId(), copy.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId(), copy.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
