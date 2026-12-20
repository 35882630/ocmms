package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class LotoGeneralInformationCriteriaTest {

    @Test
    void newLotoGeneralInformationCriteriaHasAllFiltersNullTest() {
        var lotoGeneralInformationCriteria = new LotoGeneralInformationCriteria();
        assertThat(lotoGeneralInformationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void lotoGeneralInformationCriteriaFluentMethodsCreatesFiltersTest() {
        var lotoGeneralInformationCriteria = new LotoGeneralInformationCriteria();

        setAllFilters(lotoGeneralInformationCriteria);

        assertThat(lotoGeneralInformationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void lotoGeneralInformationCriteriaCopyCreatesNullFilterTest() {
        var lotoGeneralInformationCriteria = new LotoGeneralInformationCriteria();
        var copy = lotoGeneralInformationCriteria.copy();

        assertThat(lotoGeneralInformationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoGeneralInformationCriteria)
        );
    }

    @Test
    void lotoGeneralInformationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var lotoGeneralInformationCriteria = new LotoGeneralInformationCriteria();
        setAllFilters(lotoGeneralInformationCriteria);

        var copy = lotoGeneralInformationCriteria.copy();

        assertThat(lotoGeneralInformationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoGeneralInformationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var lotoGeneralInformationCriteria = new LotoGeneralInformationCriteria();

        assertThat(lotoGeneralInformationCriteria).hasToString("LotoGeneralInformationCriteria{}");
    }

    private static void setAllFilters(LotoGeneralInformationCriteria lotoGeneralInformationCriteria) {
        lotoGeneralInformationCriteria.id();
        lotoGeneralInformationCriteria.logoUrl();
        lotoGeneralInformationCriteria.preparation();
        lotoGeneralInformationCriteria.restorationEnergySource();
        lotoGeneralInformationCriteria.safetyReminder();
        lotoGeneralInformationCriteria.shutdown();
        lotoGeneralInformationCriteria.title();
        lotoGeneralInformationCriteria.execution();
        lotoGeneralInformationCriteria.pointReminder();
        lotoGeneralInformationCriteria.createdBy();
        lotoGeneralInformationCriteria.createdDate();
        lotoGeneralInformationCriteria.lastModifiedBy();
        lotoGeneralInformationCriteria.lastModifiedDate();
        lotoGeneralInformationCriteria.distinct();
    }

    private static Condition<LotoGeneralInformationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getLogoUrl()) &&
                condition.apply(criteria.getPreparation()) &&
                condition.apply(criteria.getRestorationEnergySource()) &&
                condition.apply(criteria.getSafetyReminder()) &&
                condition.apply(criteria.getShutdown()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getExecution()) &&
                condition.apply(criteria.getPointReminder()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<LotoGeneralInformationCriteria> copyFiltersAre(
        LotoGeneralInformationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getLogoUrl(), copy.getLogoUrl()) &&
                condition.apply(criteria.getPreparation(), copy.getPreparation()) &&
                condition.apply(criteria.getRestorationEnergySource(), copy.getRestorationEnergySource()) &&
                condition.apply(criteria.getSafetyReminder(), copy.getSafetyReminder()) &&
                condition.apply(criteria.getShutdown(), copy.getShutdown()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getExecution(), copy.getExecution()) &&
                condition.apply(criteria.getPointReminder(), copy.getPointReminder()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
