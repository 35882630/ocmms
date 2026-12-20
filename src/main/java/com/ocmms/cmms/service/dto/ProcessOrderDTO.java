package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProcessOrder} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessOrderDTO implements Serializable {

    private Long id;

    private String processOrder;

    private String recipeGroup;

    private String recipeGroupDesc;

    private String productMaterial;

    private String productMaterialDesc;

    private String productBatch;

    private String grade;

    private String color;

    private String mrpController;

    private BigDecimal quantity;

    private String trademark;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private UnitOfMeasureDTO unitOfMeasure;

    private OrganizationDTO customer;

    private ProductLabelTemplateDTO productLabelTemplate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProcessOrder() {
        return processOrder;
    }

    public void setProcessOrder(String processOrder) {
        this.processOrder = processOrder;
    }

    public String getRecipeGroup() {
        return recipeGroup;
    }

    public void setRecipeGroup(String recipeGroup) {
        this.recipeGroup = recipeGroup;
    }

    public String getRecipeGroupDesc() {
        return recipeGroupDesc;
    }

    public void setRecipeGroupDesc(String recipeGroupDesc) {
        this.recipeGroupDesc = recipeGroupDesc;
    }

    public String getProductMaterial() {
        return productMaterial;
    }

    public void setProductMaterial(String productMaterial) {
        this.productMaterial = productMaterial;
    }

    public String getProductMaterialDesc() {
        return productMaterialDesc;
    }

    public void setProductMaterialDesc(String productMaterialDesc) {
        this.productMaterialDesc = productMaterialDesc;
    }

    public String getProductBatch() {
        return productBatch;
    }

    public void setProductBatch(String productBatch) {
        this.productBatch = productBatch;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMrpController() {
        return mrpController;
    }

    public void setMrpController(String mrpController) {
        this.mrpController = mrpController;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getTrademark() {
        return trademark;
    }

    public void setTrademark(String trademark) {
        this.trademark = trademark;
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

    public UnitOfMeasureDTO getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(UnitOfMeasureDTO unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public OrganizationDTO getCustomer() {
        return customer;
    }

    public void setCustomer(OrganizationDTO customer) {
        this.customer = customer;
    }

    public ProductLabelTemplateDTO getProductLabelTemplate() {
        return productLabelTemplate;
    }

    public void setProductLabelTemplate(ProductLabelTemplateDTO productLabelTemplate) {
        this.productLabelTemplate = productLabelTemplate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcessOrderDTO)) {
            return false;
        }

        ProcessOrderDTO processOrderDTO = (ProcessOrderDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, processOrderDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessOrderDTO{" +
            "id=" + getId() +
            ", processOrder='" + getProcessOrder() + "'" +
            ", recipeGroup='" + getRecipeGroup() + "'" +
            ", recipeGroupDesc='" + getRecipeGroupDesc() + "'" +
            ", productMaterial='" + getProductMaterial() + "'" +
            ", productMaterialDesc='" + getProductMaterialDesc() + "'" +
            ", productBatch='" + getProductBatch() + "'" +
            ", grade='" + getGrade() + "'" +
            ", color='" + getColor() + "'" +
            ", mrpController='" + getMrpController() + "'" +
            ", quantity=" + getQuantity() +
            ", trademark='" + getTrademark() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", unitOfMeasure=" + getUnitOfMeasure() +
            ", customer=" + getCustomer() +
            ", productLabelTemplate=" + getProductLabelTemplate() +
            "}";
    }
}
