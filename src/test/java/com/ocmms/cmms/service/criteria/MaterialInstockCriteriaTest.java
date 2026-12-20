package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialInstockCriteriaTest {

    @Test
    void newMaterialInstockCriteriaHasAllFiltersNullTest() {
        var materialInstockCriteria = new MaterialInstockCriteria();
        assertThat(materialInstockCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialInstockCriteriaFluentMethodsCreatesFiltersTest() {
        var materialInstockCriteria = new MaterialInstockCriteria();

        setAllFilters(materialInstockCriteria);

        assertThat(materialInstockCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialInstockCriteriaCopyCreatesNullFilterTest() {
        var materialInstockCriteria = new MaterialInstockCriteria();
        var copy = materialInstockCriteria.copy();

        assertThat(materialInstockCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInstockCriteria)
        );
    }

    @Test
    void materialInstockCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialInstockCriteria = new MaterialInstockCriteria();
        setAllFilters(materialInstockCriteria);

        var copy = materialInstockCriteria.copy();

        assertThat(materialInstockCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInstockCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialInstockCriteria = new MaterialInstockCriteria();

        assertThat(materialInstockCriteria).hasToString("MaterialInstockCriteria{}");
    }

    private static void setAllFilters(MaterialInstockCriteria materialInstockCriteria) {
        materialInstockCriteria.id();
        materialInstockCriteria.expirationDate();
        materialInstockCriteria.instockDate();
        materialInstockCriteria.quantity();
        materialInstockCriteria.unitPrice();
        materialInstockCriteria.createdBy();
        materialInstockCriteria.createdDate();
        materialInstockCriteria.lastModifiedBy();
        materialInstockCriteria.lastModifiedDate();
        materialInstockCriteria.receiverId();
        materialInstockCriteria.procurementInformationId();
        materialInstockCriteria.materialInventoryId();
        materialInstockCriteria.stockLocationId();
        materialInstockCriteria.distinct();
    }

    private static Condition<MaterialInstockCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getExpirationDate()) &&
                condition.apply(criteria.getInstockDate()) &&
                condition.apply(criteria.getQuantity()) &&
                condition.apply(criteria.getUnitPrice()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getReceiverId()) &&
                condition.apply(criteria.getProcurementInformationId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getStockLocationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MaterialInstockCriteria> copyFiltersAre(
        MaterialInstockCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getExpirationDate(), copy.getExpirationDate()) &&
                condition.apply(criteria.getInstockDate(), copy.getInstockDate()) &&
                condition.apply(criteria.getQuantity(), copy.getQuantity()) &&
                condition.apply(criteria.getUnitPrice(), copy.getUnitPrice()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getReceiverId(), copy.getReceiverId()) &&
                condition.apply(criteria.getProcurementInformationId(), copy.getProcurementInformationId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getStockLocationId(), copy.getStockLocationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
