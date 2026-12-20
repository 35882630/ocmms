package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OutputPerManHourCriteriaTest {

    @Test
    void newOutputPerManHourCriteriaHasAllFiltersNullTest() {
        var outputPerManHourCriteria = new OutputPerManHourCriteria();
        assertThat(outputPerManHourCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void outputPerManHourCriteriaFluentMethodsCreatesFiltersTest() {
        var outputPerManHourCriteria = new OutputPerManHourCriteria();

        setAllFilters(outputPerManHourCriteria);

        assertThat(outputPerManHourCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void outputPerManHourCriteriaCopyCreatesNullFilterTest() {
        var outputPerManHourCriteria = new OutputPerManHourCriteria();
        var copy = outputPerManHourCriteria.copy();

        assertThat(outputPerManHourCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(outputPerManHourCriteria)
        );
    }

    @Test
    void outputPerManHourCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var outputPerManHourCriteria = new OutputPerManHourCriteria();
        setAllFilters(outputPerManHourCriteria);

        var copy = outputPerManHourCriteria.copy();

        assertThat(outputPerManHourCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(outputPerManHourCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var outputPerManHourCriteria = new OutputPerManHourCriteria();

        assertThat(outputPerManHourCriteria).hasToString("OutputPerManHourCriteria{}");
    }

    private static void setAllFilters(OutputPerManHourCriteria outputPerManHourCriteria) {
        outputPerManHourCriteria.id();
        outputPerManHourCriteria.dataRecordTime();
        outputPerManHourCriteria.resultValue();
        outputPerManHourCriteria.memo();
        outputPerManHourCriteria.createdBy();
        outputPerManHourCriteria.createdDate();
        outputPerManHourCriteria.lastModifiedBy();
        outputPerManHourCriteria.lastModifiedDate();
        outputPerManHourCriteria.uomId();
        outputPerManHourCriteria.dashboardSubTopicId();
        outputPerManHourCriteria.distinct();
    }

    private static Condition<OutputPerManHourCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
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

    private static Condition<OutputPerManHourCriteria> copyFiltersAre(
        OutputPerManHourCriteria copy,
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
