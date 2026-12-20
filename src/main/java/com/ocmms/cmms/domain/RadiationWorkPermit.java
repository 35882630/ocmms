package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.RadiationType;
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
 * A RadiationWorkPermit.
 */
@Entity
@Table(name = "radiation_work_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RadiationWorkPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "radiation_source", nullable = false)
    private String radiationSource;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "radiation_type", nullable = false)
    private RadiationType radiationType;

    @NotNull
    @Column(name = "dose_rate_microsievert_per_hour", precision = 21, scale = 2, nullable = false)
    private BigDecimal doseRateMicrosievertPerHour;

    @NotNull
    @Column(name = "dosimeter_required", nullable = false)
    private Boolean dosimeterRequired;

    @NotNull
    @Column(name = "dosimeter_available", nullable = false)
    private Boolean dosimeterAvailable;

    @NotNull
    @Column(name = "radiation_survey_completed", nullable = false)
    private Boolean radiationSurveyCompleted;

    @NotNull
    @Column(name = "controlled_area_established", nullable = false)
    private Boolean controlledAreaEstablished;

    @NotNull
    @Column(name = "radiation_safety_officer", nullable = false)
    private String radiationSafetyOfficer;

    @NotNull
    @Column(name = "emergency_plan", nullable = false)
    private String emergencyPlan;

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

    public RadiationWorkPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRadiationSource() {
        return this.radiationSource;
    }

    public RadiationWorkPermit radiationSource(String radiationSource) {
        this.setRadiationSource(radiationSource);
        return this;
    }

    public void setRadiationSource(String radiationSource) {
        this.radiationSource = radiationSource;
    }

    public RadiationType getRadiationType() {
        return this.radiationType;
    }

    public RadiationWorkPermit radiationType(RadiationType radiationType) {
        this.setRadiationType(radiationType);
        return this;
    }

    public void setRadiationType(RadiationType radiationType) {
        this.radiationType = radiationType;
    }

    public BigDecimal getDoseRateMicrosievertPerHour() {
        return this.doseRateMicrosievertPerHour;
    }

    public RadiationWorkPermit doseRateMicrosievertPerHour(BigDecimal doseRateMicrosievertPerHour) {
        this.setDoseRateMicrosievertPerHour(doseRateMicrosievertPerHour);
        return this;
    }

    public void setDoseRateMicrosievertPerHour(BigDecimal doseRateMicrosievertPerHour) {
        this.doseRateMicrosievertPerHour = doseRateMicrosievertPerHour;
    }

    public Boolean getDosimeterRequired() {
        return this.dosimeterRequired;
    }

    public RadiationWorkPermit dosimeterRequired(Boolean dosimeterRequired) {
        this.setDosimeterRequired(dosimeterRequired);
        return this;
    }

    public void setDosimeterRequired(Boolean dosimeterRequired) {
        this.dosimeterRequired = dosimeterRequired;
    }

    public Boolean getDosimeterAvailable() {
        return this.dosimeterAvailable;
    }

    public RadiationWorkPermit dosimeterAvailable(Boolean dosimeterAvailable) {
        this.setDosimeterAvailable(dosimeterAvailable);
        return this;
    }

    public void setDosimeterAvailable(Boolean dosimeterAvailable) {
        this.dosimeterAvailable = dosimeterAvailable;
    }

    public Boolean getRadiationSurveyCompleted() {
        return this.radiationSurveyCompleted;
    }

    public RadiationWorkPermit radiationSurveyCompleted(Boolean radiationSurveyCompleted) {
        this.setRadiationSurveyCompleted(radiationSurveyCompleted);
        return this;
    }

    public void setRadiationSurveyCompleted(Boolean radiationSurveyCompleted) {
        this.radiationSurveyCompleted = radiationSurveyCompleted;
    }

    public Boolean getControlledAreaEstablished() {
        return this.controlledAreaEstablished;
    }

    public RadiationWorkPermit controlledAreaEstablished(Boolean controlledAreaEstablished) {
        this.setControlledAreaEstablished(controlledAreaEstablished);
        return this;
    }

    public void setControlledAreaEstablished(Boolean controlledAreaEstablished) {
        this.controlledAreaEstablished = controlledAreaEstablished;
    }

    public String getRadiationSafetyOfficer() {
        return this.radiationSafetyOfficer;
    }

    public RadiationWorkPermit radiationSafetyOfficer(String radiationSafetyOfficer) {
        this.setRadiationSafetyOfficer(radiationSafetyOfficer);
        return this;
    }

    public void setRadiationSafetyOfficer(String radiationSafetyOfficer) {
        this.radiationSafetyOfficer = radiationSafetyOfficer;
    }

    public String getEmergencyPlan() {
        return this.emergencyPlan;
    }

    public RadiationWorkPermit emergencyPlan(String emergencyPlan) {
        this.setEmergencyPlan(emergencyPlan);
        return this;
    }

    public void setEmergencyPlan(String emergencyPlan) {
        this.emergencyPlan = emergencyPlan;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public RadiationWorkPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public RadiationWorkPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public RadiationWorkPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public RadiationWorkPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public RadiationWorkPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public RadiationWorkPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RadiationWorkPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((RadiationWorkPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RadiationWorkPermit{" +
            "id=" + getId() +
            ", radiationSource='" + getRadiationSource() + "'" +
            ", radiationType='" + getRadiationType() + "'" +
            ", doseRateMicrosievertPerHour=" + getDoseRateMicrosievertPerHour() +
            ", dosimeterRequired='" + getDosimeterRequired() + "'" +
            ", dosimeterAvailable='" + getDosimeterAvailable() + "'" +
            ", radiationSurveyCompleted='" + getRadiationSurveyCompleted() + "'" +
            ", controlledAreaEstablished='" + getControlledAreaEstablished() + "'" +
            ", radiationSafetyOfficer='" + getRadiationSafetyOfficer() + "'" +
            ", emergencyPlan='" + getEmergencyPlan() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
