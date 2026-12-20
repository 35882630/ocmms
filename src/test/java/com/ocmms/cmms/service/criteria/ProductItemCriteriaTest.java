package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProductItemCriteriaTest {

    @Test
    void newProductItemCriteriaHasAllFiltersNullTest() {
        var productItemCriteria = new ProductItemCriteria();
        assertThat(productItemCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void productItemCriteriaFluentMethodsCreatesFiltersTest() {
        var productItemCriteria = new ProductItemCriteria();

        setAllFilters(productItemCriteria);

        assertThat(productItemCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void productItemCriteriaCopyCreatesNullFilterTest() {
        var productItemCriteria = new ProductItemCriteria();
        var copy = productItemCriteria.copy();

        assertThat(productItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(productItemCriteria)
        );
    }

    @Test
    void productItemCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var productItemCriteria = new ProductItemCriteria();
        setAllFilters(productItemCriteria);

        var copy = productItemCriteria.copy();

        assertThat(productItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(productItemCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var productItemCriteria = new ProductItemCriteria();

        assertThat(productItemCriteria).hasToString("ProductItemCriteria{}");
    }

    private static void setAllFilters(ProductItemCriteria productItemCriteria) {
        productItemCriteria.id();
        productItemCriteria.dataRecordTime();
        productItemCriteria.resultValue();
        productItemCriteria.memo();
        productItemCriteria.createdBy();
        productItemCriteria.createdDate();
        productItemCriteria.lastModifiedBy();
        productItemCriteria.lastModifiedDate();
        productItemCriteria.uomId();
        productItemCriteria.dashboardSubTopicId();
        productItemCriteria.distinct();
    }

    private static Condition<ProductItemCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<ProductItemCriteria> copyFiltersAre(ProductItemCriteria copy, BiFunction<Object, Object, Boolean> condition) {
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
