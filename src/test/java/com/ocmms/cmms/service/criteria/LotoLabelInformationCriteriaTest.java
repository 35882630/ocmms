package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class LotoLabelInformationCriteriaTest {

    @Test
    void newLotoLabelInformationCriteriaHasAllFiltersNullTest() {
        var lotoLabelInformationCriteria = new LotoLabelInformationCriteria();
        assertThat(lotoLabelInformationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void lotoLabelInformationCriteriaFluentMethodsCreatesFiltersTest() {
        var lotoLabelInformationCriteria = new LotoLabelInformationCriteria();

        setAllFilters(lotoLabelInformationCriteria);

        assertThat(lotoLabelInformationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void lotoLabelInformationCriteriaCopyCreatesNullFilterTest() {
        var lotoLabelInformationCriteria = new LotoLabelInformationCriteria();
        var copy = lotoLabelInformationCriteria.copy();

        assertThat(lotoLabelInformationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoLabelInformationCriteria)
        );
    }

    @Test
    void lotoLabelInformationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var lotoLabelInformationCriteria = new LotoLabelInformationCriteria();
        setAllFilters(lotoLabelInformationCriteria);

        var copy = lotoLabelInformationCriteria.copy();

        assertThat(lotoLabelInformationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoLabelInformationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var lotoLabelInformationCriteria = new LotoLabelInformationCriteria();

        assertThat(lotoLabelInformationCriteria).hasToString("LotoLabelInformationCriteria{}");
    }

    private static void setAllFilters(LotoLabelInformationCriteria lotoLabelInformationCriteria) {
        lotoLabelInformationCriteria.id();
        lotoLabelInformationCriteria.barContent();
        lotoLabelInformationCriteria.lotoTag();
        lotoLabelInformationCriteria.nextReviewDate();
        lotoLabelInformationCriteria.note();
        lotoLabelInformationCriteria.deviceDescription();
        lotoLabelInformationCriteria.location();
        lotoLabelInformationCriteria.memo();
        lotoLabelInformationCriteria.status();
        lotoLabelInformationCriteria.developedDate();
        lotoLabelInformationCriteria.reviewedDate();
        lotoLabelInformationCriteria.processComment();
        lotoLabelInformationCriteria.releasedDate();
        lotoLabelInformationCriteria.version();
        lotoLabelInformationCriteria.createdBy();
        lotoLabelInformationCriteria.createdDate();
        lotoLabelInformationCriteria.lastModifiedBy();
        lotoLabelInformationCriteria.lastModifiedDate();
        lotoLabelInformationCriteria.developedById();
        lotoLabelInformationCriteria.reviewedById();
        lotoLabelInformationCriteria.releasedById();
        lotoLabelInformationCriteria.lotoGeneralInformationId();
        lotoLabelInformationCriteria.lotoHazardousPointId();
        lotoLabelInformationCriteria.distinct();
    }

    private static Condition<LotoLabelInformationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getBarContent()) &&
                condition.apply(criteria.getLotoTag()) &&
                condition.apply(criteria.getNextReviewDate()) &&
                condition.apply(criteria.getNote()) &&
                condition.apply(criteria.getDeviceDescription()) &&
                condition.apply(criteria.getLocation()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getDevelopedDate()) &&
                condition.apply(criteria.getReviewedDate()) &&
                condition.apply(criteria.getProcessComment()) &&
                condition.apply(criteria.getReleasedDate()) &&
                condition.apply(criteria.getVersion()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDevelopedById()) &&
                condition.apply(criteria.getReviewedById()) &&
                condition.apply(criteria.getReleasedById()) &&
                condition.apply(criteria.getLotoGeneralInformationId()) &&
                condition.apply(criteria.getLotoHazardousPointId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<LotoLabelInformationCriteria> copyFiltersAre(
        LotoLabelInformationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getBarContent(), copy.getBarContent()) &&
                condition.apply(criteria.getLotoTag(), copy.getLotoTag()) &&
                condition.apply(criteria.getNextReviewDate(), copy.getNextReviewDate()) &&
                condition.apply(criteria.getNote(), copy.getNote()) &&
                condition.apply(criteria.getDeviceDescription(), copy.getDeviceDescription()) &&
                condition.apply(criteria.getLocation(), copy.getLocation()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getDevelopedDate(), copy.getDevelopedDate()) &&
                condition.apply(criteria.getReviewedDate(), copy.getReviewedDate()) &&
                condition.apply(criteria.getProcessComment(), copy.getProcessComment()) &&
                condition.apply(criteria.getReleasedDate(), copy.getReleasedDate()) &&
                condition.apply(criteria.getVersion(), copy.getVersion()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDevelopedById(), copy.getDevelopedById()) &&
                condition.apply(criteria.getReviewedById(), copy.getReviewedById()) &&
                condition.apply(criteria.getReleasedById(), copy.getReleasedById()) &&
                condition.apply(criteria.getLotoGeneralInformationId(), copy.getLotoGeneralInformationId()) &&
                condition.apply(criteria.getLotoHazardousPointId(), copy.getLotoHazardousPointId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
