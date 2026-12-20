package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaterialOutstock} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialOutstockDTO implements Serializable {

    private Long id;

    private LocalDate outstockDate;

    private BigDecimal quantity;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO receiver;

    private OrganizationMemberDTO keeper;

    private WorkTaskDTO workTask;

    private MaterialInstockDTO materialInstock;

    private MaterialInventoryDTO materialInventory;

    private ProcurementInformationDTO procurementInformation;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getOutstockDate() {
        return outstockDate;
    }

    public void setOutstockDate(LocalDate outstockDate) {
        this.outstockDate = outstockDate;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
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

    public OrganizationMemberDTO getReceiver() {
        return receiver;
    }

    public void setReceiver(OrganizationMemberDTO receiver) {
        this.receiver = receiver;
    }

    public OrganizationMemberDTO getKeeper() {
        return keeper;
    }

    public void setKeeper(OrganizationMemberDTO keeper) {
        this.keeper = keeper;
    }

    public WorkTaskDTO getWorkTask() {
        return workTask;
    }

    public void setWorkTask(WorkTaskDTO workTask) {
        this.workTask = workTask;
    }

    public MaterialInstockDTO getMaterialInstock() {
        return materialInstock;
    }

    public void setMaterialInstock(MaterialInstockDTO materialInstock) {
        this.materialInstock = materialInstock;
    }

    public MaterialInventoryDTO getMaterialInventory() {
        return materialInventory;
    }

    public void setMaterialInventory(MaterialInventoryDTO materialInventory) {
        this.materialInventory = materialInventory;
    }

    public ProcurementInformationDTO getProcurementInformation() {
        return procurementInformation;
    }

    public void setProcurementInformation(ProcurementInformationDTO procurementInformation) {
        this.procurementInformation = procurementInformation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialOutstockDTO)) {
            return false;
        }

        MaterialOutstockDTO materialOutstockDTO = (MaterialOutstockDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, materialOutstockDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialOutstockDTO{" +
            "id=" + getId() +
            ", outstockDate='" + getOutstockDate() + "'" +
            ", quantity=" + getQuantity() +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", receiver=" + getReceiver() +
            ", keeper=" + getKeeper() +
            ", workTask=" + getWorkTask() +
            ", materialInstock=" + getMaterialInstock() +
            ", materialInventory=" + getMaterialInventory() +
            ", procurementInformation=" + getProcurementInformation() +
            "}";
    }
}
