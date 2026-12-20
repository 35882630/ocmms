package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ProjectResourceStatus;
import com.ocmms.cmms.domain.enumeration.ProjectResourceType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProjectResourceAllocation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProjectResourceAllocationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /project-resource-allocations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectResourceAllocationCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ProjectResourceType
     */
    public static class ProjectResourceTypeFilter extends Filter<ProjectResourceType> {

        public ProjectResourceTypeFilter() {}

        public ProjectResourceTypeFilter(ProjectResourceTypeFilter filter) {
            super(filter);
        }

        @Override
        public ProjectResourceTypeFilter copy() {
            return new ProjectResourceTypeFilter(this);
        }
    }

    /**
     * Class for filtering ProjectResourceStatus
     */
    public static class ProjectResourceStatusFilter extends Filter<ProjectResourceStatus> {

        public ProjectResourceStatusFilter() {}

        public ProjectResourceStatusFilter(ProjectResourceStatusFilter filter) {
            super(filter);
        }

        @Override
        public ProjectResourceStatusFilter copy() {
            return new ProjectResourceStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter allocationCode;

    private ProjectResourceTypeFilter resourceType;

    private StringFilter resourceName;

    private BigDecimalFilter plannedQuantity;

    private BigDecimalFilter actualQuantity;

    private StringFilter unit;

    private BigDecimalFilter plannedHours;

    private BigDecimalFilter actualHours;

    private BigDecimalFilter plannedCost;

    private BigDecimalFilter actualCost;

    private LocalDateFilter assignedFrom;

    private LocalDateFilter assignedTo;

    private ProjectResourceStatusFilter status;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter projectId;

    private LongFilter projectTaskId;

    private LongFilter memberId;

    private LongFilter equipmentId;

    private LongFilter materialInventoryId;

    private Boolean distinct;

    public ProjectResourceAllocationCriteria() {}

    public ProjectResourceAllocationCriteria(ProjectResourceAllocationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.allocationCode = other.optionalAllocationCode().map(StringFilter::copy).orElse(null);
        this.resourceType = other.optionalResourceType().map(ProjectResourceTypeFilter::copy).orElse(null);
        this.resourceName = other.optionalResourceName().map(StringFilter::copy).orElse(null);
        this.plannedQuantity = other.optionalPlannedQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.actualQuantity = other.optionalActualQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.unit = other.optionalUnit().map(StringFilter::copy).orElse(null);
        this.plannedHours = other.optionalPlannedHours().map(BigDecimalFilter::copy).orElse(null);
        this.actualHours = other.optionalActualHours().map(BigDecimalFilter::copy).orElse(null);
        this.plannedCost = other.optionalPlannedCost().map(BigDecimalFilter::copy).orElse(null);
        this.actualCost = other.optionalActualCost().map(BigDecimalFilter::copy).orElse(null);
        this.assignedFrom = other.optionalAssignedFrom().map(LocalDateFilter::copy).orElse(null);
        this.assignedTo = other.optionalAssignedTo().map(LocalDateFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(ProjectResourceStatusFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.projectId = other.optionalProjectId().map(LongFilter::copy).orElse(null);
        this.projectTaskId = other.optionalProjectTaskId().map(LongFilter::copy).orElse(null);
        this.memberId = other.optionalMemberId().map(LongFilter::copy).orElse(null);
        this.equipmentId = other.optionalEquipmentId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProjectResourceAllocationCriteria copy() {
        return new ProjectResourceAllocationCriteria(this);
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

    public StringFilter getAllocationCode() {
        return allocationCode;
    }

    public Optional<StringFilter> optionalAllocationCode() {
        return Optional.ofNullable(allocationCode);
    }

    public StringFilter allocationCode() {
        if (allocationCode == null) {
            setAllocationCode(new StringFilter());
        }
        return allocationCode;
    }

    public void setAllocationCode(StringFilter allocationCode) {
        this.allocationCode = allocationCode;
    }

    public ProjectResourceTypeFilter getResourceType() {
        return resourceType;
    }

    public Optional<ProjectResourceTypeFilter> optionalResourceType() {
        return Optional.ofNullable(resourceType);
    }

    public ProjectResourceTypeFilter resourceType() {
        if (resourceType == null) {
            setResourceType(new ProjectResourceTypeFilter());
        }
        return resourceType;
    }

    public void setResourceType(ProjectResourceTypeFilter resourceType) {
        this.resourceType = resourceType;
    }

    public StringFilter getResourceName() {
        return resourceName;
    }

    public Optional<StringFilter> optionalResourceName() {
        return Optional.ofNullable(resourceName);
    }

    public StringFilter resourceName() {
        if (resourceName == null) {
            setResourceName(new StringFilter());
        }
        return resourceName;
    }

    public void setResourceName(StringFilter resourceName) {
        this.resourceName = resourceName;
    }

    public BigDecimalFilter getPlannedQuantity() {
        return plannedQuantity;
    }

    public Optional<BigDecimalFilter> optionalPlannedQuantity() {
        return Optional.ofNullable(plannedQuantity);
    }

    public BigDecimalFilter plannedQuantity() {
        if (plannedQuantity == null) {
            setPlannedQuantity(new BigDecimalFilter());
        }
        return plannedQuantity;
    }

    public void setPlannedQuantity(BigDecimalFilter plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public BigDecimalFilter getActualQuantity() {
        return actualQuantity;
    }

    public Optional<BigDecimalFilter> optionalActualQuantity() {
        return Optional.ofNullable(actualQuantity);
    }

    public BigDecimalFilter actualQuantity() {
        if (actualQuantity == null) {
            setActualQuantity(new BigDecimalFilter());
        }
        return actualQuantity;
    }

    public void setActualQuantity(BigDecimalFilter actualQuantity) {
        this.actualQuantity = actualQuantity;
    }

    public StringFilter getUnit() {
        return unit;
    }

    public Optional<StringFilter> optionalUnit() {
        return Optional.ofNullable(unit);
    }

    public StringFilter unit() {
        if (unit == null) {
            setUnit(new StringFilter());
        }
        return unit;
    }

    public void setUnit(StringFilter unit) {
        this.unit = unit;
    }

    public BigDecimalFilter getPlannedHours() {
        return plannedHours;
    }

    public Optional<BigDecimalFilter> optionalPlannedHours() {
        return Optional.ofNullable(plannedHours);
    }

    public BigDecimalFilter plannedHours() {
        if (plannedHours == null) {
            setPlannedHours(new BigDecimalFilter());
        }
        return plannedHours;
    }

    public void setPlannedHours(BigDecimalFilter plannedHours) {
        this.plannedHours = plannedHours;
    }

    public BigDecimalFilter getActualHours() {
        return actualHours;
    }

    public Optional<BigDecimalFilter> optionalActualHours() {
        return Optional.ofNullable(actualHours);
    }

    public BigDecimalFilter actualHours() {
        if (actualHours == null) {
            setActualHours(new BigDecimalFilter());
        }
        return actualHours;
    }

    public void setActualHours(BigDecimalFilter actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimalFilter getPlannedCost() {
        return plannedCost;
    }

    public Optional<BigDecimalFilter> optionalPlannedCost() {
        return Optional.ofNullable(plannedCost);
    }

    public BigDecimalFilter plannedCost() {
        if (plannedCost == null) {
            setPlannedCost(new BigDecimalFilter());
        }
        return plannedCost;
    }

    public void setPlannedCost(BigDecimalFilter plannedCost) {
        this.plannedCost = plannedCost;
    }

    public BigDecimalFilter getActualCost() {
        return actualCost;
    }

    public Optional<BigDecimalFilter> optionalActualCost() {
        return Optional.ofNullable(actualCost);
    }

    public BigDecimalFilter actualCost() {
        if (actualCost == null) {
            setActualCost(new BigDecimalFilter());
        }
        return actualCost;
    }

    public void setActualCost(BigDecimalFilter actualCost) {
        this.actualCost = actualCost;
    }

    public LocalDateFilter getAssignedFrom() {
        return assignedFrom;
    }

    public Optional<LocalDateFilter> optionalAssignedFrom() {
        return Optional.ofNullable(assignedFrom);
    }

    public LocalDateFilter assignedFrom() {
        if (assignedFrom == null) {
            setAssignedFrom(new LocalDateFilter());
        }
        return assignedFrom;
    }

    public void setAssignedFrom(LocalDateFilter assignedFrom) {
        this.assignedFrom = assignedFrom;
    }

    public LocalDateFilter getAssignedTo() {
        return assignedTo;
    }

    public Optional<LocalDateFilter> optionalAssignedTo() {
        return Optional.ofNullable(assignedTo);
    }

    public LocalDateFilter assignedTo() {
        if (assignedTo == null) {
            setAssignedTo(new LocalDateFilter());
        }
        return assignedTo;
    }

    public void setAssignedTo(LocalDateFilter assignedTo) {
        this.assignedTo = assignedTo;
    }

    public ProjectResourceStatusFilter getStatus() {
        return status;
    }

    public Optional<ProjectResourceStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public ProjectResourceStatusFilter status() {
        if (status == null) {
            setStatus(new ProjectResourceStatusFilter());
        }
        return status;
    }

    public void setStatus(ProjectResourceStatusFilter status) {
        this.status = status;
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

    public LongFilter getMemberId() {
        return memberId;
    }

    public Optional<LongFilter> optionalMemberId() {
        return Optional.ofNullable(memberId);
    }

    public LongFilter memberId() {
        if (memberId == null) {
            setMemberId(new LongFilter());
        }
        return memberId;
    }

    public void setMemberId(LongFilter memberId) {
        this.memberId = memberId;
    }

    public LongFilter getEquipmentId() {
        return equipmentId;
    }

    public Optional<LongFilter> optionalEquipmentId() {
        return Optional.ofNullable(equipmentId);
    }

    public LongFilter equipmentId() {
        if (equipmentId == null) {
            setEquipmentId(new LongFilter());
        }
        return equipmentId;
    }

    public void setEquipmentId(LongFilter equipmentId) {
        this.equipmentId = equipmentId;
    }

    public LongFilter getMaterialInventoryId() {
        return materialInventoryId;
    }

    public Optional<LongFilter> optionalMaterialInventoryId() {
        return Optional.ofNullable(materialInventoryId);
    }

    public LongFilter materialInventoryId() {
        if (materialInventoryId == null) {
            setMaterialInventoryId(new LongFilter());
        }
        return materialInventoryId;
    }

    public void setMaterialInventoryId(LongFilter materialInventoryId) {
        this.materialInventoryId = materialInventoryId;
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
        final ProjectResourceAllocationCriteria that = (ProjectResourceAllocationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(allocationCode, that.allocationCode) &&
            Objects.equals(resourceType, that.resourceType) &&
            Objects.equals(resourceName, that.resourceName) &&
            Objects.equals(plannedQuantity, that.plannedQuantity) &&
            Objects.equals(actualQuantity, that.actualQuantity) &&
            Objects.equals(unit, that.unit) &&
            Objects.equals(plannedHours, that.plannedHours) &&
            Objects.equals(actualHours, that.actualHours) &&
            Objects.equals(plannedCost, that.plannedCost) &&
            Objects.equals(actualCost, that.actualCost) &&
            Objects.equals(assignedFrom, that.assignedFrom) &&
            Objects.equals(assignedTo, that.assignedTo) &&
            Objects.equals(status, that.status) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(projectId, that.projectId) &&
            Objects.equals(projectTaskId, that.projectTaskId) &&
            Objects.equals(memberId, that.memberId) &&
            Objects.equals(equipmentId, that.equipmentId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            allocationCode,
            resourceType,
            resourceName,
            plannedQuantity,
            actualQuantity,
            unit,
            plannedHours,
            actualHours,
            plannedCost,
            actualCost,
            assignedFrom,
            assignedTo,
            status,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            projectId,
            projectTaskId,
            memberId,
            equipmentId,
            materialInventoryId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectResourceAllocationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalAllocationCode().map(f -> "allocationCode=" + f + ", ").orElse("") +
            optionalResourceType().map(f -> "resourceType=" + f + ", ").orElse("") +
            optionalResourceName().map(f -> "resourceName=" + f + ", ").orElse("") +
            optionalPlannedQuantity().map(f -> "plannedQuantity=" + f + ", ").orElse("") +
            optionalActualQuantity().map(f -> "actualQuantity=" + f + ", ").orElse("") +
            optionalUnit().map(f -> "unit=" + f + ", ").orElse("") +
            optionalPlannedHours().map(f -> "plannedHours=" + f + ", ").orElse("") +
            optionalActualHours().map(f -> "actualHours=" + f + ", ").orElse("") +
            optionalPlannedCost().map(f -> "plannedCost=" + f + ", ").orElse("") +
            optionalActualCost().map(f -> "actualCost=" + f + ", ").orElse("") +
            optionalAssignedFrom().map(f -> "assignedFrom=" + f + ", ").orElse("") +
            optionalAssignedTo().map(f -> "assignedTo=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalProjectId().map(f -> "projectId=" + f + ", ").orElse("") +
            optionalProjectTaskId().map(f -> "projectTaskId=" + f + ", ").orElse("") +
            optionalMemberId().map(f -> "memberId=" + f + ", ").orElse("") +
            optionalEquipmentId().map(f -> "equipmentId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
