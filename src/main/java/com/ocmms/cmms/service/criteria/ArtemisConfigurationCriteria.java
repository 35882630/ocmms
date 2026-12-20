package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ArtemisConfiguration} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ArtemisConfigurationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /artemis-configurations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ArtemisConfigurationCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter path;

    private StringFilter host;

    private StringFilter appKey;

    private StringFilter appSecret;

    private StringFilter pageSize;

    private BooleanFilter enabled;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public ArtemisConfigurationCriteria() {}

    public ArtemisConfigurationCriteria(ArtemisConfigurationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.path = other.optionalPath().map(StringFilter::copy).orElse(null);
        this.host = other.optionalHost().map(StringFilter::copy).orElse(null);
        this.appKey = other.optionalAppKey().map(StringFilter::copy).orElse(null);
        this.appSecret = other.optionalAppSecret().map(StringFilter::copy).orElse(null);
        this.pageSize = other.optionalPageSize().map(StringFilter::copy).orElse(null);
        this.enabled = other.optionalEnabled().map(BooleanFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ArtemisConfigurationCriteria copy() {
        return new ArtemisConfigurationCriteria(this);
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

    public StringFilter getHost() {
        return host;
    }

    public Optional<StringFilter> optionalHost() {
        return Optional.ofNullable(host);
    }

    public StringFilter host() {
        if (host == null) {
            setHost(new StringFilter());
        }
        return host;
    }

    public void setHost(StringFilter host) {
        this.host = host;
    }

    public StringFilter getAppKey() {
        return appKey;
    }

    public Optional<StringFilter> optionalAppKey() {
        return Optional.ofNullable(appKey);
    }

    public StringFilter appKey() {
        if (appKey == null) {
            setAppKey(new StringFilter());
        }
        return appKey;
    }

    public void setAppKey(StringFilter appKey) {
        this.appKey = appKey;
    }

    public StringFilter getAppSecret() {
        return appSecret;
    }

    public Optional<StringFilter> optionalAppSecret() {
        return Optional.ofNullable(appSecret);
    }

    public StringFilter appSecret() {
        if (appSecret == null) {
            setAppSecret(new StringFilter());
        }
        return appSecret;
    }

    public void setAppSecret(StringFilter appSecret) {
        this.appSecret = appSecret;
    }

    public StringFilter getPageSize() {
        return pageSize;
    }

    public Optional<StringFilter> optionalPageSize() {
        return Optional.ofNullable(pageSize);
    }

    public StringFilter pageSize() {
        if (pageSize == null) {
            setPageSize(new StringFilter());
        }
        return pageSize;
    }

    public void setPageSize(StringFilter pageSize) {
        this.pageSize = pageSize;
    }

    public BooleanFilter getEnabled() {
        return enabled;
    }

    public Optional<BooleanFilter> optionalEnabled() {
        return Optional.ofNullable(enabled);
    }

    public BooleanFilter enabled() {
        if (enabled == null) {
            setEnabled(new BooleanFilter());
        }
        return enabled;
    }

    public void setEnabled(BooleanFilter enabled) {
        this.enabled = enabled;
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
        final ArtemisConfigurationCriteria that = (ArtemisConfigurationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(path, that.path) &&
            Objects.equals(host, that.host) &&
            Objects.equals(appKey, that.appKey) &&
            Objects.equals(appSecret, that.appSecret) &&
            Objects.equals(pageSize, that.pageSize) &&
            Objects.equals(enabled, that.enabled) &&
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
            path,
            host,
            appKey,
            appSecret,
            pageSize,
            enabled,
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
        return "ArtemisConfigurationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalPath().map(f -> "path=" + f + ", ").orElse("") +
            optionalHost().map(f -> "host=" + f + ", ").orElse("") +
            optionalAppKey().map(f -> "appKey=" + f + ", ").orElse("") +
            optionalAppSecret().map(f -> "appSecret=" + f + ", ").orElse("") +
            optionalPageSize().map(f -> "pageSize=" + f + ", ").orElse("") +
            optionalEnabled().map(f -> "enabled=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
