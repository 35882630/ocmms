package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.LotoStatus;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A LotoLabelInformation.
 */
@Entity
@Table(name = "loto_label_information")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoLabelInformation extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "bar_content")
    private String barContent;

    @Column(name = "loto_tag")
    private String lotoTag;

    @Column(name = "next_review_date")
    private LocalDate nextReviewDate;

    @Column(name = "note")
    private String note;

    @Column(name = "device_description")
    private String deviceDescription;

    @Column(name = "location")
    private String location;

    @Column(name = "memo")
    private String memo;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private LotoStatus status;

    @Column(name = "developed_date")
    private ZonedDateTime developedDate;

    @Column(name = "reviewed_date")
    private ZonedDateTime reviewedDate;

    @Column(name = "process_comment")
    private String processComment;

    @Column(name = "released_date")
    private ZonedDateTime releasedDate;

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
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember developedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember reviewedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember releasedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    private LotoGeneralInformation lotoGeneralInformation;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "lotoLabelInformations")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(
        value = { "lotoPotentialHazardous", "developedBy", "reviewedBy", "releasedBy", "lotoLabelInformations" },
        allowSetters = true
    )
    private Set<LotoHazardousPoint> lotoHazardousPoints = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public LotoLabelInformation id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBarContent() {
        return this.barContent;
    }

    public LotoLabelInformation barContent(String barContent) {
        this.setBarContent(barContent);
        return this;
    }

    public void setBarContent(String barContent) {
        this.barContent = barContent;
    }

    public String getLotoTag() {
        return this.lotoTag;
    }

    public LotoLabelInformation lotoTag(String lotoTag) {
        this.setLotoTag(lotoTag);
        return this;
    }

    public void setLotoTag(String lotoTag) {
        this.lotoTag = lotoTag;
    }

    public LocalDate getNextReviewDate() {
        return this.nextReviewDate;
    }

    public LotoLabelInformation nextReviewDate(LocalDate nextReviewDate) {
        this.setNextReviewDate(nextReviewDate);
        return this;
    }

    public void setNextReviewDate(LocalDate nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public String getNote() {
        return this.note;
    }

    public LotoLabelInformation note(String note) {
        this.setNote(note);
        return this;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getDeviceDescription() {
        return this.deviceDescription;
    }

    public LotoLabelInformation deviceDescription(String deviceDescription) {
        this.setDeviceDescription(deviceDescription);
        return this;
    }

    public void setDeviceDescription(String deviceDescription) {
        this.deviceDescription = deviceDescription;
    }

    public String getLocation() {
        return this.location;
    }

    public LotoLabelInformation location(String location) {
        this.setLocation(location);
        return this;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMemo() {
        return this.memo;
    }

    public LotoLabelInformation memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public LotoStatus getStatus() {
        return this.status;
    }

    public LotoLabelInformation status(LotoStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(LotoStatus status) {
        this.status = status;
    }

    public ZonedDateTime getDevelopedDate() {
        return this.developedDate;
    }

    public LotoLabelInformation developedDate(ZonedDateTime developedDate) {
        this.setDevelopedDate(developedDate);
        return this;
    }

    public void setDevelopedDate(ZonedDateTime developedDate) {
        this.developedDate = developedDate;
    }

    public ZonedDateTime getReviewedDate() {
        return this.reviewedDate;
    }

    public LotoLabelInformation reviewedDate(ZonedDateTime reviewedDate) {
        this.setReviewedDate(reviewedDate);
        return this;
    }

    public void setReviewedDate(ZonedDateTime reviewedDate) {
        this.reviewedDate = reviewedDate;
    }

    public String getProcessComment() {
        return this.processComment;
    }

    public LotoLabelInformation processComment(String processComment) {
        this.setProcessComment(processComment);
        return this;
    }

    public void setProcessComment(String processComment) {
        this.processComment = processComment;
    }

    public ZonedDateTime getReleasedDate() {
        return this.releasedDate;
    }

    public LotoLabelInformation releasedDate(ZonedDateTime releasedDate) {
        this.setReleasedDate(releasedDate);
        return this;
    }

    public void setReleasedDate(ZonedDateTime releasedDate) {
        this.releasedDate = releasedDate;
    }

    public Long getVersion() {
        return this.version;
    }

    public LotoLabelInformation version(Long version) {
        this.setVersion(version);
        return this;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public LotoLabelInformation createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public LotoLabelInformation createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public LotoLabelInformation lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public LotoLabelInformation lastModifiedDate(Instant lastModifiedDate) {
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

    public LotoLabelInformation setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OrganizationMember getDevelopedBy() {
        return this.developedBy;
    }

    public void setDevelopedBy(OrganizationMember organizationMember) {
        this.developedBy = organizationMember;
    }

    public LotoLabelInformation developedBy(OrganizationMember organizationMember) {
        this.setDevelopedBy(organizationMember);
        return this;
    }

    public OrganizationMember getReviewedBy() {
        return this.reviewedBy;
    }

    public void setReviewedBy(OrganizationMember organizationMember) {
        this.reviewedBy = organizationMember;
    }

    public LotoLabelInformation reviewedBy(OrganizationMember organizationMember) {
        this.setReviewedBy(organizationMember);
        return this;
    }

    public OrganizationMember getReleasedBy() {
        return this.releasedBy;
    }

    public void setReleasedBy(OrganizationMember organizationMember) {
        this.releasedBy = organizationMember;
    }

    public LotoLabelInformation releasedBy(OrganizationMember organizationMember) {
        this.setReleasedBy(organizationMember);
        return this;
    }

    public LotoGeneralInformation getLotoGeneralInformation() {
        return this.lotoGeneralInformation;
    }

    public void setLotoGeneralInformation(LotoGeneralInformation lotoGeneralInformation) {
        this.lotoGeneralInformation = lotoGeneralInformation;
    }

    public LotoLabelInformation lotoGeneralInformation(LotoGeneralInformation lotoGeneralInformation) {
        this.setLotoGeneralInformation(lotoGeneralInformation);
        return this;
    }

    public Set<LotoHazardousPoint> getLotoHazardousPoints() {
        return this.lotoHazardousPoints;
    }

    public void setLotoHazardousPoints(Set<LotoHazardousPoint> lotoHazardousPoints) {
        if (this.lotoHazardousPoints != null) {
            this.lotoHazardousPoints.forEach(i -> i.removeLotoLabelInformation(this));
        }
        if (lotoHazardousPoints != null) {
            lotoHazardousPoints.forEach(i -> i.addLotoLabelInformation(this));
        }
        this.lotoHazardousPoints = lotoHazardousPoints;
    }

    public LotoLabelInformation lotoHazardousPoints(Set<LotoHazardousPoint> lotoHazardousPoints) {
        this.setLotoHazardousPoints(lotoHazardousPoints);
        return this;
    }

    public LotoLabelInformation addLotoHazardousPoint(LotoHazardousPoint lotoHazardousPoint) {
        this.lotoHazardousPoints.add(lotoHazardousPoint);
        lotoHazardousPoint.getLotoLabelInformations().add(this);
        return this;
    }

    public LotoLabelInformation removeLotoHazardousPoint(LotoHazardousPoint lotoHazardousPoint) {
        this.lotoHazardousPoints.remove(lotoHazardousPoint);
        lotoHazardousPoint.getLotoLabelInformations().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LotoLabelInformation)) {
            return false;
        }
        return getId() != null && getId().equals(((LotoLabelInformation) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoLabelInformation{" +
            "id=" + getId() +
            ", barContent='" + getBarContent() + "'" +
            ", lotoTag='" + getLotoTag() + "'" +
            ", nextReviewDate='" + getNextReviewDate() + "'" +
            ", note='" + getNote() + "'" +
            ", deviceDescription='" + getDeviceDescription() + "'" +
            ", location='" + getLocation() + "'" +
            ", memo='" + getMemo() + "'" +
            ", status='" + getStatus() + "'" +
            ", developedDate='" + getDevelopedDate() + "'" +
            ", reviewedDate='" + getReviewedDate() + "'" +
            ", processComment='" + getProcessComment() + "'" +
            ", releasedDate='" + getReleasedDate() + "'" +
            ", version=" + getVersion() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
