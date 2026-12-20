package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.Equipment} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.EquipmentResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /equipment?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EquipmentCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter tag;

    private StringFilter description;

    private StringFilter modelNumber;

    private StringFilter serialNumber;

    private StringFilter memo;

    private LocalDateFilter manufactureDate;

    private StringFilter dimension;

    private StringFilter grossWeight;

    private LocalDateFilter onServiceDate;

    private BooleanFilter ehssCritical;

    private BooleanFilter regulatory;

    private LocalDateFilter warrantyStartDate;

    private LocalDateFilter warrantyEndDate;

    private LocalDateFilter disposedDate;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter manufacturerId;

    private LongFilter plantSectionId;

    private LongFilter equipmentCategoryId;

    private LongFilter equipmentTypeId;

    private LongFilter plantLocationId;

    private LongFilter weightUomId;

    private LongFilter procurementInformationId;

    private LongFilter ehssCriticalTypeId;

    private LongFilter regulatoryTypeId;

    private LongFilter equipmentStatusId;

    private LongFilter ownerId;

    private LongFilter fixedAssetId;

    private LongFilter materialInventoryId;

    private LongFilter workTaskId;

    private Boolean distinct;

    public EquipmentCriteria() {}

    public EquipmentCriteria(EquipmentCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.tag = other.optionalTag().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.modelNumber = other.optionalModelNumber().map(StringFilter::copy).orElse(null);
        this.serialNumber = other.optionalSerialNumber().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.manufactureDate = other.optionalManufactureDate().map(LocalDateFilter::copy).orElse(null);
        this.dimension = other.optionalDimension().map(StringFilter::copy).orElse(null);
        this.grossWeight = other.optionalGrossWeight().map(StringFilter::copy).orElse(null);
        this.onServiceDate = other.optionalOnServiceDate().map(LocalDateFilter::copy).orElse(null);
        this.ehssCritical = other.optionalEhssCritical().map(BooleanFilter::copy).orElse(null);
        this.regulatory = other.optionalRegulatory().map(BooleanFilter::copy).orElse(null);
        this.warrantyStartDate = other.optionalWarrantyStartDate().map(LocalDateFilter::copy).orElse(null);
        this.warrantyEndDate = other.optionalWarrantyEndDate().map(LocalDateFilter::copy).orElse(null);
        this.disposedDate = other.optionalDisposedDate().map(LocalDateFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.manufacturerId = other.optionalManufacturerId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.equipmentCategoryId = other.optionalEquipmentCategoryId().map(LongFilter::copy).orElse(null);
        this.equipmentTypeId = other.optionalEquipmentTypeId().map(LongFilter::copy).orElse(null);
        this.plantLocationId = other.optionalPlantLocationId().map(LongFilter::copy).orElse(null);
        this.weightUomId = other.optionalWeightUomId().map(LongFilter::copy).orElse(null);
        this.procurementInformationId = other.optionalProcurementInformationId().map(LongFilter::copy).orElse(null);
        this.ehssCriticalTypeId = other.optionalEhssCriticalTypeId().map(LongFilter::copy).orElse(null);
        this.regulatoryTypeId = other.optionalRegulatoryTypeId().map(LongFilter::copy).orElse(null);
        this.equipmentStatusId = other.optionalEquipmentStatusId().map(LongFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.fixedAssetId = other.optionalFixedAssetId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.workTaskId = other.optionalWorkTaskId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public EquipmentCriteria copy() {
        return new EquipmentCriteria(this);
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

    public StringFilter getTag() {
        return tag;
    }

    public Optional<StringFilter> optionalTag() {
        return Optional.ofNullable(tag);
    }

    public StringFilter tag() {
        if (tag == null) {
            setTag(new StringFilter());
        }
        return tag;
    }

    public void setTag(StringFilter tag) {
        this.tag = tag;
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

    public StringFilter getModelNumber() {
        return modelNumber;
    }

    public Optional<StringFilter> optionalModelNumber() {
        return Optional.ofNullable(modelNumber);
    }

    public StringFilter modelNumber() {
        if (modelNumber == null) {
            setModelNumber(new StringFilter());
        }
        return modelNumber;
    }

    public void setModelNumber(StringFilter modelNumber) {
        this.modelNumber = modelNumber;
    }

    public StringFilter getSerialNumber() {
        return serialNumber;
    }

    public Optional<StringFilter> optionalSerialNumber() {
        return Optional.ofNullable(serialNumber);
    }

    public StringFilter serialNumber() {
        if (serialNumber == null) {
            setSerialNumber(new StringFilter());
        }
        return serialNumber;
    }

    public void setSerialNumber(StringFilter serialNumber) {
        this.serialNumber = serialNumber;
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

    public LocalDateFilter getManufactureDate() {
        return manufactureDate;
    }

    public Optional<LocalDateFilter> optionalManufactureDate() {
        return Optional.ofNullable(manufactureDate);
    }

    public LocalDateFilter manufactureDate() {
        if (manufactureDate == null) {
            setManufactureDate(new LocalDateFilter());
        }
        return manufactureDate;
    }

    public void setManufactureDate(LocalDateFilter manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public StringFilter getDimension() {
        return dimension;
    }

    public Optional<StringFilter> optionalDimension() {
        return Optional.ofNullable(dimension);
    }

    public StringFilter dimension() {
        if (dimension == null) {
            setDimension(new StringFilter());
        }
        return dimension;
    }

    public void setDimension(StringFilter dimension) {
        this.dimension = dimension;
    }

    public StringFilter getGrossWeight() {
        return grossWeight;
    }

    public Optional<StringFilter> optionalGrossWeight() {
        return Optional.ofNullable(grossWeight);
    }

    public StringFilter grossWeight() {
        if (grossWeight == null) {
            setGrossWeight(new StringFilter());
        }
        return grossWeight;
    }

    public void setGrossWeight(StringFilter grossWeight) {
        this.grossWeight = grossWeight;
    }

    public LocalDateFilter getOnServiceDate() {
        return onServiceDate;
    }

    public Optional<LocalDateFilter> optionalOnServiceDate() {
        return Optional.ofNullable(onServiceDate);
    }

    public LocalDateFilter onServiceDate() {
        if (onServiceDate == null) {
            setOnServiceDate(new LocalDateFilter());
        }
        return onServiceDate;
    }

    public void setOnServiceDate(LocalDateFilter onServiceDate) {
        this.onServiceDate = onServiceDate;
    }

    public BooleanFilter getEhssCritical() {
        return ehssCritical;
    }

    public Optional<BooleanFilter> optionalEhssCritical() {
        return Optional.ofNullable(ehssCritical);
    }

    public BooleanFilter ehssCritical() {
        if (ehssCritical == null) {
            setEhssCritical(new BooleanFilter());
        }
        return ehssCritical;
    }

    public void setEhssCritical(BooleanFilter ehssCritical) {
        this.ehssCritical = ehssCritical;
    }

    public BooleanFilter getRegulatory() {
        return regulatory;
    }

    public Optional<BooleanFilter> optionalRegulatory() {
        return Optional.ofNullable(regulatory);
    }

    public BooleanFilter regulatory() {
        if (regulatory == null) {
            setRegulatory(new BooleanFilter());
        }
        return regulatory;
    }

    public void setRegulatory(BooleanFilter regulatory) {
        this.regulatory = regulatory;
    }

    public LocalDateFilter getWarrantyStartDate() {
        return warrantyStartDate;
    }

    public Optional<LocalDateFilter> optionalWarrantyStartDate() {
        return Optional.ofNullable(warrantyStartDate);
    }

    public LocalDateFilter warrantyStartDate() {
        if (warrantyStartDate == null) {
            setWarrantyStartDate(new LocalDateFilter());
        }
        return warrantyStartDate;
    }

    public void setWarrantyStartDate(LocalDateFilter warrantyStartDate) {
        this.warrantyStartDate = warrantyStartDate;
    }

    public LocalDateFilter getWarrantyEndDate() {
        return warrantyEndDate;
    }

    public Optional<LocalDateFilter> optionalWarrantyEndDate() {
        return Optional.ofNullable(warrantyEndDate);
    }

    public LocalDateFilter warrantyEndDate() {
        if (warrantyEndDate == null) {
            setWarrantyEndDate(new LocalDateFilter());
        }
        return warrantyEndDate;
    }

    public void setWarrantyEndDate(LocalDateFilter warrantyEndDate) {
        this.warrantyEndDate = warrantyEndDate;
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

    public LongFilter getManufacturerId() {
        return manufacturerId;
    }

    public Optional<LongFilter> optionalManufacturerId() {
        return Optional.ofNullable(manufacturerId);
    }

    public LongFilter manufacturerId() {
        if (manufacturerId == null) {
            setManufacturerId(new LongFilter());
        }
        return manufacturerId;
    }

    public void setManufacturerId(LongFilter manufacturerId) {
        this.manufacturerId = manufacturerId;
    }

    public LongFilter getPlantSectionId() {
        return plantSectionId;
    }

    public Optional<LongFilter> optionalPlantSectionId() {
        return Optional.ofNullable(plantSectionId);
    }

    public LongFilter plantSectionId() {
        if (plantSectionId == null) {
            setPlantSectionId(new LongFilter());
        }
        return plantSectionId;
    }

    public void setPlantSectionId(LongFilter plantSectionId) {
        this.plantSectionId = plantSectionId;
    }

    public LongFilter getEquipmentCategoryId() {
        return equipmentCategoryId;
    }

    public Optional<LongFilter> optionalEquipmentCategoryId() {
        return Optional.ofNullable(equipmentCategoryId);
    }

    public LongFilter equipmentCategoryId() {
        if (equipmentCategoryId == null) {
            setEquipmentCategoryId(new LongFilter());
        }
        return equipmentCategoryId;
    }

    public void setEquipmentCategoryId(LongFilter equipmentCategoryId) {
        this.equipmentCategoryId = equipmentCategoryId;
    }

    public LongFilter getEquipmentTypeId() {
        return equipmentTypeId;
    }

    public Optional<LongFilter> optionalEquipmentTypeId() {
        return Optional.ofNullable(equipmentTypeId);
    }

    public LongFilter equipmentTypeId() {
        if (equipmentTypeId == null) {
            setEquipmentTypeId(new LongFilter());
        }
        return equipmentTypeId;
    }

    public void setEquipmentTypeId(LongFilter equipmentTypeId) {
        this.equipmentTypeId = equipmentTypeId;
    }

    public LongFilter getPlantLocationId() {
        return plantLocationId;
    }

    public Optional<LongFilter> optionalPlantLocationId() {
        return Optional.ofNullable(plantLocationId);
    }

    public LongFilter plantLocationId() {
        if (plantLocationId == null) {
            setPlantLocationId(new LongFilter());
        }
        return plantLocationId;
    }

    public void setPlantLocationId(LongFilter plantLocationId) {
        this.plantLocationId = plantLocationId;
    }

    public LongFilter getWeightUomId() {
        return weightUomId;
    }

    public Optional<LongFilter> optionalWeightUomId() {
        return Optional.ofNullable(weightUomId);
    }

    public LongFilter weightUomId() {
        if (weightUomId == null) {
            setWeightUomId(new LongFilter());
        }
        return weightUomId;
    }

    public void setWeightUomId(LongFilter weightUomId) {
        this.weightUomId = weightUomId;
    }

    public LongFilter getProcurementInformationId() {
        return procurementInformationId;
    }

    public Optional<LongFilter> optionalProcurementInformationId() {
        return Optional.ofNullable(procurementInformationId);
    }

    public LongFilter procurementInformationId() {
        if (procurementInformationId == null) {
            setProcurementInformationId(new LongFilter());
        }
        return procurementInformationId;
    }

    public void setProcurementInformationId(LongFilter procurementInformationId) {
        this.procurementInformationId = procurementInformationId;
    }

    public LongFilter getEhssCriticalTypeId() {
        return ehssCriticalTypeId;
    }

    public Optional<LongFilter> optionalEhssCriticalTypeId() {
        return Optional.ofNullable(ehssCriticalTypeId);
    }

    public LongFilter ehssCriticalTypeId() {
        if (ehssCriticalTypeId == null) {
            setEhssCriticalTypeId(new LongFilter());
        }
        return ehssCriticalTypeId;
    }

    public void setEhssCriticalTypeId(LongFilter ehssCriticalTypeId) {
        this.ehssCriticalTypeId = ehssCriticalTypeId;
    }

    public LongFilter getRegulatoryTypeId() {
        return regulatoryTypeId;
    }

    public Optional<LongFilter> optionalRegulatoryTypeId() {
        return Optional.ofNullable(regulatoryTypeId);
    }

    public LongFilter regulatoryTypeId() {
        if (regulatoryTypeId == null) {
            setRegulatoryTypeId(new LongFilter());
        }
        return regulatoryTypeId;
    }

    public void setRegulatoryTypeId(LongFilter regulatoryTypeId) {
        this.regulatoryTypeId = regulatoryTypeId;
    }

    public LongFilter getEquipmentStatusId() {
        return equipmentStatusId;
    }

    public Optional<LongFilter> optionalEquipmentStatusId() {
        return Optional.ofNullable(equipmentStatusId);
    }

    public LongFilter equipmentStatusId() {
        if (equipmentStatusId == null) {
            setEquipmentStatusId(new LongFilter());
        }
        return equipmentStatusId;
    }

    public void setEquipmentStatusId(LongFilter equipmentStatusId) {
        this.equipmentStatusId = equipmentStatusId;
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

    public LongFilter getFixedAssetId() {
        return fixedAssetId;
    }

    public Optional<LongFilter> optionalFixedAssetId() {
        return Optional.ofNullable(fixedAssetId);
    }

    public LongFilter fixedAssetId() {
        if (fixedAssetId == null) {
            setFixedAssetId(new LongFilter());
        }
        return fixedAssetId;
    }

    public void setFixedAssetId(LongFilter fixedAssetId) {
        this.fixedAssetId = fixedAssetId;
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

    public LongFilter getWorkTaskId() {
        return workTaskId;
    }

    public Optional<LongFilter> optionalWorkTaskId() {
        return Optional.ofNullable(workTaskId);
    }

    public LongFilter workTaskId() {
        if (workTaskId == null) {
            setWorkTaskId(new LongFilter());
        }
        return workTaskId;
    }

    public void setWorkTaskId(LongFilter workTaskId) {
        this.workTaskId = workTaskId;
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
        final EquipmentCriteria that = (EquipmentCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(tag, that.tag) &&
            Objects.equals(description, that.description) &&
            Objects.equals(modelNumber, that.modelNumber) &&
            Objects.equals(serialNumber, that.serialNumber) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(manufactureDate, that.manufactureDate) &&
            Objects.equals(dimension, that.dimension) &&
            Objects.equals(grossWeight, that.grossWeight) &&
            Objects.equals(onServiceDate, that.onServiceDate) &&
            Objects.equals(ehssCritical, that.ehssCritical) &&
            Objects.equals(regulatory, that.regulatory) &&
            Objects.equals(warrantyStartDate, that.warrantyStartDate) &&
            Objects.equals(warrantyEndDate, that.warrantyEndDate) &&
            Objects.equals(disposedDate, that.disposedDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(manufacturerId, that.manufacturerId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(equipmentCategoryId, that.equipmentCategoryId) &&
            Objects.equals(equipmentTypeId, that.equipmentTypeId) &&
            Objects.equals(plantLocationId, that.plantLocationId) &&
            Objects.equals(weightUomId, that.weightUomId) &&
            Objects.equals(procurementInformationId, that.procurementInformationId) &&
            Objects.equals(ehssCriticalTypeId, that.ehssCriticalTypeId) &&
            Objects.equals(regulatoryTypeId, that.regulatoryTypeId) &&
            Objects.equals(equipmentStatusId, that.equipmentStatusId) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(fixedAssetId, that.fixedAssetId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(workTaskId, that.workTaskId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            tag,
            description,
            modelNumber,
            serialNumber,
            memo,
            manufactureDate,
            dimension,
            grossWeight,
            onServiceDate,
            ehssCritical,
            regulatory,
            warrantyStartDate,
            warrantyEndDate,
            disposedDate,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            manufacturerId,
            plantSectionId,
            equipmentCategoryId,
            equipmentTypeId,
            plantLocationId,
            weightUomId,
            procurementInformationId,
            ehssCriticalTypeId,
            regulatoryTypeId,
            equipmentStatusId,
            ownerId,
            fixedAssetId,
            materialInventoryId,
            workTaskId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EquipmentCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTag().map(f -> "tag=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalModelNumber().map(f -> "modelNumber=" + f + ", ").orElse("") +
            optionalSerialNumber().map(f -> "serialNumber=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalManufactureDate().map(f -> "manufactureDate=" + f + ", ").orElse("") +
            optionalDimension().map(f -> "dimension=" + f + ", ").orElse("") +
            optionalGrossWeight().map(f -> "grossWeight=" + f + ", ").orElse("") +
            optionalOnServiceDate().map(f -> "onServiceDate=" + f + ", ").orElse("") +
            optionalEhssCritical().map(f -> "ehssCritical=" + f + ", ").orElse("") +
            optionalRegulatory().map(f -> "regulatory=" + f + ", ").orElse("") +
            optionalWarrantyStartDate().map(f -> "warrantyStartDate=" + f + ", ").orElse("") +
            optionalWarrantyEndDate().map(f -> "warrantyEndDate=" + f + ", ").orElse("") +
            optionalDisposedDate().map(f -> "disposedDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalManufacturerId().map(f -> "manufacturerId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalEquipmentCategoryId().map(f -> "equipmentCategoryId=" + f + ", ").orElse("") +
            optionalEquipmentTypeId().map(f -> "equipmentTypeId=" + f + ", ").orElse("") +
            optionalPlantLocationId().map(f -> "plantLocationId=" + f + ", ").orElse("") +
            optionalWeightUomId().map(f -> "weightUomId=" + f + ", ").orElse("") +
            optionalProcurementInformationId().map(f -> "procurementInformationId=" + f + ", ").orElse("") +
            optionalEhssCriticalTypeId().map(f -> "ehssCriticalTypeId=" + f + ", ").orElse("") +
            optionalRegulatoryTypeId().map(f -> "regulatoryTypeId=" + f + ", ").orElse("") +
            optionalEquipmentStatusId().map(f -> "equipmentStatusId=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalFixedAssetId().map(f -> "fixedAssetId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalWorkTaskId().map(f -> "workTaskId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
