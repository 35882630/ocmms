package com.ocmms.cmms.service.criteria;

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

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BigDecimalFilter totalInstocked;

    private BigDecimalFilter currentStock;

    private BigDecimalFilter availableStock;

    private BigDecimalFilter minStock;

    private BigDecimalFilter maxStock;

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

    private BigDecimalFilter totalOutstocked;

    private BigDecimalFilter avgUnitPrice;

    private BigDecimalFilter safetyStock;

    private BigDecimalFilter onOrderQuantity;

    private BigDecimalFilter toOrderQuantity;

    private LongFilter ownerId;

    private LongFilter abcIndicatorId;

    private LongFilter unitOfMeasureId;

    private LongFilter materialTypeId;

    private LongFilter materialDisciplineId;

    private LongFilter materialCategoryId;

    private LongFilter instockTypeId;

    private LongFilter unspscCodeId;

    private Boolean distinct;

    public MaterialInventoryCriteria() {}

    public MaterialInventoryCriteria(MaterialInventoryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.totalInstocked = other.optionalTotalInstocked().map(BigDecimalFilter::copy).orElse(null);
        this.currentStock = other.optionalCurrentStock().map(BigDecimalFilter::copy).orElse(null);
        this.availableStock = other.optionalAvailableStock().map(BigDecimalFilter::copy).orElse(null);
        this.minStock = other.optionalMinStock().map(BigDecimalFilter::copy).orElse(null);
        this.maxStock = other.optionalMaxStock().map(BigDecimalFilter::copy).orElse(null);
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
        this.totalOutstocked = other.optionalTotalOutstocked().map(BigDecimalFilter::copy).orElse(null);
        this.avgUnitPrice = other.optionalAvgUnitPrice().map(BigDecimalFilter::copy).orElse(null);
        this.safetyStock = other.optionalSafetyStock().map(BigDecimalFilter::copy).orElse(null);
        this.onOrderQuantity = other.optionalOnOrderQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.toOrderQuantity = other.optionalToOrderQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.abcIndicatorId = other.optionalAbcIndicatorId().map(LongFilter::copy).orElse(null);
        this.unitOfMeasureId = other.optionalUnitOfMeasureId().map(LongFilter::copy).orElse(null);
        this.materialTypeId = other.optionalMaterialTypeId().map(LongFilter::copy).orElse(null);
        this.materialDisciplineId = other.optionalMaterialDisciplineId().map(LongFilter::copy).orElse(null);
        this.materialCategoryId = other.optionalMaterialCategoryId().map(LongFilter::copy).orElse(null);
        this.instockTypeId = other.optionalInstockTypeId().map(LongFilter::copy).orElse(null);
        this.unspscCodeId = other.optionalUnspscCodeId().map(LongFilter::copy).orElse(null);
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

    public BigDecimalFilter getTotalInstocked() {
        return totalInstocked;
    }

    public Optional<BigDecimalFilter> optionalTotalInstocked() {
        return Optional.ofNullable(totalInstocked);
    }

    public BigDecimalFilter totalInstocked() {
        if (totalInstocked == null) {
            setTotalInstocked(new BigDecimalFilter());
        }
        return totalInstocked;
    }

    public void setTotalInstocked(BigDecimalFilter totalInstocked) {
        this.totalInstocked = totalInstocked;
    }

    public BigDecimalFilter getCurrentStock() {
        return currentStock;
    }

    public Optional<BigDecimalFilter> optionalCurrentStock() {
        return Optional.ofNullable(currentStock);
    }

    public BigDecimalFilter currentStock() {
        if (currentStock == null) {
            setCurrentStock(new BigDecimalFilter());
        }
        return currentStock;
    }

    public void setCurrentStock(BigDecimalFilter currentStock) {
        this.currentStock = currentStock;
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

    public BigDecimalFilter getMinStock() {
        return minStock;
    }

    public Optional<BigDecimalFilter> optionalMinStock() {
        return Optional.ofNullable(minStock);
    }

    public BigDecimalFilter minStock() {
        if (minStock == null) {
            setMinStock(new BigDecimalFilter());
        }
        return minStock;
    }

    public void setMinStock(BigDecimalFilter minStock) {
        this.minStock = minStock;
    }

    public BigDecimalFilter getMaxStock() {
        return maxStock;
    }

    public Optional<BigDecimalFilter> optionalMaxStock() {
        return Optional.ofNullable(maxStock);
    }

    public BigDecimalFilter maxStock() {
        if (maxStock == null) {
            setMaxStock(new BigDecimalFilter());
        }
        return maxStock;
    }

    public void setMaxStock(BigDecimalFilter maxStock) {
        this.maxStock = maxStock;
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

    public BigDecimalFilter getTotalOutstocked() {
        return totalOutstocked;
    }

    public Optional<BigDecimalFilter> optionalTotalOutstocked() {
        return Optional.ofNullable(totalOutstocked);
    }

    public BigDecimalFilter totalOutstocked() {
        if (totalOutstocked == null) {
            setTotalOutstocked(new BigDecimalFilter());
        }
        return totalOutstocked;
    }

    public void setTotalOutstocked(BigDecimalFilter totalOutstocked) {
        this.totalOutstocked = totalOutstocked;
    }

    public BigDecimalFilter getAvgUnitPrice() {
        return avgUnitPrice;
    }

    public Optional<BigDecimalFilter> optionalAvgUnitPrice() {
        return Optional.ofNullable(avgUnitPrice);
    }

    public BigDecimalFilter avgUnitPrice() {
        if (avgUnitPrice == null) {
            setAvgUnitPrice(new BigDecimalFilter());
        }
        return avgUnitPrice;
    }

    public void setAvgUnitPrice(BigDecimalFilter avgUnitPrice) {
        this.avgUnitPrice = avgUnitPrice;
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

    public BigDecimalFilter getOnOrderQuantity() {
        return onOrderQuantity;
    }

    public Optional<BigDecimalFilter> optionalOnOrderQuantity() {
        return Optional.ofNullable(onOrderQuantity);
    }

    public BigDecimalFilter onOrderQuantity() {
        if (onOrderQuantity == null) {
            setOnOrderQuantity(new BigDecimalFilter());
        }
        return onOrderQuantity;
    }

    public void setOnOrderQuantity(BigDecimalFilter onOrderQuantity) {
        this.onOrderQuantity = onOrderQuantity;
    }

    public BigDecimalFilter getToOrderQuantity() {
        return toOrderQuantity;
    }

    public Optional<BigDecimalFilter> optionalToOrderQuantity() {
        return Optional.ofNullable(toOrderQuantity);
    }

    public BigDecimalFilter toOrderQuantity() {
        if (toOrderQuantity == null) {
            setToOrderQuantity(new BigDecimalFilter());
        }
        return toOrderQuantity;
    }

    public void setToOrderQuantity(BigDecimalFilter toOrderQuantity) {
        this.toOrderQuantity = toOrderQuantity;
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
            Objects.equals(totalInstocked, that.totalInstocked) &&
            Objects.equals(currentStock, that.currentStock) &&
            Objects.equals(availableStock, that.availableStock) &&
            Objects.equals(minStock, that.minStock) &&
            Objects.equals(maxStock, that.maxStock) &&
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
            Objects.equals(totalOutstocked, that.totalOutstocked) &&
            Objects.equals(avgUnitPrice, that.avgUnitPrice) &&
            Objects.equals(safetyStock, that.safetyStock) &&
            Objects.equals(onOrderQuantity, that.onOrderQuantity) &&
            Objects.equals(toOrderQuantity, that.toOrderQuantity) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(abcIndicatorId, that.abcIndicatorId) &&
            Objects.equals(unitOfMeasureId, that.unitOfMeasureId) &&
            Objects.equals(materialTypeId, that.materialTypeId) &&
            Objects.equals(materialDisciplineId, that.materialDisciplineId) &&
            Objects.equals(materialCategoryId, that.materialCategoryId) &&
            Objects.equals(instockTypeId, that.instockTypeId) &&
            Objects.equals(unspscCodeId, that.unspscCodeId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            totalInstocked,
            currentStock,
            availableStock,
            minStock,
            maxStock,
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
            totalOutstocked,
            avgUnitPrice,
            safetyStock,
            onOrderQuantity,
            toOrderQuantity,
            ownerId,
            abcIndicatorId,
            unitOfMeasureId,
            materialTypeId,
            materialDisciplineId,
            materialCategoryId,
            instockTypeId,
            unspscCodeId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTotalInstocked().map(f -> "totalInstocked=" + f + ", ").orElse("") +
            optionalCurrentStock().map(f -> "currentStock=" + f + ", ").orElse("") +
            optionalAvailableStock().map(f -> "availableStock=" + f + ", ").orElse("") +
            optionalMinStock().map(f -> "minStock=" + f + ", ").orElse("") +
            optionalMaxStock().map(f -> "maxStock=" + f + ", ").orElse("") +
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
            optionalTotalOutstocked().map(f -> "totalOutstocked=" + f + ", ").orElse("") +
            optionalAvgUnitPrice().map(f -> "avgUnitPrice=" + f + ", ").orElse("") +
            optionalSafetyStock().map(f -> "safetyStock=" + f + ", ").orElse("") +
            optionalOnOrderQuantity().map(f -> "onOrderQuantity=" + f + ", ").orElse("") +
            optionalToOrderQuantity().map(f -> "toOrderQuantity=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalAbcIndicatorId().map(f -> "abcIndicatorId=" + f + ", ").orElse("") +
            optionalUnitOfMeasureId().map(f -> "unitOfMeasureId=" + f + ", ").orElse("") +
            optionalMaterialTypeId().map(f -> "materialTypeId=" + f + ", ").orElse("") +
            optionalMaterialDisciplineId().map(f -> "materialDisciplineId=" + f + ", ").orElse("") +
            optionalMaterialCategoryId().map(f -> "materialCategoryId=" + f + ", ").orElse("") +
            optionalInstockTypeId().map(f -> "instockTypeId=" + f + ", ").orElse("") +
            optionalUnspscCodeId().map(f -> "unspscCodeId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
