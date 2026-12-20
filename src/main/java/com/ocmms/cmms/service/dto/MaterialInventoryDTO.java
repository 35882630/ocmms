package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.MaterialStatus;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaterialInventory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventoryDTO implements Serializable {

    private Long id;

    private BigDecimal availableStock;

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

    private BigDecimal safetyStock;

    private MaterialStatus materialStatus;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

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

    public BigDecimal getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(BigDecimal availableStock) {
        this.availableStock = availableStock;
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

    public BigDecimal getSafetyStock() {
        return safetyStock;
    }

    public void setSafetyStock(BigDecimal safetyStock) {
        this.safetyStock = safetyStock;
    }

    public MaterialStatus getMaterialStatus() {
        return materialStatus;
    }

    public void setMaterialStatus(MaterialStatus materialStatus) {
        this.materialStatus = materialStatus;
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
            ", availableStock=" + getAvailableStock() +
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
            ", safetyStock=" + getSafetyStock() +
            ", materialStatus='" + getMaterialStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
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
