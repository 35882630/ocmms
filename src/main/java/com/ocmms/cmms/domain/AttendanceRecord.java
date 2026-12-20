package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.AttendanceSource;
import com.ocmms.cmms.domain.enumeration.AttendanceStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A AttendanceRecord.
 */
@Entity
@Table(name = "attendance_record")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AttendanceRecord extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "record_code", nullable = false, unique = true)
    private String recordCode;

    @NotNull
    @Column(name = "work_date", nullable = false)
    private LocalDate workDate;

    @Column(name = "check_in_at")
    private ZonedDateTime checkInAt;

    @Column(name = "check_out_at")
    private ZonedDateTime checkOutAt;

    @Column(name = "break_minutes")
    private Integer breakMinutes;

    @Column(name = "worked_minutes")
    private Integer workedMinutes;

    @Column(name = "overtime_minutes")
    private Integer overtimeMinutes;

    @Column(name = "late_minutes")
    private Integer lateMinutes;

    @Column(name = "early_leave_minutes")
    private Integer earlyLeaveMinutes;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AttendanceStatus status;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "source", nullable = false)
    private AttendanceSource source;

    @Column(name = "correction_reason")
    private String correctionReason;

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
    @JsonIgnoreProperties(value = { "schedule", "member" }, allowSetters = true)
    private ShiftAssignment shiftAssignment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "requestor", "approver" }, allowSetters = true)
    private LeaveRequest leaveRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "rfidTag", "functionalLocationAtRead", "warehouseAtRead", "terminal", "equipment", "member", "accessControlDoor" },
        allowSetters = true
    )
    private RfidReadRecord checkInRead;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "rfidTag", "functionalLocationAtRead", "warehouseAtRead", "terminal", "equipment", "member", "accessControlDoor" },
        allowSetters = true
    )
    private RfidReadRecord checkOutRead;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AttendanceRecord id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordCode() {
        return this.recordCode;
    }

    public AttendanceRecord recordCode(String recordCode) {
        this.setRecordCode(recordCode);
        return this;
    }

    public void setRecordCode(String recordCode) {
        this.recordCode = recordCode;
    }

    public LocalDate getWorkDate() {
        return this.workDate;
    }

    public AttendanceRecord workDate(LocalDate workDate) {
        this.setWorkDate(workDate);
        return this;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public ZonedDateTime getCheckInAt() {
        return this.checkInAt;
    }

    public AttendanceRecord checkInAt(ZonedDateTime checkInAt) {
        this.setCheckInAt(checkInAt);
        return this;
    }

    public void setCheckInAt(ZonedDateTime checkInAt) {
        this.checkInAt = checkInAt;
    }

    public ZonedDateTime getCheckOutAt() {
        return this.checkOutAt;
    }

    public AttendanceRecord checkOutAt(ZonedDateTime checkOutAt) {
        this.setCheckOutAt(checkOutAt);
        return this;
    }

    public void setCheckOutAt(ZonedDateTime checkOutAt) {
        this.checkOutAt = checkOutAt;
    }

    public Integer getBreakMinutes() {
        return this.breakMinutes;
    }

    public AttendanceRecord breakMinutes(Integer breakMinutes) {
        this.setBreakMinutes(breakMinutes);
        return this;
    }

    public void setBreakMinutes(Integer breakMinutes) {
        this.breakMinutes = breakMinutes;
    }

    public Integer getWorkedMinutes() {
        return this.workedMinutes;
    }

    public AttendanceRecord workedMinutes(Integer workedMinutes) {
        this.setWorkedMinutes(workedMinutes);
        return this;
    }

    public void setWorkedMinutes(Integer workedMinutes) {
        this.workedMinutes = workedMinutes;
    }

    public Integer getOvertimeMinutes() {
        return this.overtimeMinutes;
    }

    public AttendanceRecord overtimeMinutes(Integer overtimeMinutes) {
        this.setOvertimeMinutes(overtimeMinutes);
        return this;
    }

    public void setOvertimeMinutes(Integer overtimeMinutes) {
        this.overtimeMinutes = overtimeMinutes;
    }

    public Integer getLateMinutes() {
        return this.lateMinutes;
    }

    public AttendanceRecord lateMinutes(Integer lateMinutes) {
        this.setLateMinutes(lateMinutes);
        return this;
    }

    public void setLateMinutes(Integer lateMinutes) {
        this.lateMinutes = lateMinutes;
    }

    public Integer getEarlyLeaveMinutes() {
        return this.earlyLeaveMinutes;
    }

    public AttendanceRecord earlyLeaveMinutes(Integer earlyLeaveMinutes) {
        this.setEarlyLeaveMinutes(earlyLeaveMinutes);
        return this;
    }

    public void setEarlyLeaveMinutes(Integer earlyLeaveMinutes) {
        this.earlyLeaveMinutes = earlyLeaveMinutes;
    }

    public AttendanceStatus getStatus() {
        return this.status;
    }

    public AttendanceRecord status(AttendanceStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public AttendanceSource getSource() {
        return this.source;
    }

    public AttendanceRecord source(AttendanceSource source) {
        this.setSource(source);
        return this;
    }

    public void setSource(AttendanceSource source) {
        this.source = source;
    }

    public String getCorrectionReason() {
        return this.correctionReason;
    }

    public AttendanceRecord correctionReason(String correctionReason) {
        this.setCorrectionReason(correctionReason);
        return this;
    }

    public void setCorrectionReason(String correctionReason) {
        this.correctionReason = correctionReason;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AttendanceRecord createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public AttendanceRecord createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public AttendanceRecord lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public AttendanceRecord lastModifiedDate(Instant lastModifiedDate) {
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

    public AttendanceRecord setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getMember() {
        return this.member;
    }

    public void setMember(OrganizationMember organizationMember) {
        this.member = organizationMember;
    }

    public AttendanceRecord member(OrganizationMember organizationMember) {
        this.setMember(organizationMember);
        return this;
    }

    public ShiftAssignment getShiftAssignment() {
        return this.shiftAssignment;
    }

    public void setShiftAssignment(ShiftAssignment shiftAssignment) {
        this.shiftAssignment = shiftAssignment;
    }

    public AttendanceRecord shiftAssignment(ShiftAssignment shiftAssignment) {
        this.setShiftAssignment(shiftAssignment);
        return this;
    }

    public LeaveRequest getLeaveRequest() {
        return this.leaveRequest;
    }

    public void setLeaveRequest(LeaveRequest leaveRequest) {
        this.leaveRequest = leaveRequest;
    }

    public AttendanceRecord leaveRequest(LeaveRequest leaveRequest) {
        this.setLeaveRequest(leaveRequest);
        return this;
    }

    public RfidReadRecord getCheckInRead() {
        return this.checkInRead;
    }

    public void setCheckInRead(RfidReadRecord rfidReadRecord) {
        this.checkInRead = rfidReadRecord;
    }

    public AttendanceRecord checkInRead(RfidReadRecord rfidReadRecord) {
        this.setCheckInRead(rfidReadRecord);
        return this;
    }

    public RfidReadRecord getCheckOutRead() {
        return this.checkOutRead;
    }

    public void setCheckOutRead(RfidReadRecord rfidReadRecord) {
        this.checkOutRead = rfidReadRecord;
    }

    public AttendanceRecord checkOutRead(RfidReadRecord rfidReadRecord) {
        this.setCheckOutRead(rfidReadRecord);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AttendanceRecord)) {
            return false;
        }
        return getId() != null && getId().equals(((AttendanceRecord) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AttendanceRecord{" +
            "id=" + getId() +
            ", recordCode='" + getRecordCode() + "'" +
            ", workDate='" + getWorkDate() + "'" +
            ", checkInAt='" + getCheckInAt() + "'" +
            ", checkOutAt='" + getCheckOutAt() + "'" +
            ", breakMinutes=" + getBreakMinutes() +
            ", workedMinutes=" + getWorkedMinutes() +
            ", overtimeMinutes=" + getOvertimeMinutes() +
            ", lateMinutes=" + getLateMinutes() +
            ", earlyLeaveMinutes=" + getEarlyLeaveMinutes() +
            ", status='" + getStatus() + "'" +
            ", source='" + getSource() + "'" +
            ", correctionReason='" + getCorrectionReason() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
