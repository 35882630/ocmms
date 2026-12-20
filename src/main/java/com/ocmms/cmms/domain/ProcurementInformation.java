package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProcurementInformation.
 */
@Entity
@Table(name = "procurement_information")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcurementInformation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "requisition_date")
    private LocalDate requisitionDate;

    @Column(name = "requisition")
    private String requisition;

    @Column(name = "purchase_order_date")
    private LocalDate purchaseOrderDate;

    @Column(name = "purchase_order")
    private String purchaseOrder;

    @Column(name = "quantity", precision = 21, scale = 2)
    private BigDecimal quantity;

    @Column(name = "instocked", precision = 21, scale = 2)
    private BigDecimal instocked;

    @Column(name = "unit_price", precision = 21, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "memo")
    private String memo;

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
    private OrganizationMember requester;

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
            "materialInstocks",
        },
        allowSetters = true
    )
    private MaterialInventory materialInventory;

    @ManyToOne(fetch = FetchType.LAZY)
    private Currency currency;

    @ManyToOne(fetch = FetchType.LAZY)
    private PurchaseRequestPriority purchaseRequestPriority;

    @ManyToOne(fetch = FetchType.LAZY)
    private PurchaseRequestCategory purchaseRequestCategory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentOrganization", "childOrganizationses" }, allowSetters = true)
    private Organization supplier;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "procurementInformation")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "receiver", "procurementInformation", "materialInventory", "stockLocation" }, allowSetters = true)
    private Set<MaterialInstock> materialInstocks = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProcurementInformation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getRequisitionDate() {
        return this.requisitionDate;
    }

    public ProcurementInformation requisitionDate(LocalDate requisitionDate) {
        this.setRequisitionDate(requisitionDate);
        return this;
    }

    public void setRequisitionDate(LocalDate requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public String getRequisition() {
        return this.requisition;
    }

    public ProcurementInformation requisition(String requisition) {
        this.setRequisition(requisition);
        return this;
    }

    public void setRequisition(String requisition) {
        this.requisition = requisition;
    }

    public LocalDate getPurchaseOrderDate() {
        return this.purchaseOrderDate;
    }

    public ProcurementInformation purchaseOrderDate(LocalDate purchaseOrderDate) {
        this.setPurchaseOrderDate(purchaseOrderDate);
        return this;
    }

    public void setPurchaseOrderDate(LocalDate purchaseOrderDate) {
        this.purchaseOrderDate = purchaseOrderDate;
    }

    public String getPurchaseOrder() {
        return this.purchaseOrder;
    }

    public ProcurementInformation purchaseOrder(String purchaseOrder) {
        this.setPurchaseOrder(purchaseOrder);
        return this;
    }

    public void setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public ProcurementInformation quantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getInstocked() {
        return this.instocked;
    }

    public ProcurementInformation instocked(BigDecimal instocked) {
        this.setInstocked(instocked);
        return this;
    }

    public void setInstocked(BigDecimal instocked) {
        this.instocked = instocked;
    }

    public BigDecimal getUnitPrice() {
        return this.unitPrice;
    }

    public ProcurementInformation unitPrice(BigDecimal unitPrice) {
        this.setUnitPrice(unitPrice);
        return this;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProcurementInformation memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProcurementInformation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProcurementInformation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProcurementInformation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProcurementInformation lastModifiedDate(Instant lastModifiedDate) {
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

    public ProcurementInformation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getRequester() {
        return this.requester;
    }

    public void setRequester(OrganizationMember organizationMember) {
        this.requester = organizationMember;
    }

    public ProcurementInformation requester(OrganizationMember organizationMember) {
        this.setRequester(organizationMember);
        return this;
    }

    public MaterialInventory getMaterialInventory() {
        return this.materialInventory;
    }

    public void setMaterialInventory(MaterialInventory materialInventory) {
        this.materialInventory = materialInventory;
    }

    public ProcurementInformation materialInventory(MaterialInventory materialInventory) {
        this.setMaterialInventory(materialInventory);
        return this;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public ProcurementInformation currency(Currency currency) {
        this.setCurrency(currency);
        return this;
    }

    public PurchaseRequestPriority getPurchaseRequestPriority() {
        return this.purchaseRequestPriority;
    }

    public void setPurchaseRequestPriority(PurchaseRequestPriority purchaseRequestPriority) {
        this.purchaseRequestPriority = purchaseRequestPriority;
    }

    public ProcurementInformation purchaseRequestPriority(PurchaseRequestPriority purchaseRequestPriority) {
        this.setPurchaseRequestPriority(purchaseRequestPriority);
        return this;
    }

    public PurchaseRequestCategory getPurchaseRequestCategory() {
        return this.purchaseRequestCategory;
    }

    public void setPurchaseRequestCategory(PurchaseRequestCategory purchaseRequestCategory) {
        this.purchaseRequestCategory = purchaseRequestCategory;
    }

    public ProcurementInformation purchaseRequestCategory(PurchaseRequestCategory purchaseRequestCategory) {
        this.setPurchaseRequestCategory(purchaseRequestCategory);
        return this;
    }

    public Organization getSupplier() {
        return this.supplier;
    }

    public void setSupplier(Organization organization) {
        this.supplier = organization;
    }

    public ProcurementInformation supplier(Organization organization) {
        this.setSupplier(organization);
        return this;
    }

    public Set<MaterialInstock> getMaterialInstocks() {
        return this.materialInstocks;
    }

    public void setMaterialInstocks(Set<MaterialInstock> materialInstocks) {
        if (this.materialInstocks != null) {
            this.materialInstocks.forEach(i -> i.setProcurementInformation(null));
        }
        if (materialInstocks != null) {
            materialInstocks.forEach(i -> i.setProcurementInformation(this));
        }
        this.materialInstocks = materialInstocks;
    }

    public ProcurementInformation materialInstocks(Set<MaterialInstock> materialInstocks) {
        this.setMaterialInstocks(materialInstocks);
        return this;
    }

    public ProcurementInformation addMaterialInstock(MaterialInstock materialInstock) {
        this.materialInstocks.add(materialInstock);
        materialInstock.setProcurementInformation(this);
        return this;
    }

    public ProcurementInformation removeMaterialInstock(MaterialInstock materialInstock) {
        this.materialInstocks.remove(materialInstock);
        materialInstock.setProcurementInformation(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcurementInformation)) {
            return false;
        }
        return getId() != null && getId().equals(((ProcurementInformation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcurementInformation{" +
            "id=" + getId() +
            ", requisitionDate='" + getRequisitionDate() + "'" +
            ", requisition='" + getRequisition() + "'" +
            ", purchaseOrderDate='" + getPurchaseOrderDate() + "'" +
            ", purchaseOrder='" + getPurchaseOrder() + "'" +
            ", quantity=" + getQuantity() +
            ", instocked=" + getInstocked() +
            ", unitPrice=" + getUnitPrice() +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
