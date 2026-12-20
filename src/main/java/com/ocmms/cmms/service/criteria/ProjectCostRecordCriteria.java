package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectCostStatus;
import com.ocmms.cmms.domain.enumeration.ProjectCostType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProjectCostRecord} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectCostRecordResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /project-cost-records?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectCostRecordCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectCostType
     */
    public static class ProjectCostTypeFilter extends Filter<ProjectCostType> {

        public ProjectCostTypeFilter() {}

        public ProjectCostTypeFilter(ProjectCostTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProjectCostTypeFilter copy() {
            return new ProjectCostTypeFilter(this);
        }
    }

    /**
     * Class for filtering ProjectCostStatus
     */
    public static class ProjectCostStatusFilter extends Filter<ProjectCostStatus> {

        public ProjectCostStatusFilter() {}

        public ProjectCostStatusFilter(ProjectCostStatusFilter filter) {
            super(filter);
        }

        @Override
        public ProjectCostStatusFilter copy() {
            return new ProjectCostStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter costCode;

    private ProjectCostTypeFilter costType;

    private LocalDateFilter incurredAt;

    private BigDecimalFilter amount;

    private BigDecimalFilter taxAmount;

    private StringFilter invoiceNumber;

    private StringFilter vendorName;

    private StringFilter description;

    private ProjectCostStatusFilter status;

    private ZonedDateTimeFilter recordedAt;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter projectId;

    private LongFilter projectTaskId;

    private LongFilter resourceAllocationId;

    private LongFilter currencyId;

    private LongFilter approvedById;

    private Boolean distinct;

    public ProjectCostRecordCriteria() {}

    public ProjectCostRecordCriteria(ProjectCostRecordCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.costCode = other.optionalCostCode().map(StringFilter::copy).orElse(null);
        this.costType = other.optionalCostType().map(ProjectCostTypeFilter::copy).orElse(null);
        this.incurredAt = other.optionalIncurredAt().map(LocalDateFilter::copy).orElse(null);
        this.amount = other.optionalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.taxAmount = other.optionalTaxAmount().map(BigDecimalFilter::copy).orElse(null);
        this.invoiceNumber = other.optionalInvoiceNumber().map(StringFilter::copy).orElse(null);
        this.vendorName = other.optionalVendorName().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ProjectCostStatusFilter::copy).orElse(null);
        this.recordedAt = other.optionalRecordedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.projectId = other.optionalProjectId().map(LongFilter::copy).orElse(null);
        this.projectTaskId = other.optionalProjectTaskId().map(LongFilter::copy).orElse(null);
        this.resourceAllocationId = other.optionalResourceAllocationId().map(LongFilter::copy).orElse(null);
        this.currencyId = other.optionalCurrencyId().map(LongFilter::copy).orElse(null);
        this.approvedById = other.optionalApprovedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectCostRecordCriteria copy() {
        return new ProjectCostRecordCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getCostCode() {
        return costCode;
    }

    public Optional<StringFilter> optionalCostCode() {
        return Optional.ofNullable(costCode);
    }

    public StringFilter costCode() {
        if (costCode == null) {
            setCostCode(new StringFilter());
        }
        return costCode;
    }

    public void setCostCode(StringFilter costCode) {
        this.costCode = costCode;
    }

    public ProjectCostTypeFilter getCostType() {
        return costType;
    }

    public Optional<ProjectCostTypeFilter> optionalCostType() {
        return Optional.ofNullable(costType);
    }

    public ProjectCostTypeFilter costType() {
        if (costType == null) {
            setCostType(new ProjectCostTypeFilter());
        }
        return costType;
    }

    public void setCostType(ProjectCostTypeFilter costType) {
        this.costType = costType;
    }

    public LocalDateFilter getIncurredAt() {
        return incurredAt;
    }

    public Optional<LocalDateFilter> optionalIncurredAt() {
        return Optional.ofNullable(incurredAt);
    }

    public LocalDateFilter incurredAt() {
        if (incurredAt == null) {
            setIncurredAt(new LocalDateFilter());
        }
        return incurredAt;
    }

    public void setIncurredAt(LocalDateFilter incurredAt) {
        this.incurredAt = incurredAt;
    }

    public BigDecimalFilter getAmount() {
        return amount;
    }

    public Optional<BigDecimalFilter> optionalAmount() {
        return Optional.ofNullable(amount);
    }

    public BigDecimalFilter amount() {
        if (amount == null) {
            setAmount(new BigDecimalFilter());
        }
        return amount;
    }

    public void setAmount(BigDecimalFilter amount) {
        this.amount = amount;
    }

    public BigDecimalFilter getTaxAmount() {
        return taxAmount;
    }

    public Optional<BigDecimalFilter> optionalTaxAmount() {
        return Optional.ofNullable(taxAmount);
    }

    public BigDecimalFilter taxAmount() {
        if (taxAmount == null) {
            setTaxAmount(new BigDecimalFilter());
        }
        return taxAmount;
    }

    public void setTaxAmount(BigDecimalFilter taxAmount) {
        this.taxAmount = taxAmount;
    }

    public StringFilter getInvoiceNumber() {
        return invoiceNumber;
    }

    public Optional<StringFilter> optionalInvoiceNumber() {
        return Optional.ofNullable(invoiceNumber);
    }

    public StringFilter invoiceNumber() {
        if (invoiceNumber == null) {
            setInvoiceNumber(new StringFilter());
        }
        return invoiceNumber;
    }

    public void setInvoiceNumber(StringFilter invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public StringFilter getVendorName() {
        return vendorName;
    }

    public Optional<StringFilter> optionalVendorName() {
        return Optional.ofNullable(vendorName);
    }

    public StringFilter vendorName() {
        if (vendorName == null) {
            setVendorName(new StringFilter());
        }
        return vendorName;
    }

    public void setVendorName(StringFilter vendorName) {
        this.vendorName = vendorName;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public ProjectCostStatusFilter getStatus() {
        return status;
    }

    public Optional<ProjectCostStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ProjectCostStatusFilter status() {
        if (status == null) {
            setStatus(new ProjectCostStatusFilter());
        }
        return status;
    }

    public void setStatus(ProjectCostStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getRecordedAt() {
        return recordedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalRecordedAt() {
        return Optional.ofNullable(recordedAt);
    }

    public ZonedDateTimeFilter recordedAt() {
        if (recordedAt == null) {
            setRecordedAt(new ZonedDateTimeFilter());
        }
        return recordedAt;
    }

    public void setRecordedAt(ZonedDateTimeFilter recordedAt) {
        this.recordedAt = recordedAt;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getProjectId() {
        return projectId;
    }

    public Optional<LongFilter> optionalProjectId() {
        return Optional.ofNullable(projectId);
    }

    public LongFilter projectId() {
        if (projectId == null) {
            setProjectId(new LongFilter());
        }
        return projectId;
    }

    public void setProjectId(LongFilter projectId) {
        this.projectId = projectId;
    }

    public LongFilter getProjectTaskId() {
        return projectTaskId;
    }

    public Optional<LongFilter> optionalProjectTaskId() {
        return Optional.ofNullable(projectTaskId);
    }

    public LongFilter projectTaskId() {
        if (projectTaskId == null) {
            setProjectTaskId(new LongFilter());
        }
        return projectTaskId;
    }

    public void setProjectTaskId(LongFilter projectTaskId) {
        this.projectTaskId = projectTaskId;
    }

    public LongFilter getResourceAllocationId() {
        return resourceAllocationId;
    }

    public Optional<LongFilter> optionalResourceAllocationId() {
        return Optional.ofNullable(resourceAllocationId);
    }

    public LongFilter resourceAllocationId() {
        if (resourceAllocationId == null) {
            setResourceAllocationId(new LongFilter());
        }
        return resourceAllocationId;
    }

    public void setResourceAllocationId(LongFilter resourceAllocationId) {
        this.resourceAllocationId = resourceAllocationId;
    }

    public LongFilter getCurrencyId() {
        return currencyId;
    }

    public Optional<LongFilter> optionalCurrencyId() {
        return Optional.ofNullable(currencyId);
    }

    public LongFilter currencyId() {
        if (currencyId == null) {
            setCurrencyId(new LongFilter());
        }
        return currencyId;
    }

    public void setCurrencyId(LongFilter currencyId) {
        this.currencyId = currencyId;
    }

    public LongFilter getApprovedById() {
        return approvedById;
    }

    public Optional<LongFilter> optionalApprovedById() {
        return Optional.ofNullable(approvedById);
    }

    public LongFilter approvedById() {
        if (approvedById == null) {
            setApprovedById(new LongFilter());
        }
        return approvedById;
    }

    public void setApprovedById(LongFilter approvedById) {
        this.approvedById = approvedById;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ProjectCostRecordCriteria that = (ProjectCostRecordCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(costCode, that.costCode) &&
            Objects.equals(costType, that.costType) &&
            Objects.equals(incurredAt, that.incurredAt) &&
            Objects.equals(amount, that.amount) &&
            Objects.equals(taxAmount, that.taxAmount) &&
            Objects.equals(invoiceNumber, that.invoiceNumber) &&
            Objects.equals(vendorName, that.vendorName) &&
            Objects.equals(description, that.description) &&
            Objects.equals(status, that.status) &&
            Objects.equals(recordedAt, that.recordedAt) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(projectId, that.projectId) &&
            Objects.equals(projectTaskId, that.projectTaskId) &&
            Objects.equals(resourceAllocationId, that.resourceAllocationId) &&
            Objects.equals(currencyId, that.currencyId) &&
            Objects.equals(approvedById, that.approvedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            costCode,
            costType,
            incurredAt,
            amount,
            taxAmount,
            invoiceNumber,
            vendorName,
            description,
            status,
            recordedAt,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            projectId,
            projectTaskId,
            resourceAllocationId,
            currencyId,
            approvedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectCostRecordCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCostCode().map(f -> "costCode=" + f + ", ").orElse("") +
            optionalCostType().map(f -> "costType=" + f + ", ").orElse("") +
            optionalIncurredAt().map(f -> "incurredAt=" + f + ", ").orElse("") +
            optionalAmount().map(f -> "amount=" + f + ", ").orElse("") +
            optionalTaxAmount().map(f -> "taxAmount=" + f + ", ").orElse("") +
            optionalInvoiceNumber().map(f -> "invoiceNumber=" + f + ", ").orElse("") +
            optionalVendorName().map(f -> "vendorName=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalRecordedAt().map(f -> "recordedAt=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProjectId().map(f -> "projectId=" + f + ", ").orElse("") +
            optionalProjectTaskId().map(f -> "projectTaskId=" + f + ", ").orElse("") +
            optionalResourceAllocationId().map(f -> "resourceAllocationId=" + f + ", ").orElse("") +
            optionalCurrencyId().map(f -> "currencyId=" + f + ", ").orElse("") +
            optionalApprovedById().map(f -> "approvedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
