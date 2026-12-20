package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A SpecialEquipment.
 */
@Entity
@Table(name = "special_equipment")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SpecialEquipment extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "build_date")
    private LocalDate buildDate;

    @Column(name = "build_unit_name")
    private String buildUnitName;

    @Column(name = "build_unit_unit_code")
    private String buildUnitUnitCode;

    @Column(name = "unit_name")
    private String unitName;

    @Column(name = "des_use_date")
    private Integer desUseDate;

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

    public SpecialEquipment id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getBuildDate() {
        return this.buildDate;
    }

    public SpecialEquipment buildDate(LocalDate buildDate) {
        this.setBuildDate(buildDate);
        return this;
    }

    public void setBuildDate(LocalDate buildDate) {
        this.buildDate = buildDate;
    }

    public String getBuildUnitName() {
        return this.buildUnitName;
    }

    public SpecialEquipment buildUnitName(String buildUnitName) {
        this.setBuildUnitName(buildUnitName);
        return this;
    }

    public void setBuildUnitName(String buildUnitName) {
        this.buildUnitName = buildUnitName;
    }

    public String getBuildUnitUnitCode() {
        return this.buildUnitUnitCode;
    }

    public SpecialEquipment buildUnitUnitCode(String buildUnitUnitCode) {
        this.setBuildUnitUnitCode(buildUnitUnitCode);
        return this;
    }

    public void setBuildUnitUnitCode(String buildUnitUnitCode) {
        this.buildUnitUnitCode = buildUnitUnitCode;
    }

    public String getUnitName() {
        return this.unitName;
    }

    public SpecialEquipment unitName(String unitName) {
        this.setUnitName(unitName);
        return this;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public Integer getDesUseDate() {
        return this.desUseDate;
    }

    public SpecialEquipment desUseDate(Integer desUseDate) {
        this.setDesUseDate(desUseDate);
        return this;
    }

    public void setDesUseDate(Integer desUseDate) {
        this.desUseDate = desUseDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public SpecialEquipment createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public SpecialEquipment createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public SpecialEquipment lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public SpecialEquipment lastModifiedDate(Instant lastModifiedDate) {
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

    public SpecialEquipment setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SpecialEquipment)) {
            return false;
        }
        return getId() != null && getId().equals(((SpecialEquipment) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SpecialEquipment{" +
            "id=" + getId() +
            ", buildDate='" + getBuildDate() + "'" +
            ", buildUnitName='" + getBuildUnitName() + "'" +
            ", buildUnitUnitCode='" + getBuildUnitUnitCode() + "'" +
            ", unitName='" + getUnitName() + "'" +
            ", desUseDate=" + getDesUseDate() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
