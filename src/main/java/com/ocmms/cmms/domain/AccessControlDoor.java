package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.DoorFunctionType;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A AccessControlDoor.
 */
@Entity
@Table(name = "access_control_door")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AccessControlDoor extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "door_index_code")
    private String doorIndexCode;

    @Column(name = "door_name")
    private String doorName;

    @Column(name = "memo")
    private String memo;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "function_type")
    private DoorFunctionType functionType;

    @Column(name = "in_and_out_type")
    private String inAndOutType;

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

    public AccessControlDoor id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDoorIndexCode() {
        return this.doorIndexCode;
    }

    public AccessControlDoor doorIndexCode(String doorIndexCode) {
        this.setDoorIndexCode(doorIndexCode);
        return this;
    }

    public void setDoorIndexCode(String doorIndexCode) {
        this.doorIndexCode = doorIndexCode;
    }

    public String getDoorName() {
        return this.doorName;
    }

    public AccessControlDoor doorName(String doorName) {
        this.setDoorName(doorName);
        return this;
    }

    public void setDoorName(String doorName) {
        this.doorName = doorName;
    }

    public String getMemo() {
        return this.memo;
    }

    public AccessControlDoor memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getDescription() {
        return this.description;
    }

    public AccessControlDoor description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DoorFunctionType getFunctionType() {
        return this.functionType;
    }

    public AccessControlDoor functionType(DoorFunctionType functionType) {
        this.setFunctionType(functionType);
        return this;
    }

    public void setFunctionType(DoorFunctionType functionType) {
        this.functionType = functionType;
    }

    public String getInAndOutType() {
        return this.inAndOutType;
    }

    public AccessControlDoor inAndOutType(String inAndOutType) {
        this.setInAndOutType(inAndOutType);
        return this;
    }

    public void setInAndOutType(String inAndOutType) {
        this.inAndOutType = inAndOutType;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AccessControlDoor createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public AccessControlDoor createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public AccessControlDoor lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public AccessControlDoor lastModifiedDate(Instant lastModifiedDate) {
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

    public AccessControlDoor setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AccessControlDoor)) {
            return false;
        }
        return getId() != null && getId().equals(((AccessControlDoor) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AccessControlDoor{" +
            "id=" + getId() +
            ", doorIndexCode='" + getDoorIndexCode() + "'" +
            ", doorName='" + getDoorName() + "'" +
            ", memo='" + getMemo() + "'" +
            ", description='" + getDescription() + "'" +
            ", functionType='" + getFunctionType() + "'" +
            ", inAndOutType='" + getInAndOutType() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
