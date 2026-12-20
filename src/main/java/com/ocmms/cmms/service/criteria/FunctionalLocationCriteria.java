package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.FunctionalLocation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.FunctionalLocationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /functional-locations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FunctionalLocationCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BooleanFilter root;

    private StringFilter tag;

    private StringFilter description;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter abcIndicatorId;

    private LongFilter organizationId;

    private LongFilter plantSectionId;

    private LongFilter plantLocationId;

    private LongFilter ownerId;

    private LongFilter parentLocationId;

    private LongFilter workTaskId;

    private Boolean distinct;

    public FunctionalLocationCriteria() {}

    public FunctionalLocationCriteria(FunctionalLocationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.root = other.optionalRoot().map(BooleanFilter::copy).orElse(null);
        this.tag = other.optionalTag().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.abcIndicatorId = other.optionalAbcIndicatorId().map(LongFilter::copy).orElse(null);
        this.organizationId = other.optionalOrganizationId().map(LongFilter::copy).orElse(null);
        this.plantSectionId = other.optionalPlantSectionId().map(LongFilter::copy).orElse(null);
        this.plantLocationId = other.optionalPlantLocationId().map(LongFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.parentLocationId = other.optionalParentLocationId().map(LongFilter::copy).orElse(null);
        this.workTaskId = other.optionalWorkTaskId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public FunctionalLocationCriteria copy() {
        return new FunctionalLocationCriteria(this);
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

    public BooleanFilter getRoot() {
        return root;
    }

    public Optional<BooleanFilter> optionalRoot() {
        return Optional.ofNullable(root);
    }

    public BooleanFilter root() {
        if (root == null) {
            setRoot(new BooleanFilter());
        }
        return root;
    }

    public void setRoot(BooleanFilter root) {
        this.root = root;
    }

    public StringFilter getTag() {
        return tag;
    }

    public Optional<StringFilter> optionalTag() {
        return Optional.ofNullable(tag);
    }

    public StringFilter tag() {
        if (tag == null) {
            setTag(new StringFilter());
        }
        return tag;
    }

    public void setTag(StringFilter tag) {
        this.tag = tag;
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

    public StringFilter getMemo() {
        return memo;
    }

    public Optional<StringFilter> optionalMemo() {
        return Optional.ofNullable(memo);
    }

    public StringFilter memo() {
        if (memo == null) {
            setMemo(new StringFilter());
        }
        return memo;
    }

    public void setMemo(StringFilter memo) {
        this.memo = memo;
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

    public LongFilter getAbcIndicatorId() {
        return abcIndicatorId;
    }

    public Optional<LongFilter> optionalAbcIndicatorId() {
        return Optional.ofNullable(abcIndicatorId);
    }

    public LongFilter abcIndicatorId() {
        if (abcIndicatorId == null) {
            setAbcIndicatorId(new LongFilter());
        }
        return abcIndicatorId;
    }

    public void setAbcIndicatorId(LongFilter abcIndicatorId) {
        this.abcIndicatorId = abcIndicatorId;
    }

    public LongFilter getOrganizationId() {
        return organizationId;
    }

    public Optional<LongFilter> optionalOrganizationId() {
        return Optional.ofNullable(organizationId);
    }

    public LongFilter organizationId() {
        if (organizationId == null) {
            setOrganizationId(new LongFilter());
        }
        return organizationId;
    }

    public void setOrganizationId(LongFilter organizationId) {
        this.organizationId = organizationId;
    }

    public LongFilter getPlantSectionId() {
        return plantSectionId;
    }

    public Optional<LongFilter> optionalPlantSectionId() {
        return Optional.ofNullable(plantSectionId);
    }

    public LongFilter plantSectionId() {
        if (plantSectionId == null) {
            setPlantSectionId(new LongFilter());
        }
        return plantSectionId;
    }

    public void setPlantSectionId(LongFilter plantSectionId) {
        this.plantSectionId = plantSectionId;
    }

    public LongFilter getPlantLocationId() {
        return plantLocationId;
    }

    public Optional<LongFilter> optionalPlantLocationId() {
        return Optional.ofNullable(plantLocationId);
    }

    public LongFilter plantLocationId() {
        if (plantLocationId == null) {
            setPlantLocationId(new LongFilter());
        }
        return plantLocationId;
    }

    public void setPlantLocationId(LongFilter plantLocationId) {
        this.plantLocationId = plantLocationId;
    }

    public LongFilter getOwnerId() {
        return ownerId;
    }

    public Optional<LongFilter> optionalOwnerId() {
        return Optional.ofNullable(ownerId);
    }

    public LongFilter ownerId() {
        if (ownerId == null) {
            setOwnerId(new LongFilter());
        }
        return ownerId;
    }

    public void setOwnerId(LongFilter ownerId) {
        this.ownerId = ownerId;
    }

    public LongFilter getParentLocationId() {
        return parentLocationId;
    }

    public Optional<LongFilter> optionalParentLocationId() {
        return Optional.ofNullable(parentLocationId);
    }

    public LongFilter parentLocationId() {
        if (parentLocationId == null) {
            setParentLocationId(new LongFilter());
        }
        return parentLocationId;
    }

    public void setParentLocationId(LongFilter parentLocationId) {
        this.parentLocationId = parentLocationId;
    }

    public LongFilter getWorkTaskId() {
        return workTaskId;
    }

    public Optional<LongFilter> optionalWorkTaskId() {
        return Optional.ofNullable(workTaskId);
    }

    public LongFilter workTaskId() {
        if (workTaskId == null) {
            setWorkTaskId(new LongFilter());
        }
        return workTaskId;
    }

    public void setWorkTaskId(LongFilter workTaskId) {
        this.workTaskId = workTaskId;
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
        final FunctionalLocationCriteria that = (FunctionalLocationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(root, that.root) &&
            Objects.equals(tag, that.tag) &&
            Objects.equals(description, that.description) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(abcIndicatorId, that.abcIndicatorId) &&
            Objects.equals(organizationId, that.organizationId) &&
            Objects.equals(plantSectionId, that.plantSectionId) &&
            Objects.equals(plantLocationId, that.plantLocationId) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(parentLocationId, that.parentLocationId) &&
            Objects.equals(workTaskId, that.workTaskId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            root,
            tag,
            description,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            abcIndicatorId,
            organizationId,
            plantSectionId,
            plantLocationId,
            ownerId,
            parentLocationId,
            workTaskId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FunctionalLocationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRoot().map(f -> "root=" + f + ", ").orElse("") +
            optionalTag().map(f -> "tag=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalAbcIndicatorId().map(f -> "abcIndicatorId=" + f + ", ").orElse("") +
            optionalOrganizationId().map(f -> "organizationId=" + f + ", ").orElse("") +
            optionalPlantSectionId().map(f -> "plantSectionId=" + f + ", ").orElse("") +
            optionalPlantLocationId().map(f -> "plantLocationId=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalParentLocationId().map(f -> "parentLocationId=" + f + ", ").orElse("") +
            optionalWorkTaskId().map(f -> "workTaskId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
