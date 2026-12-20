package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ObservationHazardousCriteriaTest {

    @Test
    void newObservationHazardousCriteriaHasAllFiltersNullTest() {
        var observationHazardousCriteria = new ObservationHazardousCriteria();
        assertThat(observationHazardousCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void observationHazardousCriteriaFluentMethodsCreatesFiltersTest() {
        var observationHazardousCriteria = new ObservationHazardousCriteria();

        setAllFilters(observationHazardousCriteria);

        assertThat(observationHazardousCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void observationHazardousCriteriaCopyCreatesNullFilterTest() {
        var observationHazardousCriteria = new ObservationHazardousCriteria();
        var copy = observationHazardousCriteria.copy();

        assertThat(observationHazardousCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(observationHazardousCriteria)
        );
    }

    @Test
    void observationHazardousCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var observationHazardousCriteria = new ObservationHazardousCriteria();
        setAllFilters(observationHazardousCriteria);

        var copy = observationHazardousCriteria.copy();

        assertThat(observationHazardousCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(observationHazardousCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var observationHazardousCriteria = new ObservationHazardousCriteria();

        assertThat(observationHazardousCriteria).hasToString("ObservationHazardousCriteria{}");
    }

    private static void setAllFilters(ObservationHazardousCriteria observationHazardousCriteria) {
        observationHazardousCriteria.id();
        observationHazardousCriteria.description();
        observationHazardousCriteria.submitDate();
        observationHazardousCriteria.observationDateTime();
        observationHazardousCriteria.highPotential();
        observationHazardousCriteria.memo();
        observationHazardousCriteria.rewardPoint();
        observationHazardousCriteria.plannedCompletionTime();
        observationHazardousCriteria.overDue();
        observationHazardousCriteria.actualCompletionTime();
        observationHazardousCriteria.code();
        observationHazardousCriteria.severity();
        observationHazardousCriteria.category();
        observationHazardousCriteria.type();
        observationHazardousCriteria.status();
        observationHazardousCriteria.createdBy();
        observationHazardousCriteria.createdDate();
        observationHazardousCriteria.lastModifiedBy();
        observationHazardousCriteria.lastModifiedDate();
        observationHazardousCriteria.submitterId();
        observationHazardousCriteria.ownerId();
        observationHazardousCriteria.functionalLocationId();
        observationHazardousCriteria.equipmentId();
        observationHazardousCriteria.abcIndicatorId();
        observationHazardousCriteria.distinct();
    }

    private static Condition<ObservationHazardousCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getSubmitDate()) &&
                condition.apply(criteria.getObservationDateTime()) &&
                condition.apply(criteria.getHighPotential()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getRewardPoint()) &&
                condition.apply(criteria.getPlannedCompletionTime()) &&
                condition.apply(criteria.getOverDue()) &&
                condition.apply(criteria.getActualCompletionTime()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getSeverity()) &&
                condition.apply(criteria.getCategory()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getSubmitterId()) &&
                condition.apply(criteria.getOwnerId()) &&
                condition.apply(criteria.getFunctionalLocationId()) &&
                condition.apply(criteria.getEquipmentId()) &&
                condition.apply(criteria.getAbcIndicatorId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ObservationHazardousCriteria> copyFiltersAre(
        ObservationHazardousCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getSubmitDate(), copy.getSubmitDate()) &&
                condition.apply(criteria.getObservationDateTime(), copy.getObservationDateTime()) &&
                condition.apply(criteria.getHighPotential(), copy.getHighPotential()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getRewardPoint(), copy.getRewardPoint()) &&
                condition.apply(criteria.getPlannedCompletionTime(), copy.getPlannedCompletionTime()) &&
                condition.apply(criteria.getOverDue(), copy.getOverDue()) &&
                condition.apply(criteria.getActualCompletionTime(), copy.getActualCompletionTime()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getSeverity(), copy.getSeverity()) &&
                condition.apply(criteria.getCategory(), copy.getCategory()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getSubmitterId(), copy.getSubmitterId()) &&
                condition.apply(criteria.getOwnerId(), copy.getOwnerId()) &&
                condition.apply(criteria.getFunctionalLocationId(), copy.getFunctionalLocationId()) &&
                condition.apply(criteria.getEquipmentId(), copy.getEquipmentId()) &&
                condition.apply(criteria.getAbcIndicatorId(), copy.getAbcIndicatorId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
