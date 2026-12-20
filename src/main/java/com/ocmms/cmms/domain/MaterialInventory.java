package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.MaterialStatus;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MaterialInventory.
 */
@Entity
@Table(name = "material_inventory")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInventory extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "available_stock", precision = 21, scale = 2)
    private BigDecimal availableStock;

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

    @Column(name = "safety_stock", precision = 21, scale = 2)
    private BigDecimal safetyStock;

    @Enumerated(EnumType.STRING)
    @Column(name = "material_status")
    private MaterialStatus materialStatus;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "materialInventory")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "receiver", "procurementInformation", "materialInventory", "stockLocation" }, allowSetters = true)
    private Set<MaterialInstock> materialInstocks = new HashSet<>();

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

    public MaterialStatus getMaterialStatus() {
        return this.materialStatus;
    }

    public MaterialInventory materialStatus(MaterialStatus materialStatus) {
        this.setMaterialStatus(materialStatus);
        return this;
    }

    public void setMaterialStatus(MaterialStatus materialStatus) {
        this.materialStatus = materialStatus;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MaterialInventory createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MaterialInventory createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public MaterialInventory lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public MaterialInventory lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public MaterialInventory setIsPersisted() {
        this.isPersisted = true;
        return this;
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

    public Set<MaterialInstock> getMaterialInstocks() {
        return this.materialInstocks;
    }

    public void setMaterialInstocks(Set<MaterialInstock> materialInstocks) {
        if (this.materialInstocks != null) {
            this.materialInstocks.forEach(i -> i.setMaterialInventory(null));
        }
        if (materialInstocks != null) {
            materialInstocks.forEach(i -> i.setMaterialInventory(this));
        }
        this.materialInstocks = materialInstocks;
    }

    public MaterialInventory materialInstocks(Set<MaterialInstock> materialInstocks) {
        this.setMaterialInstocks(materialInstocks);
        return this;
    }

    public MaterialInventory addMaterialInstock(MaterialInstock materialInstock) {
        this.materialInstocks.add(materialInstock);
        materialInstock.setMaterialInventory(this);
        return this;
    }

    public MaterialInventory removeMaterialInstock(MaterialInstock materialInstock) {
        this.materialInstocks.remove(materialInstock);
        materialInstock.setMaterialInventory(null);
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
            "}";
    }
}
