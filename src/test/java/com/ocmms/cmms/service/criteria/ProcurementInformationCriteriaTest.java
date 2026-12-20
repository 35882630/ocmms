package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProcurementInformationCriteriaTest {

    @Test
    void newProcurementInformationCriteriaHasAllFiltersNullTest() {
        var procurementInformationCriteria = new ProcurementInformationCriteria();
        assertThat(procurementInformationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void procurementInformationCriteriaFluentMethodsCreatesFiltersTest() {
        var procurementInformationCriteria = new ProcurementInformationCriteria();

        setAllFilters(procurementInformationCriteria);

        assertThat(procurementInformationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void procurementInformationCriteriaCopyCreatesNullFilterTest() {
        var procurementInformationCriteria = new ProcurementInformationCriteria();
        var copy = procurementInformationCriteria.copy();

        assertThat(procurementInformationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(procurementInformationCriteria)
        );
    }

    @Test
    void procurementInformationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var procurementInformationCriteria = new ProcurementInformationCriteria();
        setAllFilters(procurementInformationCriteria);

        var copy = procurementInformationCriteria.copy();

        assertThat(procurementInformationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(procurementInformationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var procurementInformationCriteria = new ProcurementInformationCriteria();

        assertThat(procurementInformationCriteria).hasToString("ProcurementInformationCriteria{}");
    }

    private static void setAllFilters(ProcurementInformationCriteria procurementInformationCriteria) {
        procurementInformationCriteria.id();
        procurementInformationCriteria.requisitionDate();
        procurementInformationCriteria.requisition();
        procurementInformationCriteria.purchaseOrderDate();
        procurementInformationCriteria.purchaseOrder();
        procurementInformationCriteria.quantity();
        procurementInformationCriteria.instocked();
        procurementInformationCriteria.unitPrice();
        procurementInformationCriteria.memo();
        procurementInformationCriteria.createdBy();
        procurementInformationCriteria.createdDate();
        procurementInformationCriteria.lastModifiedBy();
        procurementInformationCriteria.lastModifiedDate();
        procurementInformationCriteria.requesterId();
        procurementInformationCriteria.materialInventoryId();
        procurementInformationCriteria.currencyId();
        procurementInformationCriteria.purchaseRequestPriorityId();
        procurementInformationCriteria.purchaseRequestCategoryId();
        procurementInformationCriteria.supplierId();
        procurementInformationCriteria.materialInstockId();
        procurementInformationCriteria.distinct();
    }

    private static Condition<ProcurementInformationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRequisitionDate()) &&
                condition.apply(criteria.getRequisition()) &&
                condition.apply(criteria.getPurchaseOrderDate()) &&
                condition.apply(criteria.getPurchaseOrder()) &&
                condition.apply(criteria.getQuantity()) &&
                condition.apply(criteria.getInstocked()) &&
                condition.apply(criteria.getUnitPrice()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getRequesterId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getCurrencyId()) &&
                condition.apply(criteria.getPurchaseRequestPriorityId()) &&
                condition.apply(criteria.getPurchaseRequestCategoryId()) &&
                condition.apply(criteria.getSupplierId()) &&
                condition.apply(criteria.getMaterialInstockId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProcurementInformationCriteria> copyFiltersAre(
        ProcurementInformationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRequisitionDate(), copy.getRequisitionDate()) &&
                condition.apply(criteria.getRequisition(), copy.getRequisition()) &&
                condition.apply(criteria.getPurchaseOrderDate(), copy.getPurchaseOrderDate()) &&
                condition.apply(criteria.getPurchaseOrder(), copy.getPurchaseOrder()) &&
                condition.apply(criteria.getQuantity(), copy.getQuantity()) &&
                condition.apply(criteria.getInstocked(), copy.getInstocked()) &&
                condition.apply(criteria.getUnitPrice(), copy.getUnitPrice()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getRequesterId(), copy.getRequesterId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getCurrencyId(), copy.getCurrencyId()) &&
                condition.apply(criteria.getPurchaseRequestPriorityId(), copy.getPurchaseRequestPriorityId()) &&
                condition.apply(criteria.getPurchaseRequestCategoryId(), copy.getPurchaseRequestCategoryId()) &&
                condition.apply(criteria.getSupplierId(), copy.getSupplierId()) &&
                condition.apply(criteria.getMaterialInstockId(), copy.getMaterialInstockId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
