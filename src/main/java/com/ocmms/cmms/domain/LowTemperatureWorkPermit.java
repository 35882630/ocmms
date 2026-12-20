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
 * A LowTemperatureWorkPermit.
 */
@Entity
@Table(name = "low_temperature_work_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LowTemperatureWorkPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "work_temperature_celsius", precision = 21, scale = 2, nullable = false)
    private BigDecimal workTemperatureCelsius;

    @NotNull
    @Column(name = "exposure_duration_minutes", nullable = false)
    private Integer exposureDurationMinutes;

    @NotNull
    @Column(name = "thermal_protection_available", nullable = false)
    private Boolean thermalProtectionAvailable;

    @NotNull
    @Column(name = "warm_up_break_plan", nullable = false)
    private String warmUpBreakPlan;

    @NotNull
    @Column(name = "emergency_warming_plan", nullable = false)
    private String emergencyWarmingPlan;

    @NotNull
    @Column(name = "buddy_system_required", nullable = false)
    private Boolean buddySystemRequired;

    @NotNull
    @Column(name = "buddy_assigned", nullable = false)
    private Boolean buddyAssigned;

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

    public LowTemperatureWorkPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getWorkTemperatureCelsius() {
        return this.workTemperatureCelsius;
    }

    public LowTemperatureWorkPermit workTemperatureCelsius(BigDecimal workTemperatureCelsius) {
        this.setWorkTemperatureCelsius(workTemperatureCelsius);
        return this;
    }

    public void setWorkTemperatureCelsius(BigDecimal workTemperatureCelsius) {
        this.workTemperatureCelsius = workTemperatureCelsius;
    }

    public Integer getExposureDurationMinutes() {
        return this.exposureDurationMinutes;
    }

    public LowTemperatureWorkPermit exposureDurationMinutes(Integer exposureDurationMinutes) {
        this.setExposureDurationMinutes(exposureDurationMinutes);
        return this;
    }

    public void setExposureDurationMinutes(Integer exposureDurationMinutes) {
        this.exposureDurationMinutes = exposureDurationMinutes;
    }

    public Boolean getThermalProtectionAvailable() {
        return this.thermalProtectionAvailable;
    }

    public LowTemperatureWorkPermit thermalProtectionAvailable(Boolean thermalProtectionAvailable) {
        this.setThermalProtectionAvailable(thermalProtectionAvailable);
        return this;
    }

    public void setThermalProtectionAvailable(Boolean thermalProtectionAvailable) {
        this.thermalProtectionAvailable = thermalProtectionAvailable;
    }

    public String getWarmUpBreakPlan() {
        return this.warmUpBreakPlan;
    }

    public LowTemperatureWorkPermit warmUpBreakPlan(String warmUpBreakPlan) {
        this.setWarmUpBreakPlan(warmUpBreakPlan);
        return this;
    }

    public void setWarmUpBreakPlan(String warmUpBreakPlan) {
        this.warmUpBreakPlan = warmUpBreakPlan;
    }

    public String getEmergencyWarmingPlan() {
        return this.emergencyWarmingPlan;
    }

    public LowTemperatureWorkPermit emergencyWarmingPlan(String emergencyWarmingPlan) {
        this.setEmergencyWarmingPlan(emergencyWarmingPlan);
        return this;
    }

    public void setEmergencyWarmingPlan(String emergencyWarmingPlan) {
        this.emergencyWarmingPlan = emergencyWarmingPlan;
    }

    public Boolean getBuddySystemRequired() {
        return this.buddySystemRequired;
    }

    public LowTemperatureWorkPermit buddySystemRequired(Boolean buddySystemRequired) {
        this.setBuddySystemRequired(buddySystemRequired);
        return this;
    }

    public void setBuddySystemRequired(Boolean buddySystemRequired) {
        this.buddySystemRequired = buddySystemRequired;
    }

    public Boolean getBuddyAssigned() {
        return this.buddyAssigned;
    }

    public LowTemperatureWorkPermit buddyAssigned(Boolean buddyAssigned) {
        this.setBuddyAssigned(buddyAssigned);
        return this;
    }

    public void setBuddyAssigned(Boolean buddyAssigned) {
        this.buddyAssigned = buddyAssigned;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public LowTemperatureWorkPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public LowTemperatureWorkPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public LowTemperatureWorkPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public LowTemperatureWorkPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public LowTemperatureWorkPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public LowTemperatureWorkPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LowTemperatureWorkPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((LowTemperatureWorkPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LowTemperatureWorkPermit{" +
            "id=" + getId() +
            ", workTemperatureCelsius=" + getWorkTemperatureCelsius() +
            ", exposureDurationMinutes=" + getExposureDurationMinutes() +
            ", thermalProtectionAvailable='" + getThermalProtectionAvailable() + "'" +
            ", warmUpBreakPlan='" + getWarmUpBreakPlan() + "'" +
            ", emergencyWarmingPlan='" + getEmergencyWarmingPlan() + "'" +
            ", buddySystemRequired='" + getBuddySystemRequired() + "'" +
            ", buddyAssigned='" + getBuddyAssigned() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
