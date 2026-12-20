package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class EhssRateCriteriaTest {

    @Test
    void newEhssRateCriteriaHasAllFiltersNullTest() {
        var ehssRateCriteria = new EhssRateCriteria();
        assertThat(ehssRateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void ehssRateCriteriaFluentMethodsCreatesFiltersTest() {
        var ehssRateCriteria = new EhssRateCriteria();

        setAllFilters(ehssRateCriteria);

        assertThat(ehssRateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void ehssRateCriteriaCopyCreatesNullFilterTest() {
        var ehssRateCriteria = new EhssRateCriteria();
        var copy = ehssRateCriteria.copy();

        assertThat(ehssRateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(ehssRateCriteria)
        );
    }

    @Test
    void ehssRateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var ehssRateCriteria = new EhssRateCriteria();
        setAllFilters(ehssRateCriteria);

        var copy = ehssRateCriteria.copy();

        assertThat(ehssRateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(ehssRateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var ehssRateCriteria = new EhssRateCriteria();

        assertThat(ehssRateCriteria).hasToString("EhssRateCriteria{}");
    }

    private static void setAllFilters(EhssRateCriteria ehssRateCriteria) {
        ehssRateCriteria.id();
        ehssRateCriteria.dataRecordTime();
        ehssRateCriteria.resultValue();
        ehssRateCriteria.memo();
        ehssRateCriteria.createdBy();
        ehssRateCriteria.createdDate();
        ehssRateCriteria.lastModifiedBy();
        ehssRateCriteria.lastModifiedDate();
        ehssRateCriteria.uomId();
        ehssRateCriteria.dashboardSubTopicId();
        ehssRateCriteria.distinct();
    }

    private static Condition<EhssRateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<EhssRateCriteria> copyFiltersAre(EhssRateCriteria copy, BiFunction<Object, Object, Boolean> condition) {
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
