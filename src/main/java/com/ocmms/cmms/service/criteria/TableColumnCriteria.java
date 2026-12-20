package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.TableColumn} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.TableColumnResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /table-columns?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TableColumnCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter entityRoute;

    private StringFilter tableName;

    private StringFilter fieldName;

    private StringFilter displayField;

    private StringFilter sortField;

    private StringFilter labelKey;

    private BooleanFilter sortable;

    private BooleanFilter defaultVisible;

    private IntegerFilter width;

    private IntegerFilter displayOrder;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public TableColumnCriteria() {}

    public TableColumnCriteria(TableColumnCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.entityRoute = other.optionalEntityRoute().map(StringFilter::copy).orElse(null);
        this.tableName = other.optionalTableName().map(StringFilter::copy).orElse(null);
        this.fieldName = other.optionalFieldName().map(StringFilter::copy).orElse(null);
        this.displayField = other.optionalDisplayField().map(StringFilter::copy).orElse(null);
        this.sortField = other.optionalSortField().map(StringFilter::copy).orElse(null);
        this.labelKey = other.optionalLabelKey().map(StringFilter::copy).orElse(null);
        this.sortable = other.optionalSortable().map(BooleanFilter::copy).orElse(null);
        this.defaultVisible = other.optionalDefaultVisible().map(BooleanFilter::copy).orElse(null);
        this.width = other.optionalWidth().map(IntegerFilter::copy).orElse(null);
        this.displayOrder = other.optionalDisplayOrder().map(IntegerFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TableColumnCriteria copy() {
        return new TableColumnCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getEntityRoute() {
        return entityRoute;
    }

    public Optional<StringFilter> optionalEntityRoute() {
        return Optional.ofNullable(entityRoute);
    }

    public StringFilter entityRoute() {
        if (entityRoute == null) {
            setEntityRoute(new StringFilter());
        }
        return entityRoute;
    }

    public void setEntityRoute(StringFilter entityRoute) {
        this.entityRoute = entityRoute;
    }

    public StringFilter getTableName() {
        return tableName;
    }

    public Optional<StringFilter> optionalTableName() {
        return Optional.ofNullable(tableName);
    }

    public StringFilter tableName() {
        if (tableName == null) {
            setTableName(new StringFilter());
        }
        return tableName;
    }

    public void setTableName(StringFilter tableName) {
        this.tableName = tableName;
    }

    public StringFilter getFieldName() {
        return fieldName;
    }

    public Optional<StringFilter> optionalFieldName() {
        return Optional.ofNullable(fieldName);
    }

    public StringFilter fieldName() {
        if (fieldName == null) {
            setFieldName(new StringFilter());
        }
        return fieldName;
    }

    public void setFieldName(StringFilter fieldName) {
        this.fieldName = fieldName;
    }

    public StringFilter getDisplayField() {
        return displayField;
    }

    public Optional<StringFilter> optionalDisplayField() {
        return Optional.ofNullable(displayField);
    }

    public StringFilter displayField() {
        if (displayField == null) {
            setDisplayField(new StringFilter());
        }
        return displayField;
    }

    public void setDisplayField(StringFilter displayField) {
        this.displayField = displayField;
    }

    public StringFilter getSortField() {
        return sortField;
    }

    public Optional<StringFilter> optionalSortField() {
        return Optional.ofNullable(sortField);
    }

    public StringFilter sortField() {
        if (sortField == null) {
            setSortField(new StringFilter());
        }
        return sortField;
    }

    public void setSortField(StringFilter sortField) {
        this.sortField = sortField;
    }

    public StringFilter getLabelKey() {
        return labelKey;
    }

    public Optional<StringFilter> optionalLabelKey() {
        return Optional.ofNullable(labelKey);
    }

    public StringFilter labelKey() {
        if (labelKey == null) {
            setLabelKey(new StringFilter());
        }
        return labelKey;
    }

    public void setLabelKey(StringFilter labelKey) {
        this.labelKey = labelKey;
    }

    public BooleanFilter getSortable() {
        return sortable;
    }

    public Optional<BooleanFilter> optionalSortable() {
        return Optional.ofNullable(sortable);
    }

    public BooleanFilter sortable() {
        if (sortable == null) {
            setSortable(new BooleanFilter());
        }
        return sortable;
    }

    public void setSortable(BooleanFilter sortable) {
        this.sortable = sortable;
    }

    public BooleanFilter getDefaultVisible() {
        return defaultVisible;
    }

    public Optional<BooleanFilter> optionalDefaultVisible() {
        return Optional.ofNullable(defaultVisible);
    }

    public BooleanFilter defaultVisible() {
        if (defaultVisible == null) {
            setDefaultVisible(new BooleanFilter());
        }
        return defaultVisible;
    }

    public void setDefaultVisible(BooleanFilter defaultVisible) {
        this.defaultVisible = defaultVisible;
    }

    public IntegerFilter getWidth() {
        return width;
    }

    public Optional<IntegerFilter> optionalWidth() {
        return Optional.ofNullable(width);
    }

    public IntegerFilter width() {
        if (width == null) {
            setWidth(new IntegerFilter());
        }
        return width;
    }

    public void setWidth(IntegerFilter width) {
        this.width = width;
    }

    public IntegerFilter getDisplayOrder() {
        return displayOrder;
    }

    public Optional<IntegerFilter> optionalDisplayOrder() {
        return Optional.ofNullable(displayOrder);
    }

    public IntegerFilter displayOrder() {
        if (displayOrder == null) {
            setDisplayOrder(new IntegerFilter());
        }
        return displayOrder;
    }

    public void setDisplayOrder(IntegerFilter displayOrder) {
        this.displayOrder = displayOrder;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final TableColumnCriteria that = (TableColumnCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(entityRoute, that.entityRoute) &&
            Objects.equals(tableName, that.tableName) &&
            Objects.equals(fieldName, that.fieldName) &&
            Objects.equals(displayField, that.displayField) &&
            Objects.equals(sortField, that.sortField) &&
            Objects.equals(labelKey, that.labelKey) &&
            Objects.equals(sortable, that.sortable) &&
            Objects.equals(defaultVisible, that.defaultVisible) &&
            Objects.equals(width, that.width) &&
            Objects.equals(displayOrder, that.displayOrder) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            entityRoute,
            tableName,
            fieldName,
            displayField,
            sortField,
            labelKey,
            sortable,
            defaultVisible,
            width,
            displayOrder,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TableColumnCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalEntityRoute().map(f -> "entityRoute=" + f + ", ").orElse("") +
            optionalTableName().map(f -> "tableName=" + f + ", ").orElse("") +
            optionalFieldName().map(f -> "fieldName=" + f + ", ").orElse("") +
            optionalDisplayField().map(f -> "displayField=" + f + ", ").orElse("") +
            optionalSortField().map(f -> "sortField=" + f + ", ").orElse("") +
            optionalLabelKey().map(f -> "labelKey=" + f + ", ").orElse("") +
            optionalSortable().map(f -> "sortable=" + f + ", ").orElse("") +
            optionalDefaultVisible().map(f -> "defaultVisible=" + f + ", ").orElse("") +
            optionalWidth().map(f -> "width=" + f + ", ").orElse("") +
            optionalDisplayOrder().map(f -> "displayOrder=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
