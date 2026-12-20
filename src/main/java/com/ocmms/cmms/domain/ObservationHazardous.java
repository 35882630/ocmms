package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.IncidentCategory;
import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.domain.enumeration.IncidentType;
import com.ocmms.cmms.domain.enumeration.ObservationStatus;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ObservationHazardous.
 */
@Entity
@Table(name = "observation_hazardous")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ObservationHazardous extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "description")
    private String description;

    @Column(name = "submit_date")
    private LocalDate submitDate;

    @Column(name = "observation_date_time")
    private ZonedDateTime observationDateTime;

    @Column(name = "high_potential")
    private Boolean highPotential;

    @Column(name = "memo")
    private String memo;

    @Column(name = "reward_point", precision = 21, scale = 2)
    private BigDecimal rewardPoint;

    @Column(name = "planned_completion_time")
    private ZonedDateTime plannedCompletionTime;

    @Column(name = "over_due")
    private Boolean overDue;

    @Column(name = "actual_completion_time")
    private ZonedDateTime actualCompletionTime;

    @Column(name = "code")
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity")
    private IncidentSeverity severity;

    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private IncidentCategory category;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private IncidentType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ObservationStatus status;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember submitter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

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

    @ManyToOne(fetch = FetchType.LAZY)
    private AbcIndicator abcIndicator;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ObservationHazardous id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return this.description;
    }

    public ObservationHazardous description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getSubmitDate() {
        return this.submitDate;
    }

    public ObservationHazardous submitDate(LocalDate submitDate) {
        this.setSubmitDate(submitDate);
        return this;
    }

    public void setSubmitDate(LocalDate submitDate) {
        this.submitDate = submitDate;
    }

    public ZonedDateTime getObservationDateTime() {
        return this.observationDateTime;
    }

    public ObservationHazardous observationDateTime(ZonedDateTime observationDateTime) {
        this.setObservationDateTime(observationDateTime);
        return this;
    }

    public void setObservationDateTime(ZonedDateTime observationDateTime) {
        this.observationDateTime = observationDateTime;
    }

    public Boolean getHighPotential() {
        return this.highPotential;
    }

    public ObservationHazardous highPotential(Boolean highPotential) {
        this.setHighPotential(highPotential);
        return this;
    }

    public void setHighPotential(Boolean highPotential) {
        this.highPotential = highPotential;
    }

    public String getMemo() {
        return this.memo;
    }

    public ObservationHazardous memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public BigDecimal getRewardPoint() {
        return this.rewardPoint;
    }

    public ObservationHazardous rewardPoint(BigDecimal rewardPoint) {
        this.setRewardPoint(rewardPoint);
        return this;
    }

    public void setRewardPoint(BigDecimal rewardPoint) {
        this.rewardPoint = rewardPoint;
    }

    public ZonedDateTime getPlannedCompletionTime() {
        return this.plannedCompletionTime;
    }

    public ObservationHazardous plannedCompletionTime(ZonedDateTime plannedCompletionTime) {
        this.setPlannedCompletionTime(plannedCompletionTime);
        return this;
    }

    public void setPlannedCompletionTime(ZonedDateTime plannedCompletionTime) {
        this.plannedCompletionTime = plannedCompletionTime;
    }

    public Boolean getOverDue() {
        return this.overDue;
    }

    public ObservationHazardous overDue(Boolean overDue) {
        this.setOverDue(overDue);
        return this;
    }

    public void setOverDue(Boolean overDue) {
        this.overDue = overDue;
    }

    public ZonedDateTime getActualCompletionTime() {
        return this.actualCompletionTime;
    }

    public ObservationHazardous actualCompletionTime(ZonedDateTime actualCompletionTime) {
        this.setActualCompletionTime(actualCompletionTime);
        return this;
    }

    public void setActualCompletionTime(ZonedDateTime actualCompletionTime) {
        this.actualCompletionTime = actualCompletionTime;
    }

    public String getCode() {
        return this.code;
    }

    public ObservationHazardous code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public IncidentSeverity getSeverity() {
        return this.severity;
    }

    public ObservationHazardous severity(IncidentSeverity severity) {
        this.setSeverity(severity);
        return this;
    }

    public void setSeverity(IncidentSeverity severity) {
        this.severity = severity;
    }

    public IncidentCategory getCategory() {
        return this.category;
    }

    public ObservationHazardous category(IncidentCategory category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(IncidentCategory category) {
        this.category = category;
    }

    public IncidentType getType() {
        return this.type;
    }

    public ObservationHazardous type(IncidentType type) {
        this.setType(type);
        return this;
    }

    public void setType(IncidentType type) {
        this.type = type;
    }

    public ObservationStatus getStatus() {
        return this.status;
    }

    public ObservationHazardous status(ObservationStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(ObservationStatus status) {
        this.status = status;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ObservationHazardous createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ObservationHazardous createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ObservationHazardous lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ObservationHazardous lastModifiedDate(Instant lastModifiedDate) {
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

    public ObservationHazardous setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getSubmitter() {
        return this.submitter;
    }

    public void setSubmitter(OrganizationMember organizationMember) {
        this.submitter = organizationMember;
    }

    public ObservationHazardous submitter(OrganizationMember organizationMember) {
        this.setSubmitter(organizationMember);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public ObservationHazardous owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public FunctionalLocation getFunctionalLocation() {
        return this.functionalLocation;
    }

    public void setFunctionalLocation(FunctionalLocation functionalLocation) {
        this.functionalLocation = functionalLocation;
    }

    public ObservationHazardous functionalLocation(FunctionalLocation functionalLocation) {
        this.setFunctionalLocation(functionalLocation);
        return this;
    }

    public Equipment getEquipment() {
        return this.equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public ObservationHazardous equipment(Equipment equipment) {
        this.setEquipment(equipment);
        return this;
    }

    public AbcIndicator getAbcIndicator() {
        return this.abcIndicator;
    }

    public void setAbcIndicator(AbcIndicator abcIndicator) {
        this.abcIndicator = abcIndicator;
    }

    public ObservationHazardous abcIndicator(AbcIndicator abcIndicator) {
        this.setAbcIndicator(abcIndicator);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ObservationHazardous)) {
            return false;
        }
        return getId() != null && getId().equals(((ObservationHazardous) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ObservationHazardous{" +
            "id=" + getId() +
            ", description='" + getDescription() + "'" +
            ", submitDate='" + getSubmitDate() + "'" +
            ", observationDateTime='" + getObservationDateTime() + "'" +
            ", highPotential='" + getHighPotential() + "'" +
            ", memo='" + getMemo() + "'" +
            ", rewardPoint=" + getRewardPoint() +
            ", plannedCompletionTime='" + getPlannedCompletionTime() + "'" +
            ", overDue='" + getOverDue() + "'" +
            ", actualCompletionTime='" + getActualCompletionTime() + "'" +
            ", code='" + getCode() + "'" +
            ", severity='" + getSeverity() + "'" +
            ", category='" + getCategory() + "'" +
            ", type='" + getType() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
