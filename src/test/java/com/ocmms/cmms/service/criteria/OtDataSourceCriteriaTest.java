package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OtDataSourceCriteriaTest {

    @Test
    void newOtDataSourceCriteriaHasAllFiltersNullTest() {
        var otDataSourceCriteria = new OtDataSourceCriteria();
        assertThat(otDataSourceCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void otDataSourceCriteriaFluentMethodsCreatesFiltersTest() {
        var otDataSourceCriteria = new OtDataSourceCriteria();

        setAllFilters(otDataSourceCriteria);

        assertThat(otDataSourceCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void otDataSourceCriteriaCopyCreatesNullFilterTest() {
        var otDataSourceCriteria = new OtDataSourceCriteria();
        var copy = otDataSourceCriteria.copy();

        assertThat(otDataSourceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(otDataSourceCriteria)
        );
    }

    @Test
    void otDataSourceCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var otDataSourceCriteria = new OtDataSourceCriteria();
        setAllFilters(otDataSourceCriteria);

        var copy = otDataSourceCriteria.copy();

        assertThat(otDataSourceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(otDataSourceCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var otDataSourceCriteria = new OtDataSourceCriteria();

        assertThat(otDataSourceCriteria).hasToString("OtDataSourceCriteria{}");
    }

    private static void setAllFilters(OtDataSourceCriteria otDataSourceCriteria) {
        otDataSourceCriteria.id();
        otDataSourceCriteria.name();
        otDataSourceCriteria.connectionString();
        otDataSourceCriteria.description();
        otDataSourceCriteria.createdBy();
        otDataSourceCriteria.createdDate();
        otDataSourceCriteria.lastModifiedBy();
        otDataSourceCriteria.lastModifiedDate();
        otDataSourceCriteria.otDeviceId();
        otDataSourceCriteria.distinct();
    }

    private static Condition<OtDataSourceCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getConnectionString()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getOtDeviceId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OtDataSourceCriteria> copyFiltersAre(
        OtDataSourceCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getConnectionString(), copy.getConnectionString()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getOtDeviceId(), copy.getOtDeviceId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
