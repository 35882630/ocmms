package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.LotoStatus;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A LotoHazardousPoint.
 */
@Entity
@Table(name = "loto_hazardous_point")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoHazardousPoint extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "location")
    private String location;

    @Column(name = "method")
    private String method;

    @Column(name = "note")
    private String note;

    @Column(name = "point_tag")
    private String pointTag;

    @Column(name = "verification")
    private String verification;

    @Column(name = "energy_dimension")
    private String energyDimension;

    @Column(name = "energy_release")
    private String energyRelease;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private LotoStatus status;

    @Column(name = "version")
    private Long version;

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

    @ManyToOne(fetch = FetchType.LAZY)
    private LotoPotentialHazardous lotoPotentialHazardous;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember developedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember reviewedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember releasedBy;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_loto_hazardous_point__loto_label_information",
        joinColumns = @JoinColumn(name = "loto_hazardous_point_id"),
        inverseJoinColumns = @JoinColumn(name = "loto_label_information_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "developedBy", "reviewedBy", "releasedBy", "lotoGeneralInformation", "lotoHazardousPoints" },
        allowSetters = true
    )
    private Set<LotoLabelInformation> lotoLabelInformations = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public LotoHazardousPoint id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLocation() {
        return this.location;
    }

    public LotoHazardousPoint location(String location) {
        this.setLocation(location);
        return this;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMethod() {
        return this.method;
    }

    public LotoHazardousPoint method(String method) {
        this.setMethod(method);
        return this;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getNote() {
        return this.note;
    }

    public LotoHazardousPoint note(String note) {
        this.setNote(note);
        return this;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getPointTag() {
        return this.pointTag;
    }

    public LotoHazardousPoint pointTag(String pointTag) {
        this.setPointTag(pointTag);
        return this;
    }

    public void setPointTag(String pointTag) {
        this.pointTag = pointTag;
    }

    public String getVerification() {
        return this.verification;
    }

    public LotoHazardousPoint verification(String verification) {
        this.setVerification(verification);
        return this;
    }

    public void setVerification(String verification) {
        this.verification = verification;
    }

    public String getEnergyDimension() {
        return this.energyDimension;
    }

    public LotoHazardousPoint energyDimension(String energyDimension) {
        this.setEnergyDimension(energyDimension);
        return this;
    }

    public void setEnergyDimension(String energyDimension) {
        this.energyDimension = energyDimension;
    }

    public String getEnergyRelease() {
        return this.energyRelease;
    }

    public LotoHazardousPoint energyRelease(String energyRelease) {
        this.setEnergyRelease(energyRelease);
        return this;
    }

    public void setEnergyRelease(String energyRelease) {
        this.energyRelease = energyRelease;
    }

    public LotoStatus getStatus() {
        return this.status;
    }

    public LotoHazardousPoint status(LotoStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(LotoStatus status) {
        this.status = status;
    }

    public Long getVersion() {
        return this.version;
    }

    public LotoHazardousPoint version(Long version) {
        this.setVersion(version);
        return this;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public LotoHazardousPoint createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public LotoHazardousPoint createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public LotoHazardousPoint lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public LotoHazardousPoint lastModifiedDate(Instant lastModifiedDate) {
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

    public LotoHazardousPoint setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public LotoPotentialHazardous getLotoPotentialHazardous() {
        return this.lotoPotentialHazardous;
    }

    public void setLotoPotentialHazardous(LotoPotentialHazardous lotoPotentialHazardous) {
        this.lotoPotentialHazardous = lotoPotentialHazardous;
    }

    public LotoHazardousPoint lotoPotentialHazardous(LotoPotentialHazardous lotoPotentialHazardous) {
        this.setLotoPotentialHazardous(lotoPotentialHazardous);
        return this;
    }

    public OrganizationMember getDevelopedBy() {
        return this.developedBy;
    }

    public void setDevelopedBy(OrganizationMember organizationMember) {
        this.developedBy = organizationMember;
    }

    public LotoHazardousPoint developedBy(OrganizationMember organizationMember) {
        this.setDevelopedBy(organizationMember);
        return this;
    }

    public OrganizationMember getReviewedBy() {
        return this.reviewedBy;
    }

    public void setReviewedBy(OrganizationMember organizationMember) {
        this.reviewedBy = organizationMember;
    }

    public LotoHazardousPoint reviewedBy(OrganizationMember organizationMember) {
        this.setReviewedBy(organizationMember);
        return this;
    }

    public OrganizationMember getReleasedBy() {
        return this.releasedBy;
    }

    public void setReleasedBy(OrganizationMember organizationMember) {
        this.releasedBy = organizationMember;
    }

    public LotoHazardousPoint releasedBy(OrganizationMember organizationMember) {
        this.setReleasedBy(organizationMember);
        return this;
    }

    public Set<LotoLabelInformation> getLotoLabelInformations() {
        return this.lotoLabelInformations;
    }

    public void setLotoLabelInformations(Set<LotoLabelInformation> lotoLabelInformations) {
        this.lotoLabelInformations = lotoLabelInformations;
    }

    public LotoHazardousPoint lotoLabelInformations(Set<LotoLabelInformation> lotoLabelInformations) {
        this.setLotoLabelInformations(lotoLabelInformations);
        return this;
    }

    public LotoHazardousPoint addLotoLabelInformation(LotoLabelInformation lotoLabelInformation) {
        this.lotoLabelInformations.add(lotoLabelInformation);
        return this;
    }

    public LotoHazardousPoint removeLotoLabelInformation(LotoLabelInformation lotoLabelInformation) {
        this.lotoLabelInformations.remove(lotoLabelInformation);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LotoHazardousPoint)) {
            return false;
        }
        return getId() != null && getId().equals(((LotoHazardousPoint) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoHazardousPoint{" +
            "id=" + getId() +
            ", location='" + getLocation() + "'" +
            ", method='" + getMethod() + "'" +
            ", note='" + getNote() + "'" +
            ", pointTag='" + getPointTag() + "'" +
            ", verification='" + getVerification() + "'" +
            ", energyDimension='" + getEnergyDimension() + "'" +
            ", energyRelease='" + getEnergyRelease() + "'" +
            ", status='" + getStatus() + "'" +
            ", version=" + getVersion() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
