package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectResourceStatus;
import com.ocmms.cmms.domain.enumeration.ProjectResourceType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProjectResourceAllocation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectResourceAllocationDTO implements Serializable {

    private Long id;

    @NotNull
    private String allocationCode;

    @NotNull
    private ProjectResourceType resourceType;

    @NotNull
    private String resourceName;

    private BigDecimal plannedQuantity;

    private BigDecimal actualQuantity;

    private String unit;

    private BigDecimal plannedHours;

    private BigDecimal actualHours;

    private BigDecimal plannedCost;

    private BigDecimal actualCost;

    private LocalDate assignedFrom;

    private LocalDate assignedTo;

    @NotNull
    private ProjectResourceStatus status;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private ProjectDTO project;

    private ProjectTaskDTO projectTask;

    private OrganizationMemberDTO member;

    private EquipmentDTO equipment;

    private MaterialInventoryDTO materialInventory;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAllocationCode() {
        return allocationCode;
    }

    public void setAllocationCode(String allocationCode) {
        this.allocationCode = allocationCode;
    }

    public ProjectResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(ProjectResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public BigDecimal getPlannedQuantity() {
        return plannedQuantity;
    }

    public void setPlannedQuantity(BigDecimal plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public BigDecimal getActualQuantity() {
        return actualQuantity;
    }

    public void setActualQuantity(BigDecimal actualQuantity) {
        this.actualQuantity = actualQuantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getPlannedHours() {
        return plannedHours;
    }

    public void setPlannedHours(BigDecimal plannedHours) {
        this.plannedHours = plannedHours;
    }

    public BigDecimal getActualHours() {
        return actualHours;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getPlannedCost() {
        return plannedCost;
    }

    public void setPlannedCost(BigDecimal plannedCost) {
        this.plannedCost = plannedCost;
    }

    public BigDecimal getActualCost() {
        return actualCost;
    }

    public void setActualCost(BigDecimal actualCost) {
        this.actualCost = actualCost;
    }

    public LocalDate getAssignedFrom() {
        return assignedFrom;
    }

    public void setAssignedFrom(LocalDate assignedFrom) {
        this.assignedFrom = assignedFrom;
    }

    public LocalDate getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(LocalDate assignedTo) {
        this.assignedTo = assignedTo;
    }

    public ProjectResourceStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectResourceStatus status) {
        this.status = status;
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

    public OrganizationMemberDTO getMember() {
        return member;
    }

    public void setMember(OrganizationMemberDTO member) {
        this.member = member;
    }

    public EquipmentDTO getEquipment() {
        return equipment;
    }

    public void setEquipment(EquipmentDTO equipment) {
        this.equipment = equipment;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectResourceAllocationDTO)) {
            return false;
        }

        ProjectResourceAllocationDTO projectResourceAllocationDTO = (ProjectResourceAllocationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectResourceAllocationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectResourceAllocationDTO{" +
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
            ", project=" + getProject() +
            ", projectTask=" + getProjectTask() +
            ", member=" + getMember() +
            ", equipment=" + getEquipment() +
            ", materialInventory=" + getMaterialInventory() +
            "}";
    }
}
