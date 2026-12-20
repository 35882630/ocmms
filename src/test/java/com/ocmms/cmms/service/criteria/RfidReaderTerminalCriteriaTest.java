package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class RfidReaderTerminalCriteriaTest {

    @Test
    void newRfidReaderTerminalCriteriaHasAllFiltersNullTest() {
        var rfidReaderTerminalCriteria = new RfidReaderTerminalCriteria();
        assertThat(rfidReaderTerminalCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void rfidReaderTerminalCriteriaFluentMethodsCreatesFiltersTest() {
        var rfidReaderTerminalCriteria = new RfidReaderTerminalCriteria();

        setAllFilters(rfidReaderTerminalCriteria);

        assertThat(rfidReaderTerminalCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void rfidReaderTerminalCriteriaCopyCreatesNullFilterTest() {
        var rfidReaderTerminalCriteria = new RfidReaderTerminalCriteria();
        var copy = rfidReaderTerminalCriteria.copy();

        assertThat(rfidReaderTerminalCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(rfidReaderTerminalCriteria)
        );
    }

    @Test
    void rfidReaderTerminalCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var rfidReaderTerminalCriteria = new RfidReaderTerminalCriteria();
        setAllFilters(rfidReaderTerminalCriteria);

        var copy = rfidReaderTerminalCriteria.copy();

        assertThat(rfidReaderTerminalCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(rfidReaderTerminalCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var rfidReaderTerminalCriteria = new RfidReaderTerminalCriteria();

        assertThat(rfidReaderTerminalCriteria).hasToString("RfidReaderTerminalCriteria{}");
    }

    private static void setAllFilters(RfidReaderTerminalCriteria rfidReaderTerminalCriteria) {
        rfidReaderTerminalCriteria.id();
        rfidReaderTerminalCriteria.terminalCode();
        rfidReaderTerminalCriteria.name();
        rfidReaderTerminalCriteria.manufacturer();
        rfidReaderTerminalCriteria.model();
        rfidReaderTerminalCriteria.serialNumber();
        rfidReaderTerminalCriteria.terminalType();
        rfidReaderTerminalCriteria.protocol();
        rfidReaderTerminalCriteria.endpointUrl();
        rfidReaderTerminalCriteria.credentialReference();
        rfidReaderTerminalCriteria.decoderKey();
        rfidReaderTerminalCriteria.configuration();
        rfidReaderTerminalCriteria.antennaCount();
        rfidReaderTerminalCriteria.firmwareVersion();
        rfidReaderTerminalCriteria.enabled();
        rfidReaderTerminalCriteria.lastHeartbeatAt();
        rfidReaderTerminalCriteria.createdBy();
        rfidReaderTerminalCriteria.createdDate();
        rfidReaderTerminalCriteria.lastModifiedBy();
        rfidReaderTerminalCriteria.lastModifiedDate();
        rfidReaderTerminalCriteria.warehouseId();
        rfidReaderTerminalCriteria.functionalLocationId();
        rfidReaderTerminalCriteria.distinct();
    }

    private static Condition<RfidReaderTerminalCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTerminalCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getManufacturer()) &&
                condition.apply(criteria.getModel()) &&
                condition.apply(criteria.getSerialNumber()) &&
                condition.apply(criteria.getTerminalType()) &&
                condition.apply(criteria.getProtocol()) &&
                condition.apply(criteria.getEndpointUrl()) &&
                condition.apply(criteria.getCredentialReference()) &&
                condition.apply(criteria.getDecoderKey()) &&
                condition.apply(criteria.getConfiguration()) &&
                condition.apply(criteria.getAntennaCount()) &&
                condition.apply(criteria.getFirmwareVersion()) &&
                condition.apply(criteria.getEnabled()) &&
                condition.apply(criteria.getLastHeartbeatAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getWarehouseId()) &&
                condition.apply(criteria.getFunctionalLocationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<RfidReaderTerminalCriteria> copyFiltersAre(
        RfidReaderTerminalCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTerminalCode(), copy.getTerminalCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getManufacturer(), copy.getManufacturer()) &&
                condition.apply(criteria.getModel(), copy.getModel()) &&
                condition.apply(criteria.getSerialNumber(), copy.getSerialNumber()) &&
                condition.apply(criteria.getTerminalType(), copy.getTerminalType()) &&
                condition.apply(criteria.getProtocol(), copy.getProtocol()) &&
                condition.apply(criteria.getEndpointUrl(), copy.getEndpointUrl()) &&
                condition.apply(criteria.getCredentialReference(), copy.getCredentialReference()) &&
                condition.apply(criteria.getDecoderKey(), copy.getDecoderKey()) &&
                condition.apply(criteria.getConfiguration(), copy.getConfiguration()) &&
                condition.apply(criteria.getAntennaCount(), copy.getAntennaCount()) &&
                condition.apply(criteria.getFirmwareVersion(), copy.getFirmwareVersion()) &&
                condition.apply(criteria.getEnabled(), copy.getEnabled()) &&
                condition.apply(criteria.getLastHeartbeatAt(), copy.getLastHeartbeatAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getWarehouseId(), copy.getWarehouseId()) &&
                condition.apply(criteria.getFunctionalLocationId(), copy.getFunctionalLocationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
