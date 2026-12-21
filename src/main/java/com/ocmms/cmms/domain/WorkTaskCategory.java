package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A WorkTaskCategory.
 */
@Entity
@Table(name = "work_task_category")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTaskCategory extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "description")
    private String description;

    @Column(name = "show_in_dropdown")
    private Boolean showInDropdown = Boolean.TRUE;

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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "workTaskCategorieses")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "observationHazardous",
            "workTaskPriority",
            "owner",
            "observationStatus",
            "approver",
            "functionalLocations",
            "equipments",
            "workTaskCategorieses",
        },
        allowSetters = true
    )
    private Set<WorkTask> workTasks = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkTaskCategory id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return this.code;
    }

    public WorkTaskCategory code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return this.description;
    }

    public WorkTaskCategory description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getShowInDropdown() {
        return this.showInDropdown;
    }

    public WorkTaskCategory showInDropdown(Boolean showInDropdown) {
        this.setShowInDropdown(showInDropdown);
        return this;
    }

    public void setShowInDropdown(Boolean showInDropdown) {
        this.showInDropdown = showInDropdown;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public WorkTaskCategory createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public WorkTaskCategory createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public WorkTaskCategory lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public WorkTaskCategory lastModifiedDate(Instant lastModifiedDate) {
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

    public WorkTaskCategory setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Set<WorkTask> getWorkTasks() {
        return this.workTasks;
    }

    public void setWorkTasks(Set<WorkTask> workTasks) {
        if (this.workTasks != null) {
            this.workTasks.forEach(i -> i.removeWorkTaskCategories(this));
        }
        if (workTasks != null) {
            workTasks.forEach(i -> i.addWorkTaskCategories(this));
        }
        this.workTasks = workTasks;
    }

    public WorkTaskCategory workTasks(Set<WorkTask> workTasks) {
        this.setWorkTasks(workTasks);
        return this;
    }

    public WorkTaskCategory addWorkTask(WorkTask workTask) {
        this.workTasks.add(workTask);
        workTask.getWorkTaskCategorieses().add(this);
        return this;
    }

    public WorkTaskCategory removeWorkTask(WorkTask workTask) {
        this.workTasks.remove(workTask);
        workTask.getWorkTaskCategorieses().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkTaskCategory)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkTaskCategory) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkTaskCategory{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", showInDropdown='" + getShowInDropdown() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
