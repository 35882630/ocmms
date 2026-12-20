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
 * A VisitorRegistration.
 */
@Entity
@Table(name = "visitor_registration")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VisitorRegistration extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "visitor_phone")
    private String visitorPhone;

    @Column(name = "visitor_name")
    private String visitorName;

    @Column(name = "purpose")
    private String purpose;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "visitorRegistrations" }, allowSetters = true)
    private AccessMember baggeNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "visitorRegistrations" }, allowSetters = true)
    private AccessMember host;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public VisitorRegistration id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVisitorPhone() {
        return this.visitorPhone;
    }

    public VisitorRegistration visitorPhone(String visitorPhone) {
        this.setVisitorPhone(visitorPhone);
        return this;
    }

    public void setVisitorPhone(String visitorPhone) {
        this.visitorPhone = visitorPhone;
    }

    public String getVisitorName() {
        return this.visitorName;
    }

    public VisitorRegistration visitorName(String visitorName) {
        this.setVisitorName(visitorName);
        return this;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getPurpose() {
        return this.purpose;
    }

    public VisitorRegistration purpose(String purpose) {
        this.setPurpose(purpose);
        return this;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    // Inherited createdBy methods
    public VisitorRegistration createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public VisitorRegistration createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public VisitorRegistration lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public VisitorRegistration lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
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

    public VisitorRegistration setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public AccessMember getBaggeNumber() {
        return this.baggeNumber;
    }

    public void setBaggeNumber(AccessMember accessMember) {
        this.baggeNumber = accessMember;
    }

    public VisitorRegistration baggeNumber(AccessMember accessMember) {
        this.setBaggeNumber(accessMember);
        return this;
    }

    public AccessMember getHost() {
        return this.host;
    }

    public void setHost(AccessMember accessMember) {
        this.host = accessMember;
    }

    public VisitorRegistration host(AccessMember accessMember) {
        this.setHost(accessMember);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VisitorRegistration)) {
            return false;
        }
        return getId() != null && getId().equals(((VisitorRegistration) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VisitorRegistration{" +
            "id=" + getId() +
            ", visitorPhone='" + getVisitorPhone() + "'" +
            ", visitorName='" + getVisitorName() + "'" +
            ", purpose='" + getPurpose() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
