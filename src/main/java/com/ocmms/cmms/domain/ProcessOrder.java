package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProcessOrder.
 */
@Entity
@Table(name = "process_order")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessOrder extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "process_order")
    private String processOrder;

    @Column(name = "recipe_group")
    private String recipeGroup;

    @Column(name = "recipe_group_desc")
    private String recipeGroupDesc;

    @Column(name = "product_material")
    private String productMaterial;

    @Column(name = "product_material_desc")
    private String productMaterialDesc;

    @Column(name = "product_batch")
    private String productBatch;

    @Column(name = "grade")
    private String grade;

    @Column(name = "color")
    private String color;

    @Column(name = "mrp_controller")
    private String mrpController;

    @Column(name = "quantity", precision = 21, scale = 2)
    private BigDecimal quantity;

    @Column(name = "trademark")
    private String trademark;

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
    private UnitOfMeasure unitOfMeasure;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentOrganization", "childOrganizationses" }, allowSetters = true)
    private Organization customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "developedBy", "approvedBy", "organization" }, allowSetters = true)
    private ProductLabelTemplate productLabelTemplate;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProcessOrder id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProcessOrder() {
        return this.processOrder;
    }

    public ProcessOrder processOrder(String processOrder) {
        this.setProcessOrder(processOrder);
        return this;
    }

    public void setProcessOrder(String processOrder) {
        this.processOrder = processOrder;
    }

    public String getRecipeGroup() {
        return this.recipeGroup;
    }

    public ProcessOrder recipeGroup(String recipeGroup) {
        this.setRecipeGroup(recipeGroup);
        return this;
    }

    public void setRecipeGroup(String recipeGroup) {
        this.recipeGroup = recipeGroup;
    }

    public String getRecipeGroupDesc() {
        return this.recipeGroupDesc;
    }

    public ProcessOrder recipeGroupDesc(String recipeGroupDesc) {
        this.setRecipeGroupDesc(recipeGroupDesc);
        return this;
    }

    public void setRecipeGroupDesc(String recipeGroupDesc) {
        this.recipeGroupDesc = recipeGroupDesc;
    }

    public String getProductMaterial() {
        return this.productMaterial;
    }

    public ProcessOrder productMaterial(String productMaterial) {
        this.setProductMaterial(productMaterial);
        return this;
    }

    public void setProductMaterial(String productMaterial) {
        this.productMaterial = productMaterial;
    }

    public String getProductMaterialDesc() {
        return this.productMaterialDesc;
    }

    public ProcessOrder productMaterialDesc(String productMaterialDesc) {
        this.setProductMaterialDesc(productMaterialDesc);
        return this;
    }

    public void setProductMaterialDesc(String productMaterialDesc) {
        this.productMaterialDesc = productMaterialDesc;
    }

    public String getProductBatch() {
        return this.productBatch;
    }

    public ProcessOrder productBatch(String productBatch) {
        this.setProductBatch(productBatch);
        return this;
    }

    public void setProductBatch(String productBatch) {
        this.productBatch = productBatch;
    }

    public String getGrade() {
        return this.grade;
    }

    public ProcessOrder grade(String grade) {
        this.setGrade(grade);
        return this;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getColor() {
        return this.color;
    }

    public ProcessOrder color(String color) {
        this.setColor(color);
        return this;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMrpController() {
        return this.mrpController;
    }

    public ProcessOrder mrpController(String mrpController) {
        this.setMrpController(mrpController);
        return this;
    }

    public void setMrpController(String mrpController) {
        this.mrpController = mrpController;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public ProcessOrder quantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getTrademark() {
        return this.trademark;
    }

    public ProcessOrder trademark(String trademark) {
        this.setTrademark(trademark);
        return this;
    }

    public void setTrademark(String trademark) {
        this.trademark = trademark;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProcessOrder memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProcessOrder createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProcessOrder createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProcessOrder lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProcessOrder lastModifiedDate(Instant lastModifiedDate) {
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

    public ProcessOrder setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public UnitOfMeasure getUnitOfMeasure() {
        return this.unitOfMeasure;
    }

    public void setUnitOfMeasure(UnitOfMeasure unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public ProcessOrder unitOfMeasure(UnitOfMeasure unitOfMeasure) {
        this.setUnitOfMeasure(unitOfMeasure);
        return this;
    }

    public Organization getCustomer() {
        return this.customer;
    }

    public void setCustomer(Organization organization) {
        this.customer = organization;
    }

    public ProcessOrder customer(Organization organization) {
        this.setCustomer(organization);
        return this;
    }

    public ProductLabelTemplate getProductLabelTemplate() {
        return this.productLabelTemplate;
    }

    public void setProductLabelTemplate(ProductLabelTemplate productLabelTemplate) {
        this.productLabelTemplate = productLabelTemplate;
    }

    public ProcessOrder productLabelTemplate(ProductLabelTemplate productLabelTemplate) {
        this.setProductLabelTemplate(productLabelTemplate);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcessOrder)) {
            return false;
        }
        return getId() != null && getId().equals(((ProcessOrder) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessOrder{" +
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
            "}";
    }
}
