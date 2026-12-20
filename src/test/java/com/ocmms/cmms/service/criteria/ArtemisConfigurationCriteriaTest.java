package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ArtemisConfigurationCriteriaTest {

    @Test
    void newArtemisConfigurationCriteriaHasAllFiltersNullTest() {
        var artemisConfigurationCriteria = new ArtemisConfigurationCriteria();
        assertThat(artemisConfigurationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void artemisConfigurationCriteriaFluentMethodsCreatesFiltersTest() {
        var artemisConfigurationCriteria = new ArtemisConfigurationCriteria();

        setAllFilters(artemisConfigurationCriteria);

        assertThat(artemisConfigurationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void artemisConfigurationCriteriaCopyCreatesNullFilterTest() {
        var artemisConfigurationCriteria = new ArtemisConfigurationCriteria();
        var copy = artemisConfigurationCriteria.copy();

        assertThat(artemisConfigurationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(artemisConfigurationCriteria)
        );
    }

    @Test
    void artemisConfigurationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var artemisConfigurationCriteria = new ArtemisConfigurationCriteria();
        setAllFilters(artemisConfigurationCriteria);

        var copy = artemisConfigurationCriteria.copy();

        assertThat(artemisConfigurationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(artemisConfigurationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var artemisConfigurationCriteria = new ArtemisConfigurationCriteria();

        assertThat(artemisConfigurationCriteria).hasToString("ArtemisConfigurationCriteria{}");
    }

    private static void setAllFilters(ArtemisConfigurationCriteria artemisConfigurationCriteria) {
        artemisConfigurationCriteria.id();
        artemisConfigurationCriteria.path();
        artemisConfigurationCriteria.host();
        artemisConfigurationCriteria.appKey();
        artemisConfigurationCriteria.appSecret();
        artemisConfigurationCriteria.pageSize();
        artemisConfigurationCriteria.enabled();
        artemisConfigurationCriteria.createdBy();
        artemisConfigurationCriteria.createdDate();
        artemisConfigurationCriteria.lastModifiedBy();
        artemisConfigurationCriteria.lastModifiedDate();
        artemisConfigurationCriteria.distinct();
    }

    private static Condition<ArtemisConfigurationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPath()) &&
                condition.apply(criteria.getHost()) &&
                condition.apply(criteria.getAppKey()) &&
                condition.apply(criteria.getAppSecret()) &&
                condition.apply(criteria.getPageSize()) &&
                condition.apply(criteria.getEnabled()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ArtemisConfigurationCriteria> copyFiltersAre(
        ArtemisConfigurationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPath(), copy.getPath()) &&
                condition.apply(criteria.getHost(), copy.getHost()) &&
                condition.apply(criteria.getAppKey(), copy.getAppKey()) &&
                condition.apply(criteria.getAppSecret(), copy.getAppSecret()) &&
                condition.apply(criteria.getPageSize(), copy.getPageSize()) &&
                condition.apply(criteria.getEnabled(), copy.getEnabled()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
