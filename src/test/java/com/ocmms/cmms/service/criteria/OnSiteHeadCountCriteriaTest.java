package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OnSiteHeadCountCriteriaTest {

    @Test
    void newOnSiteHeadCountCriteriaHasAllFiltersNullTest() {
        var onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();
        assertThat(onSiteHeadCountCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void onSiteHeadCountCriteriaFluentMethodsCreatesFiltersTest() {
        var onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();

        setAllFilters(onSiteHeadCountCriteria);

        assertThat(onSiteHeadCountCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void onSiteHeadCountCriteriaCopyCreatesNullFilterTest() {
        var onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();
        var copy = onSiteHeadCountCriteria.copy();

        assertThat(onSiteHeadCountCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(onSiteHeadCountCriteria)
        );
    }

    @Test
    void onSiteHeadCountCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();
        setAllFilters(onSiteHeadCountCriteria);

        var copy = onSiteHeadCountCriteria.copy();

        assertThat(onSiteHeadCountCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(onSiteHeadCountCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var onSiteHeadCountCriteria = new OnSiteHeadCountCriteria();

        assertThat(onSiteHeadCountCriteria).hasToString("OnSiteHeadCountCriteria{}");
    }

    private static void setAllFilters(OnSiteHeadCountCriteria onSiteHeadCountCriteria) {
        onSiteHeadCountCriteria.id();
        onSiteHeadCountCriteria.orgIndexCode();
        onSiteHeadCountCriteria.orgGroupName();
        onSiteHeadCountCriteria.orgName();
        onSiteHeadCountCriteria.personType();
        onSiteHeadCountCriteria.orgCount();
        onSiteHeadCountCriteria.memo();
        onSiteHeadCountCriteria.createdBy();
        onSiteHeadCountCriteria.createdDate();
        onSiteHeadCountCriteria.lastModifiedBy();
        onSiteHeadCountCriteria.lastModifiedDate();
        onSiteHeadCountCriteria.distinct();
    }

    private static Condition<OnSiteHeadCountCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getOrgIndexCode()) &&
                condition.apply(criteria.getOrgGroupName()) &&
                condition.apply(criteria.getOrgName()) &&
                condition.apply(criteria.getPersonType()) &&
                condition.apply(criteria.getOrgCount()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OnSiteHeadCountCriteria> copyFiltersAre(
        OnSiteHeadCountCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getOrgIndexCode(), copy.getOrgIndexCode()) &&
                condition.apply(criteria.getOrgGroupName(), copy.getOrgGroupName()) &&
                condition.apply(criteria.getOrgName(), copy.getOrgName()) &&
                condition.apply(criteria.getPersonType(), copy.getPersonType()) &&
                condition.apply(criteria.getOrgCount(), copy.getOrgCount()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
