package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A OtDataSource.
 */
@Entity
@Table(name = "ot_data_source")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OtDataSource implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "connection_string")
    private String connectionString;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    private OtDevice otDevice;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OtDataSource id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public OtDataSource name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getConnectionString() {
        return this.connectionString;
    }

    public OtDataSource connectionString(String connectionString) {
        this.setConnectionString(connectionString);
        return this;
    }

    public void setConnectionString(String connectionString) {
        this.connectionString = connectionString;
    }

    public String getDescription() {
        return this.description;
    }

    public OtDataSource description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OtDevice getOtDevice() {
        return this.otDevice;
    }

    public void setOtDevice(OtDevice otDevice) {
        this.otDevice = otDevice;
    }

    public OtDataSource otDevice(OtDevice otDevice) {
        this.setOtDevice(otDevice);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OtDataSource)) {
            return false;
        }
        return getId() != null && getId().equals(((OtDataSource) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OtDataSource{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", connectionString='" + getConnectionString() + "'" +
            ", description='" + getDescription() + "'" +
            "}";
    }
}
