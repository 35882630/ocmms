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
 * A ExcavationPermit.
 */
@Entity
@Table(name = "excavation_permit")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ExcavationPermit extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "depth_meters", precision = 21, scale = 2, nullable = false)
    private BigDecimal depthMeters;

    @NotNull
    @Column(name = "soil_type", nullable = false)
    private String soilType;

    @NotNull
    @Column(name = "underground_utilities_located", nullable = false)
    private Boolean undergroundUtilitiesLocated;

    @NotNull
    @Column(name = "shoring_required", nullable = false)
    private Boolean shoringRequired;

    @NotNull
    @Column(name = "shoring_installed", nullable = false)
    private Boolean shoringInstalled;

    @NotNull
    @Column(name = "barricades_installed", nullable = false)
    private Boolean barricadesInstalled;

    @NotNull
    @Column(name = "permit_to_dig_obtained", nullable = false)
    private Boolean permitToDigObtained;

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

    public ExcavationPermit id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getDepthMeters() {
        return this.depthMeters;
    }

    public ExcavationPermit depthMeters(BigDecimal depthMeters) {
        this.setDepthMeters(depthMeters);
        return this;
    }

    public void setDepthMeters(BigDecimal depthMeters) {
        this.depthMeters = depthMeters;
    }

    public String getSoilType() {
        return this.soilType;
    }

    public ExcavationPermit soilType(String soilType) {
        this.setSoilType(soilType);
        return this;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public Boolean getUndergroundUtilitiesLocated() {
        return this.undergroundUtilitiesLocated;
    }

    public ExcavationPermit undergroundUtilitiesLocated(Boolean undergroundUtilitiesLocated) {
        this.setUndergroundUtilitiesLocated(undergroundUtilitiesLocated);
        return this;
    }

    public void setUndergroundUtilitiesLocated(Boolean undergroundUtilitiesLocated) {
        this.undergroundUtilitiesLocated = undergroundUtilitiesLocated;
    }

    public Boolean getShoringRequired() {
        return this.shoringRequired;
    }

    public ExcavationPermit shoringRequired(Boolean shoringRequired) {
        this.setShoringRequired(shoringRequired);
        return this;
    }

    public void setShoringRequired(Boolean shoringRequired) {
        this.shoringRequired = shoringRequired;
    }

    public Boolean getShoringInstalled() {
        return this.shoringInstalled;
    }

    public ExcavationPermit shoringInstalled(Boolean shoringInstalled) {
        this.setShoringInstalled(shoringInstalled);
        return this;
    }

    public void setShoringInstalled(Boolean shoringInstalled) {
        this.shoringInstalled = shoringInstalled;
    }

    public Boolean getBarricadesInstalled() {
        return this.barricadesInstalled;
    }

    public ExcavationPermit barricadesInstalled(Boolean barricadesInstalled) {
        this.setBarricadesInstalled(barricadesInstalled);
        return this;
    }

    public void setBarricadesInstalled(Boolean barricadesInstalled) {
        this.barricadesInstalled = barricadesInstalled;
    }

    public Boolean getPermitToDigObtained() {
        return this.permitToDigObtained;
    }

    public ExcavationPermit permitToDigObtained(Boolean permitToDigObtained) {
        this.setPermitToDigObtained(permitToDigObtained);
        return this;
    }

    public void setPermitToDigObtained(Boolean permitToDigObtained) {
        this.permitToDigObtained = permitToDigObtained;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ExcavationPermit createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ExcavationPermit createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ExcavationPermit lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ExcavationPermit lastModifiedDate(Instant lastModifiedDate) {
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

    public ExcavationPermit setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public ExcavationPermit workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ExcavationPermit)) {
            return false;
        }
        return getId() != null && getId().equals(((ExcavationPermit) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ExcavationPermit{" +
            "id=" + getId() +
            ", depthMeters=" + getDepthMeters() +
            ", soilType='" + getSoilType() + "'" +
            ", undergroundUtilitiesLocated='" + getUndergroundUtilitiesLocated() + "'" +
            ", shoringRequired='" + getShoringRequired() + "'" +
            ", shoringInstalled='" + getShoringInstalled() + "'" +
            ", barricadesInstalled='" + getBarricadesInstalled() + "'" +
            ", permitToDigObtained='" + getPermitToDigObtained() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
