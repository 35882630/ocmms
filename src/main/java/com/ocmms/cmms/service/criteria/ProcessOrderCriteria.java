package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ProcessOrder} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ProcessOrderResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /process-orders?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessOrderCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter processOrder;

    private StringFilter recipeGroup;

    private StringFilter recipeGroupDesc;

    private StringFilter productMaterial;

    private StringFilter productMaterialDesc;

    private StringFilter productBatch;

    private StringFilter grade;

    private StringFilter color;

    private StringFilter mrpController;

    private BigDecimalFilter quantity;

    private StringFilter trademark;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter unitOfMeasureId;

    private LongFilter customerId;

    private LongFilter productLabelTemplateId;

    private Boolean distinct;

    public ProcessOrderCriteria() {}

    public ProcessOrderCriteria(ProcessOrderCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.processOrder = other.optionalProcessOrder().map(StringFilter::copy).orElse(null);
        this.recipeGroup = other.optionalRecipeGroup().map(StringFilter::copy).orElse(null);
        this.recipeGroupDesc = other.optionalRecipeGroupDesc().map(StringFilter::copy).orElse(null);
        this.productMaterial = other.optionalProductMaterial().map(StringFilter::copy).orElse(null);
        this.productMaterialDesc = other.optionalProductMaterialDesc().map(StringFilter::copy).orElse(null);
        this.productBatch = other.optionalProductBatch().map(StringFilter::copy).orElse(null);
        this.grade = other.optionalGrade().map(StringFilter::copy).orElse(null);
        this.color = other.optionalColor().map(StringFilter::copy).orElse(null);
        this.mrpController = other.optionalMrpController().map(StringFilter::copy).orElse(null);
        this.quantity = other.optionalQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.trademark = other.optionalTrademark().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.unitOfMeasureId = other.optionalUnitOfMeasureId().map(LongFilter::copy).orElse(null);
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.productLabelTemplateId = other.optionalProductLabelTemplateId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProcessOrderCriteria copy() {
        return new ProcessOrderCriteria(this);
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

    public StringFilter getProcessOrder() {
        return processOrder;
    }

    public Optional<StringFilter> optionalProcessOrder() {
        return Optional.ofNullable(processOrder);
    }

    public StringFilter processOrder() {
        if (processOrder == null) {
            setProcessOrder(new StringFilter());
        }
        return processOrder;
    }

    public void setProcessOrder(StringFilter processOrder) {
        this.processOrder = processOrder;
    }

    public StringFilter getRecipeGroup() {
        return recipeGroup;
    }

    public Optional<StringFilter> optionalRecipeGroup() {
        return Optional.ofNullable(recipeGroup);
    }

    public StringFilter recipeGroup() {
        if (recipeGroup == null) {
            setRecipeGroup(new StringFilter());
        }
        return recipeGroup;
    }

    public void setRecipeGroup(StringFilter recipeGroup) {
        this.recipeGroup = recipeGroup;
    }

    public StringFilter getRecipeGroupDesc() {
        return recipeGroupDesc;
    }

    public Optional<StringFilter> optionalRecipeGroupDesc() {
        return Optional.ofNullable(recipeGroupDesc);
    }

    public StringFilter recipeGroupDesc() {
        if (recipeGroupDesc == null) {
            setRecipeGroupDesc(new StringFilter());
        }
        return recipeGroupDesc;
    }

    public void setRecipeGroupDesc(StringFilter recipeGroupDesc) {
        this.recipeGroupDesc = recipeGroupDesc;
    }

    public StringFilter getProductMaterial() {
        return productMaterial;
    }

    public Optional<StringFilter> optionalProductMaterial() {
        return Optional.ofNullable(productMaterial);
    }

    public StringFilter productMaterial() {
        if (productMaterial == null) {
            setProductMaterial(new StringFilter());
        }
        return productMaterial;
    }

    public void setProductMaterial(StringFilter productMaterial) {
        this.productMaterial = productMaterial;
    }

    public StringFilter getProductMaterialDesc() {
        return productMaterialDesc;
    }

    public Optional<StringFilter> optionalProductMaterialDesc() {
        return Optional.ofNullable(productMaterialDesc);
    }

    public StringFilter productMaterialDesc() {
        if (productMaterialDesc == null) {
            setProductMaterialDesc(new StringFilter());
        }
        return productMaterialDesc;
    }

    public void setProductMaterialDesc(StringFilter productMaterialDesc) {
        this.productMaterialDesc = productMaterialDesc;
    }

    public StringFilter getProductBatch() {
        return productBatch;
    }

    public Optional<StringFilter> optionalProductBatch() {
        return Optional.ofNullable(productBatch);
    }

    public StringFilter productBatch() {
        if (productBatch == null) {
            setProductBatch(new StringFilter());
        }
        return productBatch;
    }

    public void setProductBatch(StringFilter productBatch) {
        this.productBatch = productBatch;
    }

    public StringFilter getGrade() {
        return grade;
    }

    public Optional<StringFilter> optionalGrade() {
        return Optional.ofNullable(grade);
    }

    public StringFilter grade() {
        if (grade == null) {
            setGrade(new StringFilter());
        }
        return grade;
    }

    public void setGrade(StringFilter grade) {
        this.grade = grade;
    }

    public StringFilter getColor() {
        return color;
    }

    public Optional<StringFilter> optionalColor() {
        return Optional.ofNullable(color);
    }

    public StringFilter color() {
        if (color == null) {
            setColor(new StringFilter());
        }
        return color;
    }

    public void setColor(StringFilter color) {
        this.color = color;
    }

    public StringFilter getMrpController() {
        return mrpController;
    }

    public Optional<StringFilter> optionalMrpController() {
        return Optional.ofNullable(mrpController);
    }

    public StringFilter mrpController() {
        if (mrpController == null) {
            setMrpController(new StringFilter());
        }
        return mrpController;
    }

    public void setMrpController(StringFilter mrpController) {
        this.mrpController = mrpController;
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

    public StringFilter getTrademark() {
        return trademark;
    }

    public Optional<StringFilter> optionalTrademark() {
        return Optional.ofNullable(trademark);
    }

    public StringFilter trademark() {
        if (trademark == null) {
            setTrademark(new StringFilter());
        }
        return trademark;
    }

    public void setTrademark(StringFilter trademark) {
        this.trademark = trademark;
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

    public LongFilter getUnitOfMeasureId() {
        return unitOfMeasureId;
    }

    public Optional<LongFilter> optionalUnitOfMeasureId() {
        return Optional.ofNullable(unitOfMeasureId);
    }

    public LongFilter unitOfMeasureId() {
        if (unitOfMeasureId == null) {
            setUnitOfMeasureId(new LongFilter());
        }
        return unitOfMeasureId;
    }

    public void setUnitOfMeasureId(LongFilter unitOfMeasureId) {
        this.unitOfMeasureId = unitOfMeasureId;
    }

    public LongFilter getCustomerId() {
        return customerId;
    }

    public Optional<LongFilter> optionalCustomerId() {
        return Optional.ofNullable(customerId);
    }

    public LongFilter customerId() {
        if (customerId == null) {
            setCustomerId(new LongFilter());
        }
        return customerId;
    }

    public void setCustomerId(LongFilter customerId) {
        this.customerId = customerId;
    }

    public LongFilter getProductLabelTemplateId() {
        return productLabelTemplateId;
    }

    public Optional<LongFilter> optionalProductLabelTemplateId() {
        return Optional.ofNullable(productLabelTemplateId);
    }

    public LongFilter productLabelTemplateId() {
        if (productLabelTemplateId == null) {
            setProductLabelTemplateId(new LongFilter());
        }
        return productLabelTemplateId;
    }

    public void setProductLabelTemplateId(LongFilter productLabelTemplateId) {
        this.productLabelTemplateId = productLabelTemplateId;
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
        final ProcessOrderCriteria that = (ProcessOrderCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(processOrder, that.processOrder) &&
            Objects.equals(recipeGroup, that.recipeGroup) &&
            Objects.equals(recipeGroupDesc, that.recipeGroupDesc) &&
            Objects.equals(productMaterial, that.productMaterial) &&
            Objects.equals(productMaterialDesc, that.productMaterialDesc) &&
            Objects.equals(productBatch, that.productBatch) &&
            Objects.equals(grade, that.grade) &&
            Objects.equals(color, that.color) &&
            Objects.equals(mrpController, that.mrpController) &&
            Objects.equals(quantity, that.quantity) &&
            Objects.equals(trademark, that.trademark) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(unitOfMeasureId, that.unitOfMeasureId) &&
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(productLabelTemplateId, that.productLabelTemplateId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            processOrder,
            recipeGroup,
            recipeGroupDesc,
            productMaterial,
            productMaterialDesc,
            productBatch,
            grade,
            color,
            mrpController,
            quantity,
            trademark,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            unitOfMeasureId,
            customerId,
            productLabelTemplateId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessOrderCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalProcessOrder().map(f -> "processOrder=" + f + ", ").orElse("") +
            optionalRecipeGroup().map(f -> "recipeGroup=" + f + ", ").orElse("") +
            optionalRecipeGroupDesc().map(f -> "recipeGroupDesc=" + f + ", ").orElse("") +
            optionalProductMaterial().map(f -> "productMaterial=" + f + ", ").orElse("") +
            optionalProductMaterialDesc().map(f -> "productMaterialDesc=" + f + ", ").orElse("") +
            optionalProductBatch().map(f -> "productBatch=" + f + ", ").orElse("") +
            optionalGrade().map(f -> "grade=" + f + ", ").orElse("") +
            optionalColor().map(f -> "color=" + f + ", ").orElse("") +
            optionalMrpController().map(f -> "mrpController=" + f + ", ").orElse("") +
            optionalQuantity().map(f -> "quantity=" + f + ", ").orElse("") +
            optionalTrademark().map(f -> "trademark=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalUnitOfMeasureId().map(f -> "unitOfMeasureId=" + f + ", ").orElse("") +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalProductLabelTemplateId().map(f -> "productLabelTemplateId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
