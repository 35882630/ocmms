package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.UnitOfMeasure} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.UnitOfMeasureResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /unit-of-measures?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UnitOfMeasureCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter symbol;

    private StringFilter unit;

    private StringFilter system;

    private StringFilter type;

    private StringFilter description;

    private StringFilter measurement;

    private Boolean distinct;

    public UnitOfMeasureCriteria() {}

    public UnitOfMeasureCriteria(UnitOfMeasureCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.symbol = other.optionalSymbol().map(StringFilter::copy).orElse(null);
        this.unit = other.optionalUnit().map(StringFilter::copy).orElse(null);
        this.system = other.optionalSystem().map(StringFilter::copy).orElse(null);
        this.type = other.optionalType().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.measurement = other.optionalMeasurement().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public UnitOfMeasureCriteria copy() {
        return new UnitOfMeasureCriteria(this);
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

    public StringFilter getSymbol() {
        return symbol;
    }

    public Optional<StringFilter> optionalSymbol() {
        return Optional.ofNullable(symbol);
    }

    public StringFilter symbol() {
        if (symbol == null) {
            setSymbol(new StringFilter());
        }
        return symbol;
    }

    public void setSymbol(StringFilter symbol) {
        this.symbol = symbol;
    }

    public StringFilter getUnit() {
        return unit;
    }

    public Optional<StringFilter> optionalUnit() {
        return Optional.ofNullable(unit);
    }

    public StringFilter unit() {
        if (unit == null) {
            setUnit(new StringFilter());
        }
        return unit;
    }

    public void setUnit(StringFilter unit) {
        this.unit = unit;
    }

    public StringFilter getSystem() {
        return system;
    }

    public Optional<StringFilter> optionalSystem() {
        return Optional.ofNullable(system);
    }

    public StringFilter system() {
        if (system == null) {
            setSystem(new StringFilter());
        }
        return system;
    }

    public void setSystem(StringFilter system) {
        this.system = system;
    }

    public StringFilter getType() {
        return type;
    }

    public Optional<StringFilter> optionalType() {
        return Optional.ofNullable(type);
    }

    public StringFilter type() {
        if (type == null) {
            setType(new StringFilter());
        }
        return type;
    }

    public void setType(StringFilter type) {
        this.type = type;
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

    public StringFilter getMeasurement() {
        return measurement;
    }

    public Optional<StringFilter> optionalMeasurement() {
        return Optional.ofNullable(measurement);
    }

    public StringFilter measurement() {
        if (measurement == null) {
            setMeasurement(new StringFilter());
        }
        return measurement;
    }

    public void setMeasurement(StringFilter measurement) {
        this.measurement = measurement;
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
        final UnitOfMeasureCriteria that = (UnitOfMeasureCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(symbol, that.symbol) &&
            Objects.equals(unit, that.unit) &&
            Objects.equals(system, that.system) &&
            Objects.equals(type, that.type) &&
            Objects.equals(description, that.description) &&
            Objects.equals(measurement, that.measurement) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, symbol, unit, system, type, description, measurement, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UnitOfMeasureCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSymbol().map(f -> "symbol=" + f + ", ").orElse("") +
            optionalUnit().map(f -> "unit=" + f + ", ").orElse("") +
            optionalSystem().map(f -> "system=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalMeasurement().map(f -> "measurement=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
