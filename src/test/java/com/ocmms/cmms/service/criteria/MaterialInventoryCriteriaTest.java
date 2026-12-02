package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialInventoryCriteriaTest {

    @Test
    void newMaterialInventoryCriteriaHasAllFiltersNullTest() {
        var materialInventoryCriteria = new MaterialInventoryCriteria();
        assertThat(materialInventoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialInventoryCriteriaFluentMethodsCreatesFiltersTest() {
        var materialInventoryCriteria = new MaterialInventoryCriteria();

        setAllFilters(materialInventoryCriteria);

        assertThat(materialInventoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialInventoryCriteriaCopyCreatesNullFilterTest() {
        var materialInventoryCriteria = new MaterialInventoryCriteria();
        var copy = materialInventoryCriteria.copy();

        assertThat(materialInventoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInventoryCriteria)
        );
    }

    @Test
    void materialInventoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialInventoryCriteria = new MaterialInventoryCriteria();
        setAllFilters(materialInventoryCriteria);

        var copy = materialInventoryCriteria.copy();

        assertThat(materialInventoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInventoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialInventoryCriteria = new MaterialInventoryCriteria();

        assertThat(materialInventoryCriteria).hasToString("MaterialInventoryCriteria{}");
    }

    private static void setAllFilters(MaterialInventoryCriteria materialInventoryCriteria) {
        materialInventoryCriteria.id();
        materialInventoryCriteria.totalInstocked();
        materialInventoryCriteria.currentStock();
        materialInventoryCriteria.availableStock();
        materialInventoryCriteria.minStock();
        materialInventoryCriteria.maxStock();
        materialInventoryCriteria.reorderStock();
        materialInventoryCriteria.shelfLifeDay();
        materialInventoryCriteria.useLife();
        materialInventoryCriteria.code();
        materialInventoryCriteria.name();
        materialInventoryCriteria.criticalPart();
        materialInventoryCriteria.shortDescription();
        materialInventoryCriteria.longDescription();
        materialInventoryCriteria.hazardousMaterial();
        materialInventoryCriteria.instockRequirement();
        materialInventoryCriteria.totalOutstocked();
        materialInventoryCriteria.avgUnitPrice();
        materialInventoryCriteria.safetyStock();
        materialInventoryCriteria.onOrderQuantity();
        materialInventoryCriteria.toOrderQuantity();
        materialInventoryCriteria.ownerId();
        materialInventoryCriteria.abcIndicatorId();
        materialInventoryCriteria.unitOfMeasureId();
        materialInventoryCriteria.materialTypeId();
        materialInventoryCriteria.materialDisciplineId();
        materialInventoryCriteria.materialCategoryId();
        materialInventoryCriteria.instockTypeId();
        materialInventoryCriteria.unspscCodeId();
        materialInventoryCriteria.distinct();
    }

    private static Condition<MaterialInventoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTotalInstocked()) &&
                condition.apply(criteria.getCurrentStock()) &&
                condition.apply(criteria.getAvailableStock()) &&
                condition.apply(criteria.getMinStock()) &&
                condition.apply(criteria.getMaxStock()) &&
                condition.apply(criteria.getReorderStock()) &&
                condition.apply(criteria.getShelfLifeDay()) &&
                condition.apply(criteria.getUseLife()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getCriticalPart()) &&
                condition.apply(criteria.getShortDescription()) &&
                condition.apply(criteria.getLongDescription()) &&
                condition.apply(criteria.getHazardousMaterial()) &&
                condition.apply(criteria.getInstockRequirement()) &&
                condition.apply(criteria.getTotalOutstocked()) &&
                condition.apply(criteria.getAvgUnitPrice()) &&
                condition.apply(criteria.getSafetyStock()) &&
                condition.apply(criteria.getOnOrderQuantity()) &&
                condition.apply(criteria.getToOrderQuantity()) &&
                condition.apply(criteria.getOwnerId()) &&
                condition.apply(criteria.getAbcIndicatorId()) &&
                condition.apply(criteria.getUnitOfMeasureId()) &&
                condition.apply(criteria.getMaterialTypeId()) &&
                condition.apply(criteria.getMaterialDisciplineId()) &&
                condition.apply(criteria.getMaterialCategoryId()) &&
                condition.apply(criteria.getInstockTypeId()) &&
                condition.apply(criteria.getUnspscCodeId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MaterialInventoryCriteria> copyFiltersAre(
        MaterialInventoryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTotalInstocked(), copy.getTotalInstocked()) &&
                condition.apply(criteria.getCurrentStock(), copy.getCurrentStock()) &&
                condition.apply(criteria.getAvailableStock(), copy.getAvailableStock()) &&
                condition.apply(criteria.getMinStock(), copy.getMinStock()) &&
                condition.apply(criteria.getMaxStock(), copy.getMaxStock()) &&
                condition.apply(criteria.getReorderStock(), copy.getReorderStock()) &&
                condition.apply(criteria.getShelfLifeDay(), copy.getShelfLifeDay()) &&
                condition.apply(criteria.getUseLife(), copy.getUseLife()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getCriticalPart(), copy.getCriticalPart()) &&
                condition.apply(criteria.getShortDescription(), copy.getShortDescription()) &&
                condition.apply(criteria.getLongDescription(), copy.getLongDescription()) &&
                condition.apply(criteria.getHazardousMaterial(), copy.getHazardousMaterial()) &&
                condition.apply(criteria.getInstockRequirement(), copy.getInstockRequirement()) &&
                condition.apply(criteria.getTotalOutstocked(), copy.getTotalOutstocked()) &&
                condition.apply(criteria.getAvgUnitPrice(), copy.getAvgUnitPrice()) &&
                condition.apply(criteria.getSafetyStock(), copy.getSafetyStock()) &&
                condition.apply(criteria.getOnOrderQuantity(), copy.getOnOrderQuantity()) &&
                condition.apply(criteria.getToOrderQuantity(), copy.getToOrderQuantity()) &&
                condition.apply(criteria.getOwnerId(), copy.getOwnerId()) &&
                condition.apply(criteria.getAbcIndicatorId(), copy.getAbcIndicatorId()) &&
                condition.apply(criteria.getUnitOfMeasureId(), copy.getUnitOfMeasureId()) &&
                condition.apply(criteria.getMaterialTypeId(), copy.getMaterialTypeId()) &&
                condition.apply(criteria.getMaterialDisciplineId(), copy.getMaterialDisciplineId()) &&
                condition.apply(criteria.getMaterialCategoryId(), copy.getMaterialCategoryId()) &&
                condition.apply(criteria.getInstockTypeId(), copy.getInstockTypeId()) &&
                condition.apply(criteria.getUnspscCodeId(), copy.getUnspscCodeId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
