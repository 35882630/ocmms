package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.WorkPermitStatus;
import com.ocmms.cmms.domain.enumeration.WorkPermitType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A WorkPermit.
 */
@Entity
@Table(name = "work_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "permit_number", nullable = false, unique = true)
    private String permitNumber;

    @NotNull
    @Column(name = "title", nullable = false)
    private String title;

    @NotNull
    @Column(name = "work_description", nullable = false)
    private String workDescription;

    @NotNull
    @Column(name = "worksite", nullable = false)
    private String worksite;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "permit_type", nullable = false)
    private WorkPermitType permitType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private WorkPermitStatus status;

    @NotNull
    @Column(name = "planned_start", nullable = false)
    private ZonedDateTime plannedStart;

    @NotNull
    @Column(name = "planned_end", nullable = false)
    private ZonedDateTime plannedEnd;

    @Column(name = "submitted_at")
    private ZonedDateTime submittedAt;

    @Column(name = "approved_at")
    private ZonedDateTime approvedAt;

    @Column(name = "closed_at")
    private ZonedDateTime closedAt;

    @NotNull
    @Column(name = "emergency", nullable = false)
    private Boolean emergency;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember requester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "abcIndicator", "organization", "plantSection", "plantLocation", "owner", "parentLocation", "workTasks" },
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
            "workTasks",
        },
        allowSetters = true
    )
    private Equipment equipment;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_work_permit__supporting_documents",
        joinColumns = @JoinColumn(name = "work_permit_id"),
        inverseJoinColumns = @JoinColumn(name = "supporting_documents_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "parent", "owner", "childrens", "workPermits" }, allowSetters = true)
    private Set<Document> supportingDocumentses = new HashSet<>();

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private HotWorkPermit hotWorkPermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private ConfinedSpacePermit confinedSpacePermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private WorkAtHeightPermit workAtHeightPermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private ElectricalWorkPermit electricalWorkPermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private ExcavationPermit excavationPermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private LowTemperatureWorkPermit lowTemperatureWorkPermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private RadiationWorkPermit radiationWorkPermit;

    @JsonIgnoreProperties(value = { "workPermit" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "workPermit")
    private LiftingWorkPermit liftingWorkPermit;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPermitNumber() {
        return this.permitNumber;
    }

    public WorkPermit permitNumber(String permitNumber) {
        this.setPermitNumber(permitNumber);
        return this;
    }

    public void setPermitNumber(String permitNumber) {
        this.permitNumber = permitNumber;
    }

    public String getTitle() {
        return this.title;
    }

    public WorkPermit title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWorkDescription() {
        return this.workDescription;
    }

    public WorkPermit workDescription(String workDescription) {
        this.setWorkDescription(workDescription);
        return this;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public String getWorksite() {
        return this.worksite;
    }

    public WorkPermit worksite(String worksite) {
        this.setWorksite(worksite);
        return this;
    }

    public void setWorksite(String worksite) {
        this.worksite = worksite;
    }

    public WorkPermitType getPermitType() {
        return this.permitType;
    }

    public WorkPermit permitType(WorkPermitType permitType) {
        this.setPermitType(permitType);
        return this;
    }

    public void setPermitType(WorkPermitType permitType) {
        this.permitType = permitType;
    }

    public WorkPermitStatus getStatus() {
        return this.status;
    }

    public WorkPermit status(WorkPermitStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(WorkPermitStatus status) {
        this.status = status;
    }

    public ZonedDateTime getPlannedStart() {
        return this.plannedStart;
    }

    public WorkPermit plannedStart(ZonedDateTime plannedStart) {
        this.setPlannedStart(plannedStart);
        return this;
    }

    public void setPlannedStart(ZonedDateTime plannedStart) {
        this.plannedStart = plannedStart;
    }

    public ZonedDateTime getPlannedEnd() {
        return this.plannedEnd;
    }

    public WorkPermit plannedEnd(ZonedDateTime plannedEnd) {
        this.setPlannedEnd(plannedEnd);
        return this;
    }

    public void setPlannedEnd(ZonedDateTime plannedEnd) {
        this.plannedEnd = plannedEnd;
    }

    public ZonedDateTime getSubmittedAt() {
        return this.submittedAt;
    }

    public WorkPermit submittedAt(ZonedDateTime submittedAt) {
        this.setSubmittedAt(submittedAt);
        return this;
    }

    public void setSubmittedAt(ZonedDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public ZonedDateTime getApprovedAt() {
        return this.approvedAt;
    }

    public WorkPermit approvedAt(ZonedDateTime approvedAt) {
        this.setApprovedAt(approvedAt);
        return this;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public ZonedDateTime getClosedAt() {
        return this.closedAt;
    }

    public WorkPermit closedAt(ZonedDateTime closedAt) {
        this.setClosedAt(closedAt);
        return this;
    }

    public void setClosedAt(ZonedDateTime closedAt) {
        this.closedAt = closedAt;
    }

    public Boolean getEmergency() {
        return this.emergency;
    }

    public WorkPermit emergency(Boolean emergency) {
        this.setEmergency(emergency);
        return this;
    }

    public void setEmergency(Boolean emergency) {
        this.emergency = emergency;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public WorkPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public WorkPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public WorkPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public WorkPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public WorkPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getRequester() {
        return this.requester;
    }

    public void setRequester(OrganizationMember organizationMember) {
        this.requester = organizationMember;
    }

    public WorkPermit requester(OrganizationMember organizationMember) {
        this.setRequester(organizationMember);
        return this;
    }

    public FunctionalLocation getFunctionalLocation() {
        return this.functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocation functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    public WorkPermit functionalLocation(FunctionalLocation functionalLocation) {
        this.setFunctionalLocation(functionalLocation);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public WorkPermit equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public Set<Document> getSupportingDocumentses() {
        return this.supportingDocumentses;
    }

    public void setSupportingDocumentses(Set<Document> documents) {
        this.supportingDocumentses = documents;
    }

    public WorkPermit supportingDocumentses(Set<Document> documents) {
        this.setSupportingDocumentses(documents);
        return this;
    }

    public WorkPermit addSupportingDocuments(Document document) {
        this.supportingDocumentses.add(document);
        return this;
    }

    public WorkPermit removeSupportingDocuments(Document document) {
        this.supportingDocumentses.remove(document);
        return this;
    }

    public HotWorkPermit getHotWorkPermit() {
        return this.hotWorkPermit;
    }

    public void setHotWorkPermit(HotWorkPermit hotWorkPermit) {
        if (this.hotWorkPermit != null) {
            this.hotWorkPermit.setWorkPermit(null);
        }
        if (hotWorkPermit != null) {
            hotWorkPermit.setWorkPermit(this);
        }
        this.hotWorkPermit = hotWorkPermit;
    }

    public WorkPermit hotWorkPermit(HotWorkPermit hotWorkPermit) {
        this.setHotWorkPermit(hotWorkPermit);
        return this;
    }

    public ConfinedSpacePermit getConfinedSpacePermit() {
        return this.confinedSpacePermit;
    }

    public void setConfinedSpacePermit(ConfinedSpacePermit confinedSpacePermit) {
        if (this.confinedSpacePermit != null) {
            this.confinedSpacePermit.setWorkPermit(null);
        }
        if (confinedSpacePermit != null) {
            confinedSpacePermit.setWorkPermit(this);
        }
        this.confinedSpacePermit = confinedSpacePermit;
    }

    public WorkPermit confinedSpacePermit(ConfinedSpacePermit confinedSpacePermit) {
        this.setConfinedSpacePermit(confinedSpacePermit);
        return this;
    }

    public WorkAtHeightPermit getWorkAtHeightPermit() {
        return this.workAtHeightPermit;
    }

    public void setWorkAtHeightPermit(WorkAtHeightPermit workAtHeightPermit) {
        if (this.workAtHeightPermit != null) {
            this.workAtHeightPermit.setWorkPermit(null);
        }
        if (workAtHeightPermit != null) {
            workAtHeightPermit.setWorkPermit(this);
        }
        this.workAtHeightPermit = workAtHeightPermit;
    }

    public WorkPermit workAtHeightPermit(WorkAtHeightPermit workAtHeightPermit) {
        this.setWorkAtHeightPermit(workAtHeightPermit);
        return this;
    }

    public ElectricalWorkPermit getElectricalWorkPermit() {
        return this.electricalWorkPermit;
    }

    public void setElectricalWorkPermit(ElectricalWorkPermit electricalWorkPermit) {
        if (this.electricalWorkPermit != null) {
            this.electricalWorkPermit.setWorkPermit(null);
        }
        if (electricalWorkPermit != null) {
            electricalWorkPermit.setWorkPermit(this);
        }
        this.electricalWorkPermit = electricalWorkPermit;
    }

    public WorkPermit electricalWorkPermit(ElectricalWorkPermit electricalWorkPermit) {
        this.setElectricalWorkPermit(electricalWorkPermit);
        return this;
    }

    public ExcavationPermit getExcavationPermit() {
        return this.excavationPermit;
    }

    public void setExcavationPermit(ExcavationPermit excavationPermit) {
        if (this.excavationPermit != null) {
            this.excavationPermit.setWorkPermit(null);
        }
        if (excavationPermit != null) {
            excavationPermit.setWorkPermit(this);
        }
        this.excavationPermit = excavationPermit;
    }

    public WorkPermit excavationPermit(ExcavationPermit excavationPermit) {
        this.setExcavationPermit(excavationPermit);
        return this;
    }

    public LowTemperatureWorkPermit getLowTemperatureWorkPermit() {
        return this.lowTemperatureWorkPermit;
    }

    public void setLowTemperatureWorkPermit(LowTemperatureWorkPermit lowTemperatureWorkPermit) {
        if (this.lowTemperatureWorkPermit != null) {
            this.lowTemperatureWorkPermit.setWorkPermit(null);
        }
        if (lowTemperatureWorkPermit != null) {
            lowTemperatureWorkPermit.setWorkPermit(this);
        }
        this.lowTemperatureWorkPermit = lowTemperatureWorkPermit;
    }

    public WorkPermit lowTemperatureWorkPermit(LowTemperatureWorkPermit lowTemperatureWorkPermit) {
        this.setLowTemperatureWorkPermit(lowTemperatureWorkPermit);
        return this;
    }

    public RadiationWorkPermit getRadiationWorkPermit() {
        return this.radiationWorkPermit;
    }

    public void setRadiationWorkPermit(RadiationWorkPermit radiationWorkPermit) {
        if (this.radiationWorkPermit != null) {
            this.radiationWorkPermit.setWorkPermit(null);
        }
        if (radiationWorkPermit != null) {
            radiationWorkPermit.setWorkPermit(this);
        }
        this.radiationWorkPermit = radiationWorkPermit;
    }

    public WorkPermit radiationWorkPermit(RadiationWorkPermit radiationWorkPermit) {
        this.setRadiationWorkPermit(radiationWorkPermit);
        return this;
    }

    public LiftingWorkPermit getLiftingWorkPermit() {
        return this.liftingWorkPermit;
    }

    public void setLiftingWorkPermit(LiftingWorkPermit liftingWorkPermit) {
        if (this.liftingWorkPermit != null) {
            this.liftingWorkPermit.setWorkPermit(null);
        }
        if (liftingWorkPermit != null) {
            liftingWorkPermit.setWorkPermit(this);
        }
        this.liftingWorkPermit = liftingWorkPermit;
    }

    public WorkPermit liftingWorkPermit(LiftingWorkPermit liftingWorkPermit) {
        this.setLiftingWorkPermit(liftingWorkPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermit{" +
            "id=" + getId() +
            ", permitNumber='" + getPermitNumber() + "'" +
            ", title='" + getTitle() + "'" +
            ", workDescription='" + getWorkDescription() + "'" +
            ", worksite='" + getWorksite() + "'" +
            ", permitType='" + getPermitType() + "'" +
            ", status='" + getStatus() + "'" +
            ", plannedStart='" + getPlannedStart() + "'" +
            ", plannedEnd='" + getPlannedEnd() + "'" +
            ", submittedAt='" + getSubmittedAt() + "'" +
            ", approvedAt='" + getApprovedAt() + "'" +
            ", closedAt='" + getClosedAt() + "'" +
            ", emergency='" + getEmergency() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
