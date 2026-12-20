package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class WorkPermitPpeCriteriaTest {

    @Test
    void newWorkPermitPpeCriteriaHasAllFiltersNullTest() {
        var workPermitPpeCriteria = new WorkPermitPpeCriteria();
        assertThat(workPermitPpeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void workPermitPpeCriteriaFluentMethodsCreatesFiltersTest() {
        var workPermitPpeCriteria = new WorkPermitPpeCriteria();

        setAllFilters(workPermitPpeCriteria);

        assertThat(workPermitPpeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void workPermitPpeCriteriaCopyCreatesNullFilterTest() {
        var workPermitPpeCriteria = new WorkPermitPpeCriteria();
        var copy = workPermitPpeCriteria.copy();

        assertThat(workPermitPpeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(workPermitPpeCriteria)
        );
    }

    @Test
    void workPermitPpeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var workPermitPpeCriteria = new WorkPermitPpeCriteria();
        setAllFilters(workPermitPpeCriteria);

        var copy = workPermitPpeCriteria.copy();

        assertThat(workPermitPpeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(workPermitPpeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var workPermitPpeCriteria = new WorkPermitPpeCriteria();

        assertThat(workPermitPpeCriteria).hasToString("WorkPermitPpeCriteria{}");
    }

    private static void setAllFilters(WorkPermitPpeCriteria workPermitPpeCriteria) {
        workPermitPpeCriteria.id();
        workPermitPpeCriteria.quantityRequired();
        workPermitPpeCriteria.verified();
        workPermitPpeCriteria.verificationNote();
        workPermitPpeCriteria.verifiedAt();
        workPermitPpeCriteria.createdBy();
        workPermitPpeCriteria.createdDate();
        workPermitPpeCriteria.lastModifiedBy();
        workPermitPpeCriteria.lastModifiedDate();
        workPermitPpeCriteria.workPermitId();
        workPermitPpeCriteria.ppeTypeId();
        workPermitPpeCriteria.verifiedById();
        workPermitPpeCriteria.distinct();
    }

    private static Condition<WorkPermitPpeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getQuantityRequired()) &&
                condition.apply(criteria.getVerified()) &&
                condition.apply(criteria.getVerificationNote()) &&
                condition.apply(criteria.getVerifiedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkPermitId()) &&
                condition.apply(criteria.getPpeTypeId()) &&
                condition.apply(criteria.getVerifiedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<WorkPermitPpeCriteria> copyFiltersAre(
        WorkPermitPpeCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getQuantityRequired(), copy.getQuantityRequired()) &&
                condition.apply(criteria.getVerified(), copy.getVerified()) &&
                condition.apply(criteria.getVerificationNote(), copy.getVerificationNote()) &&
                condition.apply(criteria.getVerifiedAt(), copy.getVerifiedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getWorkPermitId(), copy.getWorkPermitId()) &&
                condition.apply(criteria.getPpeTypeId(), copy.getPpeTypeId()) &&
                condition.apply(criteria.getVerifiedById(), copy.getVerifiedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
