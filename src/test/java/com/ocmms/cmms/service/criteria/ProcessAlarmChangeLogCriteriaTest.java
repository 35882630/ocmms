package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProcessAlarmChangeLogCriteriaTest {

    @Test
    void newProcessAlarmChangeLogCriteriaHasAllFiltersNullTest() {
        var processAlarmChangeLogCriteria = new ProcessAlarmChangeLogCriteria();
        assertThat(processAlarmChangeLogCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void processAlarmChangeLogCriteriaFluentMethodsCreatesFiltersTest() {
        var processAlarmChangeLogCriteria = new ProcessAlarmChangeLogCriteria();

        setAllFilters(processAlarmChangeLogCriteria);

        assertThat(processAlarmChangeLogCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void processAlarmChangeLogCriteriaCopyCreatesNullFilterTest() {
        var processAlarmChangeLogCriteria = new ProcessAlarmChangeLogCriteria();
        var copy = processAlarmChangeLogCriteria.copy();

        assertThat(processAlarmChangeLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(processAlarmChangeLogCriteria)
        );
    }

    @Test
    void processAlarmChangeLogCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var processAlarmChangeLogCriteria = new ProcessAlarmChangeLogCriteria();
        setAllFilters(processAlarmChangeLogCriteria);

        var copy = processAlarmChangeLogCriteria.copy();

        assertThat(processAlarmChangeLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(processAlarmChangeLogCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var processAlarmChangeLogCriteria = new ProcessAlarmChangeLogCriteria();

        assertThat(processAlarmChangeLogCriteria).hasToString("ProcessAlarmChangeLogCriteria{}");
    }

    private static void setAllFilters(ProcessAlarmChangeLogCriteria processAlarmChangeLogCriteria) {
        processAlarmChangeLogCriteria.id();
        processAlarmChangeLogCriteria.changedAttribute();
        processAlarmChangeLogCriteria.beforeValue();
        processAlarmChangeLogCriteria.newValue();
        processAlarmChangeLogCriteria.changeReason();
        processAlarmChangeLogCriteria.changeDate();
        processAlarmChangeLogCriteria.memo();
        processAlarmChangeLogCriteria.createdBy();
        processAlarmChangeLogCriteria.createdDate();
        processAlarmChangeLogCriteria.lastModifiedBy();
        processAlarmChangeLogCriteria.lastModifiedDate();
        processAlarmChangeLogCriteria.releasedById();
        processAlarmChangeLogCriteria.reviewedById();
        processAlarmChangeLogCriteria.developedById();
        processAlarmChangeLogCriteria.processAlarmDefinitionId();
        processAlarmChangeLogCriteria.distinct();
    }

    private static Condition<ProcessAlarmChangeLogCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getChangedAttribute()) &&
                condition.apply(criteria.getBeforeValue()) &&
                condition.apply(criteria.getNewValue()) &&
                condition.apply(criteria.getChangeReason()) &&
                condition.apply(criteria.getChangeDate()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getReleasedById()) &&
                condition.apply(criteria.getReviewedById()) &&
                condition.apply(criteria.getDevelopedById()) &&
                condition.apply(criteria.getProcessAlarmDefinitionId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProcessAlarmChangeLogCriteria> copyFiltersAre(
        ProcessAlarmChangeLogCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getChangedAttribute(), copy.getChangedAttribute()) &&
                condition.apply(criteria.getBeforeValue(), copy.getBeforeValue()) &&
                condition.apply(criteria.getNewValue(), copy.getNewValue()) &&
                condition.apply(criteria.getChangeReason(), copy.getChangeReason()) &&
                condition.apply(criteria.getChangeDate(), copy.getChangeDate()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getReleasedById(), copy.getReleasedById()) &&
                condition.apply(criteria.getReviewedById(), copy.getReviewedById()) &&
                condition.apply(criteria.getDevelopedById(), copy.getDevelopedById()) &&
                condition.apply(criteria.getProcessAlarmDefinitionId(), copy.getProcessAlarmDefinitionId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
