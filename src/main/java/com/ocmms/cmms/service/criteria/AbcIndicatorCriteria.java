package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.AbcIndicator} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.AbcIndicatorResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /abc-indicators?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AbcIndicatorCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter riskLevel;

    private StringFilter description;

    private StringFilter status;

    private StringFilter indicator;

    private Boolean distinct;

    public AbcIndicatorCriteria() {}

    public AbcIndicatorCriteria(AbcIndicatorCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.riskLevel = other.optionalRiskLevel().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(StringFilter::copy).orElse(null);
        this.indicator = other.optionalIndicator().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AbcIndicatorCriteria copy() {
        return new AbcIndicatorCriteria(this);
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

    public StringFilter getRiskLevel() {
        return riskLevel;
    }

    public Optional<StringFilter> optionalRiskLevel() {
        return Optional.ofNullable(riskLevel);
    }

    public StringFilter riskLevel() {
        if (riskLevel == null) {
            setRiskLevel(new StringFilter());
        }
        return riskLevel;
    }

    public void setRiskLevel(StringFilter riskLevel) {
        this.riskLevel = riskLevel;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public StringFilter getStatus() {
        return status;
    }

    public Optional<StringFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public StringFilter status() {
        if (status == null) {
            setStatus(new StringFilter());
        }
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getIndicator() {
        return indicator;
    }

    public Optional<StringFilter> optionalIndicator() {
        return Optional.ofNullable(indicator);
    }

    public StringFilter indicator() {
        if (indicator == null) {
            setIndicator(new StringFilter());
        }
        return indicator;
    }

    public void setIndicator(StringFilter indicator) {
        this.indicator = indicator;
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
        final AbcIndicatorCriteria that = (AbcIndicatorCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(riskLevel, that.riskLevel) &&
            Objects.equals(description, that.description) &&
            Objects.equals(status, that.status) &&
            Objects.equals(indicator, that.indicator) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, riskLevel, description, status, indicator, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AbcIndicatorCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRiskLevel().map(f -> "riskLevel=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalIndicator().map(f -> "indicator=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
