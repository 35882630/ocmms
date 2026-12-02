package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ProcurementInformation.
 */
@Entity
@Table(name = "procurement_information")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcurementInformation implements Serializable {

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
    private Organization supplier;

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
            "}";
    }
}
