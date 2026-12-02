package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkTask} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTaskDTO implements Serializable {

    private Long id;

    private String taskNumber;

    private String description;

    private String memo;

    private ZonedDateTime plannedCompletionDate;

    private ZonedDateTime actualCompletionDate;

    private ObservationHazardousDTO observationHazardous;

    private FunctionalLocationDTO functionalLocation;

    private EquipmentDTO equipment;

    private WorkTaskPriorityDTO workTaskPriority;

    private OrganizationMemberDTO owner;

    private ObservationStatusDTO observationStatus;

    private OrganizationMemberDTO approver;

    private Set<WorkTaskCategoryDTO> workTaskCategorieses = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskNumber() {
        return taskNumber;
    }

    public void setTaskNumber(String taskNumber) {
        this.taskNumber = taskNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public ZonedDateTime getPlannedCompletionDate() {
        return plannedCompletionDate;
    }

    public void setPlannedCompletionDate(ZonedDateTime plannedCompletionDate) {
        this.plannedCompletionDate = plannedCompletionDate;
    }

    public ZonedDateTime getActualCompletionDate() {
        return actualCompletionDate;
    }

    public void setActualCompletionDate(ZonedDateTime actualCompletionDate) {
        this.actualCompletionDate = actualCompletionDate;
    }

    public ObservationHazardousDTO getObservationHazardous() {
        return observationHazardous;
    }

    public void setObservationHazardous(ObservationHazardousDTO observationHazardous) {
        this.observationHazardous = observationHazardous;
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

    public WorkTaskPriorityDTO getWorkTaskPriority() {
        return workTaskPriority;
    }

    public void setWorkTaskPriority(WorkTaskPriorityDTO workTaskPriority) {
        this.workTaskPriority = workTaskPriority;
    }

    public OrganizationMemberDTO getOwner() {
        return owner;
    }

    public void setOwner(OrganizationMemberDTO owner) {
        this.owner = owner;
    }

    public ObservationStatusDTO getObservationStatus() {
        return observationStatus;
    }

    public void setObservationStatus(ObservationStatusDTO observationStatus) {
        this.observationStatus = observationStatus;
    }

    public OrganizationMemberDTO getApprover() {
        return approver;
    }

    public void setApprover(OrganizationMemberDTO approver) {
        this.approver = approver;
    }

    public Set<WorkTaskCategoryDTO> getWorkTaskCategorieses() {
        return workTaskCategorieses;
    }

    public void setWorkTaskCategorieses(Set<WorkTaskCategoryDTO> workTaskCategorieses) {
        this.workTaskCategorieses = workTaskCategorieses;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkTaskDTO)) {
            return false;
        }

        WorkTaskDTO workTaskDTO = (WorkTaskDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workTaskDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkTaskDTO{" +
            "id=" + getId() +
            ", taskNumber='" + getTaskNumber() + "'" +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            ", plannedCompletionDate='" + getPlannedCompletionDate() + "'" +
            ", actualCompletionDate='" + getActualCompletionDate() + "'" +
            ", observationHazardous=" + getObservationHazardous() +
            ", functionalLocation=" + getFunctionalLocation() +
            ", equipment=" + getEquipment() +
            ", workTaskPriority=" + getWorkTaskPriority() +
            ", owner=" + getOwner() +
            ", observationStatus=" + getObservationStatus() +
            ", approver=" + getApprover() +
            ", workTaskCategorieses=" + getWorkTaskCategorieses() +
            "}";
    }
}
