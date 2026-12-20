package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryItemCriteriaTest {

    @Test
    void newFixedAssetInventoryItemCriteriaHasAllFiltersNullTest() {
        var fixedAssetInventoryItemCriteria = new FixedAssetInventoryItemCriteria();
        assertThat(fixedAssetInventoryItemCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void fixedAssetInventoryItemCriteriaFluentMethodsCreatesFiltersTest() {
        var fixedAssetInventoryItemCriteria = new FixedAssetInventoryItemCriteria();

        setAllFilters(fixedAssetInventoryItemCriteria);

        assertThat(fixedAssetInventoryItemCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void fixedAssetInventoryItemCriteriaCopyCreatesNullFilterTest() {
        var fixedAssetInventoryItemCriteria = new FixedAssetInventoryItemCriteria();
        var copy = fixedAssetInventoryItemCriteria.copy();

        assertThat(fixedAssetInventoryItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(fixedAssetInventoryItemCriteria)
        );
    }

    @Test
    void fixedAssetInventoryItemCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var fixedAssetInventoryItemCriteria = new FixedAssetInventoryItemCriteria();
        setAllFilters(fixedAssetInventoryItemCriteria);

        var copy = fixedAssetInventoryItemCriteria.copy();

        assertThat(fixedAssetInventoryItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(fixedAssetInventoryItemCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var fixedAssetInventoryItemCriteria = new FixedAssetInventoryItemCriteria();

        assertThat(fixedAssetInventoryItemCriteria).hasToString("FixedAssetInventoryItemCriteria{}");
    }

    private static void setAllFilters(FixedAssetInventoryItemCriteria fixedAssetInventoryItemCriteria) {
        fixedAssetInventoryItemCriteria.id();
        fixedAssetInventoryItemCriteria.lineNumber();
        fixedAssetInventoryItemCriteria.resultStatus();
        fixedAssetInventoryItemCriteria.inventoryMethod();
        fixedAssetInventoryItemCriteria.expectedDepartment();
        fixedAssetInventoryItemCriteria.actualDepartment();
        fixedAssetInventoryItemCriteria.expectedLocation();
        fixedAssetInventoryItemCriteria.actualLocation();
        fixedAssetInventoryItemCriteria.expectedRoom();
        fixedAssetInventoryItemCriteria.actualRoom();
        fixedAssetInventoryItemCriteria.expectedCustodian();
        fixedAssetInventoryItemCriteria.actualCustodian();
        fixedAssetInventoryItemCriteria.expectedAssetStatus();
        fixedAssetInventoryItemCriteria.observedAssetCode();
        fixedAssetInventoryItemCriteria.observedDescription();
        fixedAssetInventoryItemCriteria.observedSerialNumber();
        fixedAssetInventoryItemCriteria.observedCondition();
        fixedAssetInventoryItemCriteria.locationMatches();
        fixedAssetInventoryItemCriteria.custodianMatches();
        fixedAssetInventoryItemCriteria.conditionMatches();
        fixedAssetInventoryItemCriteria.tagVerified();
        fixedAssetInventoryItemCriteria.countedAt();
        fixedAssetInventoryItemCriteria.createdBy();
        fixedAssetInventoryItemCriteria.createdDate();
        fixedAssetInventoryItemCriteria.lastModifiedBy();
        fixedAssetInventoryItemCriteria.lastModifiedDate();
        fixedAssetInventoryItemCriteria.inventoryId();
        fixedAssetInventoryItemCriteria.fixedAssetId();
        fixedAssetInventoryItemCriteria.countedById();
        fixedAssetInventoryItemCriteria.rfidTagId();
        fixedAssetInventoryItemCriteria.distinct();
    }

    private static Condition<FixedAssetInventoryItemCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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
                condition.apply(criteria.getExpectedAssetStatus()) &&
                condition.apply(criteria.getObservedAssetCode()) &&
                condition.apply(criteria.getObservedDescription()) &&
                condition.apply(criteria.getObservedSerialNumber()) &&
                condition.apply(criteria.getObservedCondition()) &&
                condition.apply(criteria.getLocationMatches()) &&
                condition.apply(criteria.getCustodianMatches()) &&
                condition.apply(criteria.getConditionMatches()) &&
                condition.apply(criteria.getTagVerified()) &&
                condition.apply(criteria.getCountedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getInventoryId()) &&
                condition.apply(criteria.getFixedAssetId()) &&
                condition.apply(criteria.getCountedById()) &&
                condition.apply(criteria.getRfidTagId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FixedAssetInventoryItemCriteria> copyFiltersAre(
        FixedAssetInventoryItemCriteria copy,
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
                condition.apply(criteria.getExpectedAssetStatus(), copy.getExpectedAssetStatus()) &&
                condition.apply(criteria.getObservedAssetCode(), copy.getObservedAssetCode()) &&
                condition.apply(criteria.getObservedDescription(), copy.getObservedDescription()) &&
                condition.apply(criteria.getObservedSerialNumber(), copy.getObservedSerialNumber()) &&
                condition.apply(criteria.getObservedCondition(), copy.getObservedCondition()) &&
                condition.apply(criteria.getLocationMatches(), copy.getLocationMatches()) &&
                condition.apply(criteria.getCustodianMatches(), copy.getCustodianMatches()) &&
                condition.apply(criteria.getConditionMatches(), copy.getConditionMatches()) &&
                condition.apply(criteria.getTagVerified(), copy.getTagVerified()) &&
                condition.apply(criteria.getCountedAt(), copy.getCountedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getInventoryId(), copy.getInventoryId()) &&
                condition.apply(criteria.getFixedAssetId(), copy.getFixedAssetId()) &&
                condition.apply(criteria.getCountedById(), copy.getCountedById()) &&
                condition.apply(criteria.getRfidTagId(), copy.getRfidTagId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
