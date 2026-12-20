package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ShiftScheduleStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProductionShiftSchedule.
 */
@Entity
@Table(name = "production_shift_schedule")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductionShiftSchedule extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "schedule_code", nullable = false, unique = true)
    private String scheduleCode;

    @NotNull
    @Column(name = "work_date", nullable = false)
    private LocalDate workDate;

    @NotNull
    @Column(name = "planned_start", nullable = false)
    private ZonedDateTime plannedStart;

    @NotNull
    @Column(name = "planned_end", nullable = false)
    private ZonedDateTime plannedEnd;

    @Column(name = "planned_quantity", precision = 21, scale = 2)
    private BigDecimal plannedQuantity;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ShiftScheduleStatus status;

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

    @ManyToOne(optional = false)
    @NotNull
    private WorkShift workShift;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "unitOfMeasure", "customer", "productLabelTemplate" }, allowSetters = true)
    private ProcessOrder processOrder;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProductionShiftSchedule id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScheduleCode() {
        return this.scheduleCode;
    }

    public ProductionShiftSchedule scheduleCode(String scheduleCode) {
        this.setScheduleCode(scheduleCode);
        return this;
    }

    public void setScheduleCode(String scheduleCode) {
        this.scheduleCode = scheduleCode;
    }

    public LocalDate getWorkDate() {
        return this.workDate;
    }

    public ProductionShiftSchedule workDate(LocalDate workDate) {
        this.setWorkDate(workDate);
        return this;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public ZonedDateTime getPlannedStart() {
        return this.plannedStart;
    }

    public ProductionShiftSchedule plannedStart(ZonedDateTime plannedStart) {
        this.setPlannedStart(plannedStart);
        return this;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedEnd() {
        return this.plannedEnd;
    }

    public ProductionShiftSchedule plannedEnd(ZonedDateTime plannedEnd) {
        this.setPlannedEnd(plannedEnd);
        return this;
    }

    public void setPlannedEnd(ZonedDateTime plannedEnd) {
        this.plannedEnd = plannedEnd;
    }

    public BigDecimal getPlannedQuantity() {
        return this.plannedQuantity;
    }

    public ProductionShiftSchedule plannedQuantity(BigDecimal plannedQuantity) {
        this.setPlannedQuantity(plannedQuantity);
        return this;
    }

    public void setPlannedQuantity(BigDecimal plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public ShiftScheduleStatus getStatus() {
        return this.status;
    }

    public ProductionShiftSchedule status(ShiftScheduleStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ShiftScheduleStatus status) {
        this.status = status;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProductionShiftSchedule memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProductionShiftSchedule createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProductionShiftSchedule createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProductionShiftSchedule lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProductionShiftSchedule lastModifiedDate(Instant lastModifiedDate) {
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

    public ProductionShiftSchedule setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkShift getWorkShift() {
        return this.workShift;
    }

    public void setWorkShift(WorkShift workShift) {
        this.workShift = workShift;
    }

    public ProductionShiftSchedule workShift(WorkShift workShift) {
        this.setWorkShift(workShift);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public ProductionShiftSchedule plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public ProcessOrder getProcessOrder() {
        return this.processOrder;
    }

    public void setProcessOrder(ProcessOrder processOrder) {
        this.processOrder = processOrder;
    }

    public ProductionShiftSchedule processOrder(ProcessOrder processOrder) {
        this.setProcessOrder(processOrder);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductionShiftSchedule)) {
            return false;
        }
        return getId() != null && getId().equals(((ProductionShiftSchedule) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductionShiftSchedule{" +
            "id=" + getId() +
            ", scheduleCode='" + getScheduleCode() + "'" +
            ", workDate='" + getWorkDate() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedEnd='" + getPlannedEnd() + "'" +
            ", plannedQuantity=" + getPlannedQuantity() +
            ", status='" + getStatus() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
