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
 * A LiftingWorkPermit.
 */
@Entity
@Table(name = "lifting_work_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LiftingWorkPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "lifting_plan_number", nullable = false)
    private String liftingPlanNumber;

    @NotNull
    @Column(name = "load_description", nullable = false)
    private String loadDescription;

    @NotNull
    @Column(name = "load_weight_tons", precision = 21, scale = 2, nullable = false)
    private BigDecimal loadWeightTons;

    @NotNull
    @Column(name = "lifting_equipment", nullable = false)
    private String liftingEquipment;

    @NotNull
    @Column(name = "equipment_inspection_valid", nullable = false)
    private Boolean equipmentInspectionValid;

    @NotNull
    @Column(name = "operator_qualified", nullable = false)
    private Boolean operatorQualified;

    @NotNull
    @Column(name = "rigging_inspected", nullable = false)
    private Boolean riggingInspected;

    @NotNull
    @Column(name = "ground_bearing_checked", nullable = false)
    private Boolean groundBearingChecked;

    @NotNull
    @Column(name = "exclusion_zone_established", nullable = false)
    private Boolean exclusionZoneEstablished;

    @NotNull
    @Column(name = "signal_person_name", nullable = false)
    private String signalPersonName;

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

    public LiftingWorkPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLiftingPlanNumber() {
        return this.liftingPlanNumber;
    }

    public LiftingWorkPermit liftingPlanNumber(String liftingPlanNumber) {
        this.setLiftingPlanNumber(liftingPlanNumber);
        return this;
    }

    public void setLiftingPlanNumber(String liftingPlanNumber) {
        this.liftingPlanNumber = liftingPlanNumber;
    }

    public String getLoadDescription() {
        return this.loadDescription;
    }

    public LiftingWorkPermit loadDescription(String loadDescription) {
        this.setLoadDescription(loadDescription);
        return this;
    }

    public void setLoadDescription(String loadDescription) {
        this.loadDescription = loadDescription;
    }

    public BigDecimal getLoadWeightTons() {
        return this.loadWeightTons;
    }

    public LiftingWorkPermit loadWeightTons(BigDecimal loadWeightTons) {
        this.setLoadWeightTons(loadWeightTons);
        return this;
    }

    public void setLoadWeightTons(BigDecimal loadWeightTons) {
        this.loadWeightTons = loadWeightTons;
    }

    public String getLiftingEquipment() {
        return this.liftingEquipment;
    }

    public LiftingWorkPermit liftingEquipment(String liftingEquipment) {
        this.setLiftingEquipment(liftingEquipment);
        return this;
    }

    public void setLiftingEquipment(String liftingEquipment) {
        this.liftingEquipment = liftingEquipment;
    }

    public Boolean getEquipmentInspectionValid() {
        return this.equipmentInspectionValid;
    }

    public LiftingWorkPermit equipmentInspectionValid(Boolean equipmentInspectionValid) {
        this.setEquipmentInspectionValid(equipmentInspectionValid);
        return this;
    }

    public void setEquipmentInspectionValid(Boolean equipmentInspectionValid) {
        this.equipmentInspectionValid = equipmentInspectionValid;
    }

    public Boolean getOperatorQualified() {
        return this.operatorQualified;
    }

    public LiftingWorkPermit operatorQualified(Boolean operatorQualified) {
        this.setOperatorQualified(operatorQualified);
        return this;
    }

    public void setOperatorQualified(Boolean operatorQualified) {
        this.operatorQualified = operatorQualified;
    }

    public Boolean getRiggingInspected() {
        return this.riggingInspected;
    }

    public LiftingWorkPermit riggingInspected(Boolean riggingInspected) {
        this.setRiggingInspected(riggingInspected);
        return this;
    }

    public void setRiggingInspected(Boolean riggingInspected) {
        this.riggingInspected = riggingInspected;
    }

    public Boolean getGroundBearingChecked() {
        return this.groundBearingChecked;
    }

    public LiftingWorkPermit groundBearingChecked(Boolean groundBearingChecked) {
        this.setGroundBearingChecked(groundBearingChecked);
        return this;
    }

    public void setGroundBearingChecked(Boolean groundBearingChecked) {
        this.groundBearingChecked = groundBearingChecked;
    }

    public Boolean getExclusionZoneEstablished() {
        return this.exclusionZoneEstablished;
    }

    public LiftingWorkPermit exclusionZoneEstablished(Boolean exclusionZoneEstablished) {
        this.setExclusionZoneEstablished(exclusionZoneEstablished);
        return this;
    }

    public void setExclusionZoneEstablished(Boolean exclusionZoneEstablished) {
        this.exclusionZoneEstablished = exclusionZoneEstablished;
    }

    public String getSignalPersonName() {
        return this.signalPersonName;
    }

    public LiftingWorkPermit signalPersonName(String signalPersonName) {
        this.setSignalPersonName(signalPersonName);
        return this;
    }

    public void setSignalPersonName(String signalPersonName) {
        this.signalPersonName = signalPersonName;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public LiftingWorkPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public LiftingWorkPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public LiftingWorkPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public LiftingWorkPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public LiftingWorkPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public LiftingWorkPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LiftingWorkPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((LiftingWorkPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LiftingWorkPermit{" +
            "id=" + getId() +
            ", liftingPlanNumber='" + getLiftingPlanNumber() + "'" +
            ", loadDescription='" + getLoadDescription() + "'" +
            ", loadWeightTons=" + getLoadWeightTons() +
            ", liftingEquipment='" + getLiftingEquipment() + "'" +
            ", equipmentInspectionValid='" + getEquipmentInspectionValid() + "'" +
            ", operatorQualified='" + getOperatorQualified() + "'" +
            ", riggingInspected='" + getRiggingInspected() + "'" +
            ", groundBearingChecked='" + getGroundBearingChecked() + "'" +
            ", exclusionZoneEstablished='" + getExclusionZoneEstablished() + "'" +
            ", signalPersonName='" + getSignalPersonName() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
