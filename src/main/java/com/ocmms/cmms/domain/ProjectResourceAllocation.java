package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProjectResourceStatus;
import com.ocmms.cmms.domain.enumeration.ProjectResourceType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProjectResourceAllocation.
 */
@Entity
@Table(name = "project_resource_allocation")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectResourceAllocation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "allocation_code", nullable = false, unique = true)
    private String allocationCode;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "resource_type", nullable = false)
    private ProjectResourceType resourceType;

    @NotNull
    @Column(name = "resource_name", nullable = false)
    private String resourceName;

    @Column(name = "planned_quantity", precision = 21, scale = 2)
    private BigDecimal plannedQuantity;

    @Column(name = "actual_quantity", precision = 21, scale = 2)
    private BigDecimal actualQuantity;

    @Column(name = "unit")
    private String unit;

    @Column(name = "planned_hours", precision = 21, scale = 2)
    private BigDecimal plannedHours;

    @Column(name = "actual_hours", precision = 21, scale = 2)
    private BigDecimal actualHours;

    @Column(name = "planned_cost", precision = 21, scale = 2)
    private BigDecimal plannedCost;

    @Column(name = "actual_cost", precision = 21, scale = 2)
    private BigDecimal actualCost;

    @Column(name = "assigned_from")
    private LocalDate assignedFrom;

    @Column(name = "assigned_to")
    private LocalDate assignedTo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectResourceStatus status;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "manufacturer",
            "plantSection",
            "equipmentCategory",
            "equipmentType",
            "plantLocation",
            "weightUom",
            "procurementInformation",
            "ehssCriticalType",
            "regulatoryType",
            "equipmentStatus",
            "owner",
            "fixedAsset",
            "materialInventory",
            "workTasks",
        },
        allowSetters = true
    )
    private Equipment equipment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "owner",
            "abcIndicator",
            "unitOfMeasure",
            "materialType",
            "materialDiscipline",
            "materialCategory",
            "instockType",
            "unspscCode",
            "materialInstocks",
        },
        allowSetters = true
    )
    private MaterialInventory materialInventory;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectResourceAllocation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAllocationCode() {
        return this.allocationCode;
    }

    public ProjectResourceAllocation allocationCode(String allocationCode) {
        this.setAllocationCode(allocationCode);
        return this;
    }

    public void setAllocationCode(String allocationCode) {
        this.allocationCode = allocationCode;
    }

    public ProjectResourceType getResourceType() {
        return this.resourceType;
    }

    public ProjectResourceAllocation resourceType(ProjectResourceType resourceType) {
        this.setResourceType(resourceType);
        return this;
    }

    public void setResourceType(ProjectResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public String getResourceName() {
        return this.resourceName;
    }

    public ProjectResourceAllocation resourceName(String resourceName) {
        this.setResourceName(resourceName);
        return this;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public BigDecimal getPlannedQuantity() {
        return this.plannedQuantity;
    }

    public ProjectResourceAllocation plannedQuantity(BigDecimal plannedQuantity) {
        this.setPlannedQuantity(plannedQuantity);
        return this;
    }

    public void setPlannedQuantity(BigDecimal plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public BigDecimal getActualQuantity() {
        return this.actualQuantity;
    }

    public ProjectResourceAllocation actualQuantity(BigDecimal actualQuantity) {
        this.setActualQuantity(actualQuantity);
        return this;
    }

    public void setActualQuantity(BigDecimal actualQuantity) {
        this.actualQuantity = actualQuantity;
    }

    public String getUnit() {
        return this.unit;
    }

    public ProjectResourceAllocation unit(String unit) {
        this.setUnit(unit);
        return this;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getPlannedHours() {
        return this.plannedHours;
    }

    public ProjectResourceAllocation plannedHours(BigDecimal plannedHours) {
        this.setPlannedHours(plannedHours);
        return this;
    }

    public void setPlannedHours(BigDecimal plannedHours) {
        this.plannedHours = plannedHours;
    }

    public BigDecimal getActualHours() {
        return this.actualHours;
    }

    public ProjectResourceAllocation actualHours(BigDecimal actualHours) {
        this.setActualHours(actualHours);
        return this;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getPlannedCost() {
        return this.plannedCost;
    }

    public ProjectResourceAllocation plannedCost(BigDecimal plannedCost) {
        this.setPlannedCost(plannedCost);
        return this;
    }

    public void setPlannedCost(BigDecimal plannedCost) {
        this.plannedCost = plannedCost;
    }

    public BigDecimal getActualCost() {
        return this.actualCost;
    }

    public ProjectResourceAllocation actualCost(BigDecimal actualCost) {
        this.setActualCost(actualCost);
        return this;
    }

    public void setActualCost(BigDecimal actualCost) {
        this.actualCost = actualCost;
    }

    public LocalDate getAssignedFrom() {
        return this.assignedFrom;
    }

    public ProjectResourceAllocation assignedFrom(LocalDate assignedFrom) {
        this.setAssignedFrom(assignedFrom);
        return this;
    }

    public void setAssignedFrom(LocalDate assignedFrom) {
        this.assignedFrom = assignedFrom;
    }

    public LocalDate getAssignedTo() {
        return this.assignedTo;
    }

    public ProjectResourceAllocation assignedTo(LocalDate assignedTo) {
        this.setAssignedTo(assignedTo);
        return this;
    }

    public void setAssignedTo(LocalDate assignedTo) {
        this.assignedTo = assignedTo;
    }

    public ProjectResourceStatus getStatus() {
        return this.status;
    }

    public ProjectResourceAllocation status(ProjectResourceStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ProjectResourceStatus status) {
        this.status = status;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProjectResourceAllocation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProjectResourceAllocation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProjectResourceAllocation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProjectResourceAllocation lastModifiedDate(Instant lastModifiedDate) {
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

    public ProjectResourceAllocation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Project getProject() {
        return this.project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public ProjectResourceAllocation project(Project project) {
        this.setProject(project);
        return this;
    }

    public ProjectTask getProjectTask() {
        return this.projectTask;
    }

    public void setProjectTask(ProjectTask projectTask) {
        this.projectTask = projectTask;
    }

    public ProjectResourceAllocation projectTask(ProjectTask projectTask) {
        this.setProjectTask(projectTask);
        return this;
    }

    public OrganizationMember getMember() {
        return this.member;
    }

    public void setMember(OrganizationMember organizationMember) {
        this.member = organizationMember;
    }

    public ProjectResourceAllocation member(OrganizationMember organizationMember) {
        this.setMember(organizationMember);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public ProjectResourceAllocation equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public MaterialInventory getMaterialInventory() {
        return this.materialInventory;
    }

    public void setMaterialInventory(MaterialInventory materialInventory) {
        this.materialInventory = materialInventory;
    }

    public ProjectResourceAllocation materialInventory(MaterialInventory materialInventory) {
        this.setMaterialInventory(materialInventory);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectResourceAllocation)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectResourceAllocation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectResourceAllocation{" +
            "id=" + getId() +
            ", allocationCode='" + getAllocationCode() + "'" +
            ", resourceType='" + getResourceType() + "'" +
            ", resourceName='" + getResourceName() + "'" +
            ", plannedQuantity=" + getPlannedQuantity() +
            ", actualQuantity=" + getActualQuantity() +
            ", unit='" + getUnit() + "'" +
            ", plannedHours=" + getPlannedHours() +
            ", actualHours=" + getActualHours() +
            ", plannedCost=" + getPlannedCost() +
            ", actualCost=" + getActualCost() +
            ", assignedFrom='" + getAssignedFrom() + "'" +
            ", assignedTo='" + getAssignedTo() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
