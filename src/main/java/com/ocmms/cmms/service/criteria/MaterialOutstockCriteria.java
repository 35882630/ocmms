package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MaterialOutstock} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MaterialOutstockResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /material-outstocks?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialOutstockCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter outstockDate;

    private BigDecimalFilter quantity;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter receiverId;

    private LongFilter keeperId;

    private LongFilter workTaskId;

    private LongFilter materialInstockId;

    private LongFilter materialInventoryId;

    private LongFilter procurementInformationId;

    private Boolean distinct;

    public MaterialOutstockCriteria() {}

    public MaterialOutstockCriteria(MaterialOutstockCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.outstockDate = other.optionalOutstockDate().map(LocalDateFilter::copy).orElse(null);
        this.quantity = other.optionalQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.receiverId = other.optionalReceiverId().map(LongFilter::copy).orElse(null);
        this.keeperId = other.optionalKeeperId().map(LongFilter::copy).orElse(null);
        this.workTaskId = other.optionalWorkTaskId().map(LongFilter::copy).orElse(null);
        this.materialInstockId = other.optionalMaterialInstockId().map(LongFilter::copy).orElse(null);
        this.materialInventoryId = other.optionalMaterialInventoryId().map(LongFilter::copy).orElse(null);
        this.procurementInformationId = other.optionalProcurementInformationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MaterialOutstockCriteria copy() {
        return new MaterialOutstockCriteria(this);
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

    public LocalDateFilter getOutstockDate() {
        return outstockDate;
    }

    public Optional<LocalDateFilter> optionalOutstockDate() {
        return Optional.ofNullable(outstockDate);
    }

    public LocalDateFilter outstockDate() {
        if (outstockDate == null) {
            setOutstockDate(new LocalDateFilter());
        }
        return outstockDate;
    }

    public void setOutstockDate(LocalDateFilter outstockDate) {
        this.outstockDate = outstockDate;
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

    public LongFilter getKeeperId() {
        return keeperId;
    }

    public Optional<LongFilter> optionalKeeperId() {
        return Optional.ofNullable(keeperId);
    }

    public LongFilter keeperId() {
        if (keeperId == null) {
            setKeeperId(new LongFilter());
        }
        return keeperId;
    }

    public void setKeeperId(LongFilter keeperId) {
        this.keeperId = keeperId;
    }

    public LongFilter getWorkTaskId() {
        return workTaskId;
    }

    public Optional<LongFilter> optionalWorkTaskId() {
        return Optional.ofNullable(workTaskId);
    }

    public LongFilter workTaskId() {
        if (workTaskId == null) {
            setWorkTaskId(new LongFilter());
        }
        return workTaskId;
    }

    public void setWorkTaskId(LongFilter workTaskId) {
        this.workTaskId = workTaskId;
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
        final MaterialOutstockCriteria that = (MaterialOutstockCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(outstockDate, that.outstockDate) &&
            Objects.equals(quantity, that.quantity) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(receiverId, that.receiverId) &&
            Objects.equals(keeperId, that.keeperId) &&
            Objects.equals(workTaskId, that.workTaskId) &&
            Objects.equals(materialInstockId, that.materialInstockId) &&
            Objects.equals(materialInventoryId, that.materialInventoryId) &&
            Objects.equals(procurementInformationId, that.procurementInformationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            outstockDate,
            quantity,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            receiverId,
            keeperId,
            workTaskId,
            materialInstockId,
            materialInventoryId,
            procurementInformationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialOutstockCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalOutstockDate().map(f -> "outstockDate=" + f + ", ").orElse("") +
            optionalQuantity().map(f -> "quantity=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalReceiverId().map(f -> "receiverId=" + f + ", ").orElse("") +
            optionalKeeperId().map(f -> "keeperId=" + f + ", ").orElse("") +
            optionalWorkTaskId().map(f -> "workTaskId=" + f + ", ").orElse("") +
            optionalMaterialInstockId().map(f -> "materialInstockId=" + f + ", ").orElse("") +
            optionalMaterialInventoryId().map(f -> "materialInventoryId=" + f + ", ").orElse("") +
            optionalProcurementInformationId().map(f -> "procurementInformationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
