package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProductLabelTemplateCriteriaTest {

    @Test
    void newProductLabelTemplateCriteriaHasAllFiltersNullTest() {
        var productLabelTemplateCriteria = new ProductLabelTemplateCriteria();
        assertThat(productLabelTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void productLabelTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var productLabelTemplateCriteria = new ProductLabelTemplateCriteria();

        setAllFilters(productLabelTemplateCriteria);

        assertThat(productLabelTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void productLabelTemplateCriteriaCopyCreatesNullFilterTest() {
        var productLabelTemplateCriteria = new ProductLabelTemplateCriteria();
        var copy = productLabelTemplateCriteria.copy();

        assertThat(productLabelTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(productLabelTemplateCriteria)
        );
    }

    @Test
    void productLabelTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var productLabelTemplateCriteria = new ProductLabelTemplateCriteria();
        setAllFilters(productLabelTemplateCriteria);

        var copy = productLabelTemplateCriteria.copy();

        assertThat(productLabelTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(productLabelTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var productLabelTemplateCriteria = new ProductLabelTemplateCriteria();

        assertThat(productLabelTemplateCriteria).hasToString("ProductLabelTemplateCriteria{}");
    }

    private static void setAllFilters(ProductLabelTemplateCriteria productLabelTemplateCriteria) {
        productLabelTemplateCriteria.id();
        productLabelTemplateCriteria.labelTextFirstLine();
        productLabelTemplateCriteria.labelTextSecondLine();
        productLabelTemplateCriteria.labelBarcodeText();
        productLabelTemplateCriteria.labelDesc();
        productLabelTemplateCriteria.code();
        productLabelTemplateCriteria.memo();
        productLabelTemplateCriteria.createdBy();
        productLabelTemplateCriteria.createdDate();
        productLabelTemplateCriteria.lastModifiedBy();
        productLabelTemplateCriteria.lastModifiedDate();
        productLabelTemplateCriteria.developedById();
        productLabelTemplateCriteria.approvedById();
        productLabelTemplateCriteria.organizationId();
        productLabelTemplateCriteria.distinct();
    }

    private static Condition<ProductLabelTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getLabelTextFirstLine()) &&
                condition.apply(criteria.getLabelTextSecondLine()) &&
                condition.apply(criteria.getLabelBarcodeText()) &&
                condition.apply(criteria.getLabelDesc()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDevelopedById()) &&
                condition.apply(criteria.getApprovedById()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProductLabelTemplateCriteria> copyFiltersAre(
        ProductLabelTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getLabelTextFirstLine(), copy.getLabelTextFirstLine()) &&
                condition.apply(criteria.getLabelTextSecondLine(), copy.getLabelTextSecondLine()) &&
                condition.apply(criteria.getLabelBarcodeText(), copy.getLabelBarcodeText()) &&
                condition.apply(criteria.getLabelDesc(), copy.getLabelDesc()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDevelopedById(), copy.getDevelopedById()) &&
                condition.apply(criteria.getApprovedById(), copy.getApprovedById()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
