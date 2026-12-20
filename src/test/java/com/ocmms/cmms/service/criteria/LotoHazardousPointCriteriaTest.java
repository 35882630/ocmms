package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class LotoHazardousPointCriteriaTest {

    @Test
    void newLotoHazardousPointCriteriaHasAllFiltersNullTest() {
        var lotoHazardousPointCriteria = new LotoHazardousPointCriteria();
        assertThat(lotoHazardousPointCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void lotoHazardousPointCriteriaFluentMethodsCreatesFiltersTest() {
        var lotoHazardousPointCriteria = new LotoHazardousPointCriteria();

        setAllFilters(lotoHazardousPointCriteria);

        assertThat(lotoHazardousPointCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void lotoHazardousPointCriteriaCopyCreatesNullFilterTest() {
        var lotoHazardousPointCriteria = new LotoHazardousPointCriteria();
        var copy = lotoHazardousPointCriteria.copy();

        assertThat(lotoHazardousPointCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoHazardousPointCriteria)
        );
    }

    @Test
    void lotoHazardousPointCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var lotoHazardousPointCriteria = new LotoHazardousPointCriteria();
        setAllFilters(lotoHazardousPointCriteria);

        var copy = lotoHazardousPointCriteria.copy();

        assertThat(lotoHazardousPointCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(lotoHazardousPointCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var lotoHazardousPointCriteria = new LotoHazardousPointCriteria();

        assertThat(lotoHazardousPointCriteria).hasToString("LotoHazardousPointCriteria{}");
    }

    private static void setAllFilters(LotoHazardousPointCriteria lotoHazardousPointCriteria) {
        lotoHazardousPointCriteria.id();
        lotoHazardousPointCriteria.location();
        lotoHazardousPointCriteria.method();
        lotoHazardousPointCriteria.note();
        lotoHazardousPointCriteria.pointTag();
        lotoHazardousPointCriteria.verification();
        lotoHazardousPointCriteria.energyDimension();
        lotoHazardousPointCriteria.energyRelease();
        lotoHazardousPointCriteria.status();
        lotoHazardousPointCriteria.version();
        lotoHazardousPointCriteria.createdBy();
        lotoHazardousPointCriteria.createdDate();
        lotoHazardousPointCriteria.lastModifiedBy();
        lotoHazardousPointCriteria.lastModifiedDate();
        lotoHazardousPointCriteria.lotoPotentialHazardousId();
        lotoHazardousPointCriteria.developedById();
        lotoHazardousPointCriteria.reviewedById();
        lotoHazardousPointCriteria.releasedById();
        lotoHazardousPointCriteria.lotoLabelInformationId();
        lotoHazardousPointCriteria.distinct();
    }

    private static Condition<LotoHazardousPointCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getLocation()) &&
                condition.apply(criteria.getMethod()) &&
                condition.apply(criteria.getNote()) &&
                condition.apply(criteria.getPointTag()) &&
                condition.apply(criteria.getVerification()) &&
                condition.apply(criteria.getEnergyDimension()) &&
                condition.apply(criteria.getEnergyRelease()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getVersion()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getLotoPotentialHazardousId()) &&
                condition.apply(criteria.getDevelopedById()) &&
                condition.apply(criteria.getReviewedById()) &&
                condition.apply(criteria.getReleasedById()) &&
                condition.apply(criteria.getLotoLabelInformationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<LotoHazardousPointCriteria> copyFiltersAre(
        LotoHazardousPointCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getLocation(), copy.getLocation()) &&
                condition.apply(criteria.getMethod(), copy.getMethod()) &&
                condition.apply(criteria.getNote(), copy.getNote()) &&
                condition.apply(criteria.getPointTag(), copy.getPointTag()) &&
                condition.apply(criteria.getVerification(), copy.getVerification()) &&
                condition.apply(criteria.getEnergyDimension(), copy.getEnergyDimension()) &&
                condition.apply(criteria.getEnergyRelease(), copy.getEnergyRelease()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getVersion(), copy.getVersion()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getLotoPotentialHazardousId(), copy.getLotoPotentialHazardousId()) &&
                condition.apply(criteria.getDevelopedById(), copy.getDevelopedById()) &&
                condition.apply(criteria.getReviewedById(), copy.getReviewedById()) &&
                condition.apply(criteria.getReleasedById(), copy.getReleasedById()) &&
                condition.apply(criteria.getLotoLabelInformationId(), copy.getLotoLabelInformationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
