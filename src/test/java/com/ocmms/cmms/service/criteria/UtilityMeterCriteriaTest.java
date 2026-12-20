package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class UtilityMeterCriteriaTest {

    @Test
    void newUtilityMeterCriteriaHasAllFiltersNullTest() {
        var utilityMeterCriteria = new UtilityMeterCriteria();
        assertThat(utilityMeterCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void utilityMeterCriteriaFluentMethodsCreatesFiltersTest() {
        var utilityMeterCriteria = new UtilityMeterCriteria();

        setAllFilters(utilityMeterCriteria);

        assertThat(utilityMeterCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void utilityMeterCriteriaCopyCreatesNullFilterTest() {
        var utilityMeterCriteria = new UtilityMeterCriteria();
        var copy = utilityMeterCriteria.copy();

        assertThat(utilityMeterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(utilityMeterCriteria)
        );
    }

    @Test
    void utilityMeterCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var utilityMeterCriteria = new UtilityMeterCriteria();
        setAllFilters(utilityMeterCriteria);

        var copy = utilityMeterCriteria.copy();

        assertThat(utilityMeterCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(utilityMeterCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var utilityMeterCriteria = new UtilityMeterCriteria();

        assertThat(utilityMeterCriteria).hasToString("UtilityMeterCriteria{}");
    }

    private static void setAllFilters(UtilityMeterCriteria utilityMeterCriteria) {
        utilityMeterCriteria.id();
        utilityMeterCriteria.meterCode();
        utilityMeterCriteria.name();
        utilityMeterCriteria.utilityType();
        utilityMeterCriteria.serialNumber();
        utilityMeterCriteria.readingMode();
        utilityMeterCriteria.multiplier();
        utilityMeterCriteria.installationDate();
        utilityMeterCriteria.active();
        utilityMeterCriteria.lastReadingAt();
        utilityMeterCriteria.createdBy();
        utilityMeterCriteria.createdDate();
        utilityMeterCriteria.lastModifiedBy();
        utilityMeterCriteria.lastModifiedDate();
        utilityMeterCriteria.unitId();
        utilityMeterCriteria.plantSectionId();
        utilityMeterCriteria.functionalLocationId();
        utilityMeterCriteria.distinct();
    }

    private static Condition<UtilityMeterCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getMeterCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getUtilityType()) &&
                condition.apply(criteria.getSerialNumber()) &&
                condition.apply(criteria.getReadingMode()) &&
                condition.apply(criteria.getMultiplier()) &&
                condition.apply(criteria.getInstallationDate()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getLastReadingAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getUnitId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getFunctionalLocationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<UtilityMeterCriteria> copyFiltersAre(
        UtilityMeterCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getMeterCode(), copy.getMeterCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getUtilityType(), copy.getUtilityType()) &&
                condition.apply(criteria.getSerialNumber(), copy.getSerialNumber()) &&
                condition.apply(criteria.getReadingMode(), copy.getReadingMode()) &&
                condition.apply(criteria.getMultiplier(), copy.getMultiplier()) &&
                condition.apply(criteria.getInstallationDate(), copy.getInstallationDate()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getLastReadingAt(), copy.getLastReadingAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getUnitId(), copy.getUnitId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getFunctionalLocationId(), copy.getFunctionalLocationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
