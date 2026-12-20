package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.MenuItem} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.MenuItemResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /menu-items?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MenuItemCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter path;

    private StringFilter labelKey;

    private StringFilter authorities;

    private IntegerFilter displayOrder;

    private BooleanFilter newWindow;

    private BooleanFilter active;

    private StringFilter code;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter menuItemId;

    private LongFilter menuItemsId;

    private Boolean distinct;

    public MenuItemCriteria() {}

    public MenuItemCriteria(MenuItemCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.path = other.optionalPath().map(StringFilter::copy).orElse(null);
        this.labelKey = other.optionalLabelKey().map(StringFilter::copy).orElse(null);
        this.authorities = other.optionalAuthorities().map(StringFilter::copy).orElse(null);
        this.displayOrder = other.optionalDisplayOrder().map(IntegerFilter::copy).orElse(null);
        this.newWindow = other.optionalNewWindow().map(BooleanFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.code = other.optionalCode().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.menuItemId = other.optionalMenuItemId().map(LongFilter::copy).orElse(null);
        this.menuItemsId = other.optionalMenuItemsId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MenuItemCriteria copy() {
        return new MenuItemCriteria(this);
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

    public StringFilter getPath() {
        return path;
    }

    public Optional<StringFilter> optionalPath() {
        return Optional.ofNullable(path);
    }

    public StringFilter path() {
        if (path == null) {
            setPath(new StringFilter());
        }
        return path;
    }

    public void setPath(StringFilter path) {
        this.path = path;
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

    public StringFilter getAuthorities() {
        return authorities;
    }

    public Optional<StringFilter> optionalAuthorities() {
        return Optional.ofNullable(authorities);
    }

    public StringFilter authorities() {
        if (authorities == null) {
            setAuthorities(new StringFilter());
        }
        return authorities;
    }

    public void setAuthorities(StringFilter authorities) {
        this.authorities = authorities;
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

    public BooleanFilter getNewWindow() {
        return newWindow;
    }

    public Optional<BooleanFilter> optionalNewWindow() {
        return Optional.ofNullable(newWindow);
    }

    public BooleanFilter newWindow() {
        if (newWindow == null) {
            setNewWindow(new BooleanFilter());
        }
        return newWindow;
    }

    public void setNewWindow(BooleanFilter newWindow) {
        this.newWindow = newWindow;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public Optional<BooleanFilter> optionalActive() {
        return Optional.ofNullable(active);
    }

    public BooleanFilter active() {
        if (active == null) {
            setActive(new BooleanFilter());
        }
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
    }

    public StringFilter getCode() {
        return code;
    }

    public Optional<StringFilter> optionalCode() {
        return Optional.ofNullable(code);
    }

    public StringFilter code() {
        if (code == null) {
            setCode(new StringFilter());
        }
        return code;
    }

    public void setCode(StringFilter code) {
        this.code = code;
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

    public LongFilter getMenuItemId() {
        return menuItemId;
    }

    public Optional<LongFilter> optionalMenuItemId() {
        return Optional.ofNullable(menuItemId);
    }

    public LongFilter menuItemId() {
        if (menuItemId == null) {
            setMenuItemId(new LongFilter());
        }
        return menuItemId;
    }

    public void setMenuItemId(LongFilter menuItemId) {
        this.menuItemId = menuItemId;
    }

    public LongFilter getMenuItemsId() {
        return menuItemsId;
    }

    public Optional<LongFilter> optionalMenuItemsId() {
        return Optional.ofNullable(menuItemsId);
    }

    public LongFilter menuItemsId() {
        if (menuItemsId == null) {
            setMenuItemsId(new LongFilter());
        }
        return menuItemsId;
    }

    public void setMenuItemsId(LongFilter menuItemsId) {
        this.menuItemsId = menuItemsId;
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
        final MenuItemCriteria that = (MenuItemCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(path, that.path) &&
            Objects.equals(labelKey, that.labelKey) &&
            Objects.equals(authorities, that.authorities) &&
            Objects.equals(displayOrder, that.displayOrder) &&
            Objects.equals(newWindow, that.newWindow) &&
            Objects.equals(active, that.active) &&
            Objects.equals(code, that.code) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(menuItemId, that.menuItemId) &&
            Objects.equals(menuItemsId, that.menuItemsId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            path,
            labelKey,
            authorities,
            displayOrder,
            newWindow,
            active,
            code,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            menuItemId,
            menuItemsId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MenuItemCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalPath().map(f -> "path=" + f + ", ").orElse("") +
            optionalLabelKey().map(f -> "labelKey=" + f + ", ").orElse("") +
            optionalAuthorities().map(f -> "authorities=" + f + ", ").orElse("") +
            optionalDisplayOrder().map(f -> "displayOrder=" + f + ", ").orElse("") +
            optionalNewWindow().map(f -> "newWindow=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalCode().map(f -> "code=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMenuItemId().map(f -> "menuItemId=" + f + ", ").orElse("") +
            optionalMenuItemsId().map(f -> "menuItemsId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
