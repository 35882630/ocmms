package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialOutstockCriteriaTest {

    @Test
    void newMaterialOutstockCriteriaHasAllFiltersNullTest() {
        var materialOutstockCriteria = new MaterialOutstockCriteria();
        assertThat(materialOutstockCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialOutstockCriteriaFluentMethodsCreatesFiltersTest() {
        var materialOutstockCriteria = new MaterialOutstockCriteria();

        setAllFilters(materialOutstockCriteria);

        assertThat(materialOutstockCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialOutstockCriteriaCopyCreatesNullFilterTest() {
        var materialOutstockCriteria = new MaterialOutstockCriteria();
        var copy = materialOutstockCriteria.copy();

        assertThat(materialOutstockCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialOutstockCriteria)
        );
    }

    @Test
    void materialOutstockCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialOutstockCriteria = new MaterialOutstockCriteria();
        setAllFilters(materialOutstockCriteria);

        var copy = materialOutstockCriteria.copy();

        assertThat(materialOutstockCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialOutstockCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialOutstockCriteria = new MaterialOutstockCriteria();

        assertThat(materialOutstockCriteria).hasToString("MaterialOutstockCriteria{}");
    }

    private static void setAllFilters(MaterialOutstockCriteria materialOutstockCriteria) {
        materialOutstockCriteria.id();
        materialOutstockCriteria.outstockDate();
        materialOutstockCriteria.quantity();
        materialOutstockCriteria.memo();
        materialOutstockCriteria.createdBy();
        materialOutstockCriteria.createdDate();
        materialOutstockCriteria.lastModifiedBy();
        materialOutstockCriteria.lastModifiedDate();
        materialOutstockCriteria.receiverId();
        materialOutstockCriteria.keeperId();
        materialOutstockCriteria.workTaskId();
        materialOutstockCriteria.materialInstockId();
        materialOutstockCriteria.materialInventoryId();
        materialOutstockCriteria.procurementInformationId();
        materialOutstockCriteria.distinct();
    }

    private static Condition<MaterialOutstockCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getOutstockDate()) &&
                condition.apply(criteria.getQuantity()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getReceiverId()) &&
                condition.apply(criteria.getKeeperId()) &&
                condition.apply(criteria.getWorkTaskId()) &&
                condition.apply(criteria.getMaterialInstockId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getProcurementInformationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MaterialOutstockCriteria> copyFiltersAre(
        MaterialOutstockCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getOutstockDate(), copy.getOutstockDate()) &&
                condition.apply(criteria.getQuantity(), copy.getQuantity()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getReceiverId(), copy.getReceiverId()) &&
                condition.apply(criteria.getKeeperId(), copy.getKeeperId()) &&
                condition.apply(criteria.getWorkTaskId(), copy.getWorkTaskId()) &&
                condition.apply(criteria.getMaterialInstockId(), copy.getMaterialInstockId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getProcurementInformationId(), copy.getProcurementInformationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
