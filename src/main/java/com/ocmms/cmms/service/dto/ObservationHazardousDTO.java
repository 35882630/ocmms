package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.IncidentCategory;
import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.domain.enumeration.IncidentType;
import com.ocmms.cmms.domain.enumeration.ObservationStatus;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ObservationHazardous} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ObservationHazardousDTO implements Serializable {

    private Long id;

    private String description;

    private LocalDate submitDate;

    private ZonedDateTime observationDateTime;

    private Boolean highPotential;

    private String memo;

    private BigDecimal rewardPoint;

    private ZonedDateTime plannedCompletionTime;

    private Boolean overDue;

    private ZonedDateTime actualCompletionTime;

    private String code;

    private IncidentSeverity severity;

    private IncidentCategory category;

    private IncidentType type;

    private ObservationStatus status;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OrganizationMemberDTO submitter;

    private OrganizationMemberDTO owner;

    private FunctionalLocationDTO functionalLocation;

    private EquipmentDTO equipment;

    private AbcIndicatorDTO abcIndicator;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getSubmitDate() {
        return submitDate;
    }

    public void setSubmitDate(LocalDate submitDate) {
        this.submitDate = submitDate;
    }

    public ZonedDateTime getObservationDateTime() {
        return observationDateTime;
    }

    public void setObservationDateTime(ZonedDateTime observationDateTime) {
        this.observationDateTime = observationDateTime;
    }

    public Boolean getHighPotential() {
        return highPotential;
    }

    public void setHighPotential(Boolean highPotential) {
        this.highPotential = highPotential;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public BigDecimal getRewardPoint() {
        return rewardPoint;
    }

    public void setRewardPoint(BigDecimal rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    public ZonedDateTime getPlannedCompletionTime() {
        return plannedCompletionTime;
    }

    public void setPlannedCompletionTime(ZonedDateTime plannedCompletionTime) {
        this.plannedCompletionTime = plannedCompletionTime;
    }

    public Boolean getOverDue() {
        return overDue;
    }

    public void setOverDue(Boolean overDue) {
        this.overDue = overDue;
    }

    public ZonedDateTime getActualCompletionTime() {
        return actualCompletionTime;
    }

    public void setActualCompletionTime(ZonedDateTime actualCompletionTime) {
        this.actualCompletionTime = actualCompletionTime;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public IncidentSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(IncidentSeverity severity) {
        this.severity = severity;
    }

    public IncidentCategory getCategory() {
        return category;
    }

    public void setCategory(IncidentCategory category) {
        this.category = category;
    }

    public IncidentType getType() {
        return type;
    }

    public void setType(IncidentType type) {
        this.type = type;
    }

    public ObservationStatus getStatus() {
        return status;
    }

    public void setStatus(ObservationStatus status) {
        this.status = status;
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

    public OrganizationMemberDTO getSubmitter() {
        return submitter;
    }

    public void setSubmitter(OrganizationMemberDTO submitter) {
        this.submitter = submitter;
    }

    public OrganizationMemberDTO getOwner() {
        return owner;
    }

    public void setOwner(OrganizationMemberDTO owner) {
        this.owner = owner;
    }

    public FunctionalLocationDTO getFunctionalLocation() {
        return functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocationDTO functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    public EquipmentDTO getEquipment() {
        return equipment;
    }

    public void setEquipment(EquipmentDTO equipment) {
        this.equipment = equipment;
    }

    public AbcIndicatorDTO getAbcIndicator() {
        return abcIndicator;
    }

    public void setAbcIndicator(AbcIndicatorDTO abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ObservationHazardousDTO)) {
            return false;
        }

        ObservationHazardousDTO observationHazardousDTO = (ObservationHazardousDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, observationHazardousDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ObservationHazardousDTO{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", submitDate='" + getSubmitDate() + "'" +
            ", observationDateTime='" + getObservationDateTime() + "'" +
            ", highPotential='" + getHighPotential() + "'" +
            ", memo='" + getMemo() + "'" +
            ", rewardPoint=" + getRewardPoint() +
            ", plannedCompletionTime='" + getPlannedCompletionTime() + "'" +
            ", overDue='" + getOverDue() + "'" +
            ", actualCompletionTime='" + getActualCompletionTime() + "'" +
            ", code='" + getCode() + "'" +
            ", severity='" + getSeverity() + "'" +
            ", category='" + getCategory() + "'" +
            ", type='" + getType() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", submitter=" + getSubmitter() +
            ", owner=" + getOwner() +
            ", functionalLocation=" + getFunctionalLocation() +
            ", equipment=" + getEquipment() +
            ", abcIndicator=" + getAbcIndicator() +
            "}";
    }
}
