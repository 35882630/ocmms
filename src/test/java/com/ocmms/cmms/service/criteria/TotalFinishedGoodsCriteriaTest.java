package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TotalFinishedGoodsCriteriaTest {

    @Test
    void newTotalFinishedGoodsCriteriaHasAllFiltersNullTest() {
        var totalFinishedGoodsCriteria = new TotalFinishedGoodsCriteria();
        assertThat(totalFinishedGoodsCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void totalFinishedGoodsCriteriaFluentMethodsCreatesFiltersTest() {
        var totalFinishedGoodsCriteria = new TotalFinishedGoodsCriteria();

        setAllFilters(totalFinishedGoodsCriteria);

        assertThat(totalFinishedGoodsCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void totalFinishedGoodsCriteriaCopyCreatesNullFilterTest() {
        var totalFinishedGoodsCriteria = new TotalFinishedGoodsCriteria();
        var copy = totalFinishedGoodsCriteria.copy();

        assertThat(totalFinishedGoodsCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(totalFinishedGoodsCriteria)
        );
    }

    @Test
    void totalFinishedGoodsCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var totalFinishedGoodsCriteria = new TotalFinishedGoodsCriteria();
        setAllFilters(totalFinishedGoodsCriteria);

        var copy = totalFinishedGoodsCriteria.copy();

        assertThat(totalFinishedGoodsCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(totalFinishedGoodsCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var totalFinishedGoodsCriteria = new TotalFinishedGoodsCriteria();

        assertThat(totalFinishedGoodsCriteria).hasToString("TotalFinishedGoodsCriteria{}");
    }

    private static void setAllFilters(TotalFinishedGoodsCriteria totalFinishedGoodsCriteria) {
        totalFinishedGoodsCriteria.id();
        totalFinishedGoodsCriteria.dataRecordTime();
        totalFinishedGoodsCriteria.resultValue();
        totalFinishedGoodsCriteria.memo();
        totalFinishedGoodsCriteria.createdBy();
        totalFinishedGoodsCriteria.createdDate();
        totalFinishedGoodsCriteria.lastModifiedBy();
        totalFinishedGoodsCriteria.lastModifiedDate();
        totalFinishedGoodsCriteria.uomId();
        totalFinishedGoodsCriteria.dashboardSubTopicId();
        totalFinishedGoodsCriteria.distinct();
    }

    private static Condition<TotalFinishedGoodsCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<TotalFinishedGoodsCriteria> copyFiltersAre(
        TotalFinishedGoodsCriteria copy,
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
