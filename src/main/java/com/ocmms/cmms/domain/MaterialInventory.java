package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MaterialInventory.
 */
@Entity
@Table(name = "material_inventory")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventory implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "total_instocked", precision = 21, scale = 2)
    private BigDecimal totalInstocked;

    @Column(name = "current_stock", precision = 21, scale = 2)
    private BigDecimal currentStock;

    @Column(name = "available_stock", precision = 21, scale = 2)
    private BigDecimal availableStock;

    @Column(name = "min_stock", precision = 21, scale = 2)
    private BigDecimal minStock;

    @Column(name = "max_stock", precision = 21, scale = 2)
    private BigDecimal maxStock;

    @Column(name = "reorder_stock", precision = 21, scale = 2)
    private BigDecimal reorderStock;

    @Column(name = "shelf_life_day")
    private Long shelfLifeDay;

    @Column(name = "use_life")
    private Boolean useLife;

    @Column(name = "code")
    private String code;

    @Column(name = "name")
    private String name;

    @Column(name = "critical_part")
    private Boolean criticalPart;

    @Column(name = "short_description")
    private String shortDescription;

    @Column(name = "long_description")
    private String longDescription;

    @Column(name = "hazardous_material")
    private Boolean hazardousMaterial;

    @Column(name = "instock_requirement")
    private String instockRequirement;

    @Column(name = "total_outstocked", precision = 21, scale = 2)
    private BigDecimal totalOutstocked;

    @Column(name = "avg_unit_price", precision = 21, scale = 2)
    private BigDecimal avgUnitPrice;

    @Column(name = "safety_stock", precision = 21, scale = 2)
    private BigDecimal safetyStock;

    @Column(name = "on_order_quantity", precision = 21, scale = 2)
    private BigDecimal onOrderQuantity;

    @Column(name = "to_order_quantity", precision = 21, scale = 2)
    private BigDecimal toOrderQuantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @ManyToOne(fetch = FetchType.LAZY)
    private AbcIndicator abcIndicator;

    @ManyToOne(fetch = FetchType.LAZY)
    private UnitOfMeasure unitOfMeasure;

    @ManyToOne(fetch = FetchType.LAZY)
    private MaterialType materialType;

    @ManyToOne(fetch = FetchType.LAZY)
    private MaterialDiscipline materialDiscipline;

    @ManyToOne(fetch = FetchType.LAZY)
    private MaterialCategory materialCategory;

    @ManyToOne(fetch = FetchType.LAZY)
    private InstockType instockType;

    @ManyToOne(fetch = FetchType.LAZY)
    private UnspscCode unspscCode;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaterialInventory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTotalInstocked() {
        return this.totalInstocked;
    }

    public MaterialInventory totalInstocked(BigDecimal totalInstocked) {
        this.setTotalInstocked(totalInstocked);
        return this;
    }

    public void setTotalInstocked(BigDecimal totalInstocked) {
        this.totalInstocked = totalInstocked;
    }

    public BigDecimal getCurrentStock() {
        return this.currentStock;
    }

    public MaterialInventory currentStock(BigDecimal currentStock) {
        this.setCurrentStock(currentStock);
        return this;
    }

    public void setCurrentStock(BigDecimal currentStock) {
        this.currentStock = currentStock;
    }

    public BigDecimal getAvailableStock() {
        return this.availableStock;
    }

    public MaterialInventory availableStock(BigDecimal availableStock) {
        this.setAvailableStock(availableStock);
        return this;
    }

    public void setAvailableStock(BigDecimal availableStock) {
        this.availableStock = availableStock;
    }

    public BigDecimal getMinStock() {
        return this.minStock;
    }

    public MaterialInventory minStock(BigDecimal minStock) {
        this.setMinStock(minStock);
        return this;
    }

    public void setMinStock(BigDecimal minStock) {
        this.minStock = minStock;
    }

    public BigDecimal getMaxStock() {
        return this.maxStock;
    }

    public MaterialInventory maxStock(BigDecimal maxStock) {
        this.setMaxStock(maxStock);
        return this;
    }

    public void setMaxStock(BigDecimal maxStock) {
        this.maxStock = maxStock;
    }

    public BigDecimal getReorderStock() {
        return this.reorderStock;
    }

    public MaterialInventory reorderStock(BigDecimal reorderStock) {
        this.setReorderStock(reorderStock);
        return this;
    }

    public void setReorderStock(BigDecimal reorderStock) {
        this.reorderStock = reorderStock;
    }

    public Long getShelfLifeDay() {
        return this.shelfLifeDay;
    }

    public MaterialInventory shelfLifeDay(Long shelfLifeDay) {
        this.setShelfLifeDay(shelfLifeDay);
        return this;
    }

    public void setShelfLifeDay(Long shelfLifeDay) {
        this.shelfLifeDay = shelfLifeDay;
    }

    public Boolean getUseLife() {
        return this.useLife;
    }

    public MaterialInventory useLife(Boolean useLife) {
        this.setUseLife(useLife);
        return this;
    }

    public void setUseLife(Boolean useLife) {
        this.useLife = useLife;
    }

    public String getCode() {
        return this.code;
    }

    public MaterialInventory code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public MaterialInventory name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getCriticalPart() {
        return this.criticalPart;
    }

    public MaterialInventory criticalPart(Boolean criticalPart) {
        this.setCriticalPart(criticalPart);
        return this;
    }

    public void setCriticalPart(Boolean criticalPart) {
        this.criticalPart = criticalPart;
    }

    public String getShortDescription() {
        return this.shortDescription;
    }

    public MaterialInventory shortDescription(String shortDescription) {
        this.setShortDescription(shortDescription);
        return this;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getLongDescription() {
        return this.longDescription;
    }

    public MaterialInventory longDescription(String longDescription) {
        this.setLongDescription(longDescription);
        return this;
    }

    public void setLongDescription(String longDescription) {
        this.longDescription = longDescription;
    }

    public Boolean getHazardousMaterial() {
        return this.hazardousMaterial;
    }

    public MaterialInventory hazardousMaterial(Boolean hazardousMaterial) {
        this.setHazardousMaterial(hazardousMaterial);
        return this;
    }

    public void setHazardousMaterial(Boolean hazardousMaterial) {
        this.hazardousMaterial = hazardousMaterial;
    }

    public String getInstockRequirement() {
        return this.instockRequirement;
    }

    public MaterialInventory instockRequirement(String instockRequirement) {
        this.setInstockRequirement(instockRequirement);
        return this;
    }

    public void setInstockRequirement(String instockRequirement) {
        this.instockRequirement = instockRequirement;
    }

    public BigDecimal getTotalOutstocked() {
        return this.totalOutstocked;
    }

    public MaterialInventory totalOutstocked(BigDecimal totalOutstocked) {
        this.setTotalOutstocked(totalOutstocked);
        return this;
    }

    public void setTotalOutstocked(BigDecimal totalOutstocked) {
        this.totalOutstocked = totalOutstocked;
    }

    public BigDecimal getAvgUnitPrice() {
        return this.avgUnitPrice;
    }

    public MaterialInventory avgUnitPrice(BigDecimal avgUnitPrice) {
        this.setAvgUnitPrice(avgUnitPrice);
        return this;
    }

    public void setAvgUnitPrice(BigDecimal avgUnitPrice) {
        this.avgUnitPrice = avgUnitPrice;
    }

    public BigDecimal getSafetyStock() {
        return this.safetyStock;
    }

    public MaterialInventory safetyStock(BigDecimal safetyStock) {
        this.setSafetyStock(safetyStock);
        return this;
    }

    public void setSafetyStock(BigDecimal safetyStock) {
        this.safetyStock = safetyStock;
    }

    public BigDecimal getOnOrderQuantity() {
        return this.onOrderQuantity;
    }

    public MaterialInventory onOrderQuantity(BigDecimal onOrderQuantity) {
        this.setOnOrderQuantity(onOrderQuantity);
        return this;
    }

    public void setOnOrderQuantity(BigDecimal onOrderQuantity) {
        this.onOrderQuantity = onOrderQuantity;
    }

    public BigDecimal getToOrderQuantity() {
        return this.toOrderQuantity;
    }

    public MaterialInventory toOrderQuantity(BigDecimal toOrderQuantity) {
        this.setToOrderQuantity(toOrderQuantity);
        return this;
    }

    public void setToOrderQuantity(BigDecimal toOrderQuantity) {
        this.toOrderQuantity = toOrderQuantity;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public MaterialInventory owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public AbcIndicator getAbcIndicator() {
        return this.abcIndicator;
    }

    public void setAbcIndicator(AbcIndicator abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    public MaterialInventory abcIndicator(AbcIndicator abcIndicator) {
        this.setAbcIndicator(abcIndicator);
        return this;
    }

    public UnitOfMeasure getUnitOfMeasure() {
        return this.unitOfMeasure;
    }

    public void setUnitOfMeasure(UnitOfMeasure unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public MaterialInventory unitOfMeasure(UnitOfMeasure unitOfMeasure) {
        this.setUnitOfMeasure(unitOfMeasure);
        return this;
    }

    public MaterialType getMaterialType() {
        return this.materialType;
    }

    public void setMaterialType(MaterialType materialType) {
        this.materialType = materialType;
    }

    public MaterialInventory materialType(MaterialType materialType) {
        this.setMaterialType(materialType);
        return this;
    }

    public MaterialDiscipline getMaterialDiscipline() {
        return this.materialDiscipline;
    }

    public void setMaterialDiscipline(MaterialDiscipline materialDiscipline) {
        this.materialDiscipline = materialDiscipline;
    }

    public MaterialInventory materialDiscipline(MaterialDiscipline materialDiscipline) {
        this.setMaterialDiscipline(materialDiscipline);
        return this;
    }

    public MaterialCategory getMaterialCategory() {
        return this.materialCategory;
    }

    public void setMaterialCategory(MaterialCategory materialCategory) {
        this.materialCategory = materialCategory;
    }

    public MaterialInventory materialCategory(MaterialCategory materialCategory) {
        this.setMaterialCategory(materialCategory);
        return this;
    }

    public InstockType getInstockType() {
        return this.instockType;
    }

    public void setInstockType(InstockType instockType) {
        this.instockType = instockType;
    }

    public MaterialInventory instockType(InstockType instockType) {
        this.setInstockType(instockType);
        return this;
    }

    public UnspscCode getUnspscCode() {
        return this.unspscCode;
    }

    public void setUnspscCode(UnspscCode unspscCode) {
        this.unspscCode = unspscCode;
    }

    public MaterialInventory unspscCode(UnspscCode unspscCode) {
        this.setUnspscCode(unspscCode);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialInventory)) {
            return false;
        }
        return getId() != null && getId().equals(((MaterialInventory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInventory{" +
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
            "}";
    }
}
