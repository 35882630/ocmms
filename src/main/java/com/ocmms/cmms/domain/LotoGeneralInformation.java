package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A LotoGeneralInformation.
 */
@Entity
@Table(name = "loto_general_information")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoGeneralInformation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "preparation")
    private String preparation;

    @Column(name = "restoration_energy_source")
    private String restorationEnergySource;

    @Column(name = "safety_reminder")
    private String safetyReminder;

    @Column(name = "shutdown")
    private String shutdown;

    @Column(name = "title")
    private String title;

    @Column(name = "execution")
    private String execution;

    @Column(name = "point_reminder")
    private String pointReminder;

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

    public LotoGeneralInformation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public LotoGeneralInformation logoUrl(String logoUrl) {
        this.setLogoUrl(logoUrl);
        return this;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getPreparation() {
        return this.preparation;
    }

    public LotoGeneralInformation preparation(String preparation) {
        this.setPreparation(preparation);
        return this;
    }

    public void setPreparation(String preparation) {
        this.preparation = preparation;
    }

    public String getRestorationEnergySource() {
        return this.restorationEnergySource;
    }

    public LotoGeneralInformation restorationEnergySource(String restorationEnergySource) {
        this.setRestorationEnergySource(restorationEnergySource);
        return this;
    }

    public void setRestorationEnergySource(String restorationEnergySource) {
        this.restorationEnergySource = restorationEnergySource;
    }

    public String getSafetyReminder() {
        return this.safetyReminder;
    }

    public LotoGeneralInformation safetyReminder(String safetyReminder) {
        this.setSafetyReminder(safetyReminder);
        return this;
    }

    public void setSafetyReminder(String safetyReminder) {
        this.safetyReminder = safetyReminder;
    }

    public String getShutdown() {
        return this.shutdown;
    }

    public LotoGeneralInformation shutdown(String shutdown) {
        this.setShutdown(shutdown);
        return this;
    }

    public void setShutdown(String shutdown) {
        this.shutdown = shutdown;
    }

    public String getTitle() {
        return this.title;
    }

    public LotoGeneralInformation title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getExecution() {
        return this.execution;
    }

    public LotoGeneralInformation execution(String execution) {
        this.setExecution(execution);
        return this;
    }

    public void setExecution(String execution) {
        this.execution = execution;
    }

    public String getPointReminder() {
        return this.pointReminder;
    }

    public LotoGeneralInformation pointReminder(String pointReminder) {
        this.setPointReminder(pointReminder);
        return this;
    }

    public void setPointReminder(String pointReminder) {
        this.pointReminder = pointReminder;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public LotoGeneralInformation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public LotoGeneralInformation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public LotoGeneralInformation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public LotoGeneralInformation lastModifiedDate(Instant lastModifiedDate) {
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

    public LotoGeneralInformation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LotoGeneralInformation)) {
            return false;
        }
        return getId() != null && getId().equals(((LotoGeneralInformation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoGeneralInformation{" +
            "id=" + getId() +
            ", logoUrl='" + getLogoUrl() + "'" +
            ", preparation='" + getPreparation() + "'" +
            ", restorationEnergySource='" + getRestorationEnergySource() + "'" +
            ", safetyReminder='" + getSafetyReminder() + "'" +
            ", shutdown='" + getShutdown() + "'" +
            ", title='" + getTitle() + "'" +
            ", execution='" + getExecution() + "'" +
            ", pointReminder='" + getPointReminder() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
