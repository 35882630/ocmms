package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProcessOrderCriteriaTest {

    @Test
    void newProcessOrderCriteriaHasAllFiltersNullTest() {
        var processOrderCriteria = new ProcessOrderCriteria();
        assertThat(processOrderCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void processOrderCriteriaFluentMethodsCreatesFiltersTest() {
        var processOrderCriteria = new ProcessOrderCriteria();

        setAllFilters(processOrderCriteria);

        assertThat(processOrderCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void processOrderCriteriaCopyCreatesNullFilterTest() {
        var processOrderCriteria = new ProcessOrderCriteria();
        var copy = processOrderCriteria.copy();

        assertThat(processOrderCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(processOrderCriteria)
        );
    }

    @Test
    void processOrderCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var processOrderCriteria = new ProcessOrderCriteria();
        setAllFilters(processOrderCriteria);

        var copy = processOrderCriteria.copy();

        assertThat(processOrderCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(processOrderCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var processOrderCriteria = new ProcessOrderCriteria();

        assertThat(processOrderCriteria).hasToString("ProcessOrderCriteria{}");
    }

    private static void setAllFilters(ProcessOrderCriteria processOrderCriteria) {
        processOrderCriteria.id();
        processOrderCriteria.processOrder();
        processOrderCriteria.recipeGroup();
        processOrderCriteria.recipeGroupDesc();
        processOrderCriteria.productMaterial();
        processOrderCriteria.productMaterialDesc();
        processOrderCriteria.productBatch();
        processOrderCriteria.grade();
        processOrderCriteria.color();
        processOrderCriteria.mrpController();
        processOrderCriteria.quantity();
        processOrderCriteria.trademark();
        processOrderCriteria.memo();
        processOrderCriteria.createdBy();
        processOrderCriteria.createdDate();
        processOrderCriteria.lastModifiedBy();
        processOrderCriteria.lastModifiedDate();
        processOrderCriteria.unitOfMeasureId();
        processOrderCriteria.customerId();
        processOrderCriteria.productLabelTemplateId();
        processOrderCriteria.distinct();
    }

    private static Condition<ProcessOrderCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getProcessOrder()) &&
                condition.apply(criteria.getRecipeGroup()) &&
                condition.apply(criteria.getRecipeGroupDesc()) &&
                condition.apply(criteria.getProductMaterial()) &&
                condition.apply(criteria.getProductMaterialDesc()) &&
                condition.apply(criteria.getProductBatch()) &&
                condition.apply(criteria.getGrade()) &&
                condition.apply(criteria.getColor()) &&
                condition.apply(criteria.getMrpController()) &&
                condition.apply(criteria.getQuantity()) &&
                condition.apply(criteria.getTrademark()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getUnitOfMeasureId()) &&
                condition.apply(criteria.getCustomerId()) &&
                condition.apply(criteria.getProductLabelTemplateId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProcessOrderCriteria> copyFiltersAre(
        ProcessOrderCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getProcessOrder(), copy.getProcessOrder()) &&
                condition.apply(criteria.getRecipeGroup(), copy.getRecipeGroup()) &&
                condition.apply(criteria.getRecipeGroupDesc(), copy.getRecipeGroupDesc()) &&
                condition.apply(criteria.getProductMaterial(), copy.getProductMaterial()) &&
                condition.apply(criteria.getProductMaterialDesc(), copy.getProductMaterialDesc()) &&
                condition.apply(criteria.getProductBatch(), copy.getProductBatch()) &&
                condition.apply(criteria.getGrade(), copy.getGrade()) &&
                condition.apply(criteria.getColor(), copy.getColor()) &&
                condition.apply(criteria.getMrpController(), copy.getMrpController()) &&
                condition.apply(criteria.getQuantity(), copy.getQuantity()) &&
                condition.apply(criteria.getTrademark(), copy.getTrademark()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getUnitOfMeasureId(), copy.getUnitOfMeasureId()) &&
                condition.apply(criteria.getCustomerId(), copy.getCustomerId()) &&
                condition.apply(criteria.getProductLabelTemplateId(), copy.getProductLabelTemplateId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
