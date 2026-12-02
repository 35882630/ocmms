package com.ocmms.cmms.domain;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ArtemisConfiguration.
 */
@Entity
@Table(name = "artemis_configuration")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ArtemisConfiguration implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "path")
    private String path;

    @Column(name = "host")
    private String host;

    @Column(name = "app_key")
    private String appKey;

    @Column(name = "app_secret")
    private String appSecret;

    @Column(name = "page_size")
    private String pageSize;

    @Column(name = "enabled")
    private Boolean enabled;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ArtemisConfiguration id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPath() {
        return this.path;
    }

    public ArtemisConfiguration path(String path) {
        this.setPath(path);
        return this;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getHost() {
        return this.host;
    }

    public ArtemisConfiguration host(String host) {
        this.setHost(host);
        return this;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public ArtemisConfiguration appKey(String appKey) {
        this.setAppKey(appKey);
        return this;
    }

    public void setAppKey(String appKey) {
        this.appKey = appKey;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public ArtemisConfiguration appSecret(String appSecret) {
        this.setAppSecret(appSecret);
        return this;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public String getPageSize() {
        return this.pageSize;
    }

    public ArtemisConfiguration pageSize(String pageSize) {
        this.setPageSize(pageSize);
        return this;
    }

    public void setPageSize(String pageSize) {
        this.pageSize = pageSize;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public ArtemisConfiguration enabled(Boolean enabled) {
        this.setEnabled(enabled);
        return this;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtemisConfiguration)) {
            return false;
        }
        return getId() != null && getId().equals(((ArtemisConfiguration) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ArtemisConfiguration{" +
            "id=" + getId() +
            ", path='" + getPath() + "'" +
            ", host='" + getHost() + "'" +
            ", appKey='" + getAppKey() + "'" +
            ", appSecret='" + getAppSecret() + "'" +
            ", pageSize='" + getPageSize() + "'" +
            ", enabled='" + getEnabled() + "'" +
            "}";
    }
}
