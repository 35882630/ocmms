package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.Equipment} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EquipmentDTO implements Serializable {

    private Long id;

    private String tag;

    private String description;

    private String modelNumber;

    private String serialNumber;

    private String memo;

    private LocalDate manufactureDate;

    private String dimension;

    private String grossWeight;

    private LocalDate onServiceDate;

    private Boolean ehssCritical;

    private Boolean regulatory;

    private LocalDate warrantyStartDate;

    private LocalDate warrantyEndDate;

    private LocalDate disposedDate;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationDTO manufacturer;

    private PlantSectionDTO plantSection;

    private EquipmentCategoryDTO equipmentCategory;

    private EquipmentTypeDTO equipmentType;

    private PlantLocationDTO plantLocation;

    private UnitOfMeasureDTO weightUom;

    private ProcurementInformationDTO procurementInformation;

    private EhssCriticalTypeDTO ehssCriticalType;

    private RegulatoryTypeDTO regulatoryType;

    private EquipmentStatusDTO equipmentStatus;

    private OrganizationMemberDTO owner;

    private FixedAssetDTO fixedAsset;

    private MaterialInventoryDTO materialInventory;

    private Set<WorkTaskDTO> workTasks = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getModelNumber() {
        return modelNumber;
    }

    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(String grossWeight) {
        this.grossWeight = grossWeight;
    }

    public LocalDate getOnServiceDate() {
        return onServiceDate;
    }

    public void setOnServiceDate(LocalDate onServiceDate) {
        this.onServiceDate = onServiceDate;
    }

    public Boolean getEhssCritical() {
        return ehssCritical;
    }

    public void setEhssCritical(Boolean ehssCritical) {
        this.ehssCritical = ehssCritical;
    }

    public Boolean getRegulatory() {
        return regulatory;
    }

    public void setRegulatory(Boolean regulatory) {
        this.regulatory = regulatory;
    }

    public LocalDate getWarrantyStartDate() {
        return warrantyStartDate;
    }

    public void setWarrantyStartDate(LocalDate warrantyStartDate) {
        this.warrantyStartDate = warrantyStartDate;
    }

    public LocalDate getWarrantyEndDate() {
        return warrantyEndDate;
    }

    public void setWarrantyEndDate(LocalDate warrantyEndDate) {
        this.warrantyEndDate = warrantyEndDate;
    }

    public LocalDate getDisposedDate() {
        return disposedDate;
    }

    public void setDisposedDate(LocalDate disposedDate) {
        this.disposedDate = disposedDate;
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

    public OrganizationDTO getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(OrganizationDTO manufacturer) {
        this.manufacturer = manufacturer;
    }

    public PlantSectionDTO getPlantSection() {
        return plantSection;
    }

    public void setPlantSection(PlantSectionDTO plantSection) {
        this.plantSection = plantSection;
    }

    public EquipmentCategoryDTO getEquipmentCategory() {
        return equipmentCategory;
    }

    public void setEquipmentCategory(EquipmentCategoryDTO equipmentCategory) {
        this.equipmentCategory = equipmentCategory;
    }

    public EquipmentTypeDTO getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(EquipmentTypeDTO equipmentType) {
        this.equipmentType = equipmentType;
    }

    public PlantLocationDTO getPlantLocation() {
        return plantLocation;
    }

    public void setPlantLocation(PlantLocationDTO plantLocation) {
        this.plantLocation = plantLocation;
    }

    public UnitOfMeasureDTO getWeightUom() {
        return weightUom;
    }

    public void setWeightUom(UnitOfMeasureDTO weightUom) {
        this.weightUom = weightUom;
    }

    public ProcurementInformationDTO getProcurementInformation() {
        return procurementInformation;
    }

    public void setProcurementInformation(ProcurementInformationDTO procurementInformation) {
        this.procurementInformation = procurementInformation;
    }

    public EhssCriticalTypeDTO getEhssCriticalType() {
        return ehssCriticalType;
    }

    public void setEhssCriticalType(EhssCriticalTypeDTO ehssCriticalType) {
        this.ehssCriticalType = ehssCriticalType;
    }

    public RegulatoryTypeDTO getRegulatoryType() {
        return regulatoryType;
    }

    public void setRegulatoryType(RegulatoryTypeDTO regulatoryType) {
        this.regulatoryType = regulatoryType;
    }

    public EquipmentStatusDTO getEquipmentStatus() {
        return equipmentStatus;
    }

    public void setEquipmentStatus(EquipmentStatusDTO equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public OrganizationMemberDTO getOwner() {
        return owner;
    }

    public void setOwner(OrganizationMemberDTO owner) {
        this.owner = owner;
    }

    public FixedAssetDTO getFixedAsset() {
        return fixedAsset;
    }

    public void setFixedAsset(FixedAssetDTO fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    public Set<WorkTaskDTO> getWorkTasks() {
        return workTasks;
    }

    public void setWorkTasks(Set<WorkTaskDTO> workTasks) {
        this.workTasks = workTasks;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EquipmentDTO)) {
            return false;
        }

        EquipmentDTO equipmentDTO = (EquipmentDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, equipmentDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EquipmentDTO{" +
            "id=" + getId() +
            ", tag='" + getTag() + "'" +
            ", description='" + getDescription() + "'" +
            ", modelNumber='" + getModelNumber() + "'" +
            ", serialNumber='" + getSerialNumber() + "'" +
            ", memo='" + getMemo() + "'" +
            ", manufactureDate='" + getManufactureDate() + "'" +
            ", dimension='" + getDimension() + "'" +
            ", grossWeight='" + getGrossWeight() + "'" +
            ", onServiceDate='" + getOnServiceDate() + "'" +
            ", ehssCritical='" + getEhssCritical() + "'" +
            ", regulatory='" + getRegulatory() + "'" +
            ", warrantyStartDate='" + getWarrantyStartDate() + "'" +
            ", warrantyEndDate='" + getWarrantyEndDate() + "'" +
            ", disposedDate='" + getDisposedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", manufacturer=" + getManufacturer() +
            ", plantSection=" + getPlantSection() +
            ", equipmentCategory=" + getEquipmentCategory() +
            ", equipmentType=" + getEquipmentType() +
            ", plantLocation=" + getPlantLocation() +
            ", weightUom=" + getWeightUom() +
            ", procurementInformation=" + getProcurementInformation() +
            ", ehssCriticalType=" + getEhssCriticalType() +
            ", regulatoryType=" + getRegulatoryType() +
            ", equipmentStatus=" + getEquipmentStatus() +
            ", owner=" + getOwner() +
            ", fixedAsset=" + getFixedAsset() +
            ", materialInventory=" + getMaterialInventory() +
            ", workTasks=" + getWorkTasks() +
            "}";
    }
}
