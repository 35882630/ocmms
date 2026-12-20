package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class OtTagConfigurationCriteriaTest {

    @Test
    void newOtTagConfigurationCriteriaHasAllFiltersNullTest() {
        var otTagConfigurationCriteria = new OtTagConfigurationCriteria();
        assertThat(otTagConfigurationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void otTagConfigurationCriteriaFluentMethodsCreatesFiltersTest() {
        var otTagConfigurationCriteria = new OtTagConfigurationCriteria();

        setAllFilters(otTagConfigurationCriteria);

        assertThat(otTagConfigurationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void otTagConfigurationCriteriaCopyCreatesNullFilterTest() {
        var otTagConfigurationCriteria = new OtTagConfigurationCriteria();
        var copy = otTagConfigurationCriteria.copy();

        assertThat(otTagConfigurationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(otTagConfigurationCriteria)
        );
    }

    @Test
    void otTagConfigurationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var otTagConfigurationCriteria = new OtTagConfigurationCriteria();
        setAllFilters(otTagConfigurationCriteria);

        var copy = otTagConfigurationCriteria.copy();

        assertThat(otTagConfigurationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(otTagConfigurationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var otTagConfigurationCriteria = new OtTagConfigurationCriteria();

        assertThat(otTagConfigurationCriteria).hasToString("OtTagConfigurationCriteria{}");
    }

    private static void setAllFilters(OtTagConfigurationCriteria otTagConfigurationCriteria) {
        otTagConfigurationCriteria.id();
        otTagConfigurationCriteria.tagName();
        otTagConfigurationCriteria.tagAddress();
        otTagConfigurationCriteria.tagType();
        otTagConfigurationCriteria.unit();
        otTagConfigurationCriteria.gain();
        otTagConfigurationCriteria.quantity();
        otTagConfigurationCriteria.valueRange();
        otTagConfigurationCriteria.description();
        otTagConfigurationCriteria.singleValue();
        otTagConfigurationCriteria.capacity();
        otTagConfigurationCriteria.dataType();
        otTagConfigurationCriteria.createdBy();
        otTagConfigurationCriteria.createdDate();
        otTagConfigurationCriteria.lastModifiedBy();
        otTagConfigurationCriteria.lastModifiedDate();
        otTagConfigurationCriteria.dataSourceId();
        otTagConfigurationCriteria.distinct();
    }

    private static Condition<OtTagConfigurationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTagName()) &&
                condition.apply(criteria.getTagAddress()) &&
                condition.apply(criteria.getTagType()) &&
                condition.apply(criteria.getUnit()) &&
                condition.apply(criteria.getGain()) &&
                condition.apply(criteria.getQuantity()) &&
                condition.apply(criteria.getValueRange()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getSingleValue()) &&
                condition.apply(criteria.getCapacity()) &&
                condition.apply(criteria.getDataType()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDataSourceId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<OtTagConfigurationCriteria> copyFiltersAre(
        OtTagConfigurationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTagName(), copy.getTagName()) &&
                condition.apply(criteria.getTagAddress(), copy.getTagAddress()) &&
                condition.apply(criteria.getTagType(), copy.getTagType()) &&
                condition.apply(criteria.getUnit(), copy.getUnit()) &&
                condition.apply(criteria.getGain(), copy.getGain()) &&
                condition.apply(criteria.getQuantity(), copy.getQuantity()) &&
                condition.apply(criteria.getValueRange(), copy.getValueRange()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getSingleValue(), copy.getSingleValue()) &&
                condition.apply(criteria.getCapacity(), copy.getCapacity()) &&
                condition.apply(criteria.getDataType(), copy.getDataType()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDataSourceId(), copy.getDataSourceId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
