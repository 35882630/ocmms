package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.SpecialEquipment} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.SpecialEquipmentResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /special-equipments?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SpecialEquipmentCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter buildDate;

    private StringFilter buildUnitName;

    private StringFilter buildUnitUnitCode;

    private StringFilter unitName;

    private IntegerFilter desUseDate;

    private Boolean distinct;

    public SpecialEquipmentCriteria() {}

    public SpecialEquipmentCriteria(SpecialEquipmentCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.buildDate = other.optionalBuildDate().map(LocalDateFilter::copy).orElse(null);
        this.buildUnitName = other.optionalBuildUnitName().map(StringFilter::copy).orElse(null);
        this.buildUnitUnitCode = other.optionalBuildUnitUnitCode().map(StringFilter::copy).orElse(null);
        this.unitName = other.optionalUnitName().map(StringFilter::copy).orElse(null);
        this.desUseDate = other.optionalDesUseDate().map(IntegerFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public SpecialEquipmentCriteria copy() {
        return new SpecialEquipmentCriteria(this);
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

    public LocalDateFilter getBuildDate() {
        return buildDate;
    }

    public Optional<LocalDateFilter> optionalBuildDate() {
        return Optional.ofNullable(buildDate);
    }

    public LocalDateFilter buildDate() {
        if (buildDate == null) {
            setBuildDate(new LocalDateFilter());
        }
        return buildDate;
    }

    public void setBuildDate(LocalDateFilter buildDate) {
        this.buildDate = buildDate;
    }

    public StringFilter getBuildUnitName() {
        return buildUnitName;
    }

    public Optional<StringFilter> optionalBuildUnitName() {
        return Optional.ofNullable(buildUnitName);
    }

    public StringFilter buildUnitName() {
        if (buildUnitName == null) {
            setBuildUnitName(new StringFilter());
        }
        return buildUnitName;
    }

    public void setBuildUnitName(StringFilter buildUnitName) {
        this.buildUnitName = buildUnitName;
    }

    public StringFilter getBuildUnitUnitCode() {
        return buildUnitUnitCode;
    }

    public Optional<StringFilter> optionalBuildUnitUnitCode() {
        return Optional.ofNullable(buildUnitUnitCode);
    }

    public StringFilter buildUnitUnitCode() {
        if (buildUnitUnitCode == null) {
            setBuildUnitUnitCode(new StringFilter());
        }
        return buildUnitUnitCode;
    }

    public void setBuildUnitUnitCode(StringFilter buildUnitUnitCode) {
        this.buildUnitUnitCode = buildUnitUnitCode;
    }

    public StringFilter getUnitName() {
        return unitName;
    }

    public Optional<StringFilter> optionalUnitName() {
        return Optional.ofNullable(unitName);
    }

    public StringFilter unitName() {
        if (unitName == null) {
            setUnitName(new StringFilter());
        }
        return unitName;
    }

    public void setUnitName(StringFilter unitName) {
        this.unitName = unitName;
    }

    public IntegerFilter getDesUseDate() {
        return desUseDate;
    }

    public Optional<IntegerFilter> optionalDesUseDate() {
        return Optional.ofNullable(desUseDate);
    }

    public IntegerFilter desUseDate() {
        if (desUseDate == null) {
            setDesUseDate(new IntegerFilter());
        }
        return desUseDate;
    }

    public void setDesUseDate(IntegerFilter desUseDate) {
        this.desUseDate = desUseDate;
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
        final SpecialEquipmentCriteria that = (SpecialEquipmentCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(buildDate, that.buildDate) &&
            Objects.equals(buildUnitName, that.buildUnitName) &&
            Objects.equals(buildUnitUnitCode, that.buildUnitUnitCode) &&
            Objects.equals(unitName, that.unitName) &&
            Objects.equals(desUseDate, that.desUseDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, buildDate, buildUnitName, buildUnitUnitCode, unitName, desUseDate, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SpecialEquipmentCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalBuildDate().map(f -> "buildDate=" + f + ", ").orElse("") +
            optionalBuildUnitName().map(f -> "buildUnitName=" + f + ", ").orElse("") +
            optionalBuildUnitUnitCode().map(f -> "buildUnitUnitCode=" + f + ", ").orElse("") +
            optionalUnitName().map(f -> "unitName=" + f + ", ").orElse("") +
            optionalDesUseDate().map(f -> "desUseDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
