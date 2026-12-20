package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.TableColumn} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TableColumnDTO implements Serializable {

    private Long id;

    private String entityRoute;

    private String tableName;

    private String fieldName;

    private String displayField;

    private String sortField;

    private String labelKey;

    private Boolean sortable;

    private Boolean defaultVisible;

    private Integer width;

    private Integer displayOrder;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntityRoute() {
        return entityRoute;
    }

    public void setEntityRoute(String entityRoute) {
        this.entityRoute = entityRoute;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getDisplayField() {
        return displayField;
    }

    public void setDisplayField(String displayField) {
        this.displayField = displayField;
    }

    public String getSortField() {
        return sortField;
    }

    public void setSortField(String sortField) {
        this.sortField = sortField;
    }

    public String getLabelKey() {
        return labelKey;
    }

    public void setLabelKey(String labelKey) {
        this.labelKey = labelKey;
    }

    public Boolean getSortable() {
        return sortable;
    }

    public void setSortable(Boolean sortable) {
        this.sortable = sortable;
    }

    public Boolean getDefaultVisible() {
        return defaultVisible;
    }

    public void setDefaultVisible(Boolean defaultVisible) {
        this.defaultVisible = defaultVisible;
    }

    public Integer getWidth() {
        return width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TableColumnDTO)) {
            return false;
        }

        TableColumnDTO tableColumnDTO = (TableColumnDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tableColumnDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TableColumnDTO{" +
            "id=" + getId() +
            ", entityRoute='" + getEntityRoute() + "'" +
            ", tableName='" + getTableName() + "'" +
            ", fieldName='" + getFieldName() + "'" +
            ", displayField='" + getDisplayField() + "'" +
            ", sortField='" + getSortField() + "'" +
            ", labelKey='" + getLabelKey() + "'" +
            ", sortable='" + getSortable() + "'" +
            ", defaultVisible='" + getDefaultVisible() + "'" +
            ", width=" + getWidth() +
            ", displayOrder=" + getDisplayOrder() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
