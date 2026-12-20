package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class SolarPowerStationCriteriaTest {

    @Test
    void newSolarPowerStationCriteriaHasAllFiltersNullTest() {
        var solarPowerStationCriteria = new SolarPowerStationCriteria();
        assertThat(solarPowerStationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void solarPowerStationCriteriaFluentMethodsCreatesFiltersTest() {
        var solarPowerStationCriteria = new SolarPowerStationCriteria();

        setAllFilters(solarPowerStationCriteria);

        assertThat(solarPowerStationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void solarPowerStationCriteriaCopyCreatesNullFilterTest() {
        var solarPowerStationCriteria = new SolarPowerStationCriteria();
        var copy = solarPowerStationCriteria.copy();

        assertThat(solarPowerStationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(solarPowerStationCriteria)
        );
    }

    @Test
    void solarPowerStationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var solarPowerStationCriteria = new SolarPowerStationCriteria();
        setAllFilters(solarPowerStationCriteria);

        var copy = solarPowerStationCriteria.copy();

        assertThat(solarPowerStationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(solarPowerStationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var solarPowerStationCriteria = new SolarPowerStationCriteria();

        assertThat(solarPowerStationCriteria).hasToString("SolarPowerStationCriteria{}");
    }

    private static void setAllFilters(SolarPowerStationCriteria solarPowerStationCriteria) {
        solarPowerStationCriteria.id();
        solarPowerStationCriteria.stationCode();
        solarPowerStationCriteria.name();
        solarPowerStationCriteria.location();
        solarPowerStationCriteria.latitude();
        solarPowerStationCriteria.longitude();
        solarPowerStationCriteria.ratedAcCapacityKw();
        solarPowerStationCriteria.installedDcCapacityKw();
        solarPowerStationCriteria.commissionedAt();
        solarPowerStationCriteria.timezone();
        solarPowerStationCriteria.status();
        solarPowerStationCriteria.createdBy();
        solarPowerStationCriteria.createdDate();
        solarPowerStationCriteria.lastModifiedBy();
        solarPowerStationCriteria.lastModifiedDate();
        solarPowerStationCriteria.distinct();
    }

    private static Condition<SolarPowerStationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getStationCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getLocation()) &&
                condition.apply(criteria.getLatitude()) &&
                condition.apply(criteria.getLongitude()) &&
                condition.apply(criteria.getRatedAcCapacityKw()) &&
                condition.apply(criteria.getInstalledDcCapacityKw()) &&
                condition.apply(criteria.getCommissionedAt()) &&
                condition.apply(criteria.getTimezone()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<SolarPowerStationCriteria> copyFiltersAre(
        SolarPowerStationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getStationCode(), copy.getStationCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getLocation(), copy.getLocation()) &&
                condition.apply(criteria.getLatitude(), copy.getLatitude()) &&
                condition.apply(criteria.getLongitude(), copy.getLongitude()) &&
                condition.apply(criteria.getRatedAcCapacityKw(), copy.getRatedAcCapacityKw()) &&
                condition.apply(criteria.getInstalledDcCapacityKw(), copy.getInstalledDcCapacityKw()) &&
                condition.apply(criteria.getCommissionedAt(), copy.getCommissionedAt()) &&
                condition.apply(criteria.getTimezone(), copy.getTimezone()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
