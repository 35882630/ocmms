package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class QualityRateCriteriaTest {

    @Test
    void newQualityRateCriteriaHasAllFiltersNullTest() {
        var qualityRateCriteria = new QualityRateCriteria();
        assertThat(qualityRateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void qualityRateCriteriaFluentMethodsCreatesFiltersTest() {
        var qualityRateCriteria = new QualityRateCriteria();

        setAllFilters(qualityRateCriteria);

        assertThat(qualityRateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void qualityRateCriteriaCopyCreatesNullFilterTest() {
        var qualityRateCriteria = new QualityRateCriteria();
        var copy = qualityRateCriteria.copy();

        assertThat(qualityRateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(qualityRateCriteria)
        );
    }

    @Test
    void qualityRateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var qualityRateCriteria = new QualityRateCriteria();
        setAllFilters(qualityRateCriteria);

        var copy = qualityRateCriteria.copy();

        assertThat(qualityRateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(qualityRateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var qualityRateCriteria = new QualityRateCriteria();

        assertThat(qualityRateCriteria).hasToString("QualityRateCriteria{}");
    }

    private static void setAllFilters(QualityRateCriteria qualityRateCriteria) {
        qualityRateCriteria.id();
        qualityRateCriteria.dataRecordTime();
        qualityRateCriteria.resultValue();
        qualityRateCriteria.memo();
        qualityRateCriteria.createdBy();
        qualityRateCriteria.createdDate();
        qualityRateCriteria.lastModifiedBy();
        qualityRateCriteria.lastModifiedDate();
        qualityRateCriteria.uomId();
        qualityRateCriteria.dashboardSubTopicId();
        qualityRateCriteria.distinct();
    }

    private static Condition<QualityRateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<QualityRateCriteria> copyFiltersAre(QualityRateCriteria copy, BiFunction<Object, Object, Boolean> condition) {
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
