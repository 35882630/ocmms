package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProductionRecordCriteriaTest {

    @Test
    void newProductionRecordCriteriaHasAllFiltersNullTest() {
        var productionRecordCriteria = new ProductionRecordCriteria();
        assertThat(productionRecordCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void productionRecordCriteriaFluentMethodsCreatesFiltersTest() {
        var productionRecordCriteria = new ProductionRecordCriteria();

        setAllFilters(productionRecordCriteria);

        assertThat(productionRecordCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void productionRecordCriteriaCopyCreatesNullFilterTest() {
        var productionRecordCriteria = new ProductionRecordCriteria();
        var copy = productionRecordCriteria.copy();

        assertThat(productionRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(productionRecordCriteria)
        );
    }

    @Test
    void productionRecordCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var productionRecordCriteria = new ProductionRecordCriteria();
        setAllFilters(productionRecordCriteria);

        var copy = productionRecordCriteria.copy();

        assertThat(productionRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(productionRecordCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var productionRecordCriteria = new ProductionRecordCriteria();

        assertThat(productionRecordCriteria).hasToString("ProductionRecordCriteria{}");
    }

    private static void setAllFilters(ProductionRecordCriteria productionRecordCriteria) {
        productionRecordCriteria.id();
        productionRecordCriteria.recordCode();
        productionRecordCriteria.periodStart();
        productionRecordCriteria.periodEnd();
        productionRecordCriteria.productionType();
        productionRecordCriteria.productCode();
        productionRecordCriteria.productName();
        productionRecordCriteria.producedQuantity();
        productionRecordCriteria.goodQuantity();
        productionRecordCriteria.scrapQuantity();
        productionRecordCriteria.recordedAt();
        productionRecordCriteria.memo();
        productionRecordCriteria.createdBy();
        productionRecordCriteria.createdDate();
        productionRecordCriteria.lastModifiedBy();
        productionRecordCriteria.lastModifiedDate();
        productionRecordCriteria.productionShiftScheduleId();
        productionRecordCriteria.plantSectionId();
        productionRecordCriteria.unitId();
        productionRecordCriteria.processOrderId();
        productionRecordCriteria.distinct();
    }

    private static Condition<ProductionRecordCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRecordCode()) &&
                condition.apply(criteria.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd()) &&
                condition.apply(criteria.getProductionType()) &&
                condition.apply(criteria.getProductCode()) &&
                condition.apply(criteria.getProductName()) &&
                condition.apply(criteria.getProducedQuantity()) &&
                condition.apply(criteria.getGoodQuantity()) &&
                condition.apply(criteria.getScrapQuantity()) &&
                condition.apply(criteria.getRecordedAt()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getProductionShiftScheduleId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getUnitId()) &&
                condition.apply(criteria.getProcessOrderId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProductionRecordCriteria> copyFiltersAre(
        ProductionRecordCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRecordCode(), copy.getRecordCode()) &&
                condition.apply(criteria.getPeriodStart(), copy.getPeriodStart()) &&
                condition.apply(criteria.getPeriodEnd(), copy.getPeriodEnd()) &&
                condition.apply(criteria.getProductionType(), copy.getProductionType()) &&
                condition.apply(criteria.getProductCode(), copy.getProductCode()) &&
                condition.apply(criteria.getProductName(), copy.getProductName()) &&
                condition.apply(criteria.getProducedQuantity(), copy.getProducedQuantity()) &&
                condition.apply(criteria.getGoodQuantity(), copy.getGoodQuantity()) &&
                condition.apply(criteria.getScrapQuantity(), copy.getScrapQuantity()) &&
                condition.apply(criteria.getRecordedAt(), copy.getRecordedAt()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getProductionShiftScheduleId(), copy.getProductionShiftScheduleId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getUnitId(), copy.getUnitId()) &&
                condition.apply(criteria.getProcessOrderId(), copy.getProcessOrderId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
