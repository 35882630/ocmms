package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ProcessAlarmChangeLog} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProcessAlarmChangeLogDTO implements Serializable {

    private Long id;

    private String changedAttribute;

    private String beforeValue;

    private String newValue;

    private String changeReason;

    private LocalDate changeDate;

    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO releasedBy;

    private OrganizationMemberDTO reviewedBy;

    private OrganizationMemberDTO developedBy;

    private ProcessAlarmDefinitionDTO processAlarmDefinition;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChangedAttribute() {
        return changedAttribute;
    }

    public void setChangedAttribute(String changedAttribute) {
        this.changedAttribute = changedAttribute;
    }

    public String getBeforeValue() {
        return beforeValue;
    }

    public void setBeforeValue(String beforeValue) {
        this.beforeValue = beforeValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    public String getChangeReason() {
        return changeReason;
    }

    public void setChangeReason(String changeReason) {
        this.changeReason = changeReason;
    }

    public LocalDate getChangeDate() {
        return changeDate;
    }

    public void setChangeDate(LocalDate changeDate) {
        this.changeDate = changeDate;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public OrganizationMemberDTO getReleasedBy() {
        return releasedBy;
    }

    public void setReleasedBy(OrganizationMemberDTO releasedBy) {
        this.releasedBy = releasedBy;
    }

    public OrganizationMemberDTO getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(OrganizationMemberDTO reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    public OrganizationMemberDTO getDevelopedBy() {
        return developedBy;
    }

    public void setDevelopedBy(OrganizationMemberDTO developedBy) {
        this.developedBy = developedBy;
    }

    public ProcessAlarmDefinitionDTO getProcessAlarmDefinition() {
        return processAlarmDefinition;
    }

    public void setProcessAlarmDefinition(ProcessAlarmDefinitionDTO processAlarmDefinition) {
        this.processAlarmDefinition = processAlarmDefinition;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProcessAlarmChangeLogDTO)) {
            return false;
        }

        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = (ProcessAlarmChangeLogDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, processAlarmChangeLogDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProcessAlarmChangeLogDTO{" +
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
            ", releasedBy=" + getReleasedBy() +
            ", reviewedBy=" + getReviewedBy() +
            ", developedBy=" + getDevelopedBy() +
            ", processAlarmDefinition=" + getProcessAlarmDefinition() +
            "}";
    }
}
