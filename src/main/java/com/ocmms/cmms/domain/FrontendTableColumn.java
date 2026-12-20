package com.ocmms.cmms.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "frontend_table_column", uniqueConstraints = @UniqueConstraint(columnNames = { "entity_route", "field_name" }))
public class FrontendTableColumn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entity_route", nullable = false, length = 100)
    private String entityRoute;

    @Column(name = "table_name", nullable = false, length = 100)
    private String tableName;

    @Column(name = "field_name", nullable = false, length = 100)
    private String fieldName;

    @Column(name = "display_field", nullable = false, length = 200)
    private String displayField;

    @Column(name = "sort_field", nullable = false, length = 200)
    private String sortField;

    @Column(name = "label_key", nullable = false, length = 200)
    private String labelKey;

    @Column(name = "can_sort", nullable = false)
    private boolean canSort;

    @Column(name = "sortable", nullable = false)
    private boolean sortable;

    @Column(name = "default_visible", nullable = false)
    private boolean defaultVisible;

    @Column(name = "width", nullable = false)
    private int width;

    @Column(name = "display_order", nullable = false)
    private int displayOrder;

    public Long getId() {
        return id;
    }

    public String getEntityRoute() {
        return entityRoute;
    }

    public String getTableName() {
        return tableName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getDisplayField() {
        return displayField;
    }

    public String getSortField() {
        return sortField;
    }

    public String getLabelKey() {
        return labelKey;
    }

    public boolean isCanSort() {
        return canSort;
    }

    public boolean isSortable() {
        return sortable;
    }

    public void setSortable(boolean sortable) {
        this.sortable = sortable;
    }

    public boolean isDefaultVisible() {
        return defaultVisible;
    }

    public void setDefaultVisible(boolean defaultVisible) {
        this.defaultVisible = defaultVisible;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }
}
