package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProcurementInformation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProcurementInformationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /procurement-informations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcurementInformationCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter requisitionDate;

    private StringFilter requisition;

    private LocalDateFilter purchaseOrderDate;

    private StringFilter purchaseOrder;

    private BigDecimalFilter quantity;

    private BigDecimalFilter instocked;

    private BigDecimalFilter unitPrice;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter requesterId;

    private LongFilter materialInventoryId;

    private LongFilter currencyId;

    private LongFilter purchaseRequestPriorityId;

    private LongFilter purchaseRequestCategoryId;

    private LongFilter supplierId;

    private LongFilter materialInstockId;

    private Boolean distinct;

    public ProcurementInformationCriteria() {}

    public ProcurementInformationCriteria(ProcurementInformationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.requisitionDate = other.optionalRequisitionDate().map(LocalDateFilter::copy).orElse(null);
        this.requisition = other.optionalRequisition().map(StringFilter::copy).orElse(null);
        this.purchaseOrderDate = other.optionalPurchaseOrderDate().map(LocalDateFilter::copy).orElse(null);
        this.purchaseOrder = other.optionalPurchaseOrder().map(StringFilter::copy).orElse(null);
        this.quantity = other.optionalQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.instocked = other.optionalInstocked().map(BigDecimalFilter::copy).orElse(null);
        this.unitPrice = other.optionalUnitPrice().map(BigDecimalFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.requesterId = other.optionalRequesterId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.currencyId = other.optionalCurrencyId().map(LongFilter::copy).orElse(null);
        this.purchaseRequestPriorityId = other.optionalPurchaseRequestPriorityId().map(LongFilter::copy).orElse(null);
        this.purchaseRequestCategoryId = other.optionalPurchaseRequestCategoryId().map(LongFilter::copy).orElse(null);
        this.supplierId = other.optionalSupplierId().map(LongFilter::copy).orElse(null);
        this.materialInstockId = other.optionalMaterialInstockId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProcurementInformationCriteria copy() {
        return new ProcurementInformationCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public LocalDateFilter getRequisitionDate() {
        return requisitionDate;
    }

    public Optional<LocalDateFilter> optionalRequisitionDate() {
        return Optional.ofNullable(requisitionDate);
    }

    public LocalDateFilter requisitionDate() {
        if (requisitionDate == null) {
            setRequisitionDate(new LocalDateFilter());
        }
        return requisitionDate;
    }

    public void setRequisitionDate(LocalDateFilter requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public StringFilter getRequisition() {
        return requisition;
    }

    public Optional<StringFilter> optionalRequisition() {
        return Optional.ofNullable(requisition);
    }

    public StringFilter requisition() {
        if (requisition == null) {
            setRequisition(new StringFilter());
        }
        return requisition;
    }

    public void setRequisition(StringFilter requisition) {
        this.requisition = requisition;
    }

    public LocalDateFilter getPurchaseOrderDate() {
        return purchaseOrderDate;
    }

    public Optional<LocalDateFilter> optionalPurchaseOrderDate() {
        return Optional.ofNullable(purchaseOrderDate);
    }

    public LocalDateFilter purchaseOrderDate() {
        if (purchaseOrderDate == null) {
            setPurchaseOrderDate(new LocalDateFilter());
        }
        return purchaseOrderDate;
    }

    public void setPurchaseOrderDate(LocalDateFilter purchaseOrderDate) {
        this.purchaseOrderDate = purchaseOrderDate;
    }

    public StringFilter getPurchaseOrder() {
        return purchaseOrder;
    }

    public Optional<StringFilter> optionalPurchaseOrder() {
        return Optional.ofNullable(purchaseOrder);
    }

    public StringFilter purchaseOrder() {
        if (purchaseOrder == null) {
            setPurchaseOrder(new StringFilter());
        }
        return purchaseOrder;
    }

    public void setPurchaseOrder(StringFilter purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public BigDecimalFilter getQuantity() {
        return quantity;
    }

    public Optional<BigDecimalFilter> optionalQuantity() {
        return Optional.ofNullable(quantity);
    }

    public BigDecimalFilter quantity() {
        if (quantity == null) {
            setQuantity(new BigDecimalFilter());
        }
        return quantity;
    }

    public void setQuantity(BigDecimalFilter quantity) {
        this.quantity = quantity;
    }

    public BigDecimalFilter getInstocked() {
        return instocked;
    }

    public Optional<BigDecimalFilter> optionalInstocked() {
        return Optional.ofNullable(instocked);
    }

    public BigDecimalFilter instocked() {
        if (instocked == null) {
            setInstocked(new BigDecimalFilter());
        }
        return instocked;
    }

    public void setInstocked(BigDecimalFilter instocked) {
        this.instocked = instocked;
    }

    public BigDecimalFilter getUnitPrice() {
        return unitPrice;
    }

    public Optional<BigDecimalFilter> optionalUnitPrice() {
        return Optional.ofNullable(unitPrice);
    }

    public BigDecimalFilter unitPrice() {
        if (unitPrice == null) {
            setUnitPrice(new BigDecimalFilter());
        }
        return unitPrice;
    }

    public void setUnitPrice(BigDecimalFilter unitPrice) {
        this.unitPrice = unitPrice;
    }

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getRequesterId() {
        return requesterId;
    }

    public Optional<LongFilter> optionalRequesterId() {
        return Optional.ofNullable(requesterId);
    }

    public LongFilter requesterId() {
        if (requesterId == null) {
            setRequesterId(new LongFilter());
        }
        return requesterId;
    }

    public void setRequesterId(LongFilter requesterId) {
        this.requesterId = requesterId;
    }

    public LongFilter getMaterialInventoryId() {
        return materialInventoryId;
    }

    public Optional<LongFilter> optionalMaterialInventoryId() {
        return Optional.ofNullable(materialInventoryId);
    }

    public LongFilter materialInventoryId() {
        if (materialInventoryId == null) {
            setMaterialInventoryId(new LongFilter());
        }
        return materialInventoryId;
    }

    public void setMaterialInventoryId(LongFilter materialInventoryId) {
        this.materialInventoryId = materialInventoryId;
    }

    public LongFilter getCurrencyId() {
        return currencyId;
    }

    public Optional<LongFilter> optionalCurrencyId() {
        return Optional.ofNullable(currencyId);
    }

    public LongFilter currencyId() {
        if (currencyId == null) {
            setCurrencyId(new LongFilter());
        }
        return currencyId;
    }

    public void setCurrencyId(LongFilter currencyId) {
        this.currencyId = currencyId;
    }

    public LongFilter getPurchaseRequestPriorityId() {
        return purchaseRequestPriorityId;
    }

    public Optional<LongFilter> optionalPurchaseRequestPriorityId() {
        return Optional.ofNullable(purchaseRequestPriorityId);
    }

    public LongFilter purchaseRequestPriorityId() {
        if (purchaseRequestPriorityId == null) {
            setPurchaseRequestPriorityId(new LongFilter());
        }
        return purchaseRequestPriorityId;
    }

    public void setPurchaseRequestPriorityId(LongFilter purchaseRequestPriorityId) {
        this.purchaseRequestPriorityId = purchaseRequestPriorityId;
    }

    public LongFilter getPurchaseRequestCategoryId() {
        return purchaseRequestCategoryId;
    }

    public Optional<LongFilter> optionalPurchaseRequestCategoryId() {
        return Optional.ofNullable(purchaseRequestCategoryId);
    }

    public LongFilter purchaseRequestCategoryId() {
        if (purchaseRequestCategoryId == null) {
            setPurchaseRequestCategoryId(new LongFilter());
        }
        return purchaseRequestCategoryId;
    }

    public void setPurchaseRequestCategoryId(LongFilter purchaseRequestCategoryId) {
        this.purchaseRequestCategoryId = purchaseRequestCategoryId;
    }

    public LongFilter getSupplierId() {
        return supplierId;
    }

    public Optional<LongFilter> optionalSupplierId() {
        return Optional.ofNullable(supplierId);
    }

    public LongFilter supplierId() {
        if (supplierId == null) {
            setSupplierId(new LongFilter());
        }
        return supplierId;
    }

    public void setSupplierId(LongFilter supplierId) {
        this.supplierId = supplierId;
    }

    public LongFilter getMaterialInstockId() {
        return materialInstockId;
    }

    public Optional<LongFilter> optionalMaterialInstockId() {
        return Optional.ofNullable(materialInstockId);
    }

    public LongFilter materialInstockId() {
        if (materialInstockId == null) {
            setMaterialInstockId(new LongFilter());
        }
        return materialInstockId;
    }

    public void setMaterialInstockId(LongFilter materialInstockId) {
        this.materialInstockId = materialInstockId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ProcurementInformationCriteria that = (ProcurementInformationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(requisitionDate, that.requisitionDate) &&
            Objects.equals(requisition, that.requisition) &&
            Objects.equals(purchaseOrderDate, that.purchaseOrderDate) &&
            Objects.equals(purchaseOrder, that.purchaseOrder) &&
            Objects.equals(quantity, that.quantity) &&
            Objects.equals(instocked, that.instocked) &&
            Objects.equals(unitPrice, that.unitPrice) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(requesterId, that.requesterId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(currencyId, that.currencyId) &&
            Objects.equals(purchaseRequestPriorityId, that.purchaseRequestPriorityId) &&
            Objects.equals(purchaseRequestCategoryId, that.purchaseRequestCategoryId) &&
            Objects.equals(supplierId, that.supplierId) &&
            Objects.equals(materialInstockId, that.materialInstockId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            requisitionDate,
            requisition,
            purchaseOrderDate,
            purchaseOrder,
            quantity,
            instocked,
            unitPrice,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            requesterId,
            materialInventoryId,
            currencyId,
            purchaseRequestPriorityId,
            purchaseRequestCategoryId,
            supplierId,
            materialInstockId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcurementInformationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRequisitionDate().map(f -> "requisitionDate=" + f + ", ").orElse("") +
            optionalRequisition().map(f -> "requisition=" + f + ", ").orElse("") +
            optionalPurchaseOrderDate().map(f -> "purchaseOrderDate=" + f + ", ").orElse("") +
            optionalPurchaseOrder().map(f -> "purchaseOrder=" + f + ", ").orElse("") +
            optionalQuantity().map(f -> "quantity=" + f + ", ").orElse("") +
            optionalInstocked().map(f -> "instocked=" + f + ", ").orElse("") +
            optionalUnitPrice().map(f -> "unitPrice=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalRequesterId().map(f -> "requesterId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalCurrencyId().map(f -> "currencyId=" + f + ", ").orElse("") +
            optionalPurchaseRequestPriorityId().map(f -> "purchaseRequestPriorityId=" + f + ", ").orElse("") +
            optionalPurchaseRequestCategoryId().map(f -> "purchaseRequestCategoryId=" + f + ", ").orElse("") +
            optionalSupplierId().map(f -> "supplierId=" + f + ", ").orElse("") +
            optionalMaterialInstockId().map(f -> "materialInstockId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
