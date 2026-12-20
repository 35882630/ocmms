package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.WorkPermitStatus;
import com.ocmms.cmms.domain.enumeration.WorkPermitType;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkPermit} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitDTO implements Serializable {

    private Long id;

    @NotNull
    private String permitNumber;

    @NotNull
    private String title;

    @NotNull
    private String workDescription;

    @NotNull
    private String worksite;

    @NotNull
    private WorkPermitType permitType;

    @NotNull
    private WorkPermitStatus status;

    @NotNull
    private ZonedDateTime plannedStart;

    @NotNull
    private ZonedDateTime plannedEnd;

    private ZonedDateTime submittedAt;

    private ZonedDateTime approvedAt;

    private ZonedDateTime closedAt;

    @NotNull
    private Boolean emergency;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private OrganizationMemberDTO requester;

    private FunctionalLocationDTO functionalLocation;

    private EquipmentDTO equipment;

    private Set<DocumentDTO> supportingDocumentses = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPermitNumber() {
        return permitNumber;
    }

    public void setPermitNumber(String permitNumber) {
        this.permitNumber = permitNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWorkDescription() {
        return workDescription;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public String getWorksite() {
        return worksite;
    }

    public void setWorksite(String worksite) {
        this.worksite = worksite;
    }

    public WorkPermitType getPermitType() {
        return permitType;
    }

    public void setPermitType(WorkPermitType permitType) {
        this.permitType = permitType;
    }

    public WorkPermitStatus getStatus() {
        return status;
    }

    public void setStatus(WorkPermitStatus status) {
        this.status = status;
    }

    public ZonedDateTime getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedEnd() {
        return plannedEnd;
    }

    public void setPlannedEnd(ZonedDateTime plannedEnd) {
        this.plannedEnd = plannedEnd;
    }

    public ZonedDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public ZonedDateTime getApprovedAt() {
        return approvedAt;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public ZonedDateTime getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(ZonedDateTime closedAt) {
        this.closedAt = closedAt;
    }

    public Boolean getEmergency() {
        return emergency;
    }

    public void setEmergency(Boolean emergency) {
        this.emergency = emergency;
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

    public OrganizationMemberDTO getRequester() {
        return requester;
    }

    public void setRequester(OrganizationMemberDTO requester) {
        this.requester = requester;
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

    public Set<DocumentDTO> getSupportingDocumentses() {
        return supportingDocumentses;
    }

    public void setSupportingDocumentses(Set<DocumentDTO> supportingDocumentses) {
        this.supportingDocumentses = supportingDocumentses;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermitDTO)) {
            return false;
        }

        WorkPermitDTO workPermitDTO = (WorkPermitDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workPermitDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitDTO{" +
            "id=" + getId() +
            ", permitNumber='" + getPermitNumber() + "'" +
            ", title='" + getTitle() + "'" +
            ", workDescription='" + getWorkDescription() + "'" +
            ", worksite='" + getWorksite() + "'" +
            ", permitType='" + getPermitType() + "'" +
            ", status='" + getStatus() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedEnd='" + getPlannedEnd() + "'" +
            ", submittedAt='" + getSubmittedAt() + "'" +
            ", approvedAt='" + getApprovedAt() + "'" +
            ", closedAt='" + getClosedAt() + "'" +
            ", emergency='" + getEmergency() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", requester=" + getRequester() +
            ", functionalLocation=" + getFunctionalLocation() +
            ", equipment=" + getEquipment() +
            ", supportingDocumentses=" + getSupportingDocumentses() +
            "}";
    }
}
