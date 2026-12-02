package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Equipment.
 */
@Entity
@Table(name = "equipment")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Equipment implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "tag")
    private String tag;

    @Column(name = "description")
    private String description;

    @Column(name = "model_number")
    private String modelNumber;

    @Column(name = "serial_number")
    private String serialNumber;

    @Column(name = "memo")
    private String memo;

    @Column(name = "manufacture_date")
    private LocalDate manufactureDate;

    @Column(name = "dimension")
    private String dimension;

    @Column(name = "gross_weight")
    private String grossWeight;

    @Column(name = "on_service_date")
    private LocalDate onServiceDate;

    @Column(name = "ehss_critical")
    private Boolean ehssCritical;

    @Column(name = "regulatory")
    private Boolean regulatory;

    @Column(name = "warranty_start_date")
    private LocalDate warrantyStartDate;

    @Column(name = "warranty_end_date")
    private LocalDate warrantyEndDate;

    @Column(name = "disposed_date")
    private LocalDate disposedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    private Organization manufacturer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(fetch = FetchType.LAZY)
    private EquipmentCategory equipmentCategory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentEquipmentType" }, allowSetters = true)
    private EquipmentType equipmentType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantLocation plantLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    private UnitOfMeasure weightUom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "requester", "materialInventory", "currency", "purchaseRequestPriority", "purchaseRequestCategory", "supplier" },
        allowSetters = true
    )
    private ProcurementInformation procurementInformation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentCriticalType" }, allowSetters = true)
    private EhssCriticalType ehssCriticalType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentType" }, allowSetters = true)
    private RegulatoryType regulatoryType;

    @ManyToOne(fetch = FetchType.LAZY)
    private EquipmentStatus equipmentStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "assetStatus", "assetType", "organization", "focalPoint", "capitalizedCurrency", "costCenter" },
        allowSetters = true
    )
    private FixedAsset fixedAsset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "owner",
            "abcIndicator",
            "unitOfMeasure",
            "materialType",
            "materialDiscipline",
            "materialCategory",
            "instockType",
            "unspscCode",
        },
        allowSetters = true
    )
    private MaterialInventory materialInventory;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Equipment id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTag() {
        return this.tag;
    }

    public Equipment tag(String tag) {
        this.setTag(tag);
        return this;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDescription() {
        return this.description;
    }

    public Equipment description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getModelNumber() {
        return this.modelNumber;
    }

    public Equipment modelNumber(String modelNumber) {
        this.setModelNumber(modelNumber);
        return this;
    }

    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public Equipment serialNumber(String serialNumber) {
        this.setSerialNumber(serialNumber);
        return this;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getMemo() {
        return this.memo;
    }

    public Equipment memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public LocalDate getManufactureDate() {
        return this.manufactureDate;
    }

    public Equipment manufactureDate(LocalDate manufactureDate) {
        this.setManufactureDate(manufactureDate);
        return this;
    }

    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public String getDimension() {
        return this.dimension;
    }

    public Equipment dimension(String dimension) {
        this.setDimension(dimension);
        return this;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getGrossWeight() {
        return this.grossWeight;
    }

    public Equipment grossWeight(String grossWeight) {
        this.setGrossWeight(grossWeight);
        return this;
    }

    public void setGrossWeight(String grossWeight) {
        this.grossWeight = grossWeight;
    }

    public LocalDate getOnServiceDate() {
        return this.onServiceDate;
    }

    public Equipment onServiceDate(LocalDate onServiceDate) {
        this.setOnServiceDate(onServiceDate);
        return this;
    }

    public void setOnServiceDate(LocalDate onServiceDate) {
        this.onServiceDate = onServiceDate;
    }

    public Boolean getEhssCritical() {
        return this.ehssCritical;
    }

    public Equipment ehssCritical(Boolean ehssCritical) {
        this.setEhssCritical(ehssCritical);
        return this;
    }

    public void setEhssCritical(Boolean ehssCritical) {
        this.ehssCritical = ehssCritical;
    }

    public Boolean getRegulatory() {
        return this.regulatory;
    }

    public Equipment regulatory(Boolean regulatory) {
        this.setRegulatory(regulatory);
        return this;
    }

    public void setRegulatory(Boolean regulatory) {
        this.regulatory = regulatory;
    }

    public LocalDate getWarrantyStartDate() {
        return this.warrantyStartDate;
    }

    public Equipment warrantyStartDate(LocalDate warrantyStartDate) {
        this.setWarrantyStartDate(warrantyStartDate);
        return this;
    }

    public void setWarrantyStartDate(LocalDate warrantyStartDate) {
        this.warrantyStartDate = warrantyStartDate;
    }

    public LocalDate getWarrantyEndDate() {
        return this.warrantyEndDate;
    }

    public Equipment warrantyEndDate(LocalDate warrantyEndDate) {
        this.setWarrantyEndDate(warrantyEndDate);
        return this;
    }

    public void setWarrantyEndDate(LocalDate warrantyEndDate) {
        this.warrantyEndDate = warrantyEndDate;
    }

    public LocalDate getDisposedDate() {
        return this.disposedDate;
    }

    public Equipment disposedDate(LocalDate disposedDate) {
        this.setDisposedDate(disposedDate);
        return this;
    }

    public void setDisposedDate(LocalDate disposedDate) {
        this.disposedDate = disposedDate;
    }

    public Organization getManufacturer() {
        return this.manufacturer;
    }

    public void setManufacturer(Organization organization) {
        this.manufacturer = organization;
    }

    public Equipment manufacturer(Organization organization) {
        this.setManufacturer(organization);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public Equipment plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public EquipmentCategory getEquipmentCategory() {
        return this.equipmentCategory;
    }

    public void setEquipmentCategory(EquipmentCategory equipmentCategory) {
        this.equipmentCategory = equipmentCategory;
    }

    public Equipment equipmentCategory(EquipmentCategory equipmentCategory) {
        this.setEquipmentCategory(equipmentCategory);
        return this;
    }

    public EquipmentType getEquipmentType() {
        return this.equipmentType;
    }

    public void setEquipmentType(EquipmentType equipmentType) {
        this.equipmentType = equipmentType;
    }

    public Equipment equipmentType(EquipmentType equipmentType) {
        this.setEquipmentType(equipmentType);
        return this;
    }

    public PlantLocation getPlantLocation() {
        return this.plantLocation;
    }

    public void setPlantLocation(PlantLocation plantLocation) {
        this.plantLocation = plantLocation;
    }

    public Equipment plantLocation(PlantLocation plantLocation) {
        this.setPlantLocation(plantLocation);
        return this;
    }

    public UnitOfMeasure getWeightUom() {
        return this.weightUom;
    }

    public void setWeightUom(UnitOfMeasure unitOfMeasure) {
        this.weightUom = unitOfMeasure;
    }

    public Equipment weightUom(UnitOfMeasure unitOfMeasure) {
        this.setWeightUom(unitOfMeasure);
        return this;
    }

    public ProcurementInformation getProcurementInformation() {
        return this.procurementInformation;
    }

    public void setProcurementInformation(ProcurementInformation procurementInformation) {
        this.procurementInformation = procurementInformation;
    }

    public Equipment procurementInformation(ProcurementInformation procurementInformation) {
        this.setProcurementInformation(procurementInformation);
        return this;
    }

    public EhssCriticalType getEhssCriticalType() {
        return this.ehssCriticalType;
    }

    public void setEhssCriticalType(EhssCriticalType ehssCriticalType) {
        this.ehssCriticalType = ehssCriticalType;
    }

    public Equipment ehssCriticalType(EhssCriticalType ehssCriticalType) {
        this.setEhssCriticalType(ehssCriticalType);
        return this;
    }

    public RegulatoryType getRegulatoryType() {
        return this.regulatoryType;
    }

    public void setRegulatoryType(RegulatoryType regulatoryType) {
        this.regulatoryType = regulatoryType;
    }

    public Equipment regulatoryType(RegulatoryType regulatoryType) {
        this.setRegulatoryType(regulatoryType);
        return this;
    }

    public EquipmentStatus getEquipmentStatus() {
        return this.equipmentStatus;
    }

    public void setEquipmentStatus(EquipmentStatus equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public Equipment equipmentStatus(EquipmentStatus equipmentStatus) {
        this.setEquipmentStatus(equipmentStatus);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public Equipment owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public FixedAsset getFixedAsset() {
        return this.fixedAsset;
    }

    public void setFixedAsset(FixedAsset fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    public Equipment fixedAsset(FixedAsset fixedAsset) {
        this.setFixedAsset(fixedAsset);
        return this;
    }

    public MaterialInventory getMaterialInventory() {
        return this.materialInventory;
    }

    public void setMaterialInventory(MaterialInventory materialInventory) {
        this.materialInventory = materialInventory;
    }

    public Equipment materialInventory(MaterialInventory materialInventory) {
        this.setMaterialInventory(materialInventory);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Equipment)) {
            return false;
        }
        return getId() != null && getId().equals(((Equipment) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Equipment{" +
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
            "}";
    }
}
