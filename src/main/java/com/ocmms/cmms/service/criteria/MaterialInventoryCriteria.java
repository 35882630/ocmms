package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.MaterialStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MaterialInventory} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MaterialInventoryResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /material-inventories?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryCriteria implements Serializable, Criteria {

    /**
     * Class for filtering MaterialStatus
     */
    public static class MaterialStatusFilter extends Filter<MaterialStatus> {

        public MaterialStatusFilter() {}

        public MaterialStatusFilter(MaterialStatusFilter filter) {
            super(filter);
        }

        @Override
        public MaterialStatusFilter copy() {
            return new MaterialStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BigDecimalFilter availableStock;

    private BigDecimalFilter reorderStock;

    private LongFilter shelfLifeDay;

    private BooleanFilter useLife;

    private StringFilter code;

    private StringFilter name;

    private BooleanFilter criticalPart;

    private StringFilter shortDescription;

    private StringFilter longDescription;

    private BooleanFilter hazardousMaterial;

    private StringFilter instockRequirement;

    private BigDecimalFilter safetyStock;

    private MaterialStatusFilter materialStatus;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter ownerId;

    private LongFilter abcIndicatorId;

    private LongFilter unitOfMeasureId;

    private LongFilter materialTypeId;

    private LongFilter materialDisciplineId;

    private LongFilter materialCategoryId;

    private LongFilter instockTypeId;

    private LongFilter unspscCodeId;

    private LongFilter materialInstockId;

    private Boolean distinct;

    public MaterialInventoryCriteria() {}

    public MaterialInventoryCriteria(MaterialInventoryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.availableStock = other.optionalAvailableStock().map(BigDecimalFilter::copy).orElse(null);
        this.reorderStock = other.optionalReorderStock().map(BigDecimalFilter::copy).orElse(null);
        this.shelfLifeDay = other.optionalShelfLifeDay().map(LongFilter::copy).orElse(null);
        this.useLife = other.optionalUseLife().map(BooleanFilter::copy).orElse(null);
        this.code = other.optionalCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.criticalPart = other.optionalCriticalPart().map(BooleanFilter::copy).orElse(null);
        this.shortDescription = other.optionalShortDescription().map(StringFilter::copy).orElse(null);
        this.longDescription = other.optionalLongDescription().map(StringFilter::copy).orElse(null);
        this.hazardousMaterial = other.optionalHazardousMaterial().map(BooleanFilter::copy).orElse(null);
        this.instockRequirement = other.optionalInstockRequirement().map(StringFilter::copy).orElse(null);
        this.safetyStock = other.optionalSafetyStock().map(BigDecimalFilter::copy).orElse(null);
        this.materialStatus = other.optionalMaterialStatus().map(MaterialStatusFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.abcIndicatorId = other.optionalAbcIndicatorId().map(LongFilter::copy).orElse(null);
        this.unitOfMeasureId = other.optionalUnitOfMeasureId().map(LongFilter::copy).orElse(null);
        this.materialTypeId = other.optionalMaterialTypeId().map(LongFilter::copy).orElse(null);
        this.materialDisciplineId = other.optionalMaterialDisciplineId().map(LongFilter::copy).orElse(null);
        this.materialCategoryId = other.optionalMaterialCategoryId().map(LongFilter::copy).orElse(null);
        this.instockTypeId = other.optionalInstockTypeId().map(LongFilter::copy).orElse(null);
        this.unspscCodeId = other.optionalUnspscCodeId().map(LongFilter::copy).orElse(null);
        this.materialInstockId = other.optionalMaterialInstockId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MaterialInventoryCriteria copy() {
        return new MaterialInventoryCriteria(this);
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

    public BigDecimalFilter getAvailableStock() {
        return availableStock;
    }

    public Optional<BigDecimalFilter> optionalAvailableStock() {
        return Optional.ofNullable(availableStock);
    }

    public BigDecimalFilter availableStock() {
        if (availableStock == null) {
            setAvailableStock(new BigDecimalFilter());
        }
        return availableStock;
    }

    public void setAvailableStock(BigDecimalFilter availableStock) {
        this.availableStock = availableStock;
    }

    public BigDecimalFilter getReorderStock() {
        return reorderStock;
    }

    public Optional<BigDecimalFilter> optionalReorderStock() {
        return Optional.ofNullable(reorderStock);
    }

    public BigDecimalFilter reorderStock() {
        if (reorderStock == null) {
            setReorderStock(new BigDecimalFilter());
        }
        return reorderStock;
    }

    public void setReorderStock(BigDecimalFilter reorderStock) {
        this.reorderStock = reorderStock;
    }

    public LongFilter getShelfLifeDay() {
        return shelfLifeDay;
    }

    public Optional<LongFilter> optionalShelfLifeDay() {
        return Optional.ofNullable(shelfLifeDay);
    }

    public LongFilter shelfLifeDay() {
        if (shelfLifeDay == null) {
            setShelfLifeDay(new LongFilter());
        }
        return shelfLifeDay;
    }

    public void setShelfLifeDay(LongFilter shelfLifeDay) {
        this.shelfLifeDay = shelfLifeDay;
    }

    public BooleanFilter getUseLife() {
        return useLife;
    }

    public Optional<BooleanFilter> optionalUseLife() {
        return Optional.ofNullable(useLife);
    }

    public BooleanFilter useLife() {
        if (useLife == null) {
            setUseLife(new BooleanFilter());
        }
        return useLife;
    }

    public void setUseLife(BooleanFilter useLife) {
        this.useLife = useLife;
    }

    public StringFilter getCode() {
        return code;
    }

    public Optional<StringFilter> optionalCode() {
        return Optional.ofNullable(code);
    }

    public StringFilter code() {
        if (code == null) {
            setCode(new StringFilter());
        }
        return code;
    }

    public void setCode(StringFilter code) {
        this.code = code;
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

    public BooleanFilter getCriticalPart() {
        return criticalPart;
    }

    public Optional<BooleanFilter> optionalCriticalPart() {
        return Optional.ofNullable(criticalPart);
    }

    public BooleanFilter criticalPart() {
        if (criticalPart == null) {
            setCriticalPart(new BooleanFilter());
        }
        return criticalPart;
    }

    public void setCriticalPart(BooleanFilter criticalPart) {
        this.criticalPart = criticalPart;
    }

    public StringFilter getShortDescription() {
        return shortDescription;
    }

    public Optional<StringFilter> optionalShortDescription() {
        return Optional.ofNullable(shortDescription);
    }

    public StringFilter shortDescription() {
        if (shortDescription == null) {
            setShortDescription(new StringFilter());
        }
        return shortDescription;
    }

    public void setShortDescription(StringFilter shortDescription) {
        this.shortDescription = shortDescription;
    }

    public StringFilter getLongDescription() {
        return longDescription;
    }

    public Optional<StringFilter> optionalLongDescription() {
        return Optional.ofNullable(longDescription);
    }

    public StringFilter longDescription() {
        if (longDescription == null) {
            setLongDescription(new StringFilter());
        }
        return longDescription;
    }

    public void setLongDescription(StringFilter longDescription) {
        this.longDescription = longDescription;
    }

    public BooleanFilter getHazardousMaterial() {
        return hazardousMaterial;
    }

    public Optional<BooleanFilter> optionalHazardousMaterial() {
        return Optional.ofNullable(hazardousMaterial);
    }

    public BooleanFilter hazardousMaterial() {
        if (hazardousMaterial == null) {
            setHazardousMaterial(new BooleanFilter());
        }
        return hazardousMaterial;
    }

    public void setHazardousMaterial(BooleanFilter hazardousMaterial) {
        this.hazardousMaterial = hazardousMaterial;
    }

    public StringFilter getInstockRequirement() {
        return instockRequirement;
    }

    public Optional<StringFilter> optionalInstockRequirement() {
        return Optional.ofNullable(instockRequirement);
    }

    public StringFilter instockRequirement() {
        if (instockRequirement == null) {
            setInstockRequirement(new StringFilter());
        }
        return instockRequirement;
    }

    public void setInstockRequirement(StringFilter instockRequirement) {
        this.instockRequirement = instockRequirement;
    }

    public BigDecimalFilter getSafetyStock() {
        return safetyStock;
    }

    public Optional<BigDecimalFilter> optionalSafetyStock() {
        return Optional.ofNullable(safetyStock);
    }

    public BigDecimalFilter safetyStock() {
        if (safetyStock == null) {
            setSafetyStock(new BigDecimalFilter());
        }
        return safetyStock;
    }

    public void setSafetyStock(BigDecimalFilter safetyStock) {
        this.safetyStock = safetyStock;
    }

    public MaterialStatusFilter getMaterialStatus() {
        return materialStatus;
    }

    public Optional<MaterialStatusFilter> optionalMaterialStatus() {
        return Optional.ofNullable(materialStatus);
    }

    public MaterialStatusFilter materialStatus() {
        if (materialStatus == null) {
            setMaterialStatus(new MaterialStatusFilter());
        }
        return materialStatus;
    }

    public void setMaterialStatus(MaterialStatusFilter materialStatus) {
        this.materialStatus = materialStatus;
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

    public LongFilter getOwnerId() {
        return ownerId;
    }

    public Optional<LongFilter> optionalOwnerId() {
        return Optional.ofNullable(ownerId);
    }

    public LongFilter ownerId() {
        if (ownerId == null) {
            setOwnerId(new LongFilter());
        }
        return ownerId;
    }

    public void setOwnerId(LongFilter ownerId) {
        this.ownerId = ownerId;
    }

    public LongFilter getAbcIndicatorId() {
        return abcIndicatorId;
    }

    public Optional<LongFilter> optionalAbcIndicatorId() {
        return Optional.ofNullable(abcIndicatorId);
    }

    public LongFilter abcIndicatorId() {
        if (abcIndicatorId == null) {
            setAbcIndicatorId(new LongFilter());
        }
        return abcIndicatorId;
    }

    public void setAbcIndicatorId(LongFilter abcIndicatorId) {
        this.abcIndicatorId = abcIndicatorId;
    }

    public LongFilter getUnitOfMeasureId() {
        return unitOfMeasureId;
    }

    public Optional<LongFilter> optionalUnitOfMeasureId() {
        return Optional.ofNullable(unitOfMeasureId);
    }

    public LongFilter unitOfMeasureId() {
        if (unitOfMeasureId == null) {
            setUnitOfMeasureId(new LongFilter());
        }
        return unitOfMeasureId;
    }

    public void setUnitOfMeasureId(LongFilter unitOfMeasureId) {
        this.unitOfMeasureId = unitOfMeasureId;
    }

    public LongFilter getMaterialTypeId() {
        return materialTypeId;
    }

    public Optional<LongFilter> optionalMaterialTypeId() {
        return Optional.ofNullable(materialTypeId);
    }

    public LongFilter materialTypeId() {
        if (materialTypeId == null) {
            setMaterialTypeId(new LongFilter());
        }
        return materialTypeId;
    }

    public void setMaterialTypeId(LongFilter materialTypeId) {
        this.materialTypeId = materialTypeId;
    }

    public LongFilter getMaterialDisciplineId() {
        return materialDisciplineId;
    }

    public Optional<LongFilter> optionalMaterialDisciplineId() {
        return Optional.ofNullable(materialDisciplineId);
    }

    public LongFilter materialDisciplineId() {
        if (materialDisciplineId == null) {
            setMaterialDisciplineId(new LongFilter());
        }
        return materialDisciplineId;
    }

    public void setMaterialDisciplineId(LongFilter materialDisciplineId) {
        this.materialDisciplineId = materialDisciplineId;
    }

    public LongFilter getMaterialCategoryId() {
        return materialCategoryId;
    }

    public Optional<LongFilter> optionalMaterialCategoryId() {
        return Optional.ofNullable(materialCategoryId);
    }

    public LongFilter materialCategoryId() {
        if (materialCategoryId == null) {
            setMaterialCategoryId(new LongFilter());
        }
        return materialCategoryId;
    }

    public void setMaterialCategoryId(LongFilter materialCategoryId) {
        this.materialCategoryId = materialCategoryId;
    }

    public LongFilter getInstockTypeId() {
        return instockTypeId;
    }

    public Optional<LongFilter> optionalInstockTypeId() {
        return Optional.ofNullable(instockTypeId);
    }

    public LongFilter instockTypeId() {
        if (instockTypeId == null) {
            setInstockTypeId(new LongFilter());
        }
        return instockTypeId;
    }

    public void setInstockTypeId(LongFilter instockTypeId) {
        this.instockTypeId = instockTypeId;
    }

    public LongFilter getUnspscCodeId() {
        return unspscCodeId;
    }

    public Optional<LongFilter> optionalUnspscCodeId() {
        return Optional.ofNullable(unspscCodeId);
    }

    public LongFilter unspscCodeId() {
        if (unspscCodeId == null) {
            setUnspscCodeId(new LongFilter());
        }
        return unspscCodeId;
    }

    public void setUnspscCodeId(LongFilter unspscCodeId) {
        this.unspscCodeId = unspscCodeId;
    }

    public LongFilter getMaterialInstockId() {
        return materialInstockId;
    }

    public Optional<LongFilter> optionalMaterialInstockId() {
        return Optional.ofNullable(materialInstockId);
    }

    public LongFilter materialInstockId() {
        if (materialInstockId == null) {
            setMaterialInstockId(new LongFilter());
        }
        return materialInstockId;
    }

    public void setMaterialInstockId(LongFilter materialInstockId) {
        this.materialInstockId = materialInstockId;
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
        final MaterialInventoryCriteria that = (MaterialInventoryCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(availableStock, that.availableStock) &&
            Objects.equals(reorderStock, that.reorderStock) &&
            Objects.equals(shelfLifeDay, that.shelfLifeDay) &&
            Objects.equals(useLife, that.useLife) &&
            Objects.equals(code, that.code) &&
            Objects.equals(name, that.name) &&
            Objects.equals(criticalPart, that.criticalPart) &&
            Objects.equals(shortDescription, that.shortDescription) &&
            Objects.equals(longDescription, that.longDescription) &&
            Objects.equals(hazardousMaterial, that.hazardousMaterial) &&
            Objects.equals(instockRequirement, that.instockRequirement) &&
            Objects.equals(safetyStock, that.safetyStock) &&
            Objects.equals(materialStatus, that.materialStatus) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(abcIndicatorId, that.abcIndicatorId) &&
            Objects.equals(unitOfMeasureId, that.unitOfMeasureId) &&
            Objects.equals(materialTypeId, that.materialTypeId) &&
            Objects.equals(materialDisciplineId, that.materialDisciplineId) &&
            Objects.equals(materialCategoryId, that.materialCategoryId) &&
            Objects.equals(instockTypeId, that.instockTypeId) &&
            Objects.equals(unspscCodeId, that.unspscCodeId) &&
            Objects.equals(materialInstockId, that.materialInstockId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            availableStock,
            reorderStock,
            shelfLifeDay,
            useLife,
            code,
            name,
            criticalPart,
            shortDescription,
            longDescription,
            hazardousMaterial,
            instockRequirement,
            safetyStock,
            materialStatus,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            ownerId,
            abcIndicatorId,
            unitOfMeasureId,
            materialTypeId,
            materialDisciplineId,
            materialCategoryId,
            instockTypeId,
            unspscCodeId,
            materialInstockId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalAvailableStock().map(f -> "availableStock=" + f + ", ").orElse("") +
            optionalReorderStock().map(f -> "reorderStock=" + f + ", ").orElse("") +
            optionalShelfLifeDay().map(f -> "shelfLifeDay=" + f + ", ").orElse("") +
            optionalUseLife().map(f -> "useLife=" + f + ", ").orElse("") +
            optionalCode().map(f -> "code=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalCriticalPart().map(f -> "criticalPart=" + f + ", ").orElse("") +
            optionalShortDescription().map(f -> "shortDescription=" + f + ", ").orElse("") +
            optionalLongDescription().map(f -> "longDescription=" + f + ", ").orElse("") +
            optionalHazardousMaterial().map(f -> "hazardousMaterial=" + f + ", ").orElse("") +
            optionalInstockRequirement().map(f -> "instockRequirement=" + f + ", ").orElse("") +
            optionalSafetyStock().map(f -> "safetyStock=" + f + ", ").orElse("") +
            optionalMaterialStatus().map(f -> "materialStatus=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalAbcIndicatorId().map(f -> "abcIndicatorId=" + f + ", ").orElse("") +
            optionalUnitOfMeasureId().map(f -> "unitOfMeasureId=" + f + ", ").orElse("") +
            optionalMaterialTypeId().map(f -> "materialTypeId=" + f + ", ").orElse("") +
            optionalMaterialDisciplineId().map(f -> "materialDisciplineId=" + f + ", ").orElse("") +
            optionalMaterialCategoryId().map(f -> "materialCategoryId=" + f + ", ").orElse("") +
            optionalInstockTypeId().map(f -> "instockTypeId=" + f + ", ").orElse("") +
            optionalUnspscCodeId().map(f -> "unspscCodeId=" + f + ", ").orElse("") +
            optionalMaterialInstockId().map(f -> "materialInstockId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
