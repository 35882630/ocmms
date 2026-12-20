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
 * A TableColumn.
 */
@Entity
@Table(name = "table_column")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TableColumn extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "entity_route")
    private String entityRoute;

    @Column(name = "table_name")
    private String tableName;

    @Column(name = "field_name")
    private String fieldName;

    @Column(name = "display_field")
    private String displayField;

    @Column(name = "sort_field")
    private String sortField;

    @Column(name = "label_key")
    private String labelKey;

    @Column(name = "sortable")
    private Boolean sortable;

    @Column(name = "default_visible")
    private Boolean defaultVisible;

    @Column(name = "width")
    private Integer width;

    @Column(name = "display_order")
    private Integer displayOrder;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TableColumn id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntityRoute() {
        return this.entityRoute;
    }

    public TableColumn entityRoute(String entityRoute) {
        this.setEntityRoute(entityRoute);
        return this;
    }

    public void setEntityRoute(String entityRoute) {
        this.entityRoute = entityRoute;
    }

    public String getTableName() {
        return this.tableName;
    }

    public TableColumn tableName(String tableName) {
        this.setTableName(tableName);
        return this;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getFieldName() {
        return this.fieldName;
    }

    public TableColumn fieldName(String fieldName) {
        this.setFieldName(fieldName);
        return this;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getDisplayField() {
        return this.displayField;
    }

    public TableColumn displayField(String displayField) {
        this.setDisplayField(displayField);
        return this;
    }

    public void setDisplayField(String displayField) {
        this.displayField = displayField;
    }

    public String getSortField() {
        return this.sortField;
    }

    public TableColumn sortField(String sortField) {
        this.setSortField(sortField);
        return this;
    }

    public void setSortField(String sortField) {
        this.sortField = sortField;
    }

    public String getLabelKey() {
        return this.labelKey;
    }

    public TableColumn labelKey(String labelKey) {
        this.setLabelKey(labelKey);
        return this;
    }

    public void setLabelKey(String labelKey) {
        this.labelKey = labelKey;
    }

    public Boolean getSortable() {
        return this.sortable;
    }

    public TableColumn sortable(Boolean sortable) {
        this.setSortable(sortable);
        return this;
    }

    public void setSortable(Boolean sortable) {
        this.sortable = sortable;
    }

    public Boolean getDefaultVisible() {
        return this.defaultVisible;
    }

    public TableColumn defaultVisible(Boolean defaultVisible) {
        this.setDefaultVisible(defaultVisible);
        return this;
    }

    public void setDefaultVisible(Boolean defaultVisible) {
        this.defaultVisible = defaultVisible;
    }

    public Integer getWidth() {
        return this.width;
    }

    public TableColumn width(Integer width) {
        this.setWidth(width);
        return this;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getDisplayOrder() {
        return this.displayOrder;
    }

    public TableColumn displayOrder(Integer displayOrder) {
        this.setDisplayOrder(displayOrder);
        return this;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    // Inherited createdBy methods
    public TableColumn createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public TableColumn createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public TableColumn lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public TableColumn lastModifiedDate(Instant lastModifiedDate) {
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

    public TableColumn setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TableColumn)) {
            return false;
        }
        return getId() != null && getId().equals(((TableColumn) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TableColumn{" +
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
