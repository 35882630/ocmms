package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PpeTypeCriteriaTest {

    @Test
    void newPpeTypeCriteriaHasAllFiltersNullTest() {
        var ppeTypeCriteria = new PpeTypeCriteria();
        assertThat(ppeTypeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void ppeTypeCriteriaFluentMethodsCreatesFiltersTest() {
        var ppeTypeCriteria = new PpeTypeCriteria();

        setAllFilters(ppeTypeCriteria);

        assertThat(ppeTypeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void ppeTypeCriteriaCopyCreatesNullFilterTest() {
        var ppeTypeCriteria = new PpeTypeCriteria();
        var copy = ppeTypeCriteria.copy();

        assertThat(ppeTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(ppeTypeCriteria)
        );
    }

    @Test
    void ppeTypeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var ppeTypeCriteria = new PpeTypeCriteria();
        setAllFilters(ppeTypeCriteria);

        var copy = ppeTypeCriteria.copy();

        assertThat(ppeTypeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(ppeTypeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var ppeTypeCriteria = new PpeTypeCriteria();

        assertThat(ppeTypeCriteria).hasToString("PpeTypeCriteria{}");
    }

    private static void setAllFilters(PpeTypeCriteria ppeTypeCriteria) {
        ppeTypeCriteria.id();
        ppeTypeCriteria.ppeCode();
        ppeTypeCriteria.name();
        ppeTypeCriteria.category();
        ppeTypeCriteria.description();
        ppeTypeCriteria.standard();
        ppeTypeCriteria.active();
        ppeTypeCriteria.createdBy();
        ppeTypeCriteria.createdDate();
        ppeTypeCriteria.lastModifiedBy();
        ppeTypeCriteria.lastModifiedDate();
        ppeTypeCriteria.distinct();
    }

    private static Condition<PpeTypeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPpeCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getCategory()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getStandard()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PpeTypeCriteria> copyFiltersAre(PpeTypeCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPpeCode(), copy.getPpeCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getCategory(), copy.getCategory()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getStandard(), copy.getStandard()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
