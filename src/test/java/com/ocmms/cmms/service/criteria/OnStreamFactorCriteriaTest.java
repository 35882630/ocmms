package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OnStreamFactorCriteriaTest {

    @Test
    void newOnStreamFactorCriteriaHasAllFiltersNullTest() {
        var onStreamFactorCriteria = new OnStreamFactorCriteria();
        assertThat(onStreamFactorCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void onStreamFactorCriteriaFluentMethodsCreatesFiltersTest() {
        var onStreamFactorCriteria = new OnStreamFactorCriteria();

        setAllFilters(onStreamFactorCriteria);

        assertThat(onStreamFactorCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void onStreamFactorCriteriaCopyCreatesNullFilterTest() {
        var onStreamFactorCriteria = new OnStreamFactorCriteria();
        var copy = onStreamFactorCriteria.copy();

        assertThat(onStreamFactorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(onStreamFactorCriteria)
        );
    }

    @Test
    void onStreamFactorCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var onStreamFactorCriteria = new OnStreamFactorCriteria();
        setAllFilters(onStreamFactorCriteria);

        var copy = onStreamFactorCriteria.copy();

        assertThat(onStreamFactorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(onStreamFactorCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var onStreamFactorCriteria = new OnStreamFactorCriteria();

        assertThat(onStreamFactorCriteria).hasToString("OnStreamFactorCriteria{}");
    }

    private static void setAllFilters(OnStreamFactorCriteria onStreamFactorCriteria) {
        onStreamFactorCriteria.id();
        onStreamFactorCriteria.dataRecordTime();
        onStreamFactorCriteria.resultValue();
        onStreamFactorCriteria.memo();
        onStreamFactorCriteria.createdBy();
        onStreamFactorCriteria.createdDate();
        onStreamFactorCriteria.lastModifiedBy();
        onStreamFactorCriteria.lastModifiedDate();
        onStreamFactorCriteria.uomId();
        onStreamFactorCriteria.dashboardSubTopicId();
        onStreamFactorCriteria.distinct();
    }

    private static Condition<OnStreamFactorCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<OnStreamFactorCriteria> copyFiltersAre(
        OnStreamFactorCriteria copy,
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
