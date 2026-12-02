package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.MemberType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.OrganizationMember} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.OrganizationMemberResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /organization-members?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrganizationMemberCriteria implements Serializable, Criteria {

    /**
     * Class for filtering MemberType
     */
    public static class MemberTypeFilter extends Filter<MemberType> {

        public MemberTypeFilter() {}

        public MemberTypeFilter(MemberTypeFilter filter) {
            super(filter);
        }

        @Override
        public MemberTypeFilter copy() {
            return new MemberTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter department;

    private StringFilter personnelId;

    private StringFilter fullName;

    private StringFilter phone;

    private ZonedDateTimeFilter enrollmentDate;

    private ZonedDateTimeFilter resignationDate;

    private StringFilter memo;

    private MemberTypeFilter memberType;

    private LongFilter userId;

    private LongFilter organizationId;

    private Boolean distinct;

    public OrganizationMemberCriteria() {}

    public OrganizationMemberCriteria(OrganizationMemberCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.department = other.optionalDepartment().map(StringFilter::copy).orElse(null);
        this.personnelId = other.optionalPersonnelId().map(StringFilter::copy).orElse(null);
        this.fullName = other.optionalFullName().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.enrollmentDate = other.optionalEnrollmentDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.resignationDate = other.optionalResignationDate().map(ZonedDateTimeFilter::copy).orElse(null);
        this.memo = other.optionalMemo().map(StringFilter::copy).orElse(null);
        this.memberType = other.optionalMemberType().map(MemberTypeFilter::copy).orElse(null);
        this.userId = other.optionalUserId().map(LongFilter::copy).orElse(null);
        this.organizationId = other.optionalOrganizationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public OrganizationMemberCriteria copy() {
        return new OrganizationMemberCriteria(this);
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

    public StringFilter getDepartment() {
        return department;
    }

    public Optional<StringFilter> optionalDepartment() {
        return Optional.ofNullable(department);
    }

    public StringFilter department() {
        if (department == null) {
            setDepartment(new StringFilter());
        }
        return department;
    }

    public void setDepartment(StringFilter department) {
        this.department = department;
    }

    public StringFilter getPersonnelId() {
        return personnelId;
    }

    public Optional<StringFilter> optionalPersonnelId() {
        return Optional.ofNullable(personnelId);
    }

    public StringFilter personnelId() {
        if (personnelId == null) {
            setPersonnelId(new StringFilter());
        }
        return personnelId;
    }

    public void setPersonnelId(StringFilter personnelId) {
        this.personnelId = personnelId;
    }

    public StringFilter getFullName() {
        return fullName;
    }

    public Optional<StringFilter> optionalFullName() {
        return Optional.ofNullable(fullName);
    }

    public StringFilter fullName() {
        if (fullName == null) {
            setFullName(new StringFilter());
        }
        return fullName;
    }

    public void setFullName(StringFilter fullName) {
        this.fullName = fullName;
    }

    public StringFilter getPhone() {
        return phone;
    }

    public Optional<StringFilter> optionalPhone() {
        return Optional.ofNullable(phone);
    }

    public StringFilter phone() {
        if (phone == null) {
            setPhone(new StringFilter());
        }
        return phone;
    }

    public void setPhone(StringFilter phone) {
        this.phone = phone;
    }

    public ZonedDateTimeFilter getEnrollmentDate() {
        return enrollmentDate;
    }

    public Optional<ZonedDateTimeFilter> optionalEnrollmentDate() {
        return Optional.ofNullable(enrollmentDate);
    }

    public ZonedDateTimeFilter enrollmentDate() {
        if (enrollmentDate == null) {
            setEnrollmentDate(new ZonedDateTimeFilter());
        }
        return enrollmentDate;
    }

    public void setEnrollmentDate(ZonedDateTimeFilter enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public ZonedDateTimeFilter getResignationDate() {
        return resignationDate;
    }

    public Optional<ZonedDateTimeFilter> optionalResignationDate() {
        return Optional.ofNullable(resignationDate);
    }

    public ZonedDateTimeFilter resignationDate() {
        if (resignationDate == null) {
            setResignationDate(new ZonedDateTimeFilter());
        }
        return resignationDate;
    }

    public void setResignationDate(ZonedDateTimeFilter resignationDate) {
        this.resignationDate = resignationDate;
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

    public MemberTypeFilter getMemberType() {
        return memberType;
    }

    public Optional<MemberTypeFilter> optionalMemberType() {
        return Optional.ofNullable(memberType);
    }

    public MemberTypeFilter memberType() {
        if (memberType == null) {
            setMemberType(new MemberTypeFilter());
        }
        return memberType;
    }

    public void setMemberType(MemberTypeFilter memberType) {
        this.memberType = memberType;
    }

    public LongFilter getUserId() {
        return userId;
    }

    public Optional<LongFilter> optionalUserId() {
        return Optional.ofNullable(userId);
    }

    public LongFilter userId() {
        if (userId == null) {
            setUserId(new LongFilter());
        }
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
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
        final OrganizationMemberCriteria that = (OrganizationMemberCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(department, that.department) &&
            Objects.equals(personnelId, that.personnelId) &&
            Objects.equals(fullName, that.fullName) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(enrollmentDate, that.enrollmentDate) &&
            Objects.equals(resignationDate, that.resignationDate) &&
            Objects.equals(memo, that.memo) &&
            Objects.equals(memberType, that.memberType) &&
            Objects.equals(userId, that.userId) &&
            Objects.equals(organizationId, that.organizationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            department,
            personnelId,
            fullName,
            phone,
            enrollmentDate,
            resignationDate,
            memo,
            memberType,
            userId,
            organizationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrganizationMemberCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDepartment().map(f -> "department=" + f + ", ").orElse("") +
            optionalPersonnelId().map(f -> "personnelId=" + f + ", ").orElse("") +
            optionalFullName().map(f -> "fullName=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalEnrollmentDate().map(f -> "enrollmentDate=" + f + ", ").orElse("") +
            optionalResignationDate().map(f -> "resignationDate=" + f + ", ").orElse("") +
            optionalMemo().map(f -> "memo=" + f + ", ").orElse("") +
            optionalMemberType().map(f -> "memberType=" + f + ", ").orElse("") +
            optionalUserId().map(f -> "userId=" + f + ", ").orElse("") +
            optionalOrganizationId().map(f -> "organizationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
