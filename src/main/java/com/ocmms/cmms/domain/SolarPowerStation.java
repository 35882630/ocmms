package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.SolarStationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SolarPowerStation.
 */
@Entity
@Table(name = "solar_power_station")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SolarPowerStation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "station_code", nullable = false, unique = true)
    private String stationCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "location")
    private String location;

    @Column(name = "latitude", precision = 21, scale = 2)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 21, scale = 2)
    private BigDecimal longitude;

    @NotNull
    @Column(name = "rated_ac_capacity_kw", precision = 21, scale = 2, nullable = false)
    private BigDecimal ratedAcCapacityKw;

    @NotNull
    @Column(name = "installed_dc_capacity_kw", precision = 21, scale = 2, nullable = false)
    private BigDecimal installedDcCapacityKw;

    @Column(name = "commissioned_at")
    private LocalDate commissionedAt;

    @Column(name = "timezone")
    private String timezone;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SolarStationStatus status;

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

    public SolarPowerStation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStationCode() {
        return this.stationCode;
    }

    public SolarPowerStation stationCode(String stationCode) {
        this.setStationCode(stationCode);
        return this;
    }

    public void setStationCode(String stationCode) {
        this.stationCode = stationCode;
    }

    public String getName() {
        return this.name;
    }

    public SolarPowerStation name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return this.location;
    }

    public SolarPowerStation location(String location) {
        this.setLocation(location);
        return this;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getLatitude() {
        return this.latitude;
    }

    public SolarPowerStation latitude(BigDecimal latitude) {
        this.setLatitude(latitude);
        return this;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return this.longitude;
    }

    public SolarPowerStation longitude(BigDecimal longitude) {
        this.setLongitude(longitude);
        return this;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getRatedAcCapacityKw() {
        return this.ratedAcCapacityKw;
    }

    public SolarPowerStation ratedAcCapacityKw(BigDecimal ratedAcCapacityKw) {
        this.setRatedAcCapacityKw(ratedAcCapacityKw);
        return this;
    }

    public void setRatedAcCapacityKw(BigDecimal ratedAcCapacityKw) {
        this.ratedAcCapacityKw = ratedAcCapacityKw;
    }

    public BigDecimal getInstalledDcCapacityKw() {
        return this.installedDcCapacityKw;
    }

    public SolarPowerStation installedDcCapacityKw(BigDecimal installedDcCapacityKw) {
        this.setInstalledDcCapacityKw(installedDcCapacityKw);
        return this;
    }

    public void setInstalledDcCapacityKw(BigDecimal installedDcCapacityKw) {
        this.installedDcCapacityKw = installedDcCapacityKw;
    }

    public LocalDate getCommissionedAt() {
        return this.commissionedAt;
    }

    public SolarPowerStation commissionedAt(LocalDate commissionedAt) {
        this.setCommissionedAt(commissionedAt);
        return this;
    }

    public void setCommissionedAt(LocalDate commissionedAt) {
        this.commissionedAt = commissionedAt;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public SolarPowerStation timezone(String timezone) {
        this.setTimezone(timezone);
        return this;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public SolarStationStatus getStatus() {
        return this.status;
    }

    public SolarPowerStation status(SolarStationStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(SolarStationStatus status) {
        this.status = status;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SolarPowerStation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SolarPowerStation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SolarPowerStation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SolarPowerStation lastModifiedDate(Instant lastModifiedDate) {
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

    public SolarPowerStation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SolarPowerStation)) {
            return false;
        }
        return getId() != null && getId().equals(((SolarPowerStation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SolarPowerStation{" +
            "id=" + getId() +
            ", stationCode='" + getStationCode() + "'" +
            ", name='" + getName() + "'" +
            ", location='" + getLocation() + "'" +
            ", latitude=" + getLatitude() +
            ", longitude=" + getLongitude() +
            ", ratedAcCapacityKw=" + getRatedAcCapacityKw() +
            ", installedDcCapacityKw=" + getInstalledDcCapacityKw() +
            ", commissionedAt='" + getCommissionedAt() + "'" +
            ", timezone='" + getTimezone() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
