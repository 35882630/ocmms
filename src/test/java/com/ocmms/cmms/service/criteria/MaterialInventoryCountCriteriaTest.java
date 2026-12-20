package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MaterialInventoryCountCriteriaTest {

    @Test
    void newMaterialInventoryCountCriteriaHasAllFiltersNullTest() {
        var materialInventoryCountCriteria = new MaterialInventoryCountCriteria();
        assertThat(materialInventoryCountCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void materialInventoryCountCriteriaFluentMethodsCreatesFiltersTest() {
        var materialInventoryCountCriteria = new MaterialInventoryCountCriteria();

        setAllFilters(materialInventoryCountCriteria);

        assertThat(materialInventoryCountCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void materialInventoryCountCriteriaCopyCreatesNullFilterTest() {
        var materialInventoryCountCriteria = new MaterialInventoryCountCriteria();
        var copy = materialInventoryCountCriteria.copy();

        assertThat(materialInventoryCountCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInventoryCountCriteria)
        );
    }

    @Test
    void materialInventoryCountCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var materialInventoryCountCriteria = new MaterialInventoryCountCriteria();
        setAllFilters(materialInventoryCountCriteria);

        var copy = materialInventoryCountCriteria.copy();

        assertThat(materialInventoryCountCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(materialInventoryCountCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var materialInventoryCountCriteria = new MaterialInventoryCountCriteria();

        assertThat(materialInventoryCountCriteria).hasToString("MaterialInventoryCountCriteria{}");
    }

    private static void setAllFilters(MaterialInventoryCountCriteria materialInventoryCountCriteria) {
        materialInventoryCountCriteria.id();
        materialInventoryCountCriteria.inventoryCode();
        materialInventoryCountCriteria.name();
        materialInventoryCountCriteria.inventoryType();
        materialInventoryCountCriteria.status();
        materialInventoryCountCriteria.scopeDescription();
        materialInventoryCountCriteria.inventoryDate();
        materialInventoryCountCriteria.plannedStart();
        materialInventoryCountCriteria.plannedFinish();
        materialInventoryCountCriteria.startedAt();
        materialInventoryCountCriteria.submittedAt();
        materialInventoryCountCriteria.approvedAt();
        materialInventoryCountCriteria.closedAt();
        materialInventoryCountCriteria.memo();
        materialInventoryCountCriteria.createdBy();
        materialInventoryCountCriteria.createdDate();
        materialInventoryCountCriteria.lastModifiedBy();
        materialInventoryCountCriteria.lastModifiedDate();
        materialInventoryCountCriteria.coordinatorId();
        materialInventoryCountCriteria.approvedById();
        materialInventoryCountCriteria.distinct();
    }

    private static Condition<MaterialInventoryCountCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getInventoryCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getInventoryType()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getScopeDescription()) &&
                condition.apply(criteria.getInventoryDate()) &&
                condition.apply(criteria.getPlannedStart()) &&
                condition.apply(criteria.getPlannedFinish()) &&
                condition.apply(criteria.getStartedAt()) &&
                condition.apply(criteria.getSubmittedAt()) &&
                condition.apply(criteria.getApprovedAt()) &&
                condition.apply(criteria.getClosedAt()) &&
                condition.apply(criteria.getMemo()) &&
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

    private static Condition<MaterialInventoryCountCriteria> copyFiltersAre(
        MaterialInventoryCountCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getInventoryCode(), copy.getInventoryCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getInventoryType(), copy.getInventoryType()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getScopeDescription(), copy.getScopeDescription()) &&
                condition.apply(criteria.getInventoryDate(), copy.getInventoryDate()) &&
                condition.apply(criteria.getPlannedStart(), copy.getPlannedStart()) &&
                condition.apply(criteria.getPlannedFinish(), copy.getPlannedFinish()) &&
                condition.apply(criteria.getStartedAt(), copy.getStartedAt()) &&
                condition.apply(criteria.getSubmittedAt(), copy.getSubmittedAt()) &&
                condition.apply(criteria.getApprovedAt(), copy.getApprovedAt()) &&
                condition.apply(criteria.getClosedAt(), copy.getClosedAt()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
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
