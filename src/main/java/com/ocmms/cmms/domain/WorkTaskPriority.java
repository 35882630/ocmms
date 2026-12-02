package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A WorkTaskPriority.
 */
@Entity
@Table(name = "work_task_priority")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTaskPriority implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "priority")
    private String priority;

    @Column(name = "schedule")
    private String schedule;

    @Column(name = "complete")
    private String complete;

    @Column(name = "description")
    private String description;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkTaskPriority id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPriority() {
        return this.priority;
    }

    public WorkTaskPriority priority(String priority) {
        this.setPriority(priority);
        return this;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getSchedule() {
        return this.schedule;
    }

    public WorkTaskPriority schedule(String schedule) {
        this.setSchedule(schedule);
        return this;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getComplete() {
        return this.complete;
    }

    public WorkTaskPriority complete(String complete) {
        this.setComplete(complete);
        return this;
    }

    public void setComplete(String complete) {
        this.complete = complete;
    }

    public String getDescription() {
        return this.description;
    }

    public WorkTaskPriority description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkTaskPriority)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkTaskPriority) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkTaskPriority{" +
            "id=" + getId() +
            ", priority='" + getPriority() + "'" +
            ", schedule='" + getSchedule() + "'" +
            ", complete='" + getComplete() + "'" +
            ", description='" + getDescription() + "'" +
            "}";
    }
}
