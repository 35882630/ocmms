package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProcurementInformation} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcurementInformationDTO implements Serializable {

    private Long id;

    private LocalDate requisitionDate;

    private String requisition;

    private LocalDate purchaseOrderDate;

    private String purchaseOrder;

    private BigDecimal quantity;

    private BigDecimal instocked;

    private BigDecimal unitPrice;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO requester;

    private MaterialInventoryDTO materialInventory;

    private CurrencyDTO currency;

    private PurchaseRequestPriorityDTO purchaseRequestPriority;

    private PurchaseRequestCategoryDTO purchaseRequestCategory;

    private OrganizationDTO supplier;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getRequisitionDate() {
        return requisitionDate;
    }

    public void setRequisitionDate(LocalDate requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public String getRequisition() {
        return requisition;
    }

    public void setRequisition(String requisition) {
        this.requisition = requisition;
    }

    public LocalDate getPurchaseOrderDate() {
        return purchaseOrderDate;
    }

    public void setPurchaseOrderDate(LocalDate purchaseOrderDate) {
        this.purchaseOrderDate = purchaseOrderDate;
    }

    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getInstocked() {
        return instocked;
    }

    public void setInstocked(BigDecimal instocked) {
        this.instocked = instocked;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public OrganizationMemberDTO getRequester() {
        return requester;
    }

    public void setRequester(OrganizationMemberDTO requester) {
        this.requester = requester;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    public CurrencyDTO getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyDTO currency) {
        this.currency = currency;
    }

    public PurchaseRequestPriorityDTO getPurchaseRequestPriority() {
        return purchaseRequestPriority;
    }

    public void setPurchaseRequestPriority(PurchaseRequestPriorityDTO purchaseRequestPriority) {
        this.purchaseRequestPriority = purchaseRequestPriority;
    }

    public PurchaseRequestCategoryDTO getPurchaseRequestCategory() {
        return purchaseRequestCategory;
    }

    public void setPurchaseRequestCategory(PurchaseRequestCategoryDTO purchaseRequestCategory) {
        this.purchaseRequestCategory = purchaseRequestCategory;
    }

    public OrganizationDTO getSupplier() {
        return supplier;
    }

    public void setSupplier(OrganizationDTO supplier) {
        this.supplier = supplier;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcurementInformationDTO)) {
            return false;
        }

        ProcurementInformationDTO procurementInformationDTO = (ProcurementInformationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, procurementInformationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcurementInformationDTO{" +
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
            ", requester=" + getRequester() +
            ", materialInventory=" + getMaterialInventory() +
            ", currency=" + getCurrency() +
            ", purchaseRequestPriority=" + getPurchaseRequestPriority() +
            ", purchaseRequestCategory=" + getPurchaseRequestCategory() +
            ", supplier=" + getSupplier() +
            "}";
    }
}
