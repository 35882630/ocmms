package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EhssCriticalTypeCriteriaTest {

    @Test
    void newEhssCriticalTypeCriteriaHasAllFiltersNullTest() {
        var ehssCriticalTypeCriteria = new EhssCriticalTypeCriteria();
        assertThat(ehssCriticalTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void ehssCriticalTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var ehssCriticalTypeCriteria = new EhssCriticalTypeCriteria();

        setAllFilters(ehssCriticalTypeCriteria);

        assertThat(ehssCriticalTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void ehssCriticalTypeCriteriaCopyCreatesNullFilterTest() {
        var ehssCriticalTypeCriteria = new EhssCriticalTypeCriteria();
        var copy = ehssCriticalTypeCriteria.copy();

        assertThat(ehssCriticalTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(ehssCriticalTypeCriteria)
        );
    }

    @Test
    void ehssCriticalTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var ehssCriticalTypeCriteria = new EhssCriticalTypeCriteria();
        setAllFilters(ehssCriticalTypeCriteria);

        var copy = ehssCriticalTypeCriteria.copy();

        assertThat(ehssCriticalTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(ehssCriticalTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var ehssCriticalTypeCriteria = new EhssCriticalTypeCriteria();

        assertThat(ehssCriticalTypeCriteria).hasToString("EhssCriticalTypeCriteria{}");
    }

    private static void setAllFilters(EhssCriticalTypeCriteria ehssCriticalTypeCriteria) {
        ehssCriticalTypeCriteria.id();
        ehssCriticalTypeCriteria.code();
        ehssCriticalTypeCriteria.root();
        ehssCriticalTypeCriteria.description();
        ehssCriticalTypeCriteria.riskMatrix();
        ehssCriticalTypeCriteria.memo();
        ehssCriticalTypeCriteria.createdBy();
        ehssCriticalTypeCriteria.createdDate();
        ehssCriticalTypeCriteria.lastModifiedBy();
        ehssCriticalTypeCriteria.lastModifiedDate();
        ehssCriticalTypeCriteria.parentCriticalTypeId();
        ehssCriticalTypeCriteria.distinct();
    }

    private static Condition<EhssCriticalTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getRoot()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getRiskMatrix()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getParentCriticalTypeId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EhssCriticalTypeCriteria> copyFiltersAre(
        EhssCriticalTypeCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getRoot(), copy.getRoot()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getRiskMatrix(), copy.getRiskMatrix()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getParentCriticalTypeId(), copy.getParentCriticalTypeId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
