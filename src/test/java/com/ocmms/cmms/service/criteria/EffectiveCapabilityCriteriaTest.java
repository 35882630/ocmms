package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EffectiveCapabilityCriteriaTest {

    @Test
    void newEffectiveCapabilityCriteriaHasAllFiltersNullTest() {
        var effectiveCapabilityCriteria = new EffectiveCapabilityCriteria();
        assertThat(effectiveCapabilityCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void effectiveCapabilityCriteriaFluentMethodsCreatesFiltersTest() {
        var effectiveCapabilityCriteria = new EffectiveCapabilityCriteria();

        setAllFilters(effectiveCapabilityCriteria);

        assertThat(effectiveCapabilityCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void effectiveCapabilityCriteriaCopyCreatesNullFilterTest() {
        var effectiveCapabilityCriteria = new EffectiveCapabilityCriteria();
        var copy = effectiveCapabilityCriteria.copy();

        assertThat(effectiveCapabilityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(effectiveCapabilityCriteria)
        );
    }

    @Test
    void effectiveCapabilityCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var effectiveCapabilityCriteria = new EffectiveCapabilityCriteria();
        setAllFilters(effectiveCapabilityCriteria);

        var copy = effectiveCapabilityCriteria.copy();

        assertThat(effectiveCapabilityCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(effectiveCapabilityCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var effectiveCapabilityCriteria = new EffectiveCapabilityCriteria();

        assertThat(effectiveCapabilityCriteria).hasToString("EffectiveCapabilityCriteria{}");
    }

    private static void setAllFilters(EffectiveCapabilityCriteria effectiveCapabilityCriteria) {
        effectiveCapabilityCriteria.id();
        effectiveCapabilityCriteria.dataRecordTime();
        effectiveCapabilityCriteria.resultValue();
        effectiveCapabilityCriteria.memo();
        effectiveCapabilityCriteria.createdBy();
        effectiveCapabilityCriteria.createdDate();
        effectiveCapabilityCriteria.lastModifiedBy();
        effectiveCapabilityCriteria.lastModifiedDate();
        effectiveCapabilityCriteria.uomId();
        effectiveCapabilityCriteria.dashboardSubTopicId();
        effectiveCapabilityCriteria.distinct();
    }

    private static Condition<EffectiveCapabilityCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<EffectiveCapabilityCriteria> copyFiltersAre(
        EffectiveCapabilityCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDataRecordTime(), copy.getDataRecordTime()) &&
                condition.apply(criteria.getResultValue(), copy.getResultValue()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getUomId(), copy.getUomId()) &&
                condition.apply(criteria.getDashboardSubTopicId(), copy.getDashboardSubTopicId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
