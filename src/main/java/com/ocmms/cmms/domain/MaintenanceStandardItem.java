package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
 * A MaintenanceStandardItem.
 */
@Entity
@Table(name = "maintenance_standard_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceStandardItem extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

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
    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @NotNull
    @Column(name = "action", nullable = false)
    private String action;

    @Lob
    @Column(name = "acceptance_criteria")
    private String acceptanceCriteria;

    @NotNull
    @Column(name = "mandatory", nullable = false)
    private Boolean mandatory;

    @Column(name = "estimated_duration_hours", precision = 21, scale = 2)
    private BigDecimal estimatedDurationHours;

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
    private MaintenanceStandard standard;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaintenanceStandardItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getItemCode() {
        return this.itemCode;
    }

    public MaintenanceStandardItem itemCode(String itemCode) {
        this.setItemCode(itemCode);
        return this;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public Integer getSequenceNumber() {
        return this.sequenceNumber;
    }

    public MaintenanceStandardItem sequenceNumber(Integer sequenceNumber) {
        this.setSequenceNumber(sequenceNumber);
        return this;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getAction() {
        return this.action;
    }

    public MaintenanceStandardItem action(String action) {
        this.setAction(action);
        return this;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAcceptanceCriteria() {
        return this.acceptanceCriteria;
    }

    public MaintenanceStandardItem acceptanceCriteria(String acceptanceCriteria) {
        this.setAcceptanceCriteria(acceptanceCriteria);
        return this;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public Boolean getMandatory() {
        return this.mandatory;
    }

    public MaintenanceStandardItem mandatory(Boolean mandatory) {
        this.setMandatory(mandatory);
        return this;
    }

    public void setMandatory(Boolean mandatory) {
        this.mandatory = mandatory;
    }

    public BigDecimal getEstimatedDurationHours() {
        return this.estimatedDurationHours;
    }

    public MaintenanceStandardItem estimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.setEstimatedDurationHours(estimatedDurationHours);
        return this;
    }

    public void setEstimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.estimatedDurationHours = estimatedDurationHours;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MaintenanceStandardItem createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MaintenanceStandardItem createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public MaintenanceStandardItem lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public MaintenanceStandardItem lastModifiedDate(Instant lastModifiedDate) {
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

    public MaintenanceStandardItem setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MaintenanceStandard getStandard() {
        return this.standard;
    }

    public void setStandard(MaintenanceStandard maintenanceStandard) {
        this.standard = maintenanceStandard;
    }

    public MaintenanceStandardItem standard(MaintenanceStandard maintenanceStandard) {
        this.setStandard(maintenanceStandard);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceStandardItem)) {
            return false;
        }
        return getId() != null && getId().equals(((MaintenanceStandardItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceStandardItem{" +
            "id=" + getId() +
            ", itemCode='" + getItemCode() + "'" +
            ", sequenceNumber=" + getSequenceNumber() +
            ", action='" + getAction() + "'" +
            ", acceptanceCriteria='" + getAcceptanceCriteria() + "'" +
            ", mandatory='" + getMandatory() + "'" +
            ", estimatedDurationHours=" + getEstimatedDurationHours() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
