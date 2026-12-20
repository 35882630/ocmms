package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OtDeviceCriteriaTest {

    @Test
    void newOtDeviceCriteriaHasAllFiltersNullTest() {
        var otDeviceCriteria = new OtDeviceCriteria();
        assertThat(otDeviceCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void otDeviceCriteriaFluentMethodsCreatesFiltersTest() {
        var otDeviceCriteria = new OtDeviceCriteria();

        setAllFilters(otDeviceCriteria);

        assertThat(otDeviceCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void otDeviceCriteriaCopyCreatesNullFilterTest() {
        var otDeviceCriteria = new OtDeviceCriteria();
        var copy = otDeviceCriteria.copy();

        assertThat(otDeviceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(otDeviceCriteria)
        );
    }

    @Test
    void otDeviceCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var otDeviceCriteria = new OtDeviceCriteria();
        setAllFilters(otDeviceCriteria);

        var copy = otDeviceCriteria.copy();

        assertThat(otDeviceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(otDeviceCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var otDeviceCriteria = new OtDeviceCriteria();

        assertThat(otDeviceCriteria).hasToString("OtDeviceCriteria{}");
    }

    private static void setAllFilters(OtDeviceCriteria otDeviceCriteria) {
        otDeviceCriteria.id();
        otDeviceCriteria.description();
        otDeviceCriteria.name();
        otDeviceCriteria.ipAddress();
        otDeviceCriteria.memo();
        otDeviceCriteria.model();
        otDeviceCriteria.location();
        otDeviceCriteria.subnetMask();
        otDeviceCriteria.userName();
        otDeviceCriteria.password();
        otDeviceCriteria.createdBy();
        otDeviceCriteria.createdDate();
        otDeviceCriteria.lastModifiedBy();
        otDeviceCriteria.lastModifiedDate();
        otDeviceCriteria.distinct();
    }

    private static Condition<OtDeviceCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getIpAddress()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getModel()) &&
                condition.apply(criteria.getLocation()) &&
                condition.apply(criteria.getSubnetMask()) &&
                condition.apply(criteria.getUserName()) &&
                condition.apply(criteria.getPassword()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OtDeviceCriteria> copyFiltersAre(OtDeviceCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getIpAddress(), copy.getIpAddress()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getModel(), copy.getModel()) &&
                condition.apply(criteria.getLocation(), copy.getLocation()) &&
                condition.apply(criteria.getSubnetMask(), copy.getSubnetMask()) &&
                condition.apply(criteria.getUserName(), copy.getUserName()) &&
                condition.apply(criteria.getPassword(), copy.getPassword()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
