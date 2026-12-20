package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProjectCostRecordCriteriaTest {

    @Test
    void newProjectCostRecordCriteriaHasAllFiltersNullTest() {
        var projectCostRecordCriteria = new ProjectCostRecordCriteria();
        assertThat(projectCostRecordCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void projectCostRecordCriteriaFluentMethodsCreatesFiltersTest() {
        var projectCostRecordCriteria = new ProjectCostRecordCriteria();

        setAllFilters(projectCostRecordCriteria);

        assertThat(projectCostRecordCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void projectCostRecordCriteriaCopyCreatesNullFilterTest() {
        var projectCostRecordCriteria = new ProjectCostRecordCriteria();
        var copy = projectCostRecordCriteria.copy();

        assertThat(projectCostRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(projectCostRecordCriteria)
        );
    }

    @Test
    void projectCostRecordCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var projectCostRecordCriteria = new ProjectCostRecordCriteria();
        setAllFilters(projectCostRecordCriteria);

        var copy = projectCostRecordCriteria.copy();

        assertThat(projectCostRecordCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(projectCostRecordCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var projectCostRecordCriteria = new ProjectCostRecordCriteria();

        assertThat(projectCostRecordCriteria).hasToString("ProjectCostRecordCriteria{}");
    }

    private static void setAllFilters(ProjectCostRecordCriteria projectCostRecordCriteria) {
        projectCostRecordCriteria.id();
        projectCostRecordCriteria.costCode();
        projectCostRecordCriteria.costType();
        projectCostRecordCriteria.incurredAt();
        projectCostRecordCriteria.amount();
        projectCostRecordCriteria.taxAmount();
        projectCostRecordCriteria.invoiceNumber();
        projectCostRecordCriteria.vendorName();
        projectCostRecordCriteria.description();
        projectCostRecordCriteria.status();
        projectCostRecordCriteria.recordedAt();
        projectCostRecordCriteria.createdBy();
        projectCostRecordCriteria.createdDate();
        projectCostRecordCriteria.lastModifiedBy();
        projectCostRecordCriteria.lastModifiedDate();
        projectCostRecordCriteria.projectId();
        projectCostRecordCriteria.projectTaskId();
        projectCostRecordCriteria.resourceAllocationId();
        projectCostRecordCriteria.currencyId();
        projectCostRecordCriteria.approvedById();
        projectCostRecordCriteria.distinct();
    }

    private static Condition<ProjectCostRecordCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCostCode()) &&
                condition.apply(criteria.getCostType()) &&
                condition.apply(criteria.getIncurredAt()) &&
                condition.apply(criteria.getAmount()) &&
                condition.apply(criteria.getTaxAmount()) &&
                condition.apply(criteria.getInvoiceNumber()) &&
                condition.apply(criteria.getVendorName()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getRecordedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId()) &&
                condition.apply(criteria.getProjectTaskId()) &&
                condition.apply(criteria.getResourceAllocationId()) &&
                condition.apply(criteria.getCurrencyId()) &&
                condition.apply(criteria.getApprovedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProjectCostRecordCriteria> copyFiltersAre(
        ProjectCostRecordCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCostCode(), copy.getCostCode()) &&
                condition.apply(criteria.getCostType(), copy.getCostType()) &&
                condition.apply(criteria.getIncurredAt(), copy.getIncurredAt()) &&
                condition.apply(criteria.getAmount(), copy.getAmount()) &&
                condition.apply(criteria.getTaxAmount(), copy.getTaxAmount()) &&
                condition.apply(criteria.getInvoiceNumber(), copy.getInvoiceNumber()) &&
                condition.apply(criteria.getVendorName(), copy.getVendorName()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getRecordedAt(), copy.getRecordedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getProjectId(), copy.getProjectId()) &&
                condition.apply(criteria.getProjectTaskId(), copy.getProjectTaskId()) &&
                condition.apply(criteria.getResourceAllocationId(), copy.getResourceAllocationId()) &&
                condition.apply(criteria.getCurrencyId(), copy.getCurrencyId()) &&
                condition.apply(criteria.getApprovedById(), copy.getApprovedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
