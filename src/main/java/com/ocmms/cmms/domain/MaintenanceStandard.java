package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceStrategy;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MaintenanceStandard.
 */
@Entity
@Table(name = "maintenance_standard")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceStandard extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "standard_code", nullable = false, unique = true)
    private String standardCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "version", nullable = false)
    private Integer version;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "strategy", nullable = false)
    private MaintenanceStrategy strategy;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MaintenanceStandardStatus status;

    @Lob
    @Column(name = "description")
    private String description;

    @Column(name = "interval_value")
    private Integer intervalValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "interval_unit")
    private MaintenanceIntervalUnit intervalUnit;

    @Lob
    @Column(name = "recommended_action")
    private String recommendedAction;

    @Column(name = "valid_from")
    private LocalDate validFrom;

    @Column(name = "valid_to")
    private LocalDate validTo;

    @Column(name = "approved_at")
    private ZonedDateTime approvedAt;

    @Lob
    @Column(name = "notes")
    private String notes;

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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaintenanceStandard id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStandardCode() {
        return this.standardCode;
    }

    public MaintenanceStandard standardCode(String standardCode) {
        this.setStandardCode(standardCode);
        return this;
    }

    public void setStandardCode(String standardCode) {
        this.standardCode = standardCode;
    }

    public String getName() {
        return this.name;
    }

    public MaintenanceStandard name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getVersion() {
        return this.version;
    }

    public MaintenanceStandard version(Integer version) {
        this.setVersion(version);
        return this;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public MaintenanceStrategy getStrategy() {
        return this.strategy;
    }

    public MaintenanceStandard strategy(MaintenanceStrategy strategy) {
        this.setStrategy(strategy);
        return this;
    }

    public void setStrategy(MaintenanceStrategy strategy) {
        this.strategy = strategy;
    }

    public MaintenanceStandardStatus getStatus() {
        return this.status;
    }

    public MaintenanceStandard status(MaintenanceStandardStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(MaintenanceStandardStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return this.description;
    }

    public MaintenanceStandard description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getIntervalValue() {
        return this.intervalValue;
    }

    public MaintenanceStandard intervalValue(Integer intervalValue) {
        this.setIntervalValue(intervalValue);
        return this;
    }

    public void setIntervalValue(Integer intervalValue) {
        this.intervalValue = intervalValue;
    }

    public MaintenanceIntervalUnit getIntervalUnit() {
        return this.intervalUnit;
    }

    public MaintenanceStandard intervalUnit(MaintenanceIntervalUnit intervalUnit) {
        this.setIntervalUnit(intervalUnit);
        return this;
    }

    public void setIntervalUnit(MaintenanceIntervalUnit intervalUnit) {
        this.intervalUnit = intervalUnit;
    }

    public String getRecommendedAction() {
        return this.recommendedAction;
    }

    public MaintenanceStandard recommendedAction(String recommendedAction) {
        this.setRecommendedAction(recommendedAction);
        return this;
    }

    public void setRecommendedAction(String recommendedAction) {
        this.recommendedAction = recommendedAction;
    }

    public LocalDate getValidFrom() {
        return this.validFrom;
    }

    public MaintenanceStandard validFrom(LocalDate validFrom) {
        this.setValidFrom(validFrom);
        return this;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return this.validTo;
    }

    public MaintenanceStandard validTo(LocalDate validTo) {
        this.setValidTo(validTo);
        return this;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public ZonedDateTime getApprovedAt() {
        return this.approvedAt;
    }

    public MaintenanceStandard approvedAt(ZonedDateTime approvedAt) {
        this.setApprovedAt(approvedAt);
        return this;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getNotes() {
        return this.notes;
    }

    public MaintenanceStandard notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MaintenanceStandard createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MaintenanceStandard createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public MaintenanceStandard lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public MaintenanceStandard lastModifiedDate(Instant lastModifiedDate) {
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

    public MaintenanceStandard setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceStandard)) {
            return false;
        }
        return getId() != null && getId().equals(((MaintenanceStandard) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceStandard{" +
            "id=" + getId() +
            ", standardCode='" + getStandardCode() + "'" +
            ", name='" + getName() + "'" +
            ", version=" + getVersion() +
            ", strategy='" + getStrategy() + "'" +
            ", status='" + getStatus() + "'" +
            ", description='" + getDescription() + "'" +
            ", intervalValue=" + getIntervalValue() +
            ", intervalUnit='" + getIntervalUnit() + "'" +
            ", recommendedAction='" + getRecommendedAction() + "'" +
            ", validFrom='" + getValidFrom() + "'" +
            ", validTo='" + getValidTo() + "'" +
            ", approvedAt='" + getApprovedAt() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
