package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FixedAssetCriteriaTest {

    @Test
    void newFixedAssetCriteriaHasAllFiltersNullTest() {
        var fixedAssetCriteria = new FixedAssetCriteria();
        assertThat(fixedAssetCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void fixedAssetCriteriaFluentMethodsCreatesFiltersTest() {
        var fixedAssetCriteria = new FixedAssetCriteria();

        setAllFilters(fixedAssetCriteria);

        assertThat(fixedAssetCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void fixedAssetCriteriaCopyCreatesNullFilterTest() {
        var fixedAssetCriteria = new FixedAssetCriteria();
        var copy = fixedAssetCriteria.copy();

        assertThat(fixedAssetCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(fixedAssetCriteria)
        );
    }

    @Test
    void fixedAssetCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var fixedAssetCriteria = new FixedAssetCriteria();
        setAllFilters(fixedAssetCriteria);

        var copy = fixedAssetCriteria.copy();

        assertThat(fixedAssetCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(fixedAssetCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var fixedAssetCriteria = new FixedAssetCriteria();

        assertThat(fixedAssetCriteria).hasToString("FixedAssetCriteria{}");
    }

    private static void setAllFilters(FixedAssetCriteria fixedAssetCriteria) {
        fixedAssetCriteria.id();
        fixedAssetCriteria.assetCode();
        fixedAssetCriteria.description();
        fixedAssetCriteria.localDescription();
        fixedAssetCriteria.acquiredDate();
        fixedAssetCriteria.capitalizedDate();
        fixedAssetCriteria.capitalizedValue();
        fixedAssetCriteria.depreciationYear();
        fixedAssetCriteria.projectNumber();
        fixedAssetCriteria.contract();
        fixedAssetCriteria.department();
        fixedAssetCriteria.location();
        fixedAssetCriteria.room();
        fixedAssetCriteria.memo();
        fixedAssetCriteria.disposedDate();
        fixedAssetCriteria.createdBy();
        fixedAssetCriteria.createdDate();
        fixedAssetCriteria.lastModifiedBy();
        fixedAssetCriteria.lastModifiedDate();
        fixedAssetCriteria.assetStatusId();
        fixedAssetCriteria.assetTypeId();
        fixedAssetCriteria.organizationId();
        fixedAssetCriteria.focalPointId();
        fixedAssetCriteria.capitalizedCurrencyId();
        fixedAssetCriteria.costCenterId();
        fixedAssetCriteria.distinct();
    }

    private static Condition<FixedAssetCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getAssetCode()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getLocalDescription()) &&
                condition.apply(criteria.getAcquiredDate()) &&
                condition.apply(criteria.getCapitalizedDate()) &&
                condition.apply(criteria.getCapitalizedValue()) &&
                condition.apply(criteria.getDepreciationYear()) &&
                condition.apply(criteria.getProjectNumber()) &&
                condition.apply(criteria.getContract()) &&
                condition.apply(criteria.getDepartment()) &&
                condition.apply(criteria.getLocation()) &&
                condition.apply(criteria.getRoom()) &&
                condition.apply(criteria.getMemo()) &&
                condition.apply(criteria.getDisposedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getAssetStatusId()) &&
                condition.apply(criteria.getAssetTypeId()) &&
                condition.apply(criteria.getOrganizationId()) &&
                condition.apply(criteria.getFocalPointId()) &&
                condition.apply(criteria.getCapitalizedCurrencyId()) &&
                condition.apply(criteria.getCostCenterId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FixedAssetCriteria> copyFiltersAre(FixedAssetCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getAssetCode(), copy.getAssetCode()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getLocalDescription(), copy.getLocalDescription()) &&
                condition.apply(criteria.getAcquiredDate(), copy.getAcquiredDate()) &&
                condition.apply(criteria.getCapitalizedDate(), copy.getCapitalizedDate()) &&
                condition.apply(criteria.getCapitalizedValue(), copy.getCapitalizedValue()) &&
                condition.apply(criteria.getDepreciationYear(), copy.getDepreciationYear()) &&
                condition.apply(criteria.getProjectNumber(), copy.getProjectNumber()) &&
                condition.apply(criteria.getContract(), copy.getContract()) &&
                condition.apply(criteria.getDepartment(), copy.getDepartment()) &&
                condition.apply(criteria.getLocation(), copy.getLocation()) &&
                condition.apply(criteria.getRoom(), copy.getRoom()) &&
                condition.apply(criteria.getMemo(), copy.getMemo()) &&
                condition.apply(criteria.getDisposedDate(), copy.getDisposedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getAssetStatusId(), copy.getAssetStatusId()) &&
                condition.apply(criteria.getAssetTypeId(), copy.getAssetTypeId()) &&
                condition.apply(criteria.getOrganizationId(), copy.getOrganizationId()) &&
                condition.apply(criteria.getFocalPointId(), copy.getFocalPointId()) &&
                condition.apply(criteria.getCapitalizedCurrencyId(), copy.getCapitalizedCurrencyId()) &&
                condition.apply(criteria.getCostCenterId(), copy.getCostCenterId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
