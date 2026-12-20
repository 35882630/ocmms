package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.OtTagType;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A OtTagConfiguration.
 */
@Entity
@Table(name = "ot_tag_configuration")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OtTagConfiguration extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "tag_name")
    private String tagName;

    @Column(name = "tag_address")
    private String tagAddress;

    @Enumerated(EnumType.STRING)
    @Column(name = "tag_type")
    private OtTagType tagType;

    @Column(name = "unit")
    private String unit;

    @Column(name = "gain")
    private Integer gain;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "value_range")
    private String valueRange;

    @Column(name = "description")
    private String description;

    @Column(name = "single_value")
    private String singleValue;

    @Column(name = "capacity")
    private String capacity;

    @Column(name = "data_type")
    private String dataType;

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
    @JsonIgnoreProperties(value = { "otDevice" }, allowSetters = true)
    private OtDataSource dataSource;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OtTagConfiguration id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTagName() {
        return this.tagName;
    }

    public OtTagConfiguration tagName(String tagName) {
        this.setTagName(tagName);
        return this;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public String getTagAddress() {
        return this.tagAddress;
    }

    public OtTagConfiguration tagAddress(String tagAddress) {
        this.setTagAddress(tagAddress);
        return this;
    }

    public void setTagAddress(String tagAddress) {
        this.tagAddress = tagAddress;
    }

    public OtTagType getTagType() {
        return this.tagType;
    }

    public OtTagConfiguration tagType(OtTagType tagType) {
        this.setTagType(tagType);
        return this;
    }

    public void setTagType(OtTagType tagType) {
        this.tagType = tagType;
    }

    public String getUnit() {
        return this.unit;
    }

    public OtTagConfiguration unit(String unit) {
        this.setUnit(unit);
        return this;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getGain() {
        return this.gain;
    }

    public OtTagConfiguration gain(Integer gain) {
        this.setGain(gain);
        return this;
    }

    public void setGain(Integer gain) {
        this.gain = gain;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public OtTagConfiguration quantity(Integer quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getValueRange() {
        return this.valueRange;
    }

    public OtTagConfiguration valueRange(String valueRange) {
        this.setValueRange(valueRange);
        return this;
    }

    public void setValueRange(String valueRange) {
        this.valueRange = valueRange;
    }

    public String getDescription() {
        return this.description;
    }

    public OtTagConfiguration description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSingleValue() {
        return this.singleValue;
    }

    public OtTagConfiguration singleValue(String singleValue) {
        this.setSingleValue(singleValue);
        return this;
    }

    public void setSingleValue(String singleValue) {
        this.singleValue = singleValue;
    }

    public String getCapacity() {
        return this.capacity;
    }

    public OtTagConfiguration capacity(String capacity) {
        this.setCapacity(capacity);
        return this;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getDataType() {
        return this.dataType;
    }

    public OtTagConfiguration dataType(String dataType) {
        this.setDataType(dataType);
        return this;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public OtTagConfiguration createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public OtTagConfiguration createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public OtTagConfiguration lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public OtTagConfiguration lastModifiedDate(Instant lastModifiedDate) {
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

    public OtTagConfiguration setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public OtDataSource getDataSource() {
        return this.dataSource;
    }

    public void setDataSource(OtDataSource otDataSource) {
        this.dataSource = otDataSource;
    }

    public OtTagConfiguration dataSource(OtDataSource otDataSource) {
        this.setDataSource(otDataSource);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OtTagConfiguration)) {
            return false;
        }
        return getId() != null && getId().equals(((OtTagConfiguration) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OtTagConfiguration{" +
            "id=" + getId() +
            ", tagName='" + getTagName() + "'" +
            ", tagAddress='" + getTagAddress() + "'" +
            ", tagType='" + getTagType() + "'" +
            ", unit='" + getUnit() + "'" +
            ", gain=" + getGain() +
            ", quantity=" + getQuantity() +
            ", valueRange='" + getValueRange() + "'" +
            ", description='" + getDescription() + "'" +
            ", singleValue='" + getSingleValue() + "'" +
            ", capacity='" + getCapacity() + "'" +
            ", dataType='" + getDataType() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
