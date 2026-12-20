package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProcessAlarmChangeLog.
 */
@Entity
@Table(name = "process_alarm_change_log")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessAlarmChangeLog extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "changed_attribute")
    private String changedAttribute;

    @Column(name = "before_value")
    private String beforeValue;

    @Column(name = "new_value")
    private String newValue;

    @Column(name = "change_reason")
    private String changeReason;

    @Column(name = "change_date")
    private LocalDate changeDate;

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
    private OrganizationMember releasedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember reviewedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember developedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "otDevice", "equipment" }, allowSetters = true)
    private ProcessAlarmDefinition processAlarmDefinition;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProcessAlarmChangeLog id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChangedAttribute() {
        return this.changedAttribute;
    }

    public ProcessAlarmChangeLog changedAttribute(String changedAttribute) {
        this.setChangedAttribute(changedAttribute);
        return this;
    }

    public void setChangedAttribute(String changedAttribute) {
        this.changedAttribute = changedAttribute;
    }

    public String getBeforeValue() {
        return this.beforeValue;
    }

    public ProcessAlarmChangeLog beforeValue(String beforeValue) {
        this.setBeforeValue(beforeValue);
        return this;
    }

    public void setBeforeValue(String beforeValue) {
        this.beforeValue = beforeValue;
    }

    public String getNewValue() {
        return this.newValue;
    }

    public ProcessAlarmChangeLog newValue(String newValue) {
        this.setNewValue(newValue);
        return this;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    public String getChangeReason() {
        return this.changeReason;
    }

    public ProcessAlarmChangeLog changeReason(String changeReason) {
        this.setChangeReason(changeReason);
        return this;
    }

    public void setChangeReason(String changeReason) {
        this.changeReason = changeReason;
    }

    public LocalDate getChangeDate() {
        return this.changeDate;
    }

    public ProcessAlarmChangeLog changeDate(LocalDate changeDate) {
        this.setChangeDate(changeDate);
        return this;
    }

    public void setChangeDate(LocalDate changeDate) {
        this.changeDate = changeDate;
    }

    public String getMemo() {
        return this.memo;
    }

    public ProcessAlarmChangeLog memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProcessAlarmChangeLog createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProcessAlarmChangeLog createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProcessAlarmChangeLog lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProcessAlarmChangeLog lastModifiedDate(Instant lastModifiedDate) {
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

    public ProcessAlarmChangeLog setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getReleasedBy() {
        return this.releasedBy;
    }

    public void setReleasedBy(OrganizationMember organizationMember) {
        this.releasedBy = organizationMember;
    }

    public ProcessAlarmChangeLog releasedBy(OrganizationMember organizationMember) {
        this.setReleasedBy(organizationMember);
        return this;
    }

    public OrganizationMember getReviewedBy() {
        return this.reviewedBy;
    }

    public void setReviewedBy(OrganizationMember organizationMember) {
        this.reviewedBy = organizationMember;
    }

    public ProcessAlarmChangeLog reviewedBy(OrganizationMember organizationMember) {
        this.setReviewedBy(organizationMember);
        return this;
    }

    public OrganizationMember getDevelopedBy() {
        return this.developedBy;
    }

    public void setDevelopedBy(OrganizationMember organizationMember) {
        this.developedBy = organizationMember;
    }

    public ProcessAlarmChangeLog developedBy(OrganizationMember organizationMember) {
        this.setDevelopedBy(organizationMember);
        return this;
    }

    public ProcessAlarmDefinition getProcessAlarmDefinition() {
        return this.processAlarmDefinition;
    }

    public void setProcessAlarmDefinition(ProcessAlarmDefinition processAlarmDefinition) {
        this.processAlarmDefinition = processAlarmDefinition;
    }

    public ProcessAlarmChangeLog processAlarmDefinition(ProcessAlarmDefinition processAlarmDefinition) {
        this.setProcessAlarmDefinition(processAlarmDefinition);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcessAlarmChangeLog)) {
            return false;
        }
        return getId() != null && getId().equals(((ProcessAlarmChangeLog) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessAlarmChangeLog{" +
            "id=" + getId() +
            ", changedAttribute='" + getChangedAttribute() + "'" +
            ", beforeValue='" + getBeforeValue() + "'" +
            ", newValue='" + getNewValue() + "'" +
            ", changeReason='" + getChangeReason() + "'" +
            ", changeDate='" + getChangeDate() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
