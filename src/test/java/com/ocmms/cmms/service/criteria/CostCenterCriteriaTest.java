package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CostCenterCriteriaTest {

    @Test
    void newCostCenterCriteriaHasAllFiltersNullTest() {
        var costCenterCriteria = new CostCenterCriteria();
        assertThat(costCenterCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void costCenterCriteriaFluentMethodsCreatesFiltersTest() {
        var costCenterCriteria = new CostCenterCriteria();

        setAllFilters(costCenterCriteria);

        assertThat(costCenterCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void costCenterCriteriaCopyCreatesNullFilterTest() {
        var costCenterCriteria = new CostCenterCriteria();
        var copy = costCenterCriteria.copy();

        assertThat(costCenterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(costCenterCriteria)
        );
    }

    @Test
    void costCenterCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var costCenterCriteria = new CostCenterCriteria();
        setAllFilters(costCenterCriteria);

        var copy = costCenterCriteria.copy();

        assertThat(costCenterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(costCenterCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var costCenterCriteria = new CostCenterCriteria();

        assertThat(costCenterCriteria).hasToString("CostCenterCriteria{}");
    }

    private static void setAllFilters(CostCenterCriteria costCenterCriteria) {
        costCenterCriteria.id();
        costCenterCriteria.code();
        costCenterCriteria.description();
        costCenterCriteria.createdBy();
        costCenterCriteria.createdDate();
        costCenterCriteria.lastModifiedBy();
        costCenterCriteria.lastModifiedDate();
        costCenterCriteria.organizationId();
        costCenterCriteria.distinct();
    }

    private static Condition<CostCenterCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CostCenterCriteria> copyFiltersAre(CostCenterCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
