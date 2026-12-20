package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AccessControlDoorCriteriaTest {

    @Test
    void newAccessControlDoorCriteriaHasAllFiltersNullTest() {
        var accessControlDoorCriteria = new AccessControlDoorCriteria();
        assertThat(accessControlDoorCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void accessControlDoorCriteriaFluentMethodsCreatesFiltersTest() {
        var accessControlDoorCriteria = new AccessControlDoorCriteria();

        setAllFilters(accessControlDoorCriteria);

        assertThat(accessControlDoorCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void accessControlDoorCriteriaCopyCreatesNullFilterTest() {
        var accessControlDoorCriteria = new AccessControlDoorCriteria();
        var copy = accessControlDoorCriteria.copy();

        assertThat(accessControlDoorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(accessControlDoorCriteria)
        );
    }

    @Test
    void accessControlDoorCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var accessControlDoorCriteria = new AccessControlDoorCriteria();
        setAllFilters(accessControlDoorCriteria);

        var copy = accessControlDoorCriteria.copy();

        assertThat(accessControlDoorCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(accessControlDoorCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var accessControlDoorCriteria = new AccessControlDoorCriteria();

        assertThat(accessControlDoorCriteria).hasToString("AccessControlDoorCriteria{}");
    }

    private static void setAllFilters(AccessControlDoorCriteria accessControlDoorCriteria) {
        accessControlDoorCriteria.id();
        accessControlDoorCriteria.doorIndexCode();
        accessControlDoorCriteria.doorName();
        accessControlDoorCriteria.memo();
        accessControlDoorCriteria.description();
        accessControlDoorCriteria.functionType();
        accessControlDoorCriteria.inAndOutType();
        accessControlDoorCriteria.createdBy();
        accessControlDoorCriteria.createdDate();
        accessControlDoorCriteria.lastModifiedBy();
        accessControlDoorCriteria.lastModifiedDate();
        accessControlDoorCriteria.distinct();
    }

    private static Condition<AccessControlDoorCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDoorIndexCode()) &&
                condition.apply(criteria.getDoorName()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getFunctionType()) &&
                condition.apply(criteria.getInAndOutType()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AccessControlDoorCriteria> copyFiltersAre(
        AccessControlDoorCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDoorIndexCode(), copy.getDoorIndexCode()) &&
                condition.apply(criteria.getDoorName(), copy.getDoorName()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getFunctionType(), copy.getFunctionType()) &&
                condition.apply(criteria.getInAndOutType(), copy.getInAndOutType()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
