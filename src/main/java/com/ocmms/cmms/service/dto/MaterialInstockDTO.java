package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaterialInstock} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInstockDTO implements Serializable {

    private Long id;

    private LocalDate expirationDate;

    private LocalDate instockDate;

    private BigDecimal quantity;

    private BigDecimal unitPrice;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO receiver;

    private ProcurementInformationDTO procurementInformation;

    private MaterialInventoryDTO materialInventory;

    private StockLocationDTO stockLocation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public LocalDate getInstockDate() {
        return instockDate;
    }

    public void setInstockDate(LocalDate instockDate) {
        this.instockDate = instockDate;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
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

    public OrganizationMemberDTO getReceiver() {
        return receiver;
    }

    public void setReceiver(OrganizationMemberDTO receiver) {
        this.receiver = receiver;
    }

    public ProcurementInformationDTO getProcurementInformation() {
        return procurementInformation;
    }

    public void setProcurementInformation(ProcurementInformationDTO procurementInformation) {
        this.procurementInformation = procurementInformation;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    public StockLocationDTO getStockLocation() {
        return stockLocation;
    }

    public void setStockLocation(StockLocationDTO stockLocation) {
        this.stockLocation = stockLocation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialInstockDTO)) {
            return false;
        }

        MaterialInstockDTO materialInstockDTO = (MaterialInstockDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, materialInstockDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInstockDTO{" +
            "id=" + getId() +
            ", expirationDate='" + getExpirationDate() + "'" +
            ", instockDate='" + getInstockDate() + "'" +
            ", quantity=" + getQuantity() +
            ", unitPrice=" + getUnitPrice() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", receiver=" + getReceiver() +
            ", procurementInformation=" + getProcurementInformation() +
            ", materialInventory=" + getMaterialInventory() +
            ", stockLocation=" + getStockLocation() +
            "}";
    }
}
