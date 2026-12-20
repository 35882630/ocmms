package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProjectCostStatus;
import com.ocmms.cmms.domain.enumeration.ProjectCostType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProjectCostRecord.
 */
@Entity
@Table(name = "project_cost_record")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectCostRecord extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "cost_code", nullable = false, unique = true)
    private String costCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "cost_type", nullable = false)
    private ProjectCostType costType;

    @NotNull
    @Column(name = "incurred_at", nullable = false)
    private LocalDate incurredAt;

    @NotNull
    @Column(name = "amount", precision = 21, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "tax_amount", precision = 21, scale = 2)
    private BigDecimal taxAmount;

    @Column(name = "invoice_number")
    private String invoiceNumber;

    @Column(name = "vendor_name")
    private String vendorName;

    @Column(name = "description")
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectCostStatus status;

    @NotNull
    @Column(name = "recorded_at", nullable = false)
    private ZonedDateTime recordedAt;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "manager", "sponsor", "customer" }, allowSetters = true)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "project", "plan", "parent", "assignee", "childrens" }, allowSetters = true)
    private ProjectTask projectTask;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "project", "projectTask", "member", "equipment", "materialInventory" }, allowSetters = true)
    private ProjectResourceAllocation resourceAllocation;

    @ManyToOne(optional = false)
    @NotNull
    private Currency currency;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approvedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectCostRecord id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCostCode() {
        return this.costCode;
    }

    public ProjectCostRecord costCode(String costCode) {
        this.setCostCode(costCode);
        return this;
    }

    public void setCostCode(String costCode) {
        this.costCode = costCode;
    }

    public ProjectCostType getCostType() {
        return this.costType;
    }

    public ProjectCostRecord costType(ProjectCostType costType) {
        this.setCostType(costType);
        return this;
    }

    public void setCostType(ProjectCostType costType) {
        this.costType = costType;
    }

    public LocalDate getIncurredAt() {
        return this.incurredAt;
    }

    public ProjectCostRecord incurredAt(LocalDate incurredAt) {
        this.setIncurredAt(incurredAt);
        return this;
    }

    public void setIncurredAt(LocalDate incurredAt) {
        this.incurredAt = incurredAt;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public ProjectCostRecord amount(BigDecimal amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getTaxAmount() {
        return this.taxAmount;
    }

    public ProjectCostRecord taxAmount(BigDecimal taxAmount) {
        this.setTaxAmount(taxAmount);
        return this;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public ProjectCostRecord invoiceNumber(String invoiceNumber) {
        this.setInvoiceNumber(invoiceNumber);
        return this;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getVendorName() {
        return this.vendorName;
    }

    public ProjectCostRecord vendorName(String vendorName) {
        this.setVendorName(vendorName);
        return this;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getDescription() {
        return this.description;
    }

    public ProjectCostRecord description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectCostStatus getStatus() {
        return this.status;
    }

    public ProjectCostRecord status(ProjectCostStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ProjectCostStatus status) {
        this.status = status;
    }

    public ZonedDateTime getRecordedAt() {
        return this.recordedAt;
    }

    public ProjectCostRecord recordedAt(ZonedDateTime recordedAt) {
        this.setRecordedAt(recordedAt);
        return this;
    }

    public void setRecordedAt(ZonedDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProjectCostRecord createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProjectCostRecord createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProjectCostRecord lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProjectCostRecord lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public ProjectCostRecord setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Project getProject() {
        return this.project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public ProjectCostRecord project(Project project) {
        this.setProject(project);
        return this;
    }

    public ProjectTask getProjectTask() {
        return this.projectTask;
    }

    public void setProjectTask(ProjectTask projectTask) {
        this.projectTask = projectTask;
    }

    public ProjectCostRecord projectTask(ProjectTask projectTask) {
        this.setProjectTask(projectTask);
        return this;
    }

    public ProjectResourceAllocation getResourceAllocation() {
        return this.resourceAllocation;
    }

    public void setResourceAllocation(ProjectResourceAllocation projectResourceAllocation) {
        this.resourceAllocation = projectResourceAllocation;
    }

    public ProjectCostRecord resourceAllocation(ProjectResourceAllocation projectResourceAllocation) {
        this.setResourceAllocation(projectResourceAllocation);
        return this;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public ProjectCostRecord currency(Currency currency) {
        this.setCurrency(currency);
        return this;
    }

    public OrganizationMember getApprovedBy() {
        return this.approvedBy;
    }

    public void setApprovedBy(OrganizationMember organizationMember) {
        this.approvedBy = organizationMember;
    }

    public ProjectCostRecord approvedBy(OrganizationMember organizationMember) {
        this.setApprovedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectCostRecord)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectCostRecord) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectCostRecord{" +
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
            "}";
    }
}
