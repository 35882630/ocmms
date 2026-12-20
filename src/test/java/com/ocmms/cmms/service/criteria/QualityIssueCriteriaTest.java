package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class QualityIssueCriteriaTest {

    @Test
    void newQualityIssueCriteriaHasAllFiltersNullTest() {
        var qualityIssueCriteria = new QualityIssueCriteria();
        assertThat(qualityIssueCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void qualityIssueCriteriaFluentMethodsCreatesFiltersTest() {
        var qualityIssueCriteria = new QualityIssueCriteria();

        setAllFilters(qualityIssueCriteria);

        assertThat(qualityIssueCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void qualityIssueCriteriaCopyCreatesNullFilterTest() {
        var qualityIssueCriteria = new QualityIssueCriteria();
        var copy = qualityIssueCriteria.copy();

        assertThat(qualityIssueCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(qualityIssueCriteria)
        );
    }

    @Test
    void qualityIssueCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var qualityIssueCriteria = new QualityIssueCriteria();
        setAllFilters(qualityIssueCriteria);

        var copy = qualityIssueCriteria.copy();

        assertThat(qualityIssueCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(qualityIssueCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var qualityIssueCriteria = new QualityIssueCriteria();

        assertThat(qualityIssueCriteria).hasToString("QualityIssueCriteria{}");
    }

    private static void setAllFilters(QualityIssueCriteria qualityIssueCriteria) {
        qualityIssueCriteria.id();
        qualityIssueCriteria.dataRecordTime();
        qualityIssueCriteria.resultValue();
        qualityIssueCriteria.memo();
        qualityIssueCriteria.createdBy();
        qualityIssueCriteria.createdDate();
        qualityIssueCriteria.lastModifiedBy();
        qualityIssueCriteria.lastModifiedDate();
        qualityIssueCriteria.uomId();
        qualityIssueCriteria.dashboardSubTopicId();
        qualityIssueCriteria.distinct();
    }

    private static Condition<QualityIssueCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<QualityIssueCriteria> copyFiltersAre(
        QualityIssueCriteria copy,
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
