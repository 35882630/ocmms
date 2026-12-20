package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ShortMessageCriteriaTest {

    @Test
    void newShortMessageCriteriaHasAllFiltersNullTest() {
        var shortMessageCriteria = new ShortMessageCriteria();
        assertThat(shortMessageCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void shortMessageCriteriaFluentMethodsCreatesFiltersTest() {
        var shortMessageCriteria = new ShortMessageCriteria();

        setAllFilters(shortMessageCriteria);

        assertThat(shortMessageCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void shortMessageCriteriaCopyCreatesNullFilterTest() {
        var shortMessageCriteria = new ShortMessageCriteria();
        var copy = shortMessageCriteria.copy();

        assertThat(shortMessageCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(shortMessageCriteria)
        );
    }

    @Test
    void shortMessageCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var shortMessageCriteria = new ShortMessageCriteria();
        setAllFilters(shortMessageCriteria);

        var copy = shortMessageCriteria.copy();

        assertThat(shortMessageCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(shortMessageCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var shortMessageCriteria = new ShortMessageCriteria();

        assertThat(shortMessageCriteria).hasToString("ShortMessageCriteria{}");
    }

    private static void setAllFilters(ShortMessageCriteria shortMessageCriteria) {
        shortMessageCriteria.id();
        shortMessageCriteria.message();
        shortMessageCriteria.messageType();
        shortMessageCriteria.enabled();
        shortMessageCriteria.startDay();
        shortMessageCriteria.endDate();
        shortMessageCriteria.memo();
        shortMessageCriteria.createdBy();
        shortMessageCriteria.createdDate();
        shortMessageCriteria.lastModifiedBy();
        shortMessageCriteria.lastModifiedDate();
        shortMessageCriteria.submitterId();
        shortMessageCriteria.approverId();
        shortMessageCriteria.distinct();
    }

    private static Condition<ShortMessageCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getMessage()) &&
                condition.apply(criteria.getMessageType()) &&
                condition.apply(criteria.getEnabled()) &&
                condition.apply(criteria.getStartDay()) &&
                condition.apply(criteria.getEndDate()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getSubmitterId()) &&
                condition.apply(criteria.getApproverId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ShortMessageCriteria> copyFiltersAre(
        ShortMessageCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getMessage(), copy.getMessage()) &&
                condition.apply(criteria.getMessageType(), copy.getMessageType()) &&
                condition.apply(criteria.getEnabled(), copy.getEnabled()) &&
                condition.apply(criteria.getStartDay(), copy.getStartDay()) &&
                condition.apply(criteria.getEndDate(), copy.getEndDate()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getSubmitterId(), copy.getSubmitterId()) &&
                condition.apply(criteria.getApproverId(), copy.getApproverId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
