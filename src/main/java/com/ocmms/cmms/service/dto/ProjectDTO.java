package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectStatus;
import com.ocmms.cmms.domain.enumeration.ProjectType;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.Project} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectDTO implements Serializable {

    private Long id;

    @NotNull
    private String projectCode;

    @NotNull
    private String name;

    @NotNull
    private ProjectType projectType;

    @NotNull
    private ProjectStatus status;

    @NotNull
    private ProjectPriority priority;

    @Lob
    private String description;

    private LocalDate plannedStart;

    private LocalDate plannedFinish;

    private LocalDate actualStart;

    private LocalDate actualFinish;

    private BigDecimal approvedBudget;

    private BigDecimal forecastCost;

    private BigDecimal actualCost;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private OrganizationMemberDTO manager;

    private OrganizationMemberDTO sponsor;

    private OrganizationDTO customer;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProjectType getProjectType() {
        return projectType;
    }

    public void setProjectType(ProjectType projectType) {
        this.projectType = projectType;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public ProjectPriority getPriority() {
        return priority;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getPlannedStart() {
        return plannedStart;
    }

    public void setPlannedStart(LocalDate plannedStart) {
        this.plannedStart = plannedStart;
    }

    public LocalDate getPlannedFinish() {
        return plannedFinish;
    }

    public void setPlannedFinish(LocalDate plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public LocalDate getActualStart() {
        return actualStart;
    }

    public void setActualStart(LocalDate actualStart) {
        this.actualStart = actualStart;
    }

    public LocalDate getActualFinish() {
        return actualFinish;
    }

    public void setActualFinish(LocalDate actualFinish) {
        this.actualFinish = actualFinish;
    }

    public BigDecimal getApprovedBudget() {
        return approvedBudget;
    }

    public void setApprovedBudget(BigDecimal approvedBudget) {
        this.approvedBudget = approvedBudget;
    }

    public BigDecimal getForecastCost() {
        return forecastCost;
    }

    public void setForecastCost(BigDecimal forecastCost) {
        this.forecastCost = forecastCost;
    }

    public BigDecimal getActualCost() {
        return actualCost;
    }

    public void setActualCost(BigDecimal actualCost) {
        this.actualCost = actualCost;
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

    public OrganizationMemberDTO getManager() {
        return manager;
    }

    public void setManager(OrganizationMemberDTO manager) {
        this.manager = manager;
    }

    public OrganizationMemberDTO getSponsor() {
        return sponsor;
    }

    public void setSponsor(OrganizationMemberDTO sponsor) {
        this.sponsor = sponsor;
    }

    public OrganizationDTO getCustomer() {
        return customer;
    }

    public void setCustomer(OrganizationDTO customer) {
        this.customer = customer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectDTO)) {
            return false;
        }

        ProjectDTO projectDTO = (ProjectDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, projectDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectDTO{" +
            "id=" + getId() +
            ", projectCode='" + getProjectCode() + "'" +
            ", name='" + getName() + "'" +
            ", projectType='" + getProjectType() + "'" +
            ", status='" + getStatus() + "'" +
            ", priority='" + getPriority() + "'" +
            ", description='" + getDescription() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedFinish='" + getPlannedFinish() + "'" +
            ", actualStart='" + getActualStart() + "'" +
            ", actualFinish='" + getActualFinish() + "'" +
            ", approvedBudget=" + getApprovedBudget() +
            ", forecastCost=" + getForecastCost() +
            ", actualCost=" + getActualCost() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", manager=" + getManager() +
            ", sponsor=" + getSponsor() +
            ", customer=" + getCustomer() +
            "}";
    }
}
