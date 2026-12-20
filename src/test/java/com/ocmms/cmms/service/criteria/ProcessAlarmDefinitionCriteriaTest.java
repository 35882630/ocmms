package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProcessAlarmDefinitionCriteriaTest {

    @Test
    void newProcessAlarmDefinitionCriteriaHasAllFiltersNullTest() {
        var processAlarmDefinitionCriteria = new ProcessAlarmDefinitionCriteria();
        assertThat(processAlarmDefinitionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void processAlarmDefinitionCriteriaFluentMethodsCreatesFiltersTest() {
        var processAlarmDefinitionCriteria = new ProcessAlarmDefinitionCriteria();

        setAllFilters(processAlarmDefinitionCriteria);

        assertThat(processAlarmDefinitionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void processAlarmDefinitionCriteriaCopyCreatesNullFilterTest() {
        var processAlarmDefinitionCriteria = new ProcessAlarmDefinitionCriteria();
        var copy = processAlarmDefinitionCriteria.copy();

        assertThat(processAlarmDefinitionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(processAlarmDefinitionCriteria)
        );
    }

    @Test
    void processAlarmDefinitionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var processAlarmDefinitionCriteria = new ProcessAlarmDefinitionCriteria();
        setAllFilters(processAlarmDefinitionCriteria);

        var copy = processAlarmDefinitionCriteria.copy();

        assertThat(processAlarmDefinitionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(processAlarmDefinitionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var processAlarmDefinitionCriteria = new ProcessAlarmDefinitionCriteria();

        assertThat(processAlarmDefinitionCriteria).hasToString("ProcessAlarmDefinitionCriteria{}");
    }

    private static void setAllFilters(ProcessAlarmDefinitionCriteria processAlarmDefinitionCriteria) {
        processAlarmDefinitionCriteria.id();
        processAlarmDefinitionCriteria.setValue();
        processAlarmDefinitionCriteria.lowLow();
        processAlarmDefinitionCriteria.low();
        processAlarmDefinitionCriteria.high();
        processAlarmDefinitionCriteria.highHigh();
        processAlarmDefinitionCriteria.description();
        processAlarmDefinitionCriteria.alarmDeadband();
        processAlarmDefinitionCriteria.onDelay();
        processAlarmDefinitionCriteria.offDelay();
        processAlarmDefinitionCriteria.alarmGroup();
        processAlarmDefinitionCriteria.alarmMessage();
        processAlarmDefinitionCriteria.interlockAction();
        processAlarmDefinitionCriteria.recommendAction();
        processAlarmDefinitionCriteria.memo();
        processAlarmDefinitionCriteria.alarmAction();
        processAlarmDefinitionCriteria.createdBy();
        processAlarmDefinitionCriteria.createdDate();
        processAlarmDefinitionCriteria.lastModifiedBy();
        processAlarmDefinitionCriteria.lastModifiedDate();
        processAlarmDefinitionCriteria.otDeviceId();
        processAlarmDefinitionCriteria.equipmentId();
        processAlarmDefinitionCriteria.distinct();
    }

    private static Condition<ProcessAlarmDefinitionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSetValue()) &&
                condition.apply(criteria.getLowLow()) &&
                condition.apply(criteria.getLow()) &&
                condition.apply(criteria.getHigh()) &&
                condition.apply(criteria.getHighHigh()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getAlarmDeadband()) &&
                condition.apply(criteria.getOnDelay()) &&
                condition.apply(criteria.getOffDelay()) &&
                condition.apply(criteria.getAlarmGroup()) &&
                condition.apply(criteria.getAlarmMessage()) &&
                condition.apply(criteria.getInterlockAction()) &&
                condition.apply(criteria.getRecommendAction()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getAlarmAction()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getOtDeviceId()) &&
                condition.apply(criteria.getEquipmentId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProcessAlarmDefinitionCriteria> copyFiltersAre(
        ProcessAlarmDefinitionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSetValue(), copy.getSetValue()) &&
                condition.apply(criteria.getLowLow(), copy.getLowLow()) &&
                condition.apply(criteria.getLow(), copy.getLow()) &&
                condition.apply(criteria.getHigh(), copy.getHigh()) &&
                condition.apply(criteria.getHighHigh(), copy.getHighHigh()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getAlarmDeadband(), copy.getAlarmDeadband()) &&
                condition.apply(criteria.getOnDelay(), copy.getOnDelay()) &&
                condition.apply(criteria.getOffDelay(), copy.getOffDelay()) &&
                condition.apply(criteria.getAlarmGroup(), copy.getAlarmGroup()) &&
                condition.apply(criteria.getAlarmMessage(), copy.getAlarmMessage()) &&
                condition.apply(criteria.getInterlockAction(), copy.getInterlockAction()) &&
                condition.apply(criteria.getRecommendAction(), copy.getRecommendAction()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getAlarmAction(), copy.getAlarmAction()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getOtDeviceId(), copy.getOtDeviceId()) &&
                condition.apply(criteria.getEquipmentId(), copy.getEquipmentId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
