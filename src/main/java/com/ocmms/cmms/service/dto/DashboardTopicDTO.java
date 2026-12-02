package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.Topic;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DashboardTopic} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DashboardTopicDTO implements Serializable {

    private Long id;

    private String title;

    private String department;

    private String description;

    private Topic topic;

    private Boolean enabled;

    private String cronExpression;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Topic getTopic() {
        return topic;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getCronExpression() {
        return cronExpression;
    }

    public void setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DashboardTopicDTO)) {
            return false;
        }

        DashboardTopicDTO dashboardTopicDTO = (DashboardTopicDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, dashboardTopicDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DashboardTopicDTO{" +
            "id=" + getId() +
            ", title='" + getTitle() + "'" +
            ", department='" + getDepartment() + "'" +
            ", description='" + getDescription() + "'" +
            ", topic='" + getTopic() + "'" +
            ", enabled='" + getEnabled() + "'" +
            ", cronExpression='" + getCronExpression() + "'" +
            "}";
    }
}
