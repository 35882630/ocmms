package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountItemCriteriaTest {

    @Test
    void newMaterialInventoryCountItemCriteriaHasAllFiltersNullTest() {
        var materialInventoryCountItemCriteria = new MaterialInventoryCountItemCriteria();
        assertThat(materialInventoryCountItemCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialInventoryCountItemCriteriaFluentMethodsCreatesFiltersTest() {
        var materialInventoryCountItemCriteria = new MaterialInventoryCountItemCriteria();

        setAllFilters(materialInventoryCountItemCriteria);

        assertThat(materialInventoryCountItemCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialInventoryCountItemCriteriaCopyCreatesNullFilterTest() {
        var materialInventoryCountItemCriteria = new MaterialInventoryCountItemCriteria();
        var copy = materialInventoryCountItemCriteria.copy();

        assertThat(materialInventoryCountItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInventoryCountItemCriteria)
        );
    }

    @Test
    void materialInventoryCountItemCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialInventoryCountItemCriteria = new MaterialInventoryCountItemCriteria();
        setAllFilters(materialInventoryCountItemCriteria);

        var copy = materialInventoryCountItemCriteria.copy();

        assertThat(materialInventoryCountItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInventoryCountItemCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialInventoryCountItemCriteria = new MaterialInventoryCountItemCriteria();

        assertThat(materialInventoryCountItemCriteria).hasToString("MaterialInventoryCountItemCriteria{}");
    }

    private static void setAllFilters(MaterialInventoryCountItemCriteria materialInventoryCountItemCriteria) {
        materialInventoryCountItemCriteria.id();
        materialInventoryCountItemCriteria.lineNumber();
        materialInventoryCountItemCriteria.resultStatus();
        materialInventoryCountItemCriteria.inventoryMethod();
        materialInventoryCountItemCriteria.expectedDepartment();
        materialInventoryCountItemCriteria.actualDepartment();
        materialInventoryCountItemCriteria.expectedLocation();
        materialInventoryCountItemCriteria.actualLocation();
        materialInventoryCountItemCriteria.expectedRoom();
        materialInventoryCountItemCriteria.actualRoom();
        materialInventoryCountItemCriteria.expectedCustodian();
        materialInventoryCountItemCriteria.actualCustodian();
        materialInventoryCountItemCriteria.expectedMaterialStatus();
        materialInventoryCountItemCriteria.observedMaterialCode();
        materialInventoryCountItemCriteria.observedDescription();
        materialInventoryCountItemCriteria.observedSerialNumber();
        materialInventoryCountItemCriteria.observedCondition();
        materialInventoryCountItemCriteria.locationMatches();
        materialInventoryCountItemCriteria.custodianMatches();
        materialInventoryCountItemCriteria.conditionMatches();
        materialInventoryCountItemCriteria.tagVerified();
        materialInventoryCountItemCriteria.countedAt();
        materialInventoryCountItemCriteria.notes();
        materialInventoryCountItemCriteria.createdBy();
        materialInventoryCountItemCriteria.createdDate();
        materialInventoryCountItemCriteria.lastModifiedBy();
        materialInventoryCountItemCriteria.lastModifiedDate();
        materialInventoryCountItemCriteria.materialInventoryCountId();
        materialInventoryCountItemCriteria.materialInventoryId();
        materialInventoryCountItemCriteria.countedById();
        materialInventoryCountItemCriteria.confirmedById();
        materialInventoryCountItemCriteria.distinct();
    }

    private static Condition<MaterialInventoryCountItemCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getLineNumber()) &&
                condition.apply(criteria.getResultStatus()) &&
                condition.apply(criteria.getInventoryMethod()) &&
                condition.apply(criteria.getExpectedDepartment()) &&
                condition.apply(criteria.getActualDepartment()) &&
                condition.apply(criteria.getExpectedLocation()) &&
                condition.apply(criteria.getActualLocation()) &&
                condition.apply(criteria.getExpectedRoom()) &&
                condition.apply(criteria.getActualRoom()) &&
                condition.apply(criteria.getExpectedCustodian()) &&
                condition.apply(criteria.getActualCustodian()) &&
                condition.apply(criteria.getExpectedMaterialStatus()) &&
                condition.apply(criteria.getObservedMaterialCode()) &&
                condition.apply(criteria.getObservedDescription()) &&
                condition.apply(criteria.getObservedSerialNumber()) &&
                condition.apply(criteria.getObservedCondition()) &&
                condition.apply(criteria.getLocationMatches()) &&
                condition.apply(criteria.getCustodianMatches()) &&
                condition.apply(criteria.getConditionMatches()) &&
                condition.apply(criteria.getTagVerified()) &&
                condition.apply(criteria.getCountedAt()) &&
                condition.apply(criteria.getNotes()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMaterialInventoryCountId()) &&
                condition.apply(criteria.getMaterialInventoryId()) &&
                condition.apply(criteria.getCountedById()) &&
                condition.apply(criteria.getConfirmedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MaterialInventoryCountItemCriteria> copyFiltersAre(
        MaterialInventoryCountItemCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getLineNumber(), copy.getLineNumber()) &&
                condition.apply(criteria.getResultStatus(), copy.getResultStatus()) &&
                condition.apply(criteria.getInventoryMethod(), copy.getInventoryMethod()) &&
                condition.apply(criteria.getExpectedDepartment(), copy.getExpectedDepartment()) &&
                condition.apply(criteria.getActualDepartment(), copy.getActualDepartment()) &&
                condition.apply(criteria.getExpectedLocation(), copy.getExpectedLocation()) &&
                condition.apply(criteria.getActualLocation(), copy.getActualLocation()) &&
                condition.apply(criteria.getExpectedRoom(), copy.getExpectedRoom()) &&
                condition.apply(criteria.getActualRoom(), copy.getActualRoom()) &&
                condition.apply(criteria.getExpectedCustodian(), copy.getExpectedCustodian()) &&
                condition.apply(criteria.getActualCustodian(), copy.getActualCustodian()) &&
                condition.apply(criteria.getExpectedMaterialStatus(), copy.getExpectedMaterialStatus()) &&
                condition.apply(criteria.getObservedMaterialCode(), copy.getObservedMaterialCode()) &&
                condition.apply(criteria.getObservedDescription(), copy.getObservedDescription()) &&
                condition.apply(criteria.getObservedSerialNumber(), copy.getObservedSerialNumber()) &&
                condition.apply(criteria.getObservedCondition(), copy.getObservedCondition()) &&
                condition.apply(criteria.getLocationMatches(), copy.getLocationMatches()) &&
                condition.apply(criteria.getCustodianMatches(), copy.getCustodianMatches()) &&
                condition.apply(criteria.getConditionMatches(), copy.getConditionMatches()) &&
                condition.apply(criteria.getTagVerified(), copy.getTagVerified()) &&
                condition.apply(criteria.getCountedAt(), copy.getCountedAt()) &&
                condition.apply(criteria.getNotes(), copy.getNotes()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMaterialInventoryCountId(), copy.getMaterialInventoryCountId()) &&
                condition.apply(criteria.getMaterialInventoryId(), copy.getMaterialInventoryId()) &&
                condition.apply(criteria.getCountedById(), copy.getCountedById()) &&
                condition.apply(criteria.getConfirmedById(), copy.getConfirmedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
