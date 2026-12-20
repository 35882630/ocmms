package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class InstockTypeCriteriaTest {

    @Test
    void newInstockTypeCriteriaHasAllFiltersNullTest() {
        var instockTypeCriteria = new InstockTypeCriteria();
        assertThat(instockTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void instockTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var instockTypeCriteria = new InstockTypeCriteria();

        setAllFilters(instockTypeCriteria);

        assertThat(instockTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void instockTypeCriteriaCopyCreatesNullFilterTest() {
        var instockTypeCriteria = new InstockTypeCriteria();
        var copy = instockTypeCriteria.copy();

        assertThat(instockTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(instockTypeCriteria)
        );
    }

    @Test
    void instockTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var instockTypeCriteria = new InstockTypeCriteria();
        setAllFilters(instockTypeCriteria);

        var copy = instockTypeCriteria.copy();

        assertThat(instockTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(instockTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var instockTypeCriteria = new InstockTypeCriteria();

        assertThat(instockTypeCriteria).hasToString("InstockTypeCriteria{}");
    }

    private static void setAllFilters(InstockTypeCriteria instockTypeCriteria) {
        instockTypeCriteria.id();
        instockTypeCriteria.code();
        instockTypeCriteria.description();
        instockTypeCriteria.createdBy();
        instockTypeCriteria.createdDate();
        instockTypeCriteria.lastModifiedBy();
        instockTypeCriteria.lastModifiedDate();
        instockTypeCriteria.distinct();
    }

    private static Condition<InstockTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<InstockTypeCriteria> copyFiltersAre(InstockTypeCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
