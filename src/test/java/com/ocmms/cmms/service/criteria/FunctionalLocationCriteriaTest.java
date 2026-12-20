package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FunctionalLocationCriteriaTest {

    @Test
    void newFunctionalLocationCriteriaHasAllFiltersNullTest() {
        var functionalLocationCriteria = new FunctionalLocationCriteria();
        assertThat(functionalLocationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void functionalLocationCriteriaFluentMethodsCreatesFiltersTest() {
        var functionalLocationCriteria = new FunctionalLocationCriteria();

        setAllFilters(functionalLocationCriteria);

        assertThat(functionalLocationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void functionalLocationCriteriaCopyCreatesNullFilterTest() {
        var functionalLocationCriteria = new FunctionalLocationCriteria();
        var copy = functionalLocationCriteria.copy();

        assertThat(functionalLocationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(functionalLocationCriteria)
        );
    }

    @Test
    void functionalLocationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var functionalLocationCriteria = new FunctionalLocationCriteria();
        setAllFilters(functionalLocationCriteria);

        var copy = functionalLocationCriteria.copy();

        assertThat(functionalLocationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(functionalLocationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var functionalLocationCriteria = new FunctionalLocationCriteria();

        assertThat(functionalLocationCriteria).hasToString("FunctionalLocationCriteria{}");
    }

    private static void setAllFilters(FunctionalLocationCriteria functionalLocationCriteria) {
        functionalLocationCriteria.id();
        functionalLocationCriteria.root();
        functionalLocationCriteria.tag();
        functionalLocationCriteria.description();
        functionalLocationCriteria.memo();
        functionalLocationCriteria.createdBy();
        functionalLocationCriteria.createdDate();
        functionalLocationCriteria.lastModifiedBy();
        functionalLocationCriteria.lastModifiedDate();
        functionalLocationCriteria.abcIndicatorId();
        functionalLocationCriteria.organizationId();
        functionalLocationCriteria.plantSectionId();
        functionalLocationCriteria.plantLocationId();
        functionalLocationCriteria.ownerId();
        functionalLocationCriteria.parentLocationId();
        functionalLocationCriteria.workTaskId();
        functionalLocationCriteria.distinct();
    }

    private static Condition<FunctionalLocationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRoot()) &&
                condition.apply(criteria.getTag()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getAbcIndicatorId()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getPlantSectionId()) &&
                condition.apply(criteria.getPlantLocationId()) &&
                condition.apply(criteria.getOwnerId()) &&
                condition.apply(criteria.getParentLocationId()) &&
                condition.apply(criteria.getWorkTaskId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FunctionalLocationCriteria> copyFiltersAre(
        FunctionalLocationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRoot(), copy.getRoot()) &&
                condition.apply(criteria.getTag(), copy.getTag()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getAbcIndicatorId(), copy.getAbcIndicatorId()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getPlantSectionId(), copy.getPlantSectionId()) &&
                condition.apply(criteria.getPlantLocationId(), copy.getPlantLocationId()) &&
                condition.apply(criteria.getOwnerId(), copy.getOwnerId()) &&
                condition.apply(criteria.getParentLocationId(), copy.getParentLocationId()) &&
                condition.apply(criteria.getWorkTaskId(), copy.getWorkTaskId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
