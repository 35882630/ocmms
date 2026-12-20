package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MaterialInstock} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MaterialInstockResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /material-instocks?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialInstockCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter expirationDate;

    private LocalDateFilter instockDate;

    private BigDecimalFilter quantity;

    private BigDecimalFilter unitPrice;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter receiverId;

    private LongFilter procurementInformationId;

    private LongFilter materialInventoryId;

    private LongFilter stockLocationId;

    private Boolean distinct;

    public MaterialInstockCriteria() {}

    public MaterialInstockCriteria(MaterialInstockCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.expirationDate = other.optionalExpirationDate().map(LocalDateFilter::copy).orElse(null);
        this.instockDate = other.optionalInstockDate().map(LocalDateFilter::copy).orElse(null);
        this.quantity = other.optionalQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.unitPrice = other.optionalUnitPrice().map(BigDecimalFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.receiverId = other.optionalReceiverId().map(LongFilter::copy).orElse(null);
        this.procurementInformationId = other.optionalProcurementInformationId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.stockLocationId = other.optionalStockLocationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MaterialInstockCriteria copy() {
        return new MaterialInstockCriteria(this);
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

    public LocalDateFilter getExpirationDate() {
        return expirationDate;
    }

    public Optional<LocalDateFilter> optionalExpirationDate() {
        return Optional.ofNullable(expirationDate);
    }

    public LocalDateFilter expirationDate() {
        if (expirationDate == null) {
            setExpirationDate(new LocalDateFilter());
        }
        return expirationDate;
    }

    public void setExpirationDate(LocalDateFilter expirationDate) {
        this.expirationDate = expirationDate;
    }

    public LocalDateFilter getInstockDate() {
        return instockDate;
    }

    public Optional<LocalDateFilter> optionalInstockDate() {
        return Optional.ofNullable(instockDate);
    }

    public LocalDateFilter instockDate() {
        if (instockDate == null) {
            setInstockDate(new LocalDateFilter());
        }
        return instockDate;
    }

    public void setInstockDate(LocalDateFilter instockDate) {
        this.instockDate = instockDate;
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

    public LongFilter getReceiverId() {
        return receiverId;
    }

    public Optional<LongFilter> optionalReceiverId() {
        return Optional.ofNullable(receiverId);
    }

    public LongFilter receiverId() {
        if (receiverId == null) {
            setReceiverId(new LongFilter());
        }
        return receiverId;
    }

    public void setReceiverId(LongFilter receiverId) {
        this.receiverId = receiverId;
    }

    public LongFilter getProcurementInformationId() {
        return procurementInformationId;
    }

    public Optional<LongFilter> optionalProcurementInformationId() {
        return Optional.ofNullable(procurementInformationId);
    }

    public LongFilter procurementInformationId() {
        if (procurementInformationId == null) {
            setProcurementInformationId(new LongFilter());
        }
        return procurementInformationId;
    }

    public void setProcurementInformationId(LongFilter procurementInformationId) {
        this.procurementInformationId = procurementInformationId;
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

    public LongFilter getStockLocationId() {
        return stockLocationId;
    }

    public Optional<LongFilter> optionalStockLocationId() {
        return Optional.ofNullable(stockLocationId);
    }

    public LongFilter stockLocationId() {
        if (stockLocationId == null) {
            setStockLocationId(new LongFilter());
        }
        return stockLocationId;
    }

    public void setStockLocationId(LongFilter stockLocationId) {
        this.stockLocationId = stockLocationId;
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
        final MaterialInstockCriteria that = (MaterialInstockCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(expirationDate, that.expirationDate) &&
            Objects.equals(instockDate, that.instockDate) &&
            Objects.equals(quantity, that.quantity) &&
            Objects.equals(unitPrice, that.unitPrice) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(receiverId, that.receiverId) &&
            Objects.equals(procurementInformationId, that.procurementInformationId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(stockLocationId, that.stockLocationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            expirationDate,
            instockDate,
            quantity,
            unitPrice,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            receiverId,
            procurementInformationId,
            materialInventoryId,
            stockLocationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialInstockCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalExpirationDate().map(f -> "expirationDate=" + f + ", ").orElse("") +
            optionalInstockDate().map(f -> "instockDate=" + f + ", ").orElse("") +
            optionalQuantity().map(f -> "quantity=" + f + ", ").orElse("") +
            optionalUnitPrice().map(f -> "unitPrice=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalReceiverId().map(f -> "receiverId=" + f + ", ").orElse("") +
            optionalProcurementInformationId().map(f -> "procurementInformationId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalStockLocationId().map(f -> "stockLocationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
