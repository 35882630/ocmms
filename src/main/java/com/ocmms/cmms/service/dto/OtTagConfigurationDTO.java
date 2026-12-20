package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.OtTagType;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.OtTagConfiguration} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OtTagConfigurationDTO implements Serializable {

    private Long id;

    private String tagName;

    private String tagAddress;

    private OtTagType tagType;

    private String unit;

    private Integer gain;

    private Integer quantity;

    private String valueRange;

    private String description;

    private String singleValue;

    private String capacity;

    private String dataType;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private OtDataSourceDTO dataSource;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public String getTagAddress() {
        return tagAddress;
    }

    public void setTagAddress(String tagAddress) {
        this.tagAddress = tagAddress;
    }

    public OtTagType getTagType() {
        return tagType;
    }

    public void setTagType(OtTagType tagType) {
        this.tagType = tagType;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getGain() {
        return gain;
    }

    public void setGain(Integer gain) {
        this.gain = gain;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getValueRange() {
        return valueRange;
    }

    public void setValueRange(String valueRange) {
        this.valueRange = valueRange;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSingleValue() {
        return singleValue;
    }

    public void setSingleValue(String singleValue) {
        this.singleValue = singleValue;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public OtDataSourceDTO getDataSource() {
        return dataSource;
    }

    public void setDataSource(OtDataSourceDTO dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OtTagConfigurationDTO)) {
            return false;
        }

        OtTagConfigurationDTO otTagConfigurationDTO = (OtTagConfigurationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, otTagConfigurationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OtTagConfigurationDTO{" +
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
            ", dataSource=" + getDataSource() +
            "}";
    }
}
