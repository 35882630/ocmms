package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.MaintenanceResultStatus;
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
 * A MaintenanceExecutionItem.
 */
@Entity
@Table(name = "maintenance_execution_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceExecutionItem extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @NotNull
    @Column(name = "item_name", nullable = false)
    private String itemName;

    @Lob
    @Column(name = "expected_criteria")
    private String expectedCriteria;

    @Column(name = "measured_value", precision = 21, scale = 2)
    private BigDecimal measuredValue;

    @Column(name = "measured_text")
    private String measuredText;

    @Lob
    @Column(name = "actual_result")
    private String actualResult;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "result_status", nullable = false)
    private MaintenanceResultStatus resultStatus;

    @Lob
    @Column(name = "notes")
    private String notes;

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
    @JsonIgnoreProperties(value = { "plan", "executedBy" }, allowSetters = true)
    private MaintenanceExecution execution;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "standard" }, allowSetters = true)
    private InspectionStandardItem inspectionStandardItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "standard" }, allowSetters = true)
    private MaintenanceStandardItem maintenanceStandardItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "standard" }, allowSetters = true)
    private OverhaulStandardStep overhaulStandardStep;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaintenanceExecutionItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSequenceNumber() {
        return this.sequenceNumber;
    }

    public MaintenanceExecutionItem sequenceNumber(Integer sequenceNumber) {
        this.setSequenceNumber(sequenceNumber);
        return this;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getItemName() {
        return this.itemName;
    }

    public MaintenanceExecutionItem itemName(String itemName) {
        this.setItemName(itemName);
        return this;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getExpectedCriteria() {
        return this.expectedCriteria;
    }

    public MaintenanceExecutionItem expectedCriteria(String expectedCriteria) {
        this.setExpectedCriteria(expectedCriteria);
        return this;
    }

    public void setExpectedCriteria(String expectedCriteria) {
        this.expectedCriteria = expectedCriteria;
    }

    public BigDecimal getMeasuredValue() {
        return this.measuredValue;
    }

    public MaintenanceExecutionItem measuredValue(BigDecimal measuredValue) {
        this.setMeasuredValue(measuredValue);
        return this;
    }

    public void setMeasuredValue(BigDecimal measuredValue) {
        this.measuredValue = measuredValue;
    }

    public String getMeasuredText() {
        return this.measuredText;
    }

    public MaintenanceExecutionItem measuredText(String measuredText) {
        this.setMeasuredText(measuredText);
        return this;
    }

    public void setMeasuredText(String measuredText) {
        this.measuredText = measuredText;
    }

    public String getActualResult() {
        return this.actualResult;
    }

    public MaintenanceExecutionItem actualResult(String actualResult) {
        this.setActualResult(actualResult);
        return this;
    }

    public void setActualResult(String actualResult) {
        this.actualResult = actualResult;
    }

    public MaintenanceResultStatus getResultStatus() {
        return this.resultStatus;
    }

    public MaintenanceExecutionItem resultStatus(MaintenanceResultStatus resultStatus) {
        this.setResultStatus(resultStatus);
        return this;
    }

    public void setResultStatus(MaintenanceResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String getNotes() {
        return this.notes;
    }

    public MaintenanceExecutionItem notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MaintenanceExecutionItem createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MaintenanceExecutionItem createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public MaintenanceExecutionItem lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public MaintenanceExecutionItem lastModifiedDate(Instant lastModifiedDate) {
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

    public MaintenanceExecutionItem setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MaintenanceExecution getExecution() {
        return this.execution;
    }

    public void setExecution(MaintenanceExecution maintenanceExecution) {
        this.execution = maintenanceExecution;
    }

    public MaintenanceExecutionItem execution(MaintenanceExecution maintenanceExecution) {
        this.setExecution(maintenanceExecution);
        return this;
    }

    public InspectionStandardItem getInspectionStandardItem() {
        return this.inspectionStandardItem;
    }

    public void setInspectionStandardItem(InspectionStandardItem inspectionStandardItem) {
        this.inspectionStandardItem = inspectionStandardItem;
    }

    public MaintenanceExecutionItem inspectionStandardItem(InspectionStandardItem inspectionStandardItem) {
        this.setInspectionStandardItem(inspectionStandardItem);
        return this;
    }

    public MaintenanceStandardItem getMaintenanceStandardItem() {
        return this.maintenanceStandardItem;
    }

    public void setMaintenanceStandardItem(MaintenanceStandardItem maintenanceStandardItem) {
        this.maintenanceStandardItem = maintenanceStandardItem;
    }

    public MaintenanceExecutionItem maintenanceStandardItem(MaintenanceStandardItem maintenanceStandardItem) {
        this.setMaintenanceStandardItem(maintenanceStandardItem);
        return this;
    }

    public OverhaulStandardStep getOverhaulStandardStep() {
        return this.overhaulStandardStep;
    }

    public void setOverhaulStandardStep(OverhaulStandardStep overhaulStandardStep) {
        this.overhaulStandardStep = overhaulStandardStep;
    }

    public MaintenanceExecutionItem overhaulStandardStep(OverhaulStandardStep overhaulStandardStep) {
        this.setOverhaulStandardStep(overhaulStandardStep);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceExecutionItem)) {
            return false;
        }
        return getId() != null && getId().equals(((MaintenanceExecutionItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceExecutionItem{" +
            "id=" + getId() +
            ", sequenceNumber=" + getSequenceNumber() +
            ", itemName='" + getItemName() + "'" +
            ", expectedCriteria='" + getExpectedCriteria() + "'" +
            ", measuredValue=" + getMeasuredValue() +
            ", measuredText='" + getMeasuredText() + "'" +
            ", actualResult='" + getActualResult() + "'" +
            ", resultStatus='" + getResultStatus() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
