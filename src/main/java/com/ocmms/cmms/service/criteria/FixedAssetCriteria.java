package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.FixedAsset} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.FixedAssetResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /fixed-assets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FixedAssetCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter assetCode;

    private StringFilter description;

    private StringFilter localDescription;

    private LocalDateFilter acquiredDate;

    private LocalDateFilter capitalizedDate;

    private BigDecimalFilter capitalizedValue;

    private IntegerFilter depreciationYear;

    private StringFilter projectNumber;

    private StringFilter contract;

    private StringFilter department;

    private StringFilter location;

    private StringFilter room;

    private StringFilter memo;

    private LocalDateFilter disposedDate;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter assetStatusId;

    private LongFilter assetTypeId;

    private LongFilter organizationId;

    private LongFilter focalPointId;

    private LongFilter capitalizedCurrencyId;

    private LongFilter costCenterId;

    private Boolean distinct;

    public FixedAssetCriteria() {}

    public FixedAssetCriteria(FixedAssetCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.assetCode = other.optionalAssetCode().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.localDescription = other.optionalLocalDescription().map(StringFilter::copy).orElse(null);
        this.acquiredDate = other.optionalAcquiredDate().map(LocalDateFilter::copy).orElse(null);
        this.capitalizedDate = other.optionalCapitalizedDate().map(LocalDateFilter::copy).orElse(null);
        this.capitalizedValue = other.optionalCapitalizedValue().map(BigDecimalFilter::copy).orElse(null);
        this.depreciationYear = other.optionalDepreciationYear().map(IntegerFilter::copy).orElse(null);
        this.projectNumber = other.optionalProjectNumber().map(StringFilter::copy).orElse(null);
        this.contract = other.optionalContract().map(StringFilter::copy).orElse(null);
        this.department = other.optionalDepartment().map(StringFilter::copy).orElse(null);
        this.location = other.optionalLocation().map(StringFilter::copy).orElse(null);
        this.room = other.optionalRoom().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.disposedDate = other.optionalDisposedDate().map(LocalDateFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.assetStatusId = other.optionalAssetStatusId().map(LongFilter::copy).orElse(null);
        this.assetTypeId = other.optionalAssetTypeId().map(LongFilter::copy).orElse(null);
        this.organizationId = other.optionalOrganizationId().map(LongFilter::copy).orElse(null);
        this.focalPointId = other.optionalFocalPointId().map(LongFilter::copy).orElse(null);
        this.capitalizedCurrencyId = other.optionalCapitalizedCurrencyId().map(LongFilter::copy).orElse(null);
        this.costCenterId = other.optionalCostCenterId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public FixedAssetCriteria copy() {
        return new FixedAssetCriteria(this);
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

    public StringFilter getAssetCode() {
        return assetCode;
    }

    public Optional<StringFilter> optionalAssetCode() {
        return Optional.ofNullable(assetCode);
    }

    public StringFilter assetCode() {
        if (assetCode == null) {
            setAssetCode(new StringFilter());
        }
        return assetCode;
    }

    public void setAssetCode(StringFilter assetCode) {
        this.assetCode = assetCode;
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

    public StringFilter getLocalDescription() {
        return localDescription;
    }

    public Optional<StringFilter> optionalLocalDescription() {
        return Optional.ofNullable(localDescription);
    }

    public StringFilter localDescription() {
        if (localDescription == null) {
            setLocalDescription(new StringFilter());
        }
        return localDescription;
    }

    public void setLocalDescription(StringFilter localDescription) {
        this.localDescription = localDescription;
    }

    public LocalDateFilter getAcquiredDate() {
        return acquiredDate;
    }

    public Optional<LocalDateFilter> optionalAcquiredDate() {
        return Optional.ofNullable(acquiredDate);
    }

    public LocalDateFilter acquiredDate() {
        if (acquiredDate == null) {
            setAcquiredDate(new LocalDateFilter());
        }
        return acquiredDate;
    }

    public void setAcquiredDate(LocalDateFilter acquiredDate) {
        this.acquiredDate = acquiredDate;
    }

    public LocalDateFilter getCapitalizedDate() {
        return capitalizedDate;
    }

    public Optional<LocalDateFilter> optionalCapitalizedDate() {
        return Optional.ofNullable(capitalizedDate);
    }

    public LocalDateFilter capitalizedDate() {
        if (capitalizedDate == null) {
            setCapitalizedDate(new LocalDateFilter());
        }
        return capitalizedDate;
    }

    public void setCapitalizedDate(LocalDateFilter capitalizedDate) {
        this.capitalizedDate = capitalizedDate;
    }

    public BigDecimalFilter getCapitalizedValue() {
        return capitalizedValue;
    }

    public Optional<BigDecimalFilter> optionalCapitalizedValue() {
        return Optional.ofNullable(capitalizedValue);
    }

    public BigDecimalFilter capitalizedValue() {
        if (capitalizedValue == null) {
            setCapitalizedValue(new BigDecimalFilter());
        }
        return capitalizedValue;
    }

    public void setCapitalizedValue(BigDecimalFilter capitalizedValue) {
        this.capitalizedValue = capitalizedValue;
    }

    public IntegerFilter getDepreciationYear() {
        return depreciationYear;
    }

    public Optional<IntegerFilter> optionalDepreciationYear() {
        return Optional.ofNullable(depreciationYear);
    }

    public IntegerFilter depreciationYear() {
        if (depreciationYear == null) {
            setDepreciationYear(new IntegerFilter());
        }
        return depreciationYear;
    }

    public void setDepreciationYear(IntegerFilter depreciationYear) {
        this.depreciationYear = depreciationYear;
    }

    public StringFilter getProjectNumber() {
        return projectNumber;
    }

    public Optional<StringFilter> optionalProjectNumber() {
        return Optional.ofNullable(projectNumber);
    }

    public StringFilter projectNumber() {
        if (projectNumber == null) {
            setProjectNumber(new StringFilter());
        }
        return projectNumber;
    }

    public void setProjectNumber(StringFilter projectNumber) {
        this.projectNumber = projectNumber;
    }

    public StringFilter getContract() {
        return contract;
    }

    public Optional<StringFilter> optionalContract() {
        return Optional.ofNullable(contract);
    }

    public StringFilter contract() {
        if (contract == null) {
            setContract(new StringFilter());
        }
        return contract;
    }

    public void setContract(StringFilter contract) {
        this.contract = contract;
    }

    public StringFilter getDepartment() {
        return department;
    }

    public Optional<StringFilter> optionalDepartment() {
        return Optional.ofNullable(department);
    }

    public StringFilter department() {
        if (department == null) {
            setDepartment(new StringFilter());
        }
        return department;
    }

    public void setDepartment(StringFilter department) {
        this.department = department;
    }

    public StringFilter getLocation() {
        return location;
    }

    public Optional<StringFilter> optionalLocation() {
        return Optional.ofNullable(location);
    }

    public StringFilter location() {
        if (location == null) {
            setLocation(new StringFilter());
        }
        return location;
    }

    public void setLocation(StringFilter location) {
        this.location = location;
    }

    public StringFilter getRoom() {
        return room;
    }

    public Optional<StringFilter> optionalRoom() {
        return Optional.ofNullable(room);
    }

    public StringFilter room() {
        if (room == null) {
            setRoom(new StringFilter());
        }
        return room;
    }

    public void setRoom(StringFilter room) {
        this.room = room;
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

    public LocalDateFilter getDisposedDate() {
        return disposedDate;
    }

    public Optional<LocalDateFilter> optionalDisposedDate() {
        return Optional.ofNullable(disposedDate);
    }

    public LocalDateFilter disposedDate() {
        if (disposedDate == null) {
            setDisposedDate(new LocalDateFilter());
        }
        return disposedDate;
    }

    public void setDisposedDate(LocalDateFilter disposedDate) {
        this.disposedDate = disposedDate;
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

    public LongFilter getAssetStatusId() {
        return assetStatusId;
    }

    public Optional<LongFilter> optionalAssetStatusId() {
        return Optional.ofNullable(assetStatusId);
    }

    public LongFilter assetStatusId() {
        if (assetStatusId == null) {
            setAssetStatusId(new LongFilter());
        }
        return assetStatusId;
    }

    public void setAssetStatusId(LongFilter assetStatusId) {
        this.assetStatusId = assetStatusId;
    }

    public LongFilter getAssetTypeId() {
        return assetTypeId;
    }

    public Optional<LongFilter> optionalAssetTypeId() {
        return Optional.ofNullable(assetTypeId);
    }

    public LongFilter assetTypeId() {
        if (assetTypeId == null) {
            setAssetTypeId(new LongFilter());
        }
        return assetTypeId;
    }

    public void setAssetTypeId(LongFilter assetTypeId) {
        this.assetTypeId = assetTypeId;
    }

    public LongFilter getOrganizationId() {
        return organizationId;
    }

    public Optional<LongFilter> optionalOrganizationId() {
        return Optional.ofNullable(organizationId);
    }

    public LongFilter organizationId() {
        if (organizationId == null) {
            setOrganizationId(new LongFilter());
        }
        return organizationId;
    }

    public void setOrganizationId(LongFilter organizationId) {
        this.organizationId = organizationId;
    }

    public LongFilter getFocalPointId() {
        return focalPointId;
    }

    public Optional<LongFilter> optionalFocalPointId() {
        return Optional.ofNullable(focalPointId);
    }

    public LongFilter focalPointId() {
        if (focalPointId == null) {
            setFocalPointId(new LongFilter());
        }
        return focalPointId;
    }

    public void setFocalPointId(LongFilter focalPointId) {
        this.focalPointId = focalPointId;
    }

    public LongFilter getCapitalizedCurrencyId() {
        return capitalizedCurrencyId;
    }

    public Optional<LongFilter> optionalCapitalizedCurrencyId() {
        return Optional.ofNullable(capitalizedCurrencyId);
    }

    public LongFilter capitalizedCurrencyId() {
        if (capitalizedCurrencyId == null) {
            setCapitalizedCurrencyId(new LongFilter());
        }
        return capitalizedCurrencyId;
    }

    public void setCapitalizedCurrencyId(LongFilter capitalizedCurrencyId) {
        this.capitalizedCurrencyId = capitalizedCurrencyId;
    }

    public LongFilter getCostCenterId() {
        return costCenterId;
    }

    public Optional<LongFilter> optionalCostCenterId() {
        return Optional.ofNullable(costCenterId);
    }

    public LongFilter costCenterId() {
        if (costCenterId == null) {
            setCostCenterId(new LongFilter());
        }
        return costCenterId;
    }

    public void setCostCenterId(LongFilter costCenterId) {
        this.costCenterId = costCenterId;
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
        final FixedAssetCriteria that = (FixedAssetCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(assetCode, that.assetCode) &&
            Objects.equals(description, that.description) &&
            Objects.equals(localDescription, that.localDescription) &&
            Objects.equals(acquiredDate, that.acquiredDate) &&
            Objects.equals(capitalizedDate, that.capitalizedDate) &&
            Objects.equals(capitalizedValue, that.capitalizedValue) &&
            Objects.equals(depreciationYear, that.depreciationYear) &&
            Objects.equals(projectNumber, that.projectNumber) &&
            Objects.equals(contract, that.contract) &&
            Objects.equals(department, that.department) &&
            Objects.equals(location, that.location) &&
            Objects.equals(room, that.room) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(disposedDate, that.disposedDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(assetStatusId, that.assetStatusId) &&
            Objects.equals(assetTypeId, that.assetTypeId) &&
            Objects.equals(organizationId, that.organizationId) &&
            Objects.equals(focalPointId, that.focalPointId) &&
            Objects.equals(capitalizedCurrencyId, that.capitalizedCurrencyId) &&
            Objects.equals(costCenterId, that.costCenterId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            assetCode,
            description,
            localDescription,
            acquiredDate,
            capitalizedDate,
            capitalizedValue,
            depreciationYear,
            projectNumber,
            contract,
            department,
            location,
            room,
            memo,
            disposedDate,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            assetStatusId,
            assetTypeId,
            organizationId,
            focalPointId,
            capitalizedCurrencyId,
            costCenterId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FixedAssetCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalAssetCode().map(f -> "assetCode=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalLocalDescription().map(f -> "localDescription=" + f + ", ").orElse("") +
            optionalAcquiredDate().map(f -> "acquiredDate=" + f + ", ").orElse("") +
            optionalCapitalizedDate().map(f -> "capitalizedDate=" + f + ", ").orElse("") +
            optionalCapitalizedValue().map(f -> "capitalizedValue=" + f + ", ").orElse("") +
            optionalDepreciationYear().map(f -> "depreciationYear=" + f + ", ").orElse("") +
            optionalProjectNumber().map(f -> "projectNumber=" + f + ", ").orElse("") +
            optionalContract().map(f -> "contract=" + f + ", ").orElse("") +
            optionalDepartment().map(f -> "department=" + f + ", ").orElse("") +
            optionalLocation().map(f -> "location=" + f + ", ").orElse("") +
            optionalRoom().map(f -> "room=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalDisposedDate().map(f -> "disposedDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalAssetStatusId().map(f -> "assetStatusId=" + f + ", ").orElse("") +
            optionalAssetTypeId().map(f -> "assetTypeId=" + f + ", ").orElse("") +
            optionalOrganizationId().map(f -> "organizationId=" + f + ", ").orElse("") +
            optionalFocalPointId().map(f -> "focalPointId=" + f + ", ").orElse("") +
            optionalCapitalizedCurrencyId().map(f -> "capitalizedCurrencyId=" + f + ", ").orElse("") +
            optionalCostCenterId().map(f -> "costCenterId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
