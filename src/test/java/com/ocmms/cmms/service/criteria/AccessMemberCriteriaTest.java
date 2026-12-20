package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AccessMemberCriteriaTest {

    @Test
    void newAccessMemberCriteriaHasAllFiltersNullTest() {
        var accessMemberCriteria = new AccessMemberCriteria();
        assertThat(accessMemberCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void accessMemberCriteriaFluentMethodsCreatesFiltersTest() {
        var accessMemberCriteria = new AccessMemberCriteria();

        setAllFilters(accessMemberCriteria);

        assertThat(accessMemberCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void accessMemberCriteriaCopyCreatesNullFilterTest() {
        var accessMemberCriteria = new AccessMemberCriteria();
        var copy = accessMemberCriteria.copy();

        assertThat(accessMemberCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(accessMemberCriteria)
        );
    }

    @Test
    void accessMemberCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var accessMemberCriteria = new AccessMemberCriteria();
        setAllFilters(accessMemberCriteria);

        var copy = accessMemberCriteria.copy();

        assertThat(accessMemberCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(accessMemberCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var accessMemberCriteria = new AccessMemberCriteria();

        assertThat(accessMemberCriteria).hasToString("AccessMemberCriteria{}");
    }

    private static void setAllFilters(AccessMemberCriteria accessMemberCriteria) {
        accessMemberCriteria.id();
        accessMemberCriteria.orgIndexCode();
        accessMemberCriteria.orgName();
        accessMemberCriteria.personId();
        accessMemberCriteria.personName();
        accessMemberCriteria.inAndOutType();
        accessMemberCriteria.lastEventTime();
        accessMemberCriteria.createdBy();
        accessMemberCriteria.createdDate();
        accessMemberCriteria.lastModifiedBy();
        accessMemberCriteria.lastModifiedDate();
        accessMemberCriteria.isHost();
        accessMemberCriteria.visitorRegistrationId();
        accessMemberCriteria.distinct();
    }

    private static Condition<AccessMemberCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getOrgIndexCode()) &&
                condition.apply(criteria.getOrgName()) &&
                condition.apply(criteria.getPersonId()) &&
                condition.apply(criteria.getPersonName()) &&
                condition.apply(criteria.getInAndOutType()) &&
                condition.apply(criteria.getLastEventTime()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getIsHost()) &&
                condition.apply(criteria.getVisitorRegistrationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AccessMemberCriteria> copyFiltersAre(
        AccessMemberCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getOrgIndexCode(), copy.getOrgIndexCode()) &&
                condition.apply(criteria.getOrgName(), copy.getOrgName()) &&
                condition.apply(criteria.getPersonId(), copy.getPersonId()) &&
                condition.apply(criteria.getPersonName(), copy.getPersonName()) &&
                condition.apply(criteria.getInAndOutType(), copy.getInAndOutType()) &&
                condition.apply(criteria.getLastEventTime(), copy.getLastEventTime()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getIsHost(), copy.getIsHost()) &&
                condition.apply(criteria.getVisitorRegistrationId(), copy.getVisitorRegistrationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
