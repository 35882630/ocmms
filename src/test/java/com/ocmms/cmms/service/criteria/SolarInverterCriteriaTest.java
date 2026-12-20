package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SolarInverterCriteriaTest {

    @Test
    void newSolarInverterCriteriaHasAllFiltersNullTest() {
        var solarInverterCriteria = new SolarInverterCriteria();
        assertThat(solarInverterCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void solarInverterCriteriaFluentMethodsCreatesFiltersTest() {
        var solarInverterCriteria = new SolarInverterCriteria();

        setAllFilters(solarInverterCriteria);

        assertThat(solarInverterCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void solarInverterCriteriaCopyCreatesNullFilterTest() {
        var solarInverterCriteria = new SolarInverterCriteria();
        var copy = solarInverterCriteria.copy();

        assertThat(solarInverterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(solarInverterCriteria)
        );
    }

    @Test
    void solarInverterCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var solarInverterCriteria = new SolarInverterCriteria();
        setAllFilters(solarInverterCriteria);

        var copy = solarInverterCriteria.copy();

        assertThat(solarInverterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(solarInverterCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var solarInverterCriteria = new SolarInverterCriteria();

        assertThat(solarInverterCriteria).hasToString("SolarInverterCriteria{}");
    }

    private static void setAllFilters(SolarInverterCriteria solarInverterCriteria) {
        solarInverterCriteria.id();
        solarInverterCriteria.inverterCode();
        solarInverterCriteria.serialNumber();
        solarInverterCriteria.manufacturer();
        solarInverterCriteria.model();
        solarInverterCriteria.ratedAcPowerKw();
        solarInverterCriteria.maxDcInputPowerKw();
        solarInverterCriteria.ratedEfficiencyPct();
        solarInverterCriteria.mpptCount();
        solarInverterCriteria.commissionedAt();
        solarInverterCriteria.status();
        solarInverterCriteria.lastCommunicationAt();
        solarInverterCriteria.createdBy();
        solarInverterCriteria.createdDate();
        solarInverterCriteria.lastModifiedBy();
        solarInverterCriteria.lastModifiedDate();
        solarInverterCriteria.stationId();
        solarInverterCriteria.distinct();
    }

    private static Condition<SolarInverterCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getInverterCode()) &&
                condition.apply(criteria.getSerialNumber()) &&
                condition.apply(criteria.getManufacturer()) &&
                condition.apply(criteria.getModel()) &&
                condition.apply(criteria.getRatedAcPowerKw()) &&
                condition.apply(criteria.getMaxDcInputPowerKw()) &&
                condition.apply(criteria.getRatedEfficiencyPct()) &&
                condition.apply(criteria.getMpptCount()) &&
                condition.apply(criteria.getCommissionedAt()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getLastCommunicationAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getStationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SolarInverterCriteria> copyFiltersAre(
        SolarInverterCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getInverterCode(), copy.getInverterCode()) &&
                condition.apply(criteria.getSerialNumber(), copy.getSerialNumber()) &&
                condition.apply(criteria.getManufacturer(), copy.getManufacturer()) &&
                condition.apply(criteria.getModel(), copy.getModel()) &&
                condition.apply(criteria.getRatedAcPowerKw(), copy.getRatedAcPowerKw()) &&
                condition.apply(criteria.getMaxDcInputPowerKw(), copy.getMaxDcInputPowerKw()) &&
                condition.apply(criteria.getRatedEfficiencyPct(), copy.getRatedEfficiencyPct()) &&
                condition.apply(criteria.getMpptCount(), copy.getMpptCount()) &&
                condition.apply(criteria.getCommissionedAt(), copy.getCommissionedAt()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getLastCommunicationAt(), copy.getLastCommunicationAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getStationId(), copy.getStationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
