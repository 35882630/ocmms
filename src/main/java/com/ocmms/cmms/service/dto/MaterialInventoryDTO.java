package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaterialInventory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryDTO implements Serializable {

    private Long id;

    private BigDecimal totalInstocked;

    private BigDecimal currentStock;

    private BigDecimal availableStock;

    private BigDecimal minStock;

    private BigDecimal maxStock;

    private BigDecimal reorderStock;

    private Long shelfLifeDay;

    private Boolean useLife;

    private String code;

    private String name;

    private Boolean criticalPart;

    private String shortDescription;

    private String longDescription;

    private Boolean hazardousMaterial;

    private String instockRequirement;

    private BigDecimal totalOutstocked;

    private BigDecimal avgUnitPrice;

    private BigDecimal safetyStock;

    private BigDecimal onOrderQuantity;

    private BigDecimal toOrderQuantity;

    private OrganizationMemberDTO owner;

    private AbcIndicatorDTO abcIndicator;

    private UnitOfMeasureDTO unitOfMeasure;

    private MaterialTypeDTO materialType;

    private MaterialDisciplineDTO materialDiscipline;

    private MaterialCategoryDTO materialCategory;

    private InstockTypeDTO instockType;

    private UnspscCodeDTO unspscCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTotalInstocked() {
        return totalInstocked;
    }

    public void setTotalInstocked(BigDecimal totalInstocked) {
        this.totalInstocked = totalInstocked;
    }

    public BigDecimal getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(BigDecimal currentStock) {
        this.currentStock = currentStock;
    }

    public BigDecimal getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(BigDecimal availableStock) {
        this.availableStock = availableStock;
    }

    public BigDecimal getMinStock() {
        return minStock;
    }

    public void setMinStock(BigDecimal minStock) {
        this.minStock = minStock;
    }

    public BigDecimal getMaxStock() {
        return maxStock;
    }

    public void setMaxStock(BigDecimal maxStock) {
        this.maxStock = maxStock;
    }

    public BigDecimal getReorderStock() {
        return reorderStock;
    }

    public void setReorderStock(BigDecimal reorderStock) {
        this.reorderStock = reorderStock;
    }

    public Long getShelfLifeDay() {
        return shelfLifeDay;
    }

    public void setShelfLifeDay(Long shelfLifeDay) {
        this.shelfLifeDay = shelfLifeDay;
    }

    public Boolean getUseLife() {
        return useLife;
    }

    public void setUseLife(Boolean useLife) {
        this.useLife = useLife;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getCriticalPart() {
        return criticalPart;
    }

    public void setCriticalPart(Boolean criticalPart) {
        this.criticalPart = criticalPart;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getLongDescription() {
        return longDescription;
    }

    public void setLongDescription(String longDescription) {
        this.longDescription = longDescription;
    }

    public Boolean getHazardousMaterial() {
        return hazardousMaterial;
    }

    public void setHazardousMaterial(Boolean hazardousMaterial) {
        this.hazardousMaterial = hazardousMaterial;
    }

    public String getInstockRequirement() {
        return instockRequirement;
    }

    public void setInstockRequirement(String instockRequirement) {
        this.instockRequirement = instockRequirement;
    }

    public BigDecimal getTotalOutstocked() {
        return totalOutstocked;
    }

    public void setTotalOutstocked(BigDecimal totalOutstocked) {
        this.totalOutstocked = totalOutstocked;
    }

    public BigDecimal getAvgUnitPrice() {
        return avgUnitPrice;
    }

    public void setAvgUnitPrice(BigDecimal avgUnitPrice) {
        this.avgUnitPrice = avgUnitPrice;
    }

    public BigDecimal getSafetyStock() {
        return safetyStock;
    }

    public void setSafetyStock(BigDecimal safetyStock) {
        this.safetyStock = safetyStock;
    }

    public BigDecimal getOnOrderQuantity() {
        return onOrderQuantity;
    }

    public void setOnOrderQuantity(BigDecimal onOrderQuantity) {
        this.onOrderQuantity = onOrderQuantity;
    }

    public BigDecimal getToOrderQuantity() {
        return toOrderQuantity;
    }

    public void setToOrderQuantity(BigDecimal toOrderQuantity) {
        this.toOrderQuantity = toOrderQuantity;
    }

    public OrganizationMemberDTO getOwner() {
        return owner;
    }

    public void setOwner(OrganizationMemberDTO owner) {
        this.owner = owner;
    }

    public AbcIndicatorDTO getAbcIndicator() {
        return abcIndicator;
    }

    public void setAbcIndicator(AbcIndicatorDTO abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    public UnitOfMeasureDTO getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(UnitOfMeasureDTO unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public MaterialTypeDTO getMaterialType() {
        return materialType;
    }

    public void setMaterialType(MaterialTypeDTO materialType) {
        this.materialType = materialType;
    }

    public MaterialDisciplineDTO getMaterialDiscipline() {
        return materialDiscipline;
    }

    public void setMaterialDiscipline(MaterialDisciplineDTO materialDiscipline) {
        this.materialDiscipline = materialDiscipline;
    }

    public MaterialCategoryDTO getMaterialCategory() {
        return materialCategory;
    }

    public void setMaterialCategory(MaterialCategoryDTO materialCategory) {
        this.materialCategory = materialCategory;
    }

    public InstockTypeDTO getInstockType() {
        return instockType;
    }

    public void setInstockType(InstockTypeDTO instockType) {
        this.instockType = instockType;
    }

    public UnspscCodeDTO getUnspscCode() {
        return unspscCode;
    }

    public void setUnspscCode(UnspscCodeDTO unspscCode) {
        this.unspscCode = unspscCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialInventoryDTO)) {
            return false;
        }

        MaterialInventoryDTO materialInventoryDTO = (MaterialInventoryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, materialInventoryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventoryDTO{" +
            "id=" + getId() +
            ", totalInstocked=" + getTotalInstocked() +
            ", currentStock=" + getCurrentStock() +
            ", availableStock=" + getAvailableStock() +
            ", minStock=" + getMinStock() +
            ", maxStock=" + getMaxStock() +
            ", reorderStock=" + getReorderStock() +
            ", shelfLifeDay=" + getShelfLifeDay() +
            ", useLife='" + getUseLife() + "'" +
            ", code='" + getCode() + "'" +
            ", name='" + getName() + "'" +
            ", criticalPart='" + getCriticalPart() + "'" +
            ", shortDescription='" + getShortDescription() + "'" +
            ", longDescription='" + getLongDescription() + "'" +
            ", hazardousMaterial='" + getHazardousMaterial() + "'" +
            ", instockRequirement='" + getInstockRequirement() + "'" +
            ", totalOutstocked=" + getTotalOutstocked() +
            ", avgUnitPrice=" + getAvgUnitPrice() +
            ", safetyStock=" + getSafetyStock() +
            ", onOrderQuantity=" + getOnOrderQuantity() +
            ", toOrderQuantity=" + getToOrderQuantity() +
            ", owner=" + getOwner() +
            ", abcIndicator=" + getAbcIndicator() +
            ", unitOfMeasure=" + getUnitOfMeasure() +
            ", materialType=" + getMaterialType() +
            ", materialDiscipline=" + getMaterialDiscipline() +
            ", materialCategory=" + getMaterialCategory() +
            ", instockType=" + getInstockType() +
            ", unspscCode=" + getUnspscCode() +
            "}";
    }
}
