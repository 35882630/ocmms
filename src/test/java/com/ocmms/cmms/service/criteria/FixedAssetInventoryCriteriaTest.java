package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FixedAssetInventoryCriteriaTest {

    @Test
    void newFixedAssetInventoryCriteriaHasAllFiltersNullTest() {
        var fixedAssetInventoryCriteria = new FixedAssetInventoryCriteria();
        assertThat(fixedAssetInventoryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void fixedAssetInventoryCriteriaFluentMethodsCreatesFiltersTest() {
        var fixedAssetInventoryCriteria = new FixedAssetInventoryCriteria();

        setAllFilters(fixedAssetInventoryCriteria);

        assertThat(fixedAssetInventoryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void fixedAssetInventoryCriteriaCopyCreatesNullFilterTest() {
        var fixedAssetInventoryCriteria = new FixedAssetInventoryCriteria();
        var copy = fixedAssetInventoryCriteria.copy();

        assertThat(fixedAssetInventoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(fixedAssetInventoryCriteria)
        );
    }

    @Test
    void fixedAssetInventoryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var fixedAssetInventoryCriteria = new FixedAssetInventoryCriteria();
        setAllFilters(fixedAssetInventoryCriteria);

        var copy = fixedAssetInventoryCriteria.copy();

        assertThat(fixedAssetInventoryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(fixedAssetInventoryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var fixedAssetInventoryCriteria = new FixedAssetInventoryCriteria();

        assertThat(fixedAssetInventoryCriteria).hasToString("FixedAssetInventoryCriteria{}");
    }

    private static void setAllFilters(FixedAssetInventoryCriteria fixedAssetInventoryCriteria) {
        fixedAssetInventoryCriteria.id();
        fixedAssetInventoryCriteria.inventoryCode();
        fixedAssetInventoryCriteria.name();
        fixedAssetInventoryCriteria.inventoryType();
        fixedAssetInventoryCriteria.status();
        fixedAssetInventoryCriteria.inventoryDate();
        fixedAssetInventoryCriteria.plannedStart();
        fixedAssetInventoryCriteria.plannedFinish();
        fixedAssetInventoryCriteria.startedAt();
        fixedAssetInventoryCriteria.submittedAt();
        fixedAssetInventoryCriteria.approvedAt();
        fixedAssetInventoryCriteria.closedAt();
        fixedAssetInventoryCriteria.includeDisposedAssets();
        fixedAssetInventoryCriteria.createdBy();
        fixedAssetInventoryCriteria.createdDate();
        fixedAssetInventoryCriteria.lastModifiedBy();
        fixedAssetInventoryCriteria.lastModifiedDate();
        fixedAssetInventoryCriteria.coordinatorId();
        fixedAssetInventoryCriteria.approvedById();
        fixedAssetInventoryCriteria.distinct();
    }

    private static Condition<FixedAssetInventoryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getInventoryCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getInventoryType()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getInventoryDate()) &&
                condition.apply(criteria.getPlannedStart()) &&
                condition.apply(criteria.getPlannedFinish()) &&
                condition.apply(criteria.getStartedAt()) &&
                condition.apply(criteria.getSubmittedAt()) &&
                condition.apply(criteria.getApprovedAt()) &&
                condition.apply(criteria.getClosedAt()) &&
                condition.apply(criteria.getIncludeDisposedAssets()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getCoordinatorId()) &&
                condition.apply(criteria.getApprovedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FixedAssetInventoryCriteria> copyFiltersAre(
        FixedAssetInventoryCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getInventoryCode(), copy.getInventoryCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getInventoryType(), copy.getInventoryType()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getInventoryDate(), copy.getInventoryDate()) &&
                condition.apply(criteria.getPlannedStart(), copy.getPlannedStart()) &&
                condition.apply(criteria.getPlannedFinish(), copy.getPlannedFinish()) &&
                condition.apply(criteria.getStartedAt(), copy.getStartedAt()) &&
                condition.apply(criteria.getSubmittedAt(), copy.getSubmittedAt()) &&
                condition.apply(criteria.getApprovedAt(), copy.getApprovedAt()) &&
                condition.apply(criteria.getClosedAt(), copy.getClosedAt()) &&
                condition.apply(criteria.getIncludeDisposedAssets(), copy.getIncludeDisposedAssets()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getCoordinatorId(), copy.getCoordinatorId()) &&
                condition.apply(criteria.getApprovedById(), copy.getApprovedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
