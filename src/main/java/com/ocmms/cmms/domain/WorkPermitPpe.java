package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A WorkPermitPpe.
 */
@Entity
@Table(name = "work_permit_ppe")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkPermitPpe extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "quantity_required", nullable = false)
    private Integer quantityRequired;

    @NotNull
    @Column(name = "verified", nullable = false)
    private Boolean verified;

    @Column(name = "verification_note")
    private String verificationNote;

    @Column(name = "verified_at")
    private ZonedDateTime verifiedAt;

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

    @ManyToOne(optional = false)
    @NotNull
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
    private WorkPermit workPermit;

    @ManyToOne(optional = false)
    @NotNull
    private PpeType ppeType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember verifiedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkPermitPpe id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQuantityRequired() {
        return this.quantityRequired;
    }

    public WorkPermitPpe quantityRequired(Integer quantityRequired) {
        this.setQuantityRequired(quantityRequired);
        return this;
    }

    public void setQuantityRequired(Integer quantityRequired) {
        this.quantityRequired = quantityRequired;
    }

    public Boolean getVerified() {
        return this.verified;
    }

    public WorkPermitPpe verified(Boolean verified) {
        this.setVerified(verified);
        return this;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public String getVerificationNote() {
        return this.verificationNote;
    }

    public WorkPermitPpe verificationNote(String verificationNote) {
        this.setVerificationNote(verificationNote);
        return this;
    }

    public void setVerificationNote(String verificationNote) {
        this.verificationNote = verificationNote;
    }

    public ZonedDateTime getVerifiedAt() {
        return this.verifiedAt;
    }

    public WorkPermitPpe verifiedAt(ZonedDateTime verifiedAt) {
        this.setVerifiedAt(verifiedAt);
        return this;
    }

    public void setVerifiedAt(ZonedDateTime verifiedAt) {
        this.verifiedAt = verifiedAt;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public WorkPermitPpe createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public WorkPermitPpe createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public WorkPermitPpe lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public WorkPermitPpe lastModifiedDate(Instant lastModifiedDate) {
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

    public WorkPermitPpe setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public WorkPermit getWorkPermit() {
        return this.workPermit;
    }

    public void setWorkPermit(WorkPermit workPermit) {
        this.workPermit = workPermit;
    }

    public WorkPermitPpe workPermit(WorkPermit workPermit) {
        this.setWorkPermit(workPermit);
        return this;
    }

    public PpeType getPpeType() {
        return this.ppeType;
    }

    public void setPpeType(PpeType ppeType) {
        this.ppeType = ppeType;
    }

    public WorkPermitPpe ppeType(PpeType ppeType) {
        this.setPpeType(ppeType);
        return this;
    }

    public OrganizationMember getVerifiedBy() {
        return this.verifiedBy;
    }

    public void setVerifiedBy(OrganizationMember organizationMember) {
        this.verifiedBy = organizationMember;
    }

    public WorkPermitPpe verifiedBy(OrganizationMember organizationMember) {
        this.setVerifiedBy(organizationMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkPermitPpe)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkPermitPpe) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkPermitPpe{" +
            "id=" + getId() +
            ", quantityRequired=" + getQuantityRequired() +
            ", verified='" + getVerified() + "'" +
            ", verificationNote='" + getVerificationNote() + "'" +
            ", verifiedAt='" + getVerifiedAt() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
