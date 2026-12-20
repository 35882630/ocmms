package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.InspectionMethod;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A InspectionStandardItem.
 */
@Entity
@Table(name = "inspection_standard_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InspectionStandardItem extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "item_code", nullable = false, unique = true)
    private String itemCode;

    @NotNull
    @Column(name = "item_name", nullable = false)
    private String itemName;

    @Column(name = "inspection_point")
    private String inspectionPoint;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "inspection_method", nullable = false)
    private InspectionMethod inspectionMethod;

    @Lob
    @Column(name = "acceptance_criteria", nullable = false)
    private String acceptanceCriteria;

    @Column(name = "unit")
    private String unit;

    @Column(name = "lower_limit", precision = 21, scale = 2)
    private BigDecimal lowerLimit;

    @Column(name = "upper_limit", precision = 21, scale = 2)
    private BigDecimal upperLimit;

    @NotNull
    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @NotNull
    @Column(name = "mandatory", nullable = false)
    private Boolean mandatory;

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

    @ManyToOne(optional = false)
    @NotNull
    private InspectionStandard standard;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public InspectionStandardItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getItemCode() {
        return this.itemCode;
    }

    public InspectionStandardItem itemCode(String itemCode) {
        this.setItemCode(itemCode);
        return this;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return this.itemName;
    }

    public InspectionStandardItem itemName(String itemName) {
        this.setItemName(itemName);
        return this;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getInspectionPoint() {
        return this.inspectionPoint;
    }

    public InspectionStandardItem inspectionPoint(String inspectionPoint) {
        this.setInspectionPoint(inspectionPoint);
        return this;
    }

    public void setInspectionPoint(String inspectionPoint) {
        this.inspectionPoint = inspectionPoint;
    }

    public InspectionMethod getInspectionMethod() {
        return this.inspectionMethod;
    }

    public InspectionStandardItem inspectionMethod(InspectionMethod inspectionMethod) {
        this.setInspectionMethod(inspectionMethod);
        return this;
    }

    public void setInspectionMethod(InspectionMethod inspectionMethod) {
        this.inspectionMethod = inspectionMethod;
    }

    public String getAcceptanceCriteria() {
        return this.acceptanceCriteria;
    }

    public InspectionStandardItem acceptanceCriteria(String acceptanceCriteria) {
        this.setAcceptanceCriteria(acceptanceCriteria);
        return this;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public String getUnit() {
        return this.unit;
    }

    public InspectionStandardItem unit(String unit) {
        this.setUnit(unit);
        return this;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getLowerLimit() {
        return this.lowerLimit;
    }

    public InspectionStandardItem lowerLimit(BigDecimal lowerLimit) {
        this.setLowerLimit(lowerLimit);
        return this;
    }

    public void setLowerLimit(BigDecimal lowerLimit) {
        this.lowerLimit = lowerLimit;
    }

    public BigDecimal getUpperLimit() {
        return this.upperLimit;
    }

    public InspectionStandardItem upperLimit(BigDecimal upperLimit) {
        this.setUpperLimit(upperLimit);
        return this;
    }

    public void setUpperLimit(BigDecimal upperLimit) {
        this.upperLimit = upperLimit;
    }

    public Integer getSequenceNumber() {
        return this.sequenceNumber;
    }

    public InspectionStandardItem sequenceNumber(Integer sequenceNumber) {
        this.setSequenceNumber(sequenceNumber);
        return this;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public Boolean getMandatory() {
        return this.mandatory;
    }

    public InspectionStandardItem mandatory(Boolean mandatory) {
        this.setMandatory(mandatory);
        return this;
    }

    public void setMandatory(Boolean mandatory) {
        this.mandatory = mandatory;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public InspectionStandardItem createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public InspectionStandardItem createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public InspectionStandardItem lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public InspectionStandardItem lastModifiedDate(Instant lastModifiedDate) {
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

    public InspectionStandardItem setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public InspectionStandard getStandard() {
        return this.standard;
    }

    public void setStandard(InspectionStandard inspectionStandard) {
        this.standard = inspectionStandard;
    }

    public InspectionStandardItem standard(InspectionStandard inspectionStandard) {
        this.setStandard(inspectionStandard);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InspectionStandardItem)) {
            return false;
        }
        return getId() != null && getId().equals(((InspectionStandardItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InspectionStandardItem{" +
            "id=" + getId() +
            ", itemCode='" + getItemCode() + "'" +
            ", itemName='" + getItemName() + "'" +
            ", inspectionPoint='" + getInspectionPoint() + "'" +
            ", inspectionMethod='" + getInspectionMethod() + "'" +
            ", acceptanceCriteria='" + getAcceptanceCriteria() + "'" +
            ", unit='" + getUnit() + "'" +
            ", lowerLimit=" + getLowerLimit() +
            ", upperLimit=" + getUpperLimit() +
            ", sequenceNumber=" + getSequenceNumber() +
            ", mandatory='" + getMandatory() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
