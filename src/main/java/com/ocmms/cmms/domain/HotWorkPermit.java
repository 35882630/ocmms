package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A HotWorkPermit.
 */
@Entity
@Table(name = "hot_work_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HotWorkPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "activity_type", nullable = false)
    private String activityType;

    @NotNull
    @Column(name = "fire_watch_required", nullable = false)
    private Boolean fireWatchRequired;

    @Column(name = "fire_watch_name")
    private String fireWatchName;

    @NotNull
    @Column(name = "fire_extinguisher_available", nullable = false)
    private Boolean fireExtinguisherAvailable;

    @NotNull
    @Column(name = "combustible_materials_cleared", nullable = false)
    private Boolean combustibleMaterialsCleared;

    @NotNull
    @Column(name = "gas_test_required", nullable = false)
    private Boolean gasTestRequired;

    @Column(name = "gas_test_result", precision = 21, scale = 2)
    private BigDecimal gasTestResult;

    @NotNull
    @Column(name = "fire_blanket_used", nullable = false)
    private Boolean fireBlanketUsed;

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

    @JsonIgnoreProperties(
        value = {
            "requester",
            "functionalLocation",
            "equipment",
            "supportingDocumentses",
            "hotWorkPermit",
            "confinedSpacePermit",
            "workAtHeightPermit",
            "electricalWorkPermit",
            "excavationPermit",
            "lowTemperatureWorkPermit",
            "radiationWorkPermit",
            "liftingWorkPermit",
        },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private WorkPermit workPermit;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public HotWorkPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getActivityType() {
        return this.activityType;
    }

    public HotWorkPermit activityType(String activityType) {
        this.setActivityType(activityType);
        return this;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public Boolean getFireWatchRequired() {
        return this.fireWatchRequired;
    }

    public HotWorkPermit fireWatchRequired(Boolean fireWatchRequired) {
        this.setFireWatchRequired(fireWatchRequired);
        return this;
    }

    public void setFireWatchRequired(Boolean fireWatchRequired) {
        this.fireWatchRequired = fireWatchRequired;
    }

    public String getFireWatchName() {
        return this.fireWatchName;
    }

    public HotWorkPermit fireWatchName(String fireWatchName) {
        this.setFireWatchName(fireWatchName);
        return this;
    }

    public void setFireWatchName(String fireWatchName) {
        this.fireWatchName = fireWatchName;
    }

    public Boolean getFireExtinguisherAvailable() {
        return this.fireExtinguisherAvailable;
    }

    public HotWorkPermit fireExtinguisherAvailable(Boolean fireExtinguisherAvailable) {
        this.setFireExtinguisherAvailable(fireExtinguisherAvailable);
        return this;
    }

    public void setFireExtinguisherAvailable(Boolean fireExtinguisherAvailable) {
        this.fireExtinguisherAvailable = fireExtinguisherAvailable;
    }

    public Boolean getCombustibleMaterialsCleared() {
        return this.combustibleMaterialsCleared;
    }

    public HotWorkPermit combustibleMaterialsCleared(Boolean combustibleMaterialsCleared) {
        this.setCombustibleMaterialsCleared(combustibleMaterialsCleared);
        return this;
    }

    public void setCombustibleMaterialsCleared(Boolean combustibleMaterialsCleared) {
        this.combustibleMaterialsCleared = combustibleMaterialsCleared;
    }

    public Boolean getGasTestRequired() {
        return this.gasTestRequired;
    }

    public HotWorkPermit gasTestRequired(Boolean gasTestRequired) {
        this.setGasTestRequired(gasTestRequired);
        return this;
    }

    public void setGasTestRequired(Boolean gasTestRequired) {
        this.gasTestRequired = gasTestRequired;
    }

    public BigDecimal getGasTestResult() {
        return this.gasTestResult;
    }

    public HotWorkPermit gasTestResult(BigDecimal gasTestResult) {
        this.setGasTestResult(gasTestResult);
        return this;
    }

    public void setGasTestResult(BigDecimal gasTestResult) {
        this.gasTestResult = gasTestResult;
    }

    public Boolean getFireBlanketUsed() {
        return this.fireBlanketUsed;
    }

    public HotWorkPermit fireBlanketUsed(Boolean fireBlanketUsed) {
        this.setFireBlanketUsed(fireBlanketUsed);
        return this;
    }

    public void setFireBlanketUsed(Boolean fireBlanketUsed) {
        this.fireBlanketUsed = fireBlanketUsed;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public HotWorkPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public HotWorkPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public HotWorkPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public HotWorkPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public HotWorkPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public HotWorkPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HotWorkPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((HotWorkPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HotWorkPermit{" +
            "id=" + getId() +
            ", activityType='" + getActivityType() + "'" +
            ", fireWatchRequired='" + getFireWatchRequired() + "'" +
            ", fireWatchName='" + getFireWatchName() + "'" +
            ", fireExtinguisherAvailable='" + getFireExtinguisherAvailable() + "'" +
            ", combustibleMaterialsCleared='" + getCombustibleMaterialsCleared() + "'" +
            ", gasTestRequired='" + getGasTestRequired() + "'" +
            ", gasTestResult=" + getGasTestResult() +
            ", fireBlanketUsed='" + getFireBlanketUsed() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
