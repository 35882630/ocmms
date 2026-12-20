package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.DashboardCarousel} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.DashboardCarouselResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /dashboard-carousels?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DashboardCarouselCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter intervalSeconds;

    private IntegerFilter itemOrder;

    private StringFilter route;

    private StringFilter cronExpression;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public DashboardCarouselCriteria() {}

    public DashboardCarouselCriteria(DashboardCarouselCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.intervalSeconds = other.optionalIntervalSeconds().map(IntegerFilter::copy).orElse(null);
        this.itemOrder = other.optionalItemOrder().map(IntegerFilter::copy).orElse(null);
        this.route = other.optionalRoute().map(StringFilter::copy).orElse(null);
        this.cronExpression = other.optionalCronExpression().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DashboardCarouselCriteria copy() {
        return new DashboardCarouselCriteria(this);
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

    public IntegerFilter getIntervalSeconds() {
        return intervalSeconds;
    }

    public Optional<IntegerFilter> optionalIntervalSeconds() {
        return Optional.ofNullable(intervalSeconds);
    }

    public IntegerFilter intervalSeconds() {
        if (intervalSeconds == null) {
            setIntervalSeconds(new IntegerFilter());
        }
        return intervalSeconds;
    }

    public void setIntervalSeconds(IntegerFilter intervalSeconds) {
        this.intervalSeconds = intervalSeconds;
    }

    public IntegerFilter getItemOrder() {
        return itemOrder;
    }

    public Optional<IntegerFilter> optionalItemOrder() {
        return Optional.ofNullable(itemOrder);
    }

    public IntegerFilter itemOrder() {
        if (itemOrder == null) {
            setItemOrder(new IntegerFilter());
        }
        return itemOrder;
    }

    public void setItemOrder(IntegerFilter itemOrder) {
        this.itemOrder = itemOrder;
    }

    public StringFilter getRoute() {
        return route;
    }

    public Optional<StringFilter> optionalRoute() {
        return Optional.ofNullable(route);
    }

    public StringFilter route() {
        if (route == null) {
            setRoute(new StringFilter());
        }
        return route;
    }

    public void setRoute(StringFilter route) {
        this.route = route;
    }

    public StringFilter getCronExpression() {
        return cronExpression;
    }

    public Optional<StringFilter> optionalCronExpression() {
        return Optional.ofNullable(cronExpression);
    }

    public StringFilter cronExpression() {
        if (cronExpression == null) {
            setCronExpression(new StringFilter());
        }
        return cronExpression;
    }

    public void setCronExpression(StringFilter cronExpression) {
        this.cronExpression = cronExpression;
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
        final DashboardCarouselCriteria that = (DashboardCarouselCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(intervalSeconds, that.intervalSeconds) &&
            Objects.equals(itemOrder, that.itemOrder) &&
            Objects.equals(route, that.route) &&
            Objects.equals(cronExpression, that.cronExpression) &&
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
            intervalSeconds,
            itemOrder,
            route,
            cronExpression,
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
        return "DashboardCarouselCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalIntervalSeconds().map(f -> "intervalSeconds=" + f + ", ").orElse("") +
            optionalItemOrder().map(f -> "itemOrder=" + f + ", ").orElse("") +
            optionalRoute().map(f -> "route=" + f + ", ").orElse("") +
            optionalCronExpression().map(f -> "cronExpression=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
