package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class VisitorRegistrationCriteriaTest {

    @Test
    void newVisitorRegistrationCriteriaHasAllFiltersNullTest() {
        var visitorRegistrationCriteria = new VisitorRegistrationCriteria();
        assertThat(visitorRegistrationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void visitorRegistrationCriteriaFluentMethodsCreatesFiltersTest() {
        var visitorRegistrationCriteria = new VisitorRegistrationCriteria();

        setAllFilters(visitorRegistrationCriteria);

        assertThat(visitorRegistrationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void visitorRegistrationCriteriaCopyCreatesNullFilterTest() {
        var visitorRegistrationCriteria = new VisitorRegistrationCriteria();
        var copy = visitorRegistrationCriteria.copy();

        assertThat(visitorRegistrationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(visitorRegistrationCriteria)
        );
    }

    @Test
    void visitorRegistrationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var visitorRegistrationCriteria = new VisitorRegistrationCriteria();
        setAllFilters(visitorRegistrationCriteria);

        var copy = visitorRegistrationCriteria.copy();

        assertThat(visitorRegistrationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(visitorRegistrationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var visitorRegistrationCriteria = new VisitorRegistrationCriteria();

        assertThat(visitorRegistrationCriteria).hasToString("VisitorRegistrationCriteria{}");
    }

    private static void setAllFilters(VisitorRegistrationCriteria visitorRegistrationCriteria) {
        visitorRegistrationCriteria.id();
        visitorRegistrationCriteria.visitorPhone();
        visitorRegistrationCriteria.visitorName();
        visitorRegistrationCriteria.purpose();
        visitorRegistrationCriteria.createdBy();
        visitorRegistrationCriteria.createdDate();
        visitorRegistrationCriteria.lastModifiedBy();
        visitorRegistrationCriteria.lastModifiedDate();
        visitorRegistrationCriteria.baggeNumberId();
        visitorRegistrationCriteria.hostId();
        visitorRegistrationCriteria.distinct();
    }

    private static Condition<VisitorRegistrationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getVisitorPhone()) &&
                condition.apply(criteria.getVisitorName()) &&
                condition.apply(criteria.getPurpose()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getBaggeNumberId()) &&
                condition.apply(criteria.getHostId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<VisitorRegistrationCriteria> copyFiltersAre(
        VisitorRegistrationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getVisitorPhone(), copy.getVisitorPhone()) &&
                condition.apply(criteria.getVisitorName(), copy.getVisitorName()) &&
                condition.apply(criteria.getPurpose(), copy.getPurpose()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getBaggeNumberId(), copy.getBaggeNumberId()) &&
                condition.apply(criteria.getHostId(), copy.getHostId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
