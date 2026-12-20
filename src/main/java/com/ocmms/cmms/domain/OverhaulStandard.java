package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
 * A OverhaulStandard.
 */
@Entity
@Table(name = "overhaul_standard")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OverhaulStandard extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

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
    @Column(name = "status", nullable = false)
    private MaintenanceStandardStatus status;

    @Lob
    @Column(name = "scope", nullable = false)
    private String scope;

    @Lob
    @Column(name = "acceptance_criteria", nullable = false)
    private String acceptanceCriteria;

    @Lob
    @Column(name = "safety_requirements")
    private String safetyRequirements;

    @Column(name = "estimated_duration_hours", precision = 21, scale = 2)
    private BigDecimal estimatedDurationHours;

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

    public OverhaulStandard id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStandardCode() {
        return this.standardCode;
    }

    public OverhaulStandard standardCode(String standardCode) {
        this.setStandardCode(standardCode);
        return this;
    }

    public void setStandardCode(String standardCode) {
        this.standardCode = standardCode;
    }

    public String getName() {
        return this.name;
    }

    public OverhaulStandard name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getVersion() {
        return this.version;
    }

    public OverhaulStandard version(Integer version) {
        this.setVersion(version);
        return this;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public MaintenanceStandardStatus getStatus() {
        return this.status;
    }

    public OverhaulStandard status(MaintenanceStandardStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(MaintenanceStandardStatus status) {
        this.status = status;
    }

    public String getScope() {
        return this.scope;
    }

    public OverhaulStandard scope(String scope) {
        this.setScope(scope);
        return this;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getAcceptanceCriteria() {
        return this.acceptanceCriteria;
    }

    public OverhaulStandard acceptanceCriteria(String acceptanceCriteria) {
        this.setAcceptanceCriteria(acceptanceCriteria);
        return this;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public String getSafetyRequirements() {
        return this.safetyRequirements;
    }

    public OverhaulStandard safetyRequirements(String safetyRequirements) {
        this.setSafetyRequirements(safetyRequirements);
        return this;
    }

    public void setSafetyRequirements(String safetyRequirements) {
        this.safetyRequirements = safetyRequirements;
    }

    public BigDecimal getEstimatedDurationHours() {
        return this.estimatedDurationHours;
    }

    public OverhaulStandard estimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.setEstimatedDurationHours(estimatedDurationHours);
        return this;
    }

    public void setEstimatedDurationHours(BigDecimal estimatedDurationHours) {
        this.estimatedDurationHours = estimatedDurationHours;
    }

    public LocalDate getValidFrom() {
        return this.validFrom;
    }

    public OverhaulStandard validFrom(LocalDate validFrom) {
        this.setValidFrom(validFrom);
        return this;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return this.validTo;
    }

    public OverhaulStandard validTo(LocalDate validTo) {
        this.setValidTo(validTo);
        return this;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public ZonedDateTime getApprovedAt() {
        return this.approvedAt;
    }

    public OverhaulStandard approvedAt(ZonedDateTime approvedAt) {
        this.setApprovedAt(approvedAt);
        return this;
    }

    public void setApprovedAt(ZonedDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getNotes() {
        return this.notes;
    }

    public OverhaulStandard notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public OverhaulStandard createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public OverhaulStandard createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public OverhaulStandard lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public OverhaulStandard lastModifiedDate(Instant lastModifiedDate) {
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

    public OverhaulStandard setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OverhaulStandard)) {
            return false;
        }
        return getId() != null && getId().equals(((OverhaulStandard) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OverhaulStandard{" +
            "id=" + getId() +
            ", standardCode='" + getStandardCode() + "'" +
            ", name='" + getName() + "'" +
            ", version=" + getVersion() +
            ", status='" + getStatus() + "'" +
            ", scope='" + getScope() + "'" +
            ", acceptanceCriteria='" + getAcceptanceCriteria() + "'" +
            ", safetyRequirements='" + getSafetyRequirements() + "'" +
            ", estimatedDurationHours=" + getEstimatedDurationHours() +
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
