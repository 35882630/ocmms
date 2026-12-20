package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OrganizationCriteriaTest {

    @Test
    void newOrganizationCriteriaHasAllFiltersNullTest() {
        var organizationCriteria = new OrganizationCriteria();
        assertThat(organizationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void organizationCriteriaFluentMethodsCreatesFiltersTest() {
        var organizationCriteria = new OrganizationCriteria();

        setAllFilters(organizationCriteria);

        assertThat(organizationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void organizationCriteriaCopyCreatesNullFilterTest() {
        var organizationCriteria = new OrganizationCriteria();
        var copy = organizationCriteria.copy();

        assertThat(organizationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(organizationCriteria)
        );
    }

    @Test
    void organizationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var organizationCriteria = new OrganizationCriteria();
        setAllFilters(organizationCriteria);

        var copy = organizationCriteria.copy();

        assertThat(organizationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(organizationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var organizationCriteria = new OrganizationCriteria();

        assertThat(organizationCriteria).hasToString("OrganizationCriteria{}");
    }

    private static void setAllFilters(OrganizationCriteria organizationCriteria) {
        organizationCriteria.id();
        organizationCriteria.code();
        organizationCriteria.orgName();
        organizationCriteria.address();
        organizationCriteria.phone();
        organizationCriteria.mail();
        organizationCriteria.isSubOrg();
        organizationCriteria.disabled();
        organizationCriteria.organizationLevel();
        organizationCriteria.organizationType();
        organizationCriteria.root();
        organizationCriteria.createdBy();
        organizationCriteria.createdDate();
        organizationCriteria.lastModifiedBy();
        organizationCriteria.lastModifiedDate();
        organizationCriteria.parentOrganizationId();
        organizationCriteria.childOrganizationsId();
        organizationCriteria.distinct();
    }

    private static Condition<OrganizationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getOrgName()) &&
                condition.apply(criteria.getAddress()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getMail()) &&
                condition.apply(criteria.getIsSubOrg()) &&
                condition.apply(criteria.getDisabled()) &&
                condition.apply(criteria.getOrganizationLevel()) &&
                condition.apply(criteria.getOrganizationType()) &&
                condition.apply(criteria.getRoot()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getParentOrganizationId()) &&
                condition.apply(criteria.getChildOrganizationsId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OrganizationCriteria> copyFiltersAre(
        OrganizationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getOrgName(), copy.getOrgName()) &&
                condition.apply(criteria.getAddress(), copy.getAddress()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getMail(), copy.getMail()) &&
                condition.apply(criteria.getIsSubOrg(), copy.getIsSubOrg()) &&
                condition.apply(criteria.getDisabled(), copy.getDisabled()) &&
                condition.apply(criteria.getOrganizationLevel(), copy.getOrganizationLevel()) &&
                condition.apply(criteria.getOrganizationType(), copy.getOrganizationType()) &&
                condition.apply(criteria.getRoot(), copy.getRoot()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getParentOrganizationId(), copy.getParentOrganizationId()) &&
                condition.apply(criteria.getChildOrganizationsId(), copy.getChildOrganizationsId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
