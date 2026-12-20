package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.LotoStatus;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.LotoLabelInformation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.LotoLabelInformationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /loto-label-informations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoLabelInformationCriteria implements Serializable, Criteria {

    /**
     * Class for filtering LotoStatus
     */
    public static class LotoStatusFilter extends Filter<LotoStatus> {

        public LotoStatusFilter() {}

        public LotoStatusFilter(LotoStatusFilter filter) {
            super(filter);
        }

        @Override
        public LotoStatusFilter copy() {
            return new LotoStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter barContent;

    private StringFilter lotoTag;

    private LocalDateFilter nextReviewDate;

    private StringFilter note;

    private StringFilter deviceDescription;

    private StringFilter location;

    private StringFilter memo;

    private LotoStatusFilter status;

    private ZonedDateTimeFilter developedDate;

    private ZonedDateTimeFilter reviewedDate;

    private StringFilter processComment;

    private ZonedDateTimeFilter releasedDate;

    private LongFilter version;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter developedById;

    private LongFilter reviewedById;

    private LongFilter releasedById;

    private LongFilter lotoGeneralInformationId;

    private LongFilter lotoHazardousPointId;

    private Boolean distinct;

    public LotoLabelInformationCriteria() {}

    public LotoLabelInformationCriteria(LotoLabelInformationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.barContent = other.optionalBarContent().map(StringFilter::copy).orElse(null);
        this.lotoTag = other.optionalLotoTag().map(StringFilter::copy).orElse(null);
        this.nextReviewDate = other.optionalNextReviewDate().map(LocalDateFilter::copy).orElse(null);
        this.note = other.optionalNote().map(StringFilter::copy).orElse(null);
        this.deviceDescription = other.optionalDeviceDescription().map(StringFilter::copy).orElse(null);
        this.location = other.optionalLocation().map(StringFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(LotoStatusFilter::copy).orElse(null);
        this.developedDate = other.optionalDevelopedDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.reviewedDate = other.optionalReviewedDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.processComment = other.optionalProcessComment().map(StringFilter::copy).orElse(null);
        this.releasedDate = other.optionalReleasedDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.version = other.optionalVersion().map(LongFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.developedById = other.optionalDevelopedById().map(LongFilter::copy).orElse(null);
        this.reviewedById = other.optionalReviewedById().map(LongFilter::copy).orElse(null);
        this.releasedById = other.optionalReleasedById().map(LongFilter::copy).orElse(null);
        this.lotoGeneralInformationId = other.optionalLotoGeneralInformationId().map(LongFilter::copy).orElse(null);
        this.lotoHazardousPointId = other.optionalLotoHazardousPointId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public LotoLabelInformationCriteria copy() {
        return new LotoLabelInformationCriteria(this);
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

    public StringFilter getBarContent() {
        return barContent;
    }

    public Optional<StringFilter> optionalBarContent() {
        return Optional.ofNullable(barContent);
    }

    public StringFilter barContent() {
        if (barContent == null) {
            setBarContent(new StringFilter());
        }
        return barContent;
    }

    public void setBarContent(StringFilter barContent) {
        this.barContent = barContent;
    }

    public StringFilter getLotoTag() {
        return lotoTag;
    }

    public Optional<StringFilter> optionalLotoTag() {
        return Optional.ofNullable(lotoTag);
    }

    public StringFilter lotoTag() {
        if (lotoTag == null) {
            setLotoTag(new StringFilter());
        }
        return lotoTag;
    }

    public void setLotoTag(StringFilter lotoTag) {
        this.lotoTag = lotoTag;
    }

    public LocalDateFilter getNextReviewDate() {
        return nextReviewDate;
    }

    public Optional<LocalDateFilter> optionalNextReviewDate() {
        return Optional.ofNullable(nextReviewDate);
    }

    public LocalDateFilter nextReviewDate() {
        if (nextReviewDate == null) {
            setNextReviewDate(new LocalDateFilter());
        }
        return nextReviewDate;
    }

    public void setNextReviewDate(LocalDateFilter nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public StringFilter getNote() {
        return note;
    }

    public Optional<StringFilter> optionalNote() {
        return Optional.ofNullable(note);
    }

    public StringFilter note() {
        if (note == null) {
            setNote(new StringFilter());
        }
        return note;
    }

    public void setNote(StringFilter note) {
        this.note = note;
    }

    public StringFilter getDeviceDescription() {
        return deviceDescription;
    }

    public Optional<StringFilter> optionalDeviceDescription() {
        return Optional.ofNullable(deviceDescription);
    }

    public StringFilter deviceDescription() {
        if (deviceDescription == null) {
            setDeviceDescription(new StringFilter());
        }
        return deviceDescription;
    }

    public void setDeviceDescription(StringFilter deviceDescription) {
        this.deviceDescription = deviceDescription;
    }

    public StringFilter getLocation() {
        return location;
    }

    public Optional<StringFilter> optionalLocation() {
        return Optional.ofNullable(location);
    }

    public StringFilter location() {
        if (location == null) {
            setLocation(new StringFilter());
        }
        return location;
    }

    public void setLocation(StringFilter location) {
        this.location = location;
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

    public LotoStatusFilter getStatus() {
        return status;
    }

    public Optional<LotoStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public LotoStatusFilter status() {
        if (status == null) {
            setStatus(new LotoStatusFilter());
        }
        return status;
    }

    public void setStatus(LotoStatusFilter status) {
        this.status = status;
    }

    public ZonedDateTimeFilter getDevelopedDate() {
        return developedDate;
    }

    public Optional<ZonedDateTimeFilter> optionalDevelopedDate() {
        return Optional.ofNullable(developedDate);
    }

    public ZonedDateTimeFilter developedDate() {
        if (developedDate == null) {
            setDevelopedDate(new ZonedDateTimeFilter());
        }
        return developedDate;
    }

    public void setDevelopedDate(ZonedDateTimeFilter developedDate) {
        this.developedDate = developedDate;
    }

    public ZonedDateTimeFilter getReviewedDate() {
        return reviewedDate;
    }

    public Optional<ZonedDateTimeFilter> optionalReviewedDate() {
        return Optional.ofNullable(reviewedDate);
    }

    public ZonedDateTimeFilter reviewedDate() {
        if (reviewedDate == null) {
            setReviewedDate(new ZonedDateTimeFilter());
        }
        return reviewedDate;
    }

    public void setReviewedDate(ZonedDateTimeFilter reviewedDate) {
        this.reviewedDate = reviewedDate;
    }

    public StringFilter getProcessComment() {
        return processComment;
    }

    public Optional<StringFilter> optionalProcessComment() {
        return Optional.ofNullable(processComment);
    }

    public StringFilter processComment() {
        if (processComment == null) {
            setProcessComment(new StringFilter());
        }
        return processComment;
    }

    public void setProcessComment(StringFilter processComment) {
        this.processComment = processComment;
    }

    public ZonedDateTimeFilter getReleasedDate() {
        return releasedDate;
    }

    public Optional<ZonedDateTimeFilter> optionalReleasedDate() {
        return Optional.ofNullable(releasedDate);
    }

    public ZonedDateTimeFilter releasedDate() {
        if (releasedDate == null) {
            setReleasedDate(new ZonedDateTimeFilter());
        }
        return releasedDate;
    }

    public void setReleasedDate(ZonedDateTimeFilter releasedDate) {
        this.releasedDate = releasedDate;
    }

    public LongFilter getVersion() {
        return version;
    }

    public Optional<LongFilter> optionalVersion() {
        return Optional.ofNullable(version);
    }

    public LongFilter version() {
        if (version == null) {
            setVersion(new LongFilter());
        }
        return version;
    }

    public void setVersion(LongFilter version) {
        this.version = version;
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

    public LongFilter getDevelopedById() {
        return developedById;
    }

    public Optional<LongFilter> optionalDevelopedById() {
        return Optional.ofNullable(developedById);
    }

    public LongFilter developedById() {
        if (developedById == null) {
            setDevelopedById(new LongFilter());
        }
        return developedById;
    }

    public void setDevelopedById(LongFilter developedById) {
        this.developedById = developedById;
    }

    public LongFilter getReviewedById() {
        return reviewedById;
    }

    public Optional<LongFilter> optionalReviewedById() {
        return Optional.ofNullable(reviewedById);
    }

    public LongFilter reviewedById() {
        if (reviewedById == null) {
            setReviewedById(new LongFilter());
        }
        return reviewedById;
    }

    public void setReviewedById(LongFilter reviewedById) {
        this.reviewedById = reviewedById;
    }

    public LongFilter getReleasedById() {
        return releasedById;
    }

    public Optional<LongFilter> optionalReleasedById() {
        return Optional.ofNullable(releasedById);
    }

    public LongFilter releasedById() {
        if (releasedById == null) {
            setReleasedById(new LongFilter());
        }
        return releasedById;
    }

    public void setReleasedById(LongFilter releasedById) {
        this.releasedById = releasedById;
    }

    public LongFilter getLotoGeneralInformationId() {
        return lotoGeneralInformationId;
    }

    public Optional<LongFilter> optionalLotoGeneralInformationId() {
        return Optional.ofNullable(lotoGeneralInformationId);
    }

    public LongFilter lotoGeneralInformationId() {
        if (lotoGeneralInformationId == null) {
            setLotoGeneralInformationId(new LongFilter());
        }
        return lotoGeneralInformationId;
    }

    public void setLotoGeneralInformationId(LongFilter lotoGeneralInformationId) {
        this.lotoGeneralInformationId = lotoGeneralInformationId;
    }

    public LongFilter getLotoHazardousPointId() {
        return lotoHazardousPointId;
    }

    public Optional<LongFilter> optionalLotoHazardousPointId() {
        return Optional.ofNullable(lotoHazardousPointId);
    }

    public LongFilter lotoHazardousPointId() {
        if (lotoHazardousPointId == null) {
            setLotoHazardousPointId(new LongFilter());
        }
        return lotoHazardousPointId;
    }

    public void setLotoHazardousPointId(LongFilter lotoHazardousPointId) {
        this.lotoHazardousPointId = lotoHazardousPointId;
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
        final LotoLabelInformationCriteria that = (LotoLabelInformationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(barContent, that.barContent) &&
            Objects.equals(lotoTag, that.lotoTag) &&
            Objects.equals(nextReviewDate, that.nextReviewDate) &&
            Objects.equals(note, that.note) &&
            Objects.equals(deviceDescription, that.deviceDescription) &&
            Objects.equals(location, that.location) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(status, that.status) &&
            Objects.equals(developedDate, that.developedDate) &&
            Objects.equals(reviewedDate, that.reviewedDate) &&
            Objects.equals(processComment, that.processComment) &&
            Objects.equals(releasedDate, that.releasedDate) &&
            Objects.equals(version, that.version) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(developedById, that.developedById) &&
            Objects.equals(reviewedById, that.reviewedById) &&
            Objects.equals(releasedById, that.releasedById) &&
            Objects.equals(lotoGeneralInformationId, that.lotoGeneralInformationId) &&
            Objects.equals(lotoHazardousPointId, that.lotoHazardousPointId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            barContent,
            lotoTag,
            nextReviewDate,
            note,
            deviceDescription,
            location,
            memo,
            status,
            developedDate,
            reviewedDate,
            processComment,
            releasedDate,
            version,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            developedById,
            reviewedById,
            releasedById,
            lotoGeneralInformationId,
            lotoHazardousPointId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LotoLabelInformationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalBarContent().map(f -> "barContent=" + f + ", ").orElse("") +
            optionalLotoTag().map(f -> "lotoTag=" + f + ", ").orElse("") +
            optionalNextReviewDate().map(f -> "nextReviewDate=" + f + ", ").orElse("") +
            optionalNote().map(f -> "note=" + f + ", ").orElse("") +
            optionalDeviceDescription().map(f -> "deviceDescription=" + f + ", ").orElse("") +
            optionalLocation().map(f -> "location=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalDevelopedDate().map(f -> "developedDate=" + f + ", ").orElse("") +
            optionalReviewedDate().map(f -> "reviewedDate=" + f + ", ").orElse("") +
            optionalProcessComment().map(f -> "processComment=" + f + ", ").orElse("") +
            optionalReleasedDate().map(f -> "releasedDate=" + f + ", ").orElse("") +
            optionalVersion().map(f -> "version=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDevelopedById().map(f -> "developedById=" + f + ", ").orElse("") +
            optionalReviewedById().map(f -> "reviewedById=" + f + ", ").orElse("") +
            optionalReleasedById().map(f -> "releasedById=" + f + ", ").orElse("") +
            optionalLotoGeneralInformationId().map(f -> "lotoGeneralInformationId=" + f + ", ").orElse("") +
            optionalLotoHazardousPointId().map(f -> "lotoHazardousPointId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
