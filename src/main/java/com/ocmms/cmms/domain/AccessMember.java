package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A AccessMember.
 */
@Entity
@Table(name = "access_member")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AccessMember extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "org_index_code")
    private String orgIndexCode;

    @Column(name = "org_name")
    private String orgName;

    @Column(name = "person_id")
    private String personId;

    @Column(name = "person_name")
    private String personName;

    @Column(name = "in_and_out_type")
    private String inAndOutType;

    @Column(name = "last_event_time")
    private ZonedDateTime lastEventTime;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @Column(name = "is_host")
    private Boolean isHost;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "baggeNumber")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "baggeNumber", "host" }, allowSetters = true)
    private Set<VisitorRegistration> visitorRegistrations = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AccessMember id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrgIndexCode() {
        return this.orgIndexCode;
    }

    public AccessMember orgIndexCode(String orgIndexCode) {
        this.setOrgIndexCode(orgIndexCode);
        return this;
    }

    public void setOrgIndexCode(String orgIndexCode) {
        this.orgIndexCode = orgIndexCode;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public AccessMember orgName(String orgName) {
        this.setOrgName(orgName);
        return this;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getPersonId() {
        return this.personId;
    }

    public AccessMember personId(String personId) {
        this.setPersonId(personId);
        return this;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getPersonName() {
        return this.personName;
    }

    public AccessMember personName(String personName) {
        this.setPersonName(personName);
        return this;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getInAndOutType() {
        return this.inAndOutType;
    }

    public AccessMember inAndOutType(String inAndOutType) {
        this.setInAndOutType(inAndOutType);
        return this;
    }

    public void setInAndOutType(String inAndOutType) {
        this.inAndOutType = inAndOutType;
    }

    public ZonedDateTime getLastEventTime() {
        return this.lastEventTime;
    }

    public AccessMember lastEventTime(ZonedDateTime lastEventTime) {
        this.setLastEventTime(lastEventTime);
        return this;
    }

    public void setLastEventTime(ZonedDateTime lastEventTime) {
        this.lastEventTime = lastEventTime;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AccessMember createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public AccessMember createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public AccessMember lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public AccessMember lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Boolean getIsHost() {
        return this.isHost;
    }

    public AccessMember isHost(Boolean isHost) {
        this.setIsHost(isHost);
        return this;
    }

    public void setIsHost(Boolean isHost) {
        this.isHost = isHost;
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

    public AccessMember setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Set<VisitorRegistration> getVisitorRegistrations() {
        return this.visitorRegistrations;
    }

    public void setVisitorRegistrations(Set<VisitorRegistration> visitorRegistrations) {
        if (this.visitorRegistrations != null) {
            this.visitorRegistrations.forEach(i -> i.setBaggeNumber(null));
        }
        if (visitorRegistrations != null) {
            visitorRegistrations.forEach(i -> i.setBaggeNumber(this));
        }
        this.visitorRegistrations = visitorRegistrations;
    }

    public AccessMember visitorRegistrations(Set<VisitorRegistration> visitorRegistrations) {
        this.setVisitorRegistrations(visitorRegistrations);
        return this;
    }

    public AccessMember addVisitorRegistration(VisitorRegistration visitorRegistration) {
        this.visitorRegistrations.add(visitorRegistration);
        visitorRegistration.setBaggeNumber(this);
        return this;
    }

    public AccessMember removeVisitorRegistration(VisitorRegistration visitorRegistration) {
        this.visitorRegistrations.remove(visitorRegistration);
        visitorRegistration.setBaggeNumber(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AccessMember)) {
            return false;
        }
        return getId() != null && getId().equals(((AccessMember) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccessMember{" +
            "id=" + getId() +
            ", orgIndexCode='" + getOrgIndexCode() + "'" +
            ", orgName='" + getOrgName() + "'" +
            ", personId='" + getPersonId() + "'" +
            ", personName='" + getPersonName() + "'" +
            ", inAndOutType='" + getInAndOutType() + "'" +
            ", lastEventTime='" + getLastEventTime() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", isHost='" + getIsHost() + "'" +
            "}";
    }
}
