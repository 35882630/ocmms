package com.ocmms.cmms.domain;

import com.ocmms.cmms.domain.enumeration.PpeCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A PpeType.
 */
@Entity
@Table(name = "ppe_type")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PpeType implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "ppe_code", nullable = false, unique = true)
    private String ppeCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private PpeCategory category;

    @Column(name = "description")
    private String description;

    @Column(name = "standard")
    private String standard;

    @NotNull
    @Column(name = "active", nullable = false)
    private Boolean active;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public PpeType id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPpeCode() {
        return this.ppeCode;
    }

    public PpeType ppeCode(String ppeCode) {
        this.setPpeCode(ppeCode);
        return this;
    }

    public void setPpeCode(String ppeCode) {
        this.ppeCode = ppeCode;
    }

    public String getName() {
        return this.name;
    }

    public PpeType name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PpeCategory getCategory() {
        return this.category;
    }

    public PpeType category(PpeCategory category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(PpeCategory category) {
        this.category = category;
    }

    public String getDescription() {
        return this.description;
    }

    public PpeType description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStandard() {
        return this.standard;
    }

    public PpeType standard(String standard) {
        this.setStandard(standard);
        return this;
    }

    public void setStandard(String standard) {
        this.standard = standard;
    }

    public Boolean getActive() {
        return this.active;
    }

    public PpeType active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PpeType)) {
            return false;
        }
        return getId() != null && getId().equals(((PpeType) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PpeType{" +
            "id=" + getId() +
            ", ppeCode='" + getPpeCode() + "'" +
            ", name='" + getName() + "'" +
            ", category='" + getCategory() + "'" +
            ", description='" + getDescription() + "'" +
            ", standard='" + getStandard() + "'" +
            ", active='" + getActive() + "'" +
            "}";
    }
}
