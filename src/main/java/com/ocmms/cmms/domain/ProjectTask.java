package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.domain.enumeration.ProjectTaskStatus;
import com.ocmms.cmms.domain.enumeration.ProjectTaskType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ProjectTask.
 */
@Entity
@Table(name = "project_task")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProjectTask extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "task_code", nullable = false, unique = true)
    private String taskCode;

    @NotNull
    @Column(name = "wbs_code", nullable = false)
    private String wbsCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @Lob
    @Column(name = "description")
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "task_type", nullable = false)
    private ProjectTaskType taskType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectTaskStatus status;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private ProjectPriority priority;

    @Column(name = "sort_order")
    private Integer sortOrder;

    @Column(name = "planned_start")
    private LocalDate plannedStart;

    @Column(name = "planned_finish")
    private LocalDate plannedFinish;

    @Column(name = "baseline_start")
    private LocalDate baselineStart;

    @Column(name = "baseline_finish")
    private LocalDate baselineFinish;

    @Column(name = "actual_start")
    private LocalDate actualStart;

    @Column(name = "actual_finish")
    private LocalDate actualFinish;

    @Column(name = "progress_pct", precision = 21, scale = 2)
    private BigDecimal progressPct;

    @Column(name = "estimated_hours", precision = 21, scale = 2)
    private BigDecimal estimatedHours;

    @Column(name = "actual_hours", precision = 21, scale = 2)
    private BigDecimal actualHours;

    @Column(name = "planned_cost", precision = 21, scale = 2)
    private BigDecimal plannedCost;

    @Column(name = "actual_cost", precision = 21, scale = 2)
    private BigDecimal actualCost;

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

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "manager", "sponsor", "customer" }, allowSetters = true)
    private Project project;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "project", "approvedBy" }, allowSetters = true)
    private ProjectPlan plan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "project", "plan", "parent", "assignee", "childrens" }, allowSetters = true)
    private ProjectTask parent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember assignee;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parent")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "project", "plan", "parent", "assignee", "childrens" }, allowSetters = true)
    private Set<ProjectTask> childrens = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ProjectTask id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskCode() {
        return this.taskCode;
    }

    public ProjectTask taskCode(String taskCode) {
        this.setTaskCode(taskCode);
        return this;
    }

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode;
    }

    public String getWbsCode() {
        return this.wbsCode;
    }

    public ProjectTask wbsCode(String wbsCode) {
        this.setWbsCode(wbsCode);
        return this;
    }

    public void setWbsCode(String wbsCode) {
        this.wbsCode = wbsCode;
    }

    public String getName() {
        return this.name;
    }

    public ProjectTask name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public ProjectTask description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectTaskType getTaskType() {
        return this.taskType;
    }

    public ProjectTask taskType(ProjectTaskType taskType) {
        this.setTaskType(taskType);
        return this;
    }

    public void setTaskType(ProjectTaskType taskType) {
        this.taskType = taskType;
    }

    public ProjectTaskStatus getStatus() {
        return this.status;
    }

    public ProjectTask status(ProjectTaskStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ProjectTaskStatus status) {
        this.status = status;
    }

    public ProjectPriority getPriority() {
        return this.priority;
    }

    public ProjectTask priority(ProjectPriority priority) {
        this.setPriority(priority);
        return this;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
    }

    public Integer getSortOrder() {
        return this.sortOrder;
    }

    public ProjectTask sortOrder(Integer sortOrder) {
        this.setSortOrder(sortOrder);
        return this;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public LocalDate getPlannedStart() {
        return this.plannedStart;
    }

    public ProjectTask plannedStart(LocalDate plannedStart) {
        this.setPlannedStart(plannedStart);
        return this;
    }

    public void setPlannedStart(LocalDate plannedStart) {
        this.plannedStart = plannedStart;
    }

    public LocalDate getPlannedFinish() {
        return this.plannedFinish;
    }

    public ProjectTask plannedFinish(LocalDate plannedFinish) {
        this.setPlannedFinish(plannedFinish);
        return this;
    }

    public void setPlannedFinish(LocalDate plannedFinish) {
        this.plannedFinish = plannedFinish;
    }

    public LocalDate getBaselineStart() {
        return this.baselineStart;
    }

    public ProjectTask baselineStart(LocalDate baselineStart) {
        this.setBaselineStart(baselineStart);
        return this;
    }

    public void setBaselineStart(LocalDate baselineStart) {
        this.baselineStart = baselineStart;
    }

    public LocalDate getBaselineFinish() {
        return this.baselineFinish;
    }

    public ProjectTask baselineFinish(LocalDate baselineFinish) {
        this.setBaselineFinish(baselineFinish);
        return this;
    }

    public void setBaselineFinish(LocalDate baselineFinish) {
        this.baselineFinish = baselineFinish;
    }

    public LocalDate getActualStart() {
        return this.actualStart;
    }

    public ProjectTask actualStart(LocalDate actualStart) {
        this.setActualStart(actualStart);
        return this;
    }

    public void setActualStart(LocalDate actualStart) {
        this.actualStart = actualStart;
    }

    public LocalDate getActualFinish() {
        return this.actualFinish;
    }

    public ProjectTask actualFinish(LocalDate actualFinish) {
        this.setActualFinish(actualFinish);
        return this;
    }

    public void setActualFinish(LocalDate actualFinish) {
        this.actualFinish = actualFinish;
    }

    public BigDecimal getProgressPct() {
        return this.progressPct;
    }

    public ProjectTask progressPct(BigDecimal progressPct) {
        this.setProgressPct(progressPct);
        return this;
    }

    public void setProgressPct(BigDecimal progressPct) {
        this.progressPct = progressPct;
    }

    public BigDecimal getEstimatedHours() {
        return this.estimatedHours;
    }

    public ProjectTask estimatedHours(BigDecimal estimatedHours) {
        this.setEstimatedHours(estimatedHours);
        return this;
    }

    public void setEstimatedHours(BigDecimal estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public BigDecimal getActualHours() {
        return this.actualHours;
    }

    public ProjectTask actualHours(BigDecimal actualHours) {
        this.setActualHours(actualHours);
        return this;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getPlannedCost() {
        return this.plannedCost;
    }

    public ProjectTask plannedCost(BigDecimal plannedCost) {
        this.setPlannedCost(plannedCost);
        return this;
    }

    public void setPlannedCost(BigDecimal plannedCost) {
        this.plannedCost = plannedCost;
    }

    public BigDecimal getActualCost() {
        return this.actualCost;
    }

    public ProjectTask actualCost(BigDecimal actualCost) {
        this.setActualCost(actualCost);
        return this;
    }

    public void setActualCost(BigDecimal actualCost) {
        this.actualCost = actualCost;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ProjectTask createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ProjectTask createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ProjectTask lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ProjectTask lastModifiedDate(Instant lastModifiedDate) {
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

    public ProjectTask setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Project getProject() {
        return this.project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public ProjectTask project(Project project) {
        this.setProject(project);
        return this;
    }

    public ProjectPlan getPlan() {
        return this.plan;
    }

    public void setPlan(ProjectPlan projectPlan) {
        this.plan = projectPlan;
    }

    public ProjectTask plan(ProjectPlan projectPlan) {
        this.setPlan(projectPlan);
        return this;
    }

    public ProjectTask getParent() {
        return this.parent;
    }

    public void setParent(ProjectTask projectTask) {
        this.parent = projectTask;
    }

    public ProjectTask parent(ProjectTask projectTask) {
        this.setParent(projectTask);
        return this;
    }

    public OrganizationMember getAssignee() {
        return this.assignee;
    }

    public void setAssignee(OrganizationMember organizationMember) {
        this.assignee = organizationMember;
    }

    public ProjectTask assignee(OrganizationMember organizationMember) {
        this.setAssignee(organizationMember);
        return this;
    }

    public Set<ProjectTask> getChildrens() {
        return this.childrens;
    }

    public void setChildrens(Set<ProjectTask> projectTasks) {
        if (this.childrens != null) {
            this.childrens.forEach(i -> i.setParent(null));
        }
        if (projectTasks != null) {
            projectTasks.forEach(i -> i.setParent(this));
        }
        this.childrens = projectTasks;
    }

    public ProjectTask childrens(Set<ProjectTask> projectTasks) {
        this.setChildrens(projectTasks);
        return this;
    }

    public ProjectTask addChildren(ProjectTask projectTask) {
        this.childrens.add(projectTask);
        projectTask.setParent(this);
        return this;
    }

    public ProjectTask removeChildren(ProjectTask projectTask) {
        this.childrens.remove(projectTask);
        projectTask.setParent(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProjectTask)) {
            return false;
        }
        return getId() != null && getId().equals(((ProjectTask) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProjectTask{" +
            "id=" + getId() +
            ", taskCode='" + getTaskCode() + "'" +
            ", wbsCode='" + getWbsCode() + "'" +
            ", name='" + getName() + "'" +
            ", description='" + getDescription() + "'" +
            ", taskType='" + getTaskType() + "'" +
            ", status='" + getStatus() + "'" +
            ", priority='" + getPriority() + "'" +
            ", sortOrder=" + getSortOrder() +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedFinish='" + getPlannedFinish() + "'" +
            ", baselineStart='" + getBaselineStart() + "'" +
            ", baselineFinish='" + getBaselineFinish() + "'" +
            ", actualStart='" + getActualStart() + "'" +
            ", actualFinish='" + getActualFinish() + "'" +
            ", progressPct=" + getProgressPct() +
            ", estimatedHours=" + getEstimatedHours() +
            ", actualHours=" + getActualHours() +
            ", plannedCost=" + getPlannedCost() +
            ", actualCost=" + getActualCost() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
