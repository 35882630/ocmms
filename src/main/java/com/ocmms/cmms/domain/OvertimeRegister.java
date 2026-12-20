package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.CompensationType;
import com.ocmms.cmms.domain.enumeration.OvertimeRate;
import com.ocmms.cmms.domain.enumeration.OvertimeRequestStatus;
import com.ocmms.cmms.domain.enumeration.OvertimeType;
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
 * A OvertimeRegister.
 */
@Entity
@Table(name = "overtime_register")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OvertimeRegister extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "request_code", nullable = false, unique = true)
    private String requestCode;

    @Column(name = "start_date_time")
    private ZonedDateTime startDateTime;

    @Column(name = "end_date_time")
    private ZonedDateTime endDateTime;

    @Column(name = "description")
    private String description;

    @Column(name = "overtime_hours", precision = 21, scale = 2)
    private BigDecimal overtimeHours;

    @Column(name = "approved_hours", precision = 21, scale = 2)
    private BigDecimal approvedHours;

    @Column(name = "confirmed_hours", precision = 21, scale = 2)
    private BigDecimal confirmedHours;

    @Enumerated(EnumType.STRING)
    @Column(name = "payroll")
    private OvertimeRate payroll;

    @Enumerated(EnumType.STRING)
    @Column(name = "overtime_type")
    private OvertimeType overtimeType;

    @Enumerated(EnumType.STRING)
    @Column(name = "compensation_type")
    private CompensationType compensationType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OvertimeRequestStatus status;

    @Column(name = "submitted_at")
    private ZonedDateTime submittedAt;

    @Column(name = "request_date")
    private LocalDate requestDate;

    @Column(name = "request_approve_date")
    private LocalDate requestApproveDate;

    @Column(name = "confirm_approve_date")
    private LocalDate confirmApproveDate;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember requester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approvedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember confirmedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OvertimeRegister id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestCode() {
        return this.requestCode;
    }

    public OvertimeRegister requestCode(String requestCode) {
        this.setRequestCode(requestCode);
        return this;
    }

    public void setRequestCode(String requestCode) {
        this.requestCode = requestCode;
    }

    public ZonedDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public OvertimeRegister startDateTime(ZonedDateTime startDateTime) {
        this.setStartDateTime(startDateTime);
        return this;
    }

    public void setStartDateTime(ZonedDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public OvertimeRegister endDateTime(ZonedDateTime endDateTime) {
        this.setEndDateTime(endDateTime);
        return this;
    }

    public void setEndDateTime(ZonedDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getDescription() {
        return this.description;
    }

    public OvertimeRegister description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getOvertimeHours() {
        return this.overtimeHours;
    }

    public OvertimeRegister overtimeHours(BigDecimal overtimeHours) {
        this.setOvertimeHours(overtimeHours);
        return this;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimal getApprovedHours() {
        return this.approvedHours;
    }

    public OvertimeRegister approvedHours(BigDecimal approvedHours) {
        this.setApprovedHours(approvedHours);
        return this;
    }

    public void setApprovedHours(BigDecimal approvedHours) {
        this.approvedHours = approvedHours;
    }

    public BigDecimal getConfirmedHours() {
        return this.confirmedHours;
    }

    public OvertimeRegister confirmedHours(BigDecimal confirmedHours) {
        this.setConfirmedHours(confirmedHours);
        return this;
    }

    public void setConfirmedHours(BigDecimal confirmedHours) {
        this.confirmedHours = confirmedHours;
    }

    public OvertimeRate getPayroll() {
        return this.payroll;
    }

    public OvertimeRegister payroll(OvertimeRate payroll) {
        this.setPayroll(payroll);
        return this;
    }

    public void setPayroll(OvertimeRate payroll) {
        this.payroll = payroll;
    }

    public OvertimeType getOvertimeType() {
        return this.overtimeType;
    }

    public OvertimeRegister overtimeType(OvertimeType overtimeType) {
        this.setOvertimeType(overtimeType);
        return this;
    }

    public void setOvertimeType(OvertimeType overtimeType) {
        this.overtimeType = overtimeType;
    }

    public CompensationType getCompensationType() {
        return this.compensationType;
    }

    public OvertimeRegister compensationType(CompensationType compensationType) {
        this.setCompensationType(compensationType);
        return this;
    }

    public void setCompensationType(CompensationType compensationType) {
        this.compensationType = compensationType;
    }

    public OvertimeRequestStatus getStatus() {
        return this.status;
    }

    public OvertimeRegister status(OvertimeRequestStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(OvertimeRequestStatus status) {
        this.status = status;
    }

    public ZonedDateTime getSubmittedAt() {
        return this.submittedAt;
    }

    public OvertimeRegister submittedAt(ZonedDateTime submittedAt) {
        this.setSubmittedAt(submittedAt);
        return this;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public LocalDate getRequestDate() {
        return this.requestDate;
    }

    public OvertimeRegister requestDate(LocalDate requestDate) {
        this.setRequestDate(requestDate);
        return this;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getRequestApproveDate() {
        return this.requestApproveDate;
    }

    public OvertimeRegister requestApproveDate(LocalDate requestApproveDate) {
        this.setRequestApproveDate(requestApproveDate);
        return this;
    }

    public void setRequestApproveDate(LocalDate requestApproveDate) {
        this.requestApproveDate = requestApproveDate;
    }

    public LocalDate getConfirmApproveDate() {
        return this.confirmApproveDate;
    }

    public OvertimeRegister confirmApproveDate(LocalDate confirmApproveDate) {
        this.setConfirmApproveDate(confirmApproveDate);
        return this;
    }

    public void setConfirmApproveDate(LocalDate confirmApproveDate) {
        this.confirmApproveDate = confirmApproveDate;
    }

    public String getMemo() {
        return this.memo;
    }

    public OvertimeRegister memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public OvertimeRegister createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public OvertimeRegister createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public OvertimeRegister lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public OvertimeRegister lastModifiedDate(Instant lastModifiedDate) {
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

    public OvertimeRegister setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getRequester() {
        return this.requester;
    }

    public void setRequester(OrganizationMember organizationMember) {
        this.requester = organizationMember;
    }

    public OvertimeRegister requester(OrganizationMember organizationMember) {
        this.setRequester(organizationMember);
        return this;
    }

    public OrganizationMember getApprovedBy() {
        return this.approvedBy;
    }

    public void setApprovedBy(OrganizationMember organizationMember) {
        this.approvedBy = organizationMember;
    }

    public OvertimeRegister approvedBy(OrganizationMember organizationMember) {
        this.setApprovedBy(organizationMember);
        return this;
    }

    public OrganizationMember getConfirmedBy() {
        return this.confirmedBy;
    }

    public void setConfirmedBy(OrganizationMember organizationMember) {
        this.confirmedBy = organizationMember;
    }

    public OvertimeRegister confirmedBy(OrganizationMember organizationMember) {
        this.setConfirmedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OvertimeRegister)) {
            return false;
        }
        return getId() != null && getId().equals(((OvertimeRegister) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OvertimeRegister{" +
            "id=" + getId() +
            ", requestCode='" + getRequestCode() + "'" +
            ", startDateTime='" + getStartDateTime() + "'" +
            ", endDateTime='" + getEndDateTime() + "'" +
            ", description='" + getDescription() + "'" +
            ", overtimeHours=" + getOvertimeHours() +
            ", approvedHours=" + getApprovedHours() +
            ", confirmedHours=" + getConfirmedHours() +
            ", payroll='" + getPayroll() + "'" +
            ", overtimeType='" + getOvertimeType() + "'" +
            ", compensationType='" + getCompensationType() + "'" +
            ", status='" + getStatus() + "'" +
            ", submittedAt='" + getSubmittedAt() + "'" +
            ", requestDate='" + getRequestDate() + "'" +
            ", requestApproveDate='" + getRequestApproveDate() + "'" +
            ", confirmApproveDate='" + getConfirmApproveDate() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
