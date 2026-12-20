package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OrganizationMemberCriteriaTest {

    @Test
    void newOrganizationMemberCriteriaHasAllFiltersNullTest() {
        var organizationMemberCriteria = new OrganizationMemberCriteria();
        assertThat(organizationMemberCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void organizationMemberCriteriaFluentMethodsCreatesFiltersTest() {
        var organizationMemberCriteria = new OrganizationMemberCriteria();

        setAllFilters(organizationMemberCriteria);

        assertThat(organizationMemberCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void organizationMemberCriteriaCopyCreatesNullFilterTest() {
        var organizationMemberCriteria = new OrganizationMemberCriteria();
        var copy = organizationMemberCriteria.copy();

        assertThat(organizationMemberCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(organizationMemberCriteria)
        );
    }

    @Test
    void organizationMemberCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var organizationMemberCriteria = new OrganizationMemberCriteria();
        setAllFilters(organizationMemberCriteria);

        var copy = organizationMemberCriteria.copy();

        assertThat(organizationMemberCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(organizationMemberCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var organizationMemberCriteria = new OrganizationMemberCriteria();

        assertThat(organizationMemberCriteria).hasToString("OrganizationMemberCriteria{}");
    }

    private static void setAllFilters(OrganizationMemberCriteria organizationMemberCriteria) {
        organizationMemberCriteria.id();
        organizationMemberCriteria.personId();
        organizationMemberCriteria.department();
        organizationMemberCriteria.fullName();
        organizationMemberCriteria.phone();
        organizationMemberCriteria.enrollmentDate();
        organizationMemberCriteria.resignationDate();
        organizationMemberCriteria.memo();
        organizationMemberCriteria.memberType();
        organizationMemberCriteria.createdBy();
        organizationMemberCriteria.createdDate();
        organizationMemberCriteria.lastModifiedBy();
        organizationMemberCriteria.lastModifiedDate();
        organizationMemberCriteria.userId();
        organizationMemberCriteria.organizationId();
        organizationMemberCriteria.distinct();
    }

    private static Condition<OrganizationMemberCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPersonId()) &&
                condition.apply(criteria.getDepartment()) &&
                condition.apply(criteria.getFullName()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getEnrollmentDate()) &&
                condition.apply(criteria.getResignationDate()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getMemberType()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getUserId()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OrganizationMemberCriteria> copyFiltersAre(
        OrganizationMemberCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPersonId(), copy.getPersonId()) &&
                condition.apply(criteria.getDepartment(), copy.getDepartment()) &&
                condition.apply(criteria.getFullName(), copy.getFullName()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getEnrollmentDate(), copy.getEnrollmentDate()) &&
                condition.apply(criteria.getResignationDate(), copy.getResignationDate()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getMemberType(), copy.getMemberType()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getUserId(), copy.getUserId()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
