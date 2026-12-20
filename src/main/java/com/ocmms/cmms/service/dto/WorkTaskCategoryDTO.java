package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.WorkTaskCategory} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkTaskCategoryDTO implements Serializable {

    private Long id;

    private String code;

    private String description;

    private Boolean showInDropdown;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private Set<WorkTaskDTO> workTasks = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getShowInDropdown() {
        return showInDropdown;
    }

    public void setShowInDropdown(Boolean showInDropdown) {
        this.showInDropdown = showInDropdown;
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

    public Set<WorkTaskDTO> getWorkTasks() {
        return workTasks;
    }

    public void setWorkTasks(Set<WorkTaskDTO> workTasks) {
        this.workTasks = workTasks;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkTaskCategoryDTO)) {
            return false;
        }

        WorkTaskCategoryDTO workTaskCategoryDTO = (WorkTaskCategoryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workTaskCategoryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkTaskCategoryDTO{" +
            "id=" + getId() +
            ", code='" + getCode() + "'" +
            ", description='" + getDescription() + "'" +
            ", showInDropdown='" + getShowInDropdown() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", workTasks=" + getWorkTasks() +
            "}";
    }
}
