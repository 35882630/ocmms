package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MenuItem.
 */
@Entity
@Table(name = "menu_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MenuItem extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "path")
    private String path;

    @Column(name = "label_key")
    private String labelKey;

    @Column(name = "authorities")
    private String authorities;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "new_window")
    private Boolean newWindow;

    @Column(name = "active")
    private Boolean active;

    @Column(name = "code")
    private String code;

    // Inherited createdBy definition
    // Inherited createdDate definition
    // Inherited lastModifiedBy definition
    // Inherited lastModifiedDate definition
    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "menuItem", "menuItemses" }, allowSetters = true)
    private MenuItem menuItem;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "menuItem")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "menuItem", "menuItemses" }, allowSetters = true)
    private Set<MenuItem> menuItemses = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MenuItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPath() {
        return this.path;
    }

    public MenuItem path(String path) {
        this.setPath(path);
        return this;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getLabelKey() {
        return this.labelKey;
    }

    public MenuItem labelKey(String labelKey) {
        this.setLabelKey(labelKey);
        return this;
    }

    public void setLabelKey(String labelKey) {
        this.labelKey = labelKey;
    }

    public String getAuthorities() {
        return this.authorities;
    }

    public MenuItem authorities(String authorities) {
        this.setAuthorities(authorities);
        return this;
    }

    public void setAuthorities(String authorities) {
        this.authorities = authorities;
    }

    public Integer getDisplayOrder() {
        return this.displayOrder;
    }

    public MenuItem displayOrder(Integer displayOrder) {
        this.setDisplayOrder(displayOrder);
        return this;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public Boolean getNewWindow() {
        return this.newWindow;
    }

    public MenuItem newWindow(Boolean newWindow) {
        this.setNewWindow(newWindow);
        return this;
    }

    public void setNewWindow(Boolean newWindow) {
        this.newWindow = newWindow;
    }

    public Boolean getActive() {
        return this.active;
    }

    public MenuItem active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getCode() {
        return this.code;
    }

    public MenuItem code(String code) {
        this.setCode(code);
        return this;
    }

    public void setCode(String code) {
        this.code = code;
    }

    // Inherited createdBy methods
    public MenuItem createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    // Inherited createdDate methods
    public MenuItem createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    // Inherited lastModifiedBy methods
    public MenuItem lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    // Inherited lastModifiedDate methods
    public MenuItem lastModifiedDate(Instant lastModifiedDate) {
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

    public MenuItem setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MenuItem getMenuItem() {
        return this.menuItem;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public MenuItem menuItem(MenuItem menuItem) {
        this.setMenuItem(menuItem);
        return this;
    }

    public Set<MenuItem> getMenuItemses() {
        return this.menuItemses;
    }

    public void setMenuItemses(Set<MenuItem> menuItems) {
        if (this.menuItemses != null) {
            this.menuItemses.forEach(i -> i.setMenuItem(null));
        }
        if (menuItems != null) {
            menuItems.forEach(i -> i.setMenuItem(this));
        }
        this.menuItemses = menuItems;
    }

    public MenuItem menuItemses(Set<MenuItem> menuItems) {
        this.setMenuItemses(menuItems);
        return this;
    }

    public MenuItem addMenuItems(MenuItem menuItem) {
        this.menuItemses.add(menuItem);
        menuItem.setMenuItem(this);
        return this;
    }

    public MenuItem removeMenuItems(MenuItem menuItem) {
        this.menuItemses.remove(menuItem);
        menuItem.setMenuItem(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MenuItem)) {
            return false;
        }
        return getId() != null && getId().equals(((MenuItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MenuItem{" +
            "id=" + getId() +
            ", path='" + getPath() + "'" +
            ", labelKey='" + getLabelKey() + "'" +
            ", authorities='" + getAuthorities() + "'" +
            ", displayOrder=" + getDisplayOrder() +
            ", newWindow='" + getNewWindow() + "'" +
            ", active='" + getActive() + "'" +
            ", code='" + getCode() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
