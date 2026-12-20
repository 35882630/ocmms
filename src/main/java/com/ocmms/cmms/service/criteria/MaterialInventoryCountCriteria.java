package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryStatus;
import com.ocmms.cmms.domain.enumeration.FixedAssetInventoryType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MaterialInventoryCount} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MaterialInventoryCountResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /material-inventory-counts?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryCountCriteria implements Serializable, Criteria {

    /**
     * Class for filtering FixedAssetInventoryType
     */
    public static class FixedAssetInventoryTypeFilter extends Filter<FixedAssetInventoryType> {

        public FixedAssetInventoryTypeFilter() {}

        public FixedAssetInventoryTypeFilter(FixedAssetInventoryTypeFilter filter) {
            super(filter);
        }

        @Override
        public FixedAssetInventoryTypeFilter copy() {
            return new FixedAssetInventoryTypeFilter(this);
        }
    }

    /**
     * Class for filtering FixedAssetInventoryStatus
     */
    public static class FixedAssetInventoryStatusFilter extends Filter<FixedAssetInventoryStatus> {

        public FixedAssetInventoryStatusFilter() {}

        public FixedAssetInventoryStatusFilter(FixedAssetInventoryStatusFilter filter) {
            super(filter);
        }

        @Override
        public FixedAssetInventoryStatusFilter copy() {
            return new FixedAssetInventoryStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter inventoryCode;

    private StringFilter name;

    private FixedAssetInventoryTypeFilter inventoryType;

    private FixedAssetInventoryStatusFilter status;

    private StringFilter scopeDescription;

    private LocalDateFilter inventoryDate;

    private ZonedDateTimeFilter plannedStart;

    private ZonedDateTimeFilter plannedFinish;

    private ZonedDateTimeFilter startedAt;

    private ZonedDateTimeFilter submittedAt;

    private ZonedDateTimeFilter approvedAt;

    private ZonedDateTimeFilter closedAt;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter coordinatorId;

    private LongFilter approvedById;

    private Boolean distinct;

    public MaterialInventoryCountCriteria() {}

    public MaterialInventoryCountCriteria(MaterialInventoryCountCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.inventoryCode = other.optionalInventoryCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.inventoryType = other.optionalInventoryType().map(FixedAssetInventoryTypeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(FixedAssetInventoryStatusFilter::copy).orElse(null);
        this.scopeDescription = other.optionalScopeDescription().map(StringFilter::copy).orElse(null);
        this.inventoryDate = other.optionalInventoryDate().map(LocalDateFilter::copy).orElse(null);
        this.plannedStart = other.optionalPlannedStart().map(ZonedDateTimeFilter::copy).orElse(null);
        this.plannedFinish = other.optionalPlannedFinish().map(ZonedDateTimeFilter::copy).orElse(null);
        this.startedAt = other.optionalStartedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.submittedAt = other.optionalSubmittedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.approvedAt = other.optionalApprovedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.closedAt = other.optionalClosedAt().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.coordinatorId = other.optionalCoordinatorId().map(LongFilter::copy).orElse(null);
        this.approvedById = other.optionalApprovedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MaterialInventoryCountCriteria copy() {
        return new MaterialInventoryCountCriteria(this);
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

    public StringFilter getInventoryCode() {
        return inventoryCode;
    }

    public Optional<StringFilter> optionalInventoryCode() {
        return Optional.ofNullable(inventoryCode);
    }

    public StringFilter inventoryCode() {
        if (inventoryCode == null) {
            setInventoryCode(new StringFilter());
        }
        return inventoryCode;
    }

    public void setInventoryCode(StringFilter inventoryCode) {
        this.inventoryCode = inventoryCode;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public FixedAssetInventoryTypeFilter getInventoryType() {
        return inventoryType;
    }

    public Optional<FixedAssetInventoryTypeFilter> optionalInventoryType() {
        return Optional.ofNullable(inventoryType);
    }

    public FixedAssetInventoryTypeFilter inventoryType() {
        if (inventoryType == null) {
            setInventoryType(new FixedAssetInventoryTypeFilter());
        }
        return inventoryType;
    }

    public void setInventoryType(FixedAssetInventoryTypeFilter inventoryType) {
        this.inventoryType = inventoryType;
    }

    public FixedAssetInventoryStatusFilter getStatus() {
        return status;
    }

    public Optional<FixedAssetInventoryStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public FixedAssetInventoryStatusFilter status() {
        if (status == null) {
            setStatus(new FixedAssetInventoryStatusFilter());
        }
        return status;
    }

    public void setStatus(FixedAssetInventoryStatusFilter status) {
        this.status = status;
    }

    public StringFilter getScopeDescription() {
        return scopeDescription;
    }

    public Optional<StringFilter> optionalScopeDescription() {
        return Optional.ofNullable(scopeDescription);
    }

    public StringFilter scopeDescription() {
        if (scopeDescription == null) {
            setScopeDescription(new StringFilter());
        }
        return scopeDescription;
    }

    public void setScopeDescription(StringFilter scopeDescription) {
        this.scopeDescription = scopeDescription;
    }

    public LocalDateFilter getInventoryDate() {
        return inventoryDate;
    }

    public Optional<LocalDateFilter> optionalInventoryDate() {
        return Optional.ofNullable(inventoryDate);
    }

    public LocalDateFilter inventoryDate() {
        if (inventoryDate == null) {
            setInventoryDate(new LocalDateFilter());
        }
        return inventoryDate;
    }

    public void setInventoryDate(LocalDateFilter inventoryDate) {
        this.inventoryDate = inventoryDate;
    }

    public ZonedDateTimeFilter getPlannedStart() {
        return plannedStart;
    }

    public Optional<ZonedDateTimeFilter> optionalPlannedStart() {
        return Optional.ofNullable(plannedStart);
    }

    public ZonedDateTimeFilter plannedStart() {
        if (plannedStart == null) {
            setPlannedStart(new ZonedDateTimeFilter());
        }
        return plannedStart;
    }

    public void setPlannedStart(ZonedDateTimeFilter plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTimeFilter getPlannedFinish() {
        return plannedFinish;
    }

    public Optional<ZonedDateTimeFilter> optionalPlannedFinish() {
        return Optional.ofNullable(plannedFinish);
    }

    public ZonedDateTimeFilter plannedFinish() {
        if (plannedFinish == null) {
            setPlannedFinish(new ZonedDateTimeFilter());
        }
        return plannedFinish;
    }

    public void setPlannedFinish(ZonedDateTimeFilter plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public ZonedDateTimeFilter getStartedAt() {
        return startedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalStartedAt() {
        return Optional.ofNullable(startedAt);
    }

    public ZonedDateTimeFilter startedAt() {
        if (startedAt == null) {
            setStartedAt(new ZonedDateTimeFilter());
        }
        return startedAt;
    }

    public void setStartedAt(ZonedDateTimeFilter startedAt) {
        this.startedAt = startedAt;
    }

    public ZonedDateTimeFilter getSubmittedAt() {
        return submittedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalSubmittedAt() {
        return Optional.ofNullable(submittedAt);
    }

    public ZonedDateTimeFilter submittedAt() {
        if (submittedAt == null) {
            setSubmittedAt(new ZonedDateTimeFilter());
        }
        return submittedAt;
    }

    public void setSubmittedAt(ZonedDateTimeFilter submittedAt) {
        this.submittedAt = submittedAt;
    }

    public ZonedDateTimeFilter getApprovedAt() {
        return approvedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalApprovedAt() {
        return Optional.ofNullable(approvedAt);
    }

    public ZonedDateTimeFilter approvedAt() {
        if (approvedAt == null) {
            setApprovedAt(new ZonedDateTimeFilter());
        }
        return approvedAt;
    }

    public void setApprovedAt(ZonedDateTimeFilter approvedAt) {
        this.approvedAt = approvedAt;
    }

    public ZonedDateTimeFilter getClosedAt() {
        return closedAt;
    }

    public Optional<ZonedDateTimeFilter> optionalClosedAt() {
        return Optional.ofNullable(closedAt);
    }

    public ZonedDateTimeFilter closedAt() {
        if (closedAt == null) {
            setClosedAt(new ZonedDateTimeFilter());
        }
        return closedAt;
    }

    public void setClosedAt(ZonedDateTimeFilter closedAt) {
        this.closedAt = closedAt;
    }

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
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

    public LongFilter getCoordinatorId() {
        return coordinatorId;
    }

    public Optional<LongFilter> optionalCoordinatorId() {
        return Optional.ofNullable(coordinatorId);
    }

    public LongFilter coordinatorId() {
        if (coordinatorId == null) {
            setCoordinatorId(new LongFilter());
        }
        return coordinatorId;
    }

    public void setCoordinatorId(LongFilter coordinatorId) {
        this.coordinatorId = coordinatorId;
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
        final MaterialInventoryCountCriteria that = (MaterialInventoryCountCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(inventoryCode, that.inventoryCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(inventoryType, that.inventoryType) &&
            Objects.equals(status, that.status) &&
            Objects.equals(scopeDescription, that.scopeDescription) &&
            Objects.equals(inventoryDate, that.inventoryDate) &&
            Objects.equals(plannedStart, that.plannedStart) &&
            Objects.equals(plannedFinish, that.plannedFinish) &&
            Objects.equals(startedAt, that.startedAt) &&
            Objects.equals(submittedAt, that.submittedAt) &&
            Objects.equals(approvedAt, that.approvedAt) &&
            Objects.equals(closedAt, that.closedAt) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(coordinatorId, that.coordinatorId) &&
            Objects.equals(approvedById, that.approvedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            inventoryCode,
            name,
            inventoryType,
            status,
            scopeDescription,
            inventoryDate,
            plannedStart,
            plannedFinish,
            startedAt,
            submittedAt,
            approvedAt,
            closedAt,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            coordinatorId,
            approvedById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryCountCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalInventoryCode().map(f -> "inventoryCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalInventoryType().map(f -> "inventoryType=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalScopeDescription().map(f -> "scopeDescription=" + f + ", ").orElse("") +
            optionalInventoryDate().map(f -> "inventoryDate=" + f + ", ").orElse("") +
            optionalPlannedStart().map(f -> "plannedStart=" + f + ", ").orElse("") +
            optionalPlannedFinish().map(f -> "plannedFinish=" + f + ", ").orElse("") +
            optionalStartedAt().map(f -> "startedAt=" + f + ", ").orElse("") +
            optionalSubmittedAt().map(f -> "submittedAt=" + f + ", ").orElse("") +
            optionalApprovedAt().map(f -> "approvedAt=" + f + ", ").orElse("") +
            optionalClosedAt().map(f -> "closedAt=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalCoordinatorId().map(f -> "coordinatorId=" + f + ", ").orElse("") +
            optionalApprovedById().map(f -> "approvedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
