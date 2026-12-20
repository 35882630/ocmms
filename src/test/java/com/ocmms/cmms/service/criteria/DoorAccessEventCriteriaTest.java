package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DoorAccessEventCriteriaTest {

    @Test
    void newDoorAccessEventCriteriaHasAllFiltersNullTest() {
        var doorAccessEventCriteria = new DoorAccessEventCriteria();
        assertThat(doorAccessEventCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void doorAccessEventCriteriaFluentMethodsCreatesFiltersTest() {
        var doorAccessEventCriteria = new DoorAccessEventCriteria();

        setAllFilters(doorAccessEventCriteria);

        assertThat(doorAccessEventCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void doorAccessEventCriteriaCopyCreatesNullFilterTest() {
        var doorAccessEventCriteria = new DoorAccessEventCriteria();
        var copy = doorAccessEventCriteria.copy();

        assertThat(doorAccessEventCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(doorAccessEventCriteria)
        );
    }

    @Test
    void doorAccessEventCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var doorAccessEventCriteria = new DoorAccessEventCriteria();
        setAllFilters(doorAccessEventCriteria);

        var copy = doorAccessEventCriteria.copy();

        assertThat(doorAccessEventCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(doorAccessEventCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var doorAccessEventCriteria = new DoorAccessEventCriteria();

        assertThat(doorAccessEventCriteria).hasToString("DoorAccessEventCriteria{}");
    }

    private static void setAllFilters(DoorAccessEventCriteria doorAccessEventCriteria) {
        doorAccessEventCriteria.id();
        doorAccessEventCriteria.eventId();
        doorAccessEventCriteria.eventName();
        doorAccessEventCriteria.eventTime();
        doorAccessEventCriteria.personId();
        doorAccessEventCriteria.cardNo();
        doorAccessEventCriteria.personName();
        doorAccessEventCriteria.orgIndexCode();
        doorAccessEventCriteria.orgName();
        doorAccessEventCriteria.doorName();
        doorAccessEventCriteria.doorIndexCode();
        doorAccessEventCriteria.doorRegionIndexCode();
        doorAccessEventCriteria.eventType();
        doorAccessEventCriteria.readerDevIndexCode();
        doorAccessEventCriteria.readerDevName();
        doorAccessEventCriteria.devIndexCode();
        doorAccessEventCriteria.jobNo();
        doorAccessEventCriteria.alarm();
        doorAccessEventCriteria.receiveTime();
        doorAccessEventCriteria.eventAlarm();
        doorAccessEventCriteria.inAndOutType();
        doorAccessEventCriteria.createdBy();
        doorAccessEventCriteria.createdDate();
        doorAccessEventCriteria.lastModifiedBy();
        doorAccessEventCriteria.lastModifiedDate();
        doorAccessEventCriteria.distinct();
    }

    private static Condition<DoorAccessEventCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getEventId()) &&
                condition.apply(criteria.getEventName()) &&
                condition.apply(criteria.getEventTime()) &&
                condition.apply(criteria.getPersonId()) &&
                condition.apply(criteria.getCardNo()) &&
                condition.apply(criteria.getPersonName()) &&
                condition.apply(criteria.getOrgIndexCode()) &&
                condition.apply(criteria.getOrgName()) &&
                condition.apply(criteria.getDoorName()) &&
                condition.apply(criteria.getDoorIndexCode()) &&
                condition.apply(criteria.getDoorRegionIndexCode()) &&
                condition.apply(criteria.getEventType()) &&
                condition.apply(criteria.getReaderDevIndexCode()) &&
                condition.apply(criteria.getReaderDevName()) &&
                condition.apply(criteria.getDevIndexCode()) &&
                condition.apply(criteria.getJobNo()) &&
                condition.apply(criteria.getAlarm()) &&
                condition.apply(criteria.getReceiveTime()) &&
                condition.apply(criteria.getEventAlarm()) &&
                condition.apply(criteria.getInAndOutType()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DoorAccessEventCriteria> copyFiltersAre(
        DoorAccessEventCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getEventId(), copy.getEventId()) &&
                condition.apply(criteria.getEventName(), copy.getEventName()) &&
                condition.apply(criteria.getEventTime(), copy.getEventTime()) &&
                condition.apply(criteria.getPersonId(), copy.getPersonId()) &&
                condition.apply(criteria.getCardNo(), copy.getCardNo()) &&
                condition.apply(criteria.getPersonName(), copy.getPersonName()) &&
                condition.apply(criteria.getOrgIndexCode(), copy.getOrgIndexCode()) &&
                condition.apply(criteria.getOrgName(), copy.getOrgName()) &&
                condition.apply(criteria.getDoorName(), copy.getDoorName()) &&
                condition.apply(criteria.getDoorIndexCode(), copy.getDoorIndexCode()) &&
                condition.apply(criteria.getDoorRegionIndexCode(), copy.getDoorRegionIndexCode()) &&
                condition.apply(criteria.getEventType(), copy.getEventType()) &&
                condition.apply(criteria.getReaderDevIndexCode(), copy.getReaderDevIndexCode()) &&
                condition.apply(criteria.getReaderDevName(), copy.getReaderDevName()) &&
                condition.apply(criteria.getDevIndexCode(), copy.getDevIndexCode()) &&
                condition.apply(criteria.getJobNo(), copy.getJobNo()) &&
                condition.apply(criteria.getAlarm(), copy.getAlarm()) &&
                condition.apply(criteria.getReceiveTime(), copy.getReceiveTime()) &&
                condition.apply(criteria.getEventAlarm(), copy.getEventAlarm()) &&
                condition.apply(criteria.getInAndOutType(), copy.getInAndOutType()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
