package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class RewardRecognitionCriteriaTest {

    @Test
    void newRewardRecognitionCriteriaHasAllFiltersNullTest() {
        var rewardRecognitionCriteria = new RewardRecognitionCriteria();
        assertThat(rewardRecognitionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void rewardRecognitionCriteriaFluentMethodsCreatesFiltersTest() {
        var rewardRecognitionCriteria = new RewardRecognitionCriteria();

        setAllFilters(rewardRecognitionCriteria);

        assertThat(rewardRecognitionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void rewardRecognitionCriteriaCopyCreatesNullFilterTest() {
        var rewardRecognitionCriteria = new RewardRecognitionCriteria();
        var copy = rewardRecognitionCriteria.copy();

        assertThat(rewardRecognitionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(rewardRecognitionCriteria)
        );
    }

    @Test
    void rewardRecognitionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var rewardRecognitionCriteria = new RewardRecognitionCriteria();
        setAllFilters(rewardRecognitionCriteria);

        var copy = rewardRecognitionCriteria.copy();

        assertThat(rewardRecognitionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(rewardRecognitionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var rewardRecognitionCriteria = new RewardRecognitionCriteria();

        assertThat(rewardRecognitionCriteria).hasToString("RewardRecognitionCriteria{}");
    }

    private static void setAllFilters(RewardRecognitionCriteria rewardRecognitionCriteria) {
        rewardRecognitionCriteria.id();
        rewardRecognitionCriteria.description();
        rewardRecognitionCriteria.department();
        rewardRecognitionCriteria.avatar();
        rewardRecognitionCriteria.enabled();
        rewardRecognitionCriteria.memo();
        rewardRecognitionCriteria.createdBy();
        rewardRecognitionCriteria.createdDate();
        rewardRecognitionCriteria.lastModifiedBy();
        rewardRecognitionCriteria.lastModifiedDate();
        rewardRecognitionCriteria.memberId();
        rewardRecognitionCriteria.releaseId();
        rewardRecognitionCriteria.distinct();
    }

    private static Condition<RewardRecognitionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getDepartment()) &&
                condition.apply(criteria.getAvatar()) &&
                condition.apply(criteria.getEnabled()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMemberId()) &&
                condition.apply(criteria.getReleaseId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<RewardRecognitionCriteria> copyFiltersAre(
        RewardRecognitionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getDepartment(), copy.getDepartment()) &&
                condition.apply(criteria.getAvatar(), copy.getAvatar()) &&
                condition.apply(criteria.getEnabled(), copy.getEnabled()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMemberId(), copy.getMemberId()) &&
                condition.apply(criteria.getReleaseId(), copy.getReleaseId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
