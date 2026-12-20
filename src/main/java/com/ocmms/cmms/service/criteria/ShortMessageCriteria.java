package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.MessageType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ShortMessage} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ShortMessageResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /short-messages?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ShortMessageCriteria implements Serializable, Criteria {

    /**
     * Class for filtering MessageType
     */
    public static class MessageTypeFilter extends Filter<MessageType> {

        public MessageTypeFilter() {}

        public MessageTypeFilter(MessageTypeFilter filter) {
            super(filter);
        }

        @Override
        public MessageTypeFilter copy() {
            return new MessageTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter message;

    private MessageTypeFilter messageType;

    private BooleanFilter enabled;

    private ZonedDateTimeFilter startDay;

    private ZonedDateTimeFilter endDate;

    private StringFilter memo;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter submitterId;

    private LongFilter approverId;

    private Boolean distinct;

    public ShortMessageCriteria() {}

    public ShortMessageCriteria(ShortMessageCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.message = other.optionalMessage().map(StringFilter::copy).orElse(null);
        this.messageType = other.optionalMessageType().map(MessageTypeFilter::copy).orElse(null);
        this.enabled = other.optionalEnabled().map(BooleanFilter::copy).orElse(null);
        this.startDay = other.optionalStartDay().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endDate = other.optionalEndDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.submitterId = other.optionalSubmitterId().map(LongFilter::copy).orElse(null);
        this.approverId = other.optionalApproverId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ShortMessageCriteria copy() {
        return new ShortMessageCriteria(this);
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

    public StringFilter getMessage() {
        return message;
    }

    public Optional<StringFilter> optionalMessage() {
        return Optional.ofNullable(message);
    }

    public StringFilter message() {
        if (message == null) {
            setMessage(new StringFilter());
        }
        return message;
    }

    public void setMessage(StringFilter message) {
        this.message = message;
    }

    public MessageTypeFilter getMessageType() {
        return messageType;
    }

    public Optional<MessageTypeFilter> optionalMessageType() {
        return Optional.ofNullable(messageType);
    }

    public MessageTypeFilter messageType() {
        if (messageType == null) {
            setMessageType(new MessageTypeFilter());
        }
        return messageType;
    }

    public void setMessageType(MessageTypeFilter messageType) {
        this.messageType = messageType;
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

    public ZonedDateTimeFilter getStartDay() {
        return startDay;
    }

    public Optional<ZonedDateTimeFilter> optionalStartDay() {
        return Optional.ofNullable(startDay);
    }

    public ZonedDateTimeFilter startDay() {
        if (startDay == null) {
            setStartDay(new ZonedDateTimeFilter());
        }
        return startDay;
    }

    public void setStartDay(ZonedDateTimeFilter startDay) {
        this.startDay = startDay;
    }

    public ZonedDateTimeFilter getEndDate() {
        return endDate;
    }

    public Optional<ZonedDateTimeFilter> optionalEndDate() {
        return Optional.ofNullable(endDate);
    }

    public ZonedDateTimeFilter endDate() {
        if (endDate == null) {
            setEndDate(new ZonedDateTimeFilter());
        }
        return endDate;
    }

    public void setEndDate(ZonedDateTimeFilter endDate) {
        this.endDate = endDate;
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

    public LongFilter getSubmitterId() {
        return submitterId;
    }

    public Optional<LongFilter> optionalSubmitterId() {
        return Optional.ofNullable(submitterId);
    }

    public LongFilter submitterId() {
        if (submitterId == null) {
            setSubmitterId(new LongFilter());
        }
        return submitterId;
    }

    public void setSubmitterId(LongFilter submitterId) {
        this.submitterId = submitterId;
    }

    public LongFilter getApproverId() {
        return approverId;
    }

    public Optional<LongFilter> optionalApproverId() {
        return Optional.ofNullable(approverId);
    }

    public LongFilter approverId() {
        if (approverId == null) {
            setApproverId(new LongFilter());
        }
        return approverId;
    }

    public void setApproverId(LongFilter approverId) {
        this.approverId = approverId;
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
        final ShortMessageCriteria that = (ShortMessageCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(message, that.message) &&
            Objects.equals(messageType, that.messageType) &&
            Objects.equals(enabled, that.enabled) &&
            Objects.equals(startDay, that.startDay) &&
            Objects.equals(endDate, that.endDate) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(submitterId, that.submitterId) &&
            Objects.equals(approverId, that.approverId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            message,
            messageType,
            enabled,
            startDay,
            endDate,
            memo,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            submitterId,
            approverId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ShortMessageCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalMessage().map(f -> "message=" + f + ", ").orElse("") +
            optionalMessageType().map(f -> "messageType=" + f + ", ").orElse("") +
            optionalEnabled().map(f -> "enabled=" + f + ", ").orElse("") +
            optionalStartDay().map(f -> "startDay=" + f + ", ").orElse("") +
            optionalEndDate().map(f -> "endDate=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalSubmitterId().map(f -> "submitterId=" + f + ", ").orElse("") +
            optionalApproverId().map(f -> "approverId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
