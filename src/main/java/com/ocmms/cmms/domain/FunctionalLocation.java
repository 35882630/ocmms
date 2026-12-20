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
 * A FunctionalLocation.
 */
@Entity
@Table(name = "functional_location")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FunctionalLocation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "root")
    private Boolean root;

    @Column(name = "tag")
    private String tag;

    @Column(name = "description")
    private String description;

    @Column(name = "memo")
    private String memo;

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

    @ManyToOne(fetch = FetchType.LAZY)
    private AbcIndicator abcIndicator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "parentOrganization", "childOrganizationses" }, allowSetters = true)
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantSection plantSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "organization" }, allowSetters = true)
    private PlantLocation plantLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation", "workTasks" },
        allowSetters = true
    )
    private FunctionalLocation parentLocation;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "functionalLocations")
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

    public FunctionalLocation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getRoot() {
        return this.root;
    }

    public FunctionalLocation root(Boolean root) {
        this.setRoot(root);
        return this;
    }

    public void setRoot(Boolean root) {
        this.root = root;
    }

    public String getTag() {
        return this.tag;
    }

    public FunctionalLocation tag(String tag) {
        this.setTag(tag);
        return this;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDescription() {
        return this.description;
    }

    public FunctionalLocation description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMemo() {
        return this.memo;
    }

    public FunctionalLocation memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public FunctionalLocation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public FunctionalLocation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public FunctionalLocation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public FunctionalLocation lastModifiedDate(Instant lastModifiedDate) {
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

    public FunctionalLocation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public AbcIndicator getAbcIndicator() {
        return this.abcIndicator;
    }

    public void setAbcIndicator(AbcIndicator abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    public FunctionalLocation abcIndicator(AbcIndicator abcIndicator) {
        this.setAbcIndicator(abcIndicator);
        return this;
    }

    public Organization getOrganization() {
        return this.organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public FunctionalLocation organization(Organization organization) {
        this.setOrganization(organization);
        return this;
    }

    public PlantSection getPlantSection() {
        return this.plantSection;
    }

    public void setPlantSection(PlantSection plantSection) {
        this.plantSection = plantSection;
    }

    public FunctionalLocation plantSection(PlantSection plantSection) {
        this.setPlantSection(plantSection);
        return this;
    }

    public PlantLocation getPlantLocation() {
        return this.plantLocation;
    }

    public void setPlantLocation(PlantLocation plantLocation) {
        this.plantLocation = plantLocation;
    }

    public FunctionalLocation plantLocation(PlantLocation plantLocation) {
        this.setPlantLocation(plantLocation);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public FunctionalLocation owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public FunctionalLocation getParentLocation() {
        return this.parentLocation;
    }

    public void setParentLocation(FunctionalLocation functionalLocation) {
        this.parentLocation = functionalLocation;
    }

    public FunctionalLocation parentLocation(FunctionalLocation functionalLocation) {
        this.setParentLocation(functionalLocation);
        return this;
    }

    public Set<WorkTask> getWorkTasks() {
        return this.workTasks;
    }

    public void setWorkTasks(Set<WorkTask> workTasks) {
        if (this.workTasks != null) {
            this.workTasks.forEach(i -> i.removeFunctionalLocation(this));
        }
        if (workTasks != null) {
            workTasks.forEach(i -> i.addFunctionalLocation(this));
        }
        this.workTasks = workTasks;
    }

    public FunctionalLocation workTasks(Set<WorkTask> workTasks) {
        this.setWorkTasks(workTasks);
        return this;
    }

    public FunctionalLocation addWorkTask(WorkTask workTask) {
        this.workTasks.add(workTask);
        workTask.getFunctionalLocations().add(this);
        return this;
    }

    public FunctionalLocation removeWorkTask(WorkTask workTask) {
        this.workTasks.remove(workTask);
        workTask.getFunctionalLocations().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FunctionalLocation)) {
            return false;
        }
        return getId() != null && getId().equals(((FunctionalLocation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FunctionalLocation{" +
            "id=" + getId() +
            ", root='" + getRoot() + "'" +
            ", tag='" + getTag() + "'" +
            ", description='" + getDescription() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
