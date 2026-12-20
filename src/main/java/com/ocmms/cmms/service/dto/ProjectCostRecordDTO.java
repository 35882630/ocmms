package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectCostStatus;
import com.ocmms.cmms.domain.enumeration.ProjectCostType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProjectCostRecord} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectCostRecordDTO implements Serializable {

    private Long id;

    @NotNull
    private String costCode;

    @NotNull
    private ProjectCostType costType;

    @NotNull
    private LocalDate incurredAt;

    @NotNull
    private BigDecimal amount;

    private BigDecimal taxAmount;

    private String invoiceNumber;

    private String vendorName;

    private String description;

    @NotNull
    private ProjectCostStatus status;

    @NotNull
    private ZonedDateTime recordedAt;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProjectDTO project;

    private ProjectTaskDTO projectTask;

    private ProjectResourceAllocationDTO resourceAllocation;

    @NotNull
    private CurrencyDTO currency;

    private OrganizationMemberDTO approvedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCostCode() {
        return costCode;
    }

    public void setCostCode(String costCode) {
        this.costCode = costCode;
    }

    public ProjectCostType getCostType() {
        return costType;
    }

    public void setCostType(ProjectCostType costType) {
        this.costType = costType;
    }

    public LocalDate getIncurredAt() {
        return incurredAt;
    }

    public void setIncurredAt(LocalDate incurredAt) {
        this.incurredAt = incurredAt;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectCostStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectCostStatus status) {
        this.status = status;
    }

    public ZonedDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public ProjectDTO getProject() {
        return project;
    }

    public void setProject(ProjectDTO project) {
        this.project = project;
    }

    public ProjectTaskDTO getProjectTask() {
        return projectTask;
    }

    public void setProjectTask(ProjectTaskDTO projectTask) {
        this.projectTask = projectTask;
    }

    public ProjectResourceAllocationDTO getResourceAllocation() {
        return resourceAllocation;
    }

    public void setResourceAllocation(ProjectResourceAllocationDTO resourceAllocation) {
        this.resourceAllocation = resourceAllocation;
    }

    public CurrencyDTO getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyDTO currency) {
        this.currency = currency;
    }

    public OrganizationMemberDTO getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(OrganizationMemberDTO approvedBy) {
        this.approvedBy = approvedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectCostRecordDTO)) {
            return false;
        }

        ProjectCostRecordDTO projectCostRecordDTO = (ProjectCostRecordDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectCostRecordDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectCostRecordDTO{" +
            "id=" + getId() +
            ", costCode='" + getCostCode() + "'" +
            ", costType='" + getCostType() + "'" +
            ", incurredAt='" + getIncurredAt() + "'" +
            ", amount=" + getAmount() +
            ", taxAmount=" + getTaxAmount() +
            ", invoiceNumber='" + getInvoiceNumber() + "'" +
            ", vendorName='" + getVendorName() + "'" +
            ", description='" + getDescription() + "'" +
            ", status='" + getStatus() + "'" +
            ", recordedAt='" + getRecordedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", project=" + getProject() +
            ", projectTask=" + getProjectTask() +
            ", resourceAllocation=" + getResourceAllocation() +
            ", currency=" + getCurrency() +
            ", approvedBy=" + getApprovedBy() +
            "}";
    }
}
