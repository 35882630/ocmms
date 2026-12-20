package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.WorkHourPeriodType;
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
 * A WorkHourSummary.
 */
@Entity
@Table(name = "work_hour_summary")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkHourSummary extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "period_type", nullable = false)
    private WorkHourPeriodType periodType;

    @NotNull
    @Column(name = "period_start", nullable = false)
    private LocalDate periodStart;

    @NotNull
    @Column(name = "period_end", nullable = false)
    private LocalDate periodEnd;

    @Column(name = "scheduled_hours", precision = 21, scale = 2)
    private BigDecimal scheduledHours;

    @Column(name = "actual_hours", precision = 21, scale = 2)
    private BigDecimal actualHours;

    @Column(name = "regular_hours", precision = 21, scale = 2)
    private BigDecimal regularHours;

    @Column(name = "overtime_hours", precision = 21, scale = 2)
    private BigDecimal overtimeHours;

    @Column(name = "approved_overtime_hours", precision = 21, scale = 2)
    private BigDecimal approvedOvertimeHours;

    @Column(name = "leave_hours", precision = 21, scale = 2)
    private BigDecimal leaveHours;

    @Column(name = "absence_hours", precision = 21, scale = 2)
    private BigDecimal absenceHours;

    @Column(name = "late_count")
    private Integer lateCount;

    @NotNull
    @Column(name = "calculated_at", nullable = false)
    private ZonedDateTime calculatedAt;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkHourSummary id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public WorkHourPeriodType getPeriodType() {
        return this.periodType;
    }

    public WorkHourSummary periodType(WorkHourPeriodType periodType) {
        this.setPeriodType(periodType);
        return this;
    }

    public void setPeriodType(WorkHourPeriodType periodType) {
        this.periodType = periodType;
    }

    public LocalDate getPeriodStart() {
        return this.periodStart;
    }

    public WorkHourSummary periodStart(LocalDate periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return this.periodEnd;
    }

    public WorkHourSummary periodEnd(LocalDate periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public BigDecimal getScheduledHours() {
        return this.scheduledHours;
    }

    public WorkHourSummary scheduledHours(BigDecimal scheduledHours) {
        this.setScheduledHours(scheduledHours);
        return this;
    }

    public void setScheduledHours(BigDecimal scheduledHours) {
        this.scheduledHours = scheduledHours;
    }

    public BigDecimal getActualHours() {
        return this.actualHours;
    }

    public WorkHourSummary actualHours(BigDecimal actualHours) {
        this.setActualHours(actualHours);
        return this;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getRegularHours() {
        return this.regularHours;
    }

    public WorkHourSummary regularHours(BigDecimal regularHours) {
        this.setRegularHours(regularHours);
        return this;
    }

    public void setRegularHours(BigDecimal regularHours) {
        this.regularHours = regularHours;
    }

    public BigDecimal getOvertimeHours() {
        return this.overtimeHours;
    }

    public WorkHourSummary overtimeHours(BigDecimal overtimeHours) {
        this.setOvertimeHours(overtimeHours);
        return this;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimal getApprovedOvertimeHours() {
        return this.approvedOvertimeHours;
    }

    public WorkHourSummary approvedOvertimeHours(BigDecimal approvedOvertimeHours) {
        this.setApprovedOvertimeHours(approvedOvertimeHours);
        return this;
    }

    public void setApprovedOvertimeHours(BigDecimal approvedOvertimeHours) {
        this.approvedOvertimeHours = approvedOvertimeHours;
    }

    public BigDecimal getLeaveHours() {
        return this.leaveHours;
    }

    public WorkHourSummary leaveHours(BigDecimal leaveHours) {
        this.setLeaveHours(leaveHours);
        return this;
    }

    public void setLeaveHours(BigDecimal leaveHours) {
        this.leaveHours = leaveHours;
    }

    public BigDecimal getAbsenceHours() {
        return this.absenceHours;
    }

    public WorkHourSummary absenceHours(BigDecimal absenceHours) {
        this.setAbsenceHours(absenceHours);
        return this;
    }

    public void setAbsenceHours(BigDecimal absenceHours) {
        this.absenceHours = absenceHours;
    }

    public Integer getLateCount() {
        return this.lateCount;
    }

    public WorkHourSummary lateCount(Integer lateCount) {
        this.setLateCount(lateCount);
        return this;
    }

    public void setLateCount(Integer lateCount) {
        this.lateCount = lateCount;
    }

    public ZonedDateTime getCalculatedAt() {
        return this.calculatedAt;
    }

    public WorkHourSummary calculatedAt(ZonedDateTime calculatedAt) {
        this.setCalculatedAt(calculatedAt);
        return this;
    }

    public void setCalculatedAt(ZonedDateTime calculatedAt) {
        this.calculatedAt = calculatedAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public WorkHourSummary createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public WorkHourSummary createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public WorkHourSummary lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public WorkHourSummary lastModifiedDate(Instant lastModifiedDate) {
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

    public WorkHourSummary setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getMember() {
        return this.member;
    }

    public void setMember(OrganizationMember organizationMember) {
        this.member = organizationMember;
    }

    public WorkHourSummary member(OrganizationMember organizationMember) {
        this.setMember(organizationMember);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public WorkHourSummary plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkHourSummary)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkHourSummary) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkHourSummary{" +
            "id=" + getId() +
            ", periodType='" + getPeriodType() + "'" +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", scheduledHours=" + getScheduledHours() +
            ", actualHours=" + getActualHours() +
            ", regularHours=" + getRegularHours() +
            ", overtimeHours=" + getOvertimeHours() +
            ", approvedOvertimeHours=" + getApprovedOvertimeHours() +
            ", leaveHours=" + getLeaveHours() +
            ", absenceHours=" + getAbsenceHours() +
            ", lateCount=" + getLateCount() +
            ", calculatedAt='" + getCalculatedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
