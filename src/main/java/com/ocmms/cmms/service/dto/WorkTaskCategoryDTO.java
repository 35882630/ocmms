package com.ocmms.cmms.service.dto;

import java.io.Serializable;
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
            ", workTasks=" + getWorkTasks() +
            "}";
    }
}
