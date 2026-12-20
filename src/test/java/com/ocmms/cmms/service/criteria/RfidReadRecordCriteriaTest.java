package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class RfidReadRecordCriteriaTest {

    @Test
    void newRfidReadRecordCriteriaHasAllFiltersNullTest() {
        var rfidReadRecordCriteria = new RfidReadRecordCriteria();
        assertThat(rfidReadRecordCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void rfidReadRecordCriteriaFluentMethodsCreatesFiltersTest() {
        var rfidReadRecordCriteria = new RfidReadRecordCriteria();

        setAllFilters(rfidReadRecordCriteria);

        assertThat(rfidReadRecordCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void rfidReadRecordCriteriaCopyCreatesNullFilterTest() {
        var rfidReadRecordCriteria = new RfidReadRecordCriteria();
        var copy = rfidReadRecordCriteria.copy();

        assertThat(rfidReadRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(rfidReadRecordCriteria)
        );
    }

    @Test
    void rfidReadRecordCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var rfidReadRecordCriteria = new RfidReadRecordCriteria();
        setAllFilters(rfidReadRecordCriteria);

        var copy = rfidReadRecordCriteria.copy();

        assertThat(rfidReadRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(rfidReadRecordCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var rfidReadRecordCriteria = new RfidReadRecordCriteria();

        assertThat(rfidReadRecordCriteria).hasToString("RfidReadRecordCriteria{}");
    }

    private static void setAllFilters(RfidReadRecordCriteria rfidReadRecordCriteria) {
        rfidReadRecordCriteria.id();
        rfidReadRecordCriteria.sourceEventId();
        rfidReadRecordCriteria.tagUid();
        rfidReadRecordCriteria.eventType();
        rfidReadRecordCriteria.readAt();
        rfidReadRecordCriteria.receivedAt();
        rfidReadRecordCriteria.antennaNumber();
        rfidReadRecordCriteria.signalStrength();
        rfidReadRecordCriteria.frequencyMhz();
        rfidReadRecordCriteria.processingStatus();
        rfidReadRecordCriteria.processingMessage();
        rfidReadRecordCriteria.trackingStatusSnapshot();
        rfidReadRecordCriteria.locationNameAtRead();
        rfidReadRecordCriteria.createdBy();
        rfidReadRecordCriteria.createdDate();
        rfidReadRecordCriteria.lastModifiedBy();
        rfidReadRecordCriteria.lastModifiedDate();
        rfidReadRecordCriteria.rfidTagId();
        rfidReadRecordCriteria.functionalLocationAtReadId();
        rfidReadRecordCriteria.warehouseAtReadId();
        rfidReadRecordCriteria.terminalId();
        rfidReadRecordCriteria.equipmentId();
        rfidReadRecordCriteria.memberId();
        rfidReadRecordCriteria.accessControlDoorId();
        rfidReadRecordCriteria.distinct();
    }

    private static Condition<RfidReadRecordCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSourceEventId()) &&
                condition.apply(criteria.getTagUid()) &&
                condition.apply(criteria.getEventType()) &&
                condition.apply(criteria.getReadAt()) &&
                condition.apply(criteria.getReceivedAt()) &&
                condition.apply(criteria.getAntennaNumber()) &&
                condition.apply(criteria.getSignalStrength()) &&
                condition.apply(criteria.getFrequencyMhz()) &&
                condition.apply(criteria.getProcessingStatus()) &&
                condition.apply(criteria.getProcessingMessage()) &&
                condition.apply(criteria.getTrackingStatusSnapshot()) &&
                condition.apply(criteria.getLocationNameAtRead()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getRfidTagId()) &&
                condition.apply(criteria.getFunctionalLocationAtReadId()) &&
                condition.apply(criteria.getWarehouseAtReadId()) &&
                condition.apply(criteria.getTerminalId()) &&
                condition.apply(criteria.getEquipmentId()) &&
                condition.apply(criteria.getMemberId()) &&
                condition.apply(criteria.getAccessControlDoorId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<RfidReadRecordCriteria> copyFiltersAre(
        RfidReadRecordCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSourceEventId(), copy.getSourceEventId()) &&
                condition.apply(criteria.getTagUid(), copy.getTagUid()) &&
                condition.apply(criteria.getEventType(), copy.getEventType()) &&
                condition.apply(criteria.getReadAt(), copy.getReadAt()) &&
                condition.apply(criteria.getReceivedAt(), copy.getReceivedAt()) &&
                condition.apply(criteria.getAntennaNumber(), copy.getAntennaNumber()) &&
                condition.apply(criteria.getSignalStrength(), copy.getSignalStrength()) &&
                condition.apply(criteria.getFrequencyMhz(), copy.getFrequencyMhz()) &&
                condition.apply(criteria.getProcessingStatus(), copy.getProcessingStatus()) &&
                condition.apply(criteria.getProcessingMessage(), copy.getProcessingMessage()) &&
                condition.apply(criteria.getTrackingStatusSnapshot(), copy.getTrackingStatusSnapshot()) &&
                condition.apply(criteria.getLocationNameAtRead(), copy.getLocationNameAtRead()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getRfidTagId(), copy.getRfidTagId()) &&
                condition.apply(criteria.getFunctionalLocationAtReadId(), copy.getFunctionalLocationAtReadId()) &&
                condition.apply(criteria.getWarehouseAtReadId(), copy.getWarehouseAtReadId()) &&
                condition.apply(criteria.getTerminalId(), copy.getTerminalId()) &&
                condition.apply(criteria.getEquipmentId(), copy.getEquipmentId()) &&
                condition.apply(criteria.getMemberId(), copy.getMemberId()) &&
                condition.apply(criteria.getAccessControlDoorId(), copy.getAccessControlDoorId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
