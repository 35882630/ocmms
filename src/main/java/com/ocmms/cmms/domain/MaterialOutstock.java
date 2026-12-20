package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MaterialOutstock.
 */
@Entity
@Table(name = "material_outstock")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaterialOutstock extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "outstock_date")
    private LocalDate outstockDate;

    @Column(name = "quantity", precision = 21, scale = 2)
    private BigDecimal quantity;

    @Column(name = "memo")
    private String memo;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember receiver;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember keeper;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "observationHazardous",
            "workTaskPriority",
            "owner",
            "observationStatus",
            "approver",
            "functionalLocations",
            "equipments",
            "workTaskCategorieses",
        },
        allowSetters = true
    )
    private WorkTask workTask;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "receiver", "procurementInformation", "materialInventory", "stockLocation" }, allowSetters = true)
    private MaterialInstock materialInstock;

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
            "materialInstocks",
        },
        allowSetters = true
    )
    private MaterialInventory materialInventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "requester",
            "materialInventory",
            "currency",
            "purchaseRequestPriority",
            "purchaseRequestCategory",
            "supplier",
            "materialInstocks",
        },
        allowSetters = true
    )
    private ProcurementInformation procurementInformation;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaterialOutstock id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getOutstockDate() {
        return this.outstockDate;
    }

    public MaterialOutstock outstockDate(LocalDate outstockDate) {
        this.setOutstockDate(outstockDate);
        return this;
    }

    public void setOutstockDate(LocalDate outstockDate) {
        this.outstockDate = outstockDate;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public MaterialOutstock quantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getMemo() {
        return this.memo;
    }

    public MaterialOutstock memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    // Inherited createdBy methods
    public MaterialOutstock createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public MaterialOutstock createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public MaterialOutstock lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public MaterialOutstock lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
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

    public MaterialOutstock setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getReceiver() {
        return this.receiver;
    }

    public void setReceiver(OrganizationMember organizationMember) {
        this.receiver = organizationMember;
    }

    public MaterialOutstock receiver(OrganizationMember organizationMember) {
        this.setReceiver(organizationMember);
        return this;
    }

    public OrganizationMember getKeeper() {
        return this.keeper;
    }

    public void setKeeper(OrganizationMember organizationMember) {
        this.keeper = organizationMember;
    }

    public MaterialOutstock keeper(OrganizationMember organizationMember) {
        this.setKeeper(organizationMember);
        return this;
    }

    public WorkTask getWorkTask() {
        return this.workTask;
    }

    public void setWorkTask(WorkTask workTask) {
        this.workTask = workTask;
    }

    public MaterialOutstock workTask(WorkTask workTask) {
        this.setWorkTask(workTask);
        return this;
    }

    public MaterialInstock getMaterialInstock() {
        return this.materialInstock;
    }

    public void setMaterialInstock(MaterialInstock materialInstock) {
        this.materialInstock = materialInstock;
    }

    public MaterialOutstock materialInstock(MaterialInstock materialInstock) {
        this.setMaterialInstock(materialInstock);
        return this;
    }

    public MaterialInventory getMaterialInventory() {
        return this.materialInventory;
    }

    public void setMaterialInventory(MaterialInventory materialInventory) {
        this.materialInventory = materialInventory;
    }

    public MaterialOutstock materialInventory(MaterialInventory materialInventory) {
        this.setMaterialInventory(materialInventory);
        return this;
    }

    public ProcurementInformation getProcurementInformation() {
        return this.procurementInformation;
    }

    public void setProcurementInformation(ProcurementInformation procurementInformation) {
        this.procurementInformation = procurementInformation;
    }

    public MaterialOutstock procurementInformation(ProcurementInformation procurementInformation) {
        this.setProcurementInformation(procurementInformation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaterialOutstock)) {
            return false;
        }
        return getId() != null && getId().equals(((MaterialOutstock) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaterialOutstock{" +
            "id=" + getId() +
            ", outstockDate='" + getOutstockDate() + "'" +
            ", quantity=" + getQuantity() +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
