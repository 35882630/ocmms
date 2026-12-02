package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.PpeCategory;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.PpeType} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.PpeTypeResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /ppe-types?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PpeTypeCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PpeCategory
     */
    public static class PpeCategoryFilter extends Filter<PpeCategory> {

        public PpeCategoryFilter() {}

        public PpeCategoryFilter(PpeCategoryFilter filter) {
            super(filter);
        }

        @Override
        public PpeCategoryFilter copy() {
            return new PpeCategoryFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter ppeCode;

    private StringFilter name;

    private PpeCategoryFilter category;

    private StringFilter description;

    private StringFilter standard;

    private BooleanFilter active;

    private Boolean distinct;

    public PpeTypeCriteria() {}

    public PpeTypeCriteria(PpeTypeCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.ppeCode = other.optionalPpeCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.category = other.optionalCategory().map(PpeCategoryFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.standard = other.optionalStandard().map(StringFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PpeTypeCriteria copy() {
        return new PpeTypeCriteria(this);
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

    public StringFilter getPpeCode() {
        return ppeCode;
    }

    public Optional<StringFilter> optionalPpeCode() {
        return Optional.ofNullable(ppeCode);
    }

    public StringFilter ppeCode() {
        if (ppeCode == null) {
            setPpeCode(new StringFilter());
        }
        return ppeCode;
    }

    public void setPpeCode(StringFilter ppeCode) {
        this.ppeCode = ppeCode;
    }

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public PpeCategoryFilter getCategory() {
        return category;
    }

    public Optional<PpeCategoryFilter> optionalCategory() {
        return Optional.ofNullable(category);
    }

    public PpeCategoryFilter category() {
        if (category == null) {
            setCategory(new PpeCategoryFilter());
        }
        return category;
    }

    public void setCategory(PpeCategoryFilter category) {
        this.category = category;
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

    public StringFilter getStandard() {
        return standard;
    }

    public Optional<StringFilter> optionalStandard() {
        return Optional.ofNullable(standard);
    }

    public StringFilter standard() {
        if (standard == null) {
            setStandard(new StringFilter());
        }
        return standard;
    }

    public void setStandard(StringFilter standard) {
        this.standard = standard;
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
        final PpeTypeCriteria that = (PpeTypeCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(ppeCode, that.ppeCode) &&
            Objects.equals(name, that.name) &&
            Objects.equals(category, that.category) &&
            Objects.equals(description, that.description) &&
            Objects.equals(standard, that.standard) &&
            Objects.equals(active, that.active) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, ppeCode, name, category, description, standard, active, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PpeTypeCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalPpeCode().map(f -> "ppeCode=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalCategory().map(f -> "category=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalStandard().map(f -> "standard=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
