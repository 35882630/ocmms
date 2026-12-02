package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A WorkTaskCategory.
 */
@Entity
@Table(name = "work_task_category")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTaskCategory implements Serializable {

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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "workTaskCategorieses")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = {
            "observationHazardous",
            "functionalLocation",
            "equipment",
            "workTaskPriority",
            "owner",
            "observationStatus",
            "approver",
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
            "}";
    }
}
