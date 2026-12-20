package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PlantSectionCriteriaTest {

    @Test
    void newPlantSectionCriteriaHasAllFiltersNullTest() {
        var plantSectionCriteria = new PlantSectionCriteria();
        assertThat(plantSectionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void plantSectionCriteriaFluentMethodsCreatesFiltersTest() {
        var plantSectionCriteria = new PlantSectionCriteria();

        setAllFilters(plantSectionCriteria);

        assertThat(plantSectionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void plantSectionCriteriaCopyCreatesNullFilterTest() {
        var plantSectionCriteria = new PlantSectionCriteria();
        var copy = plantSectionCriteria.copy();

        assertThat(plantSectionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(plantSectionCriteria)
        );
    }

    @Test
    void plantSectionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var plantSectionCriteria = new PlantSectionCriteria();
        setAllFilters(plantSectionCriteria);

        var copy = plantSectionCriteria.copy();

        assertThat(plantSectionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(plantSectionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var plantSectionCriteria = new PlantSectionCriteria();

        assertThat(plantSectionCriteria).hasToString("PlantSectionCriteria{}");
    }

    private static void setAllFilters(PlantSectionCriteria plantSectionCriteria) {
        plantSectionCriteria.id();
        plantSectionCriteria.description();
        plantSectionCriteria.code();
        plantSectionCriteria.sectionPhoneNumber();
        plantSectionCriteria.memo();
        plantSectionCriteria.createdBy();
        plantSectionCriteria.createdDate();
        plantSectionCriteria.lastModifiedBy();
        plantSectionCriteria.lastModifiedDate();
        plantSectionCriteria.organizationId();
        plantSectionCriteria.distinct();
    }

    private static Condition<PlantSectionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getSectionPhoneNumber()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PlantSectionCriteria> copyFiltersAre(
        PlantSectionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getSectionPhoneNumber(), copy.getSectionPhoneNumber()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
