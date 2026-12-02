package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A WorkTask.
 */
@Entity
@Table(name = "work_task")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTask implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "task_number")
    private String taskNumber;

    @Column(name = "description")
    private String description;

    @Column(name = "memo")
    private String memo;

    @Column(name = "planned_completion_date")
    private ZonedDateTime plannedCompletionDate;

    @Column(name = "actual_completion_date")
    private ZonedDateTime actualCompletionDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "submitter", "owner", "functionalLocation", "equipment", "abcIndicator" }, allowSetters = true)
    private ObservationHazardous observationHazardous;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation" },
        allowSetters = true
    )
    private FunctionalLocation functionalLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = {
            "manufacturer",
            "plantSection",
            "equipmentCategory",
            "equipmentType",
            "plantLocation",
            "weightUom",
            "procurementInformation",
            "ehssCriticalType",
            "regulatoryType",
            "equipmentStatus",
            "owner",
            "fixedAsset",
            "materialInventory",
        },
        allowSetters = true
    )
    private Equipment equipment;

    @ManyToOne(fetch = FetchType.LAZY)
    private WorkTaskPriority workTaskPriority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @ManyToOne(fetch = FetchType.LAZY)
    private ObservationStatus observationStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember approver;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_work_task__work_task_categories",
        joinColumns = @JoinColumn(name = "work_task_id"),
        inverseJoinColumns = @JoinColumn(name = "work_task_categories_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "workTasks" }, allowSetters = true)
    private Set<WorkTaskCategory> workTaskCategorieses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkTask id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskNumber() {
        return this.taskNumber;
    }

    public WorkTask taskNumber(String taskNumber) {
        this.setTaskNumber(taskNumber);
        return this;
    }

    public void setTaskNumber(String taskNumber) {
        this.taskNumber = taskNumber;
    }

    public String getDescription() {
        return this.description;
    }

    public WorkTask description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMemo() {
        return this.memo;
    }

    public WorkTask memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public ZonedDateTime getPlannedCompletionDate() {
        return this.plannedCompletionDate;
    }

    public WorkTask plannedCompletionDate(ZonedDateTime plannedCompletionDate) {
        this.setPlannedCompletionDate(plannedCompletionDate);
        return this;
    }

    public void setPlannedCompletionDate(ZonedDateTime plannedCompletionDate) {
        this.plannedCompletionDate = plannedCompletionDate;
    }

    public ZonedDateTime getActualCompletionDate() {
        return this.actualCompletionDate;
    }

    public WorkTask actualCompletionDate(ZonedDateTime actualCompletionDate) {
        this.setActualCompletionDate(actualCompletionDate);
        return this;
    }

    public void setActualCompletionDate(ZonedDateTime actualCompletionDate) {
        this.actualCompletionDate = actualCompletionDate;
    }

    public ObservationHazardous getObservationHazardous() {
        return this.observationHazardous;
    }

    public void setObservationHazardous(ObservationHazardous observationHazardous) {
        this.observationHazardous = observationHazardous;
    }

    public WorkTask observationHazardous(ObservationHazardous observationHazardous) {
        this.setObservationHazardous(observationHazardous);
        return this;
    }

    public FunctionalLocation getFunctionalLocation() {
        return this.functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocation functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    public WorkTask functionalLocation(FunctionalLocation functionalLocation) {
        this.setFunctionalLocation(functionalLocation);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public WorkTask equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public WorkTaskPriority getWorkTaskPriority() {
        return this.workTaskPriority;
    }

    public void setWorkTaskPriority(WorkTaskPriority workTaskPriority) {
        this.workTaskPriority = workTaskPriority;
    }

    public WorkTask workTaskPriority(WorkTaskPriority workTaskPriority) {
        this.setWorkTaskPriority(workTaskPriority);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public WorkTask owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public ObservationStatus getObservationStatus() {
        return this.observationStatus;
    }

    public void setObservationStatus(ObservationStatus observationStatus) {
        this.observationStatus = observationStatus;
    }

    public WorkTask observationStatus(ObservationStatus observationStatus) {
        this.setObservationStatus(observationStatus);
        return this;
    }

    public OrganizationMember getApprover() {
        return this.approver;
    }

    public void setApprover(OrganizationMember organizationMember) {
        this.approver = organizationMember;
    }

    public WorkTask approver(OrganizationMember organizationMember) {
        this.setApprover(organizationMember);
        return this;
    }

    public Set<WorkTaskCategory> getWorkTaskCategorieses() {
        return this.workTaskCategorieses;
    }

    public void setWorkTaskCategorieses(Set<WorkTaskCategory> workTaskCategories) {
        this.workTaskCategorieses = workTaskCategories;
    }

    public WorkTask workTaskCategorieses(Set<WorkTaskCategory> workTaskCategories) {
        this.setWorkTaskCategorieses(workTaskCategories);
        return this;
    }

    public WorkTask addWorkTaskCategories(WorkTaskCategory workTaskCategory) {
        this.workTaskCategorieses.add(workTaskCategory);
        return this;
    }

    public WorkTask removeWorkTaskCategories(WorkTaskCategory workTaskCategory) {
        this.workTaskCategorieses.remove(workTaskCategory);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkTask)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkTask) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkTask{" +
            "id=" + getId() +
            ", taskNumber='" + getTaskNumber() + "'" +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            ", plannedCompletionDate='" + getPlannedCompletionDate() + "'" +
            ", actualCompletionDate='" + getActualCompletionDate() + "'" +
            "}";
    }
}
