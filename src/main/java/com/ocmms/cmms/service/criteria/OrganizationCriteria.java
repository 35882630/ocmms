package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.OrganizationLevel;
import com.ocmms.cmms.domain.enumeration.OrganizationType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.Organization} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.OrganizationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /organizations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrganizationCriteria implements Serializable, Criteria {

    /**
     * Class for filtering OrganizationLevel
     */
    public static class OrganizationLevelFilter extends Filter<OrganizationLevel> {

        public OrganizationLevelFilter() {}

        public OrganizationLevelFilter(OrganizationLevelFilter filter) {
            super(filter);
        }

        @Override
        public OrganizationLevelFilter copy() {
            return new OrganizationLevelFilter(this);
        }
    }

    /**
     * Class for filtering OrganizationType
     */
    public static class OrganizationTypeFilter extends Filter<OrganizationType> {

        public OrganizationTypeFilter() {}

        public OrganizationTypeFilter(OrganizationTypeFilter filter) {
            super(filter);
        }

        @Override
        public OrganizationTypeFilter copy() {
            return new OrganizationTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter code;

    private StringFilter orgName;

    private StringFilter address;

    private StringFilter phone;

    private StringFilter mail;

    private BooleanFilter isSubOrg;

    private BooleanFilter disabled;

    private OrganizationLevelFilter organizationLevel;

    private OrganizationTypeFilter organizationType;

    private BooleanFilter root;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter parentOrganizationId;

    private LongFilter childOrganizationsId;

    private Boolean distinct;

    public OrganizationCriteria() {}

    public OrganizationCriteria(OrganizationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.code = other.optionalCode().map(StringFilter::copy).orElse(null);
        this.orgName = other.optionalOrgName().map(StringFilter::copy).orElse(null);
        this.address = other.optionalAddress().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.mail = other.optionalMail().map(StringFilter::copy).orElse(null);
        this.isSubOrg = other.optionalIsSubOrg().map(BooleanFilter::copy).orElse(null);
        this.disabled = other.optionalDisabled().map(BooleanFilter::copy).orElse(null);
        this.organizationLevel = other.optionalOrganizationLevel().map(OrganizationLevelFilter::copy).orElse(null);
        this.organizationType = other.optionalOrganizationType().map(OrganizationTypeFilter::copy).orElse(null);
        this.root = other.optionalRoot().map(BooleanFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.parentOrganizationId = other.optionalParentOrganizationId().map(LongFilter::copy).orElse(null);
        this.childOrganizationsId = other.optionalChildOrganizationsId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public OrganizationCriteria copy() {
        return new OrganizationCriteria(this);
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

    public StringFilter getCode() {
        return code;
    }

    public Optional<StringFilter> optionalCode() {
        return Optional.ofNullable(code);
    }

    public StringFilter code() {
        if (code == null) {
            setCode(new StringFilter());
        }
        return code;
    }

    public void setCode(StringFilter code) {
        this.code = code;
    }

    public StringFilter getOrgName() {
        return orgName;
    }

    public Optional<StringFilter> optionalOrgName() {
        return Optional.ofNullable(orgName);
    }

    public StringFilter orgName() {
        if (orgName == null) {
            setOrgName(new StringFilter());
        }
        return orgName;
    }

    public void setOrgName(StringFilter orgName) {
        this.orgName = orgName;
    }

    public StringFilter getAddress() {
        return address;
    }

    public Optional<StringFilter> optionalAddress() {
        return Optional.ofNullable(address);
    }

    public StringFilter address() {
        if (address == null) {
            setAddress(new StringFilter());
        }
        return address;
    }

    public void setAddress(StringFilter address) {
        this.address = address;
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

    public StringFilter getMail() {
        return mail;
    }

    public Optional<StringFilter> optionalMail() {
        return Optional.ofNullable(mail);
    }

    public StringFilter mail() {
        if (mail == null) {
            setMail(new StringFilter());
        }
        return mail;
    }

    public void setMail(StringFilter mail) {
        this.mail = mail;
    }

    public BooleanFilter getIsSubOrg() {
        return isSubOrg;
    }

    public Optional<BooleanFilter> optionalIsSubOrg() {
        return Optional.ofNullable(isSubOrg);
    }

    public BooleanFilter isSubOrg() {
        if (isSubOrg == null) {
            setIsSubOrg(new BooleanFilter());
        }
        return isSubOrg;
    }

    public void setIsSubOrg(BooleanFilter isSubOrg) {
        this.isSubOrg = isSubOrg;
    }

    public BooleanFilter getDisabled() {
        return disabled;
    }

    public Optional<BooleanFilter> optionalDisabled() {
        return Optional.ofNullable(disabled);
    }

    public BooleanFilter disabled() {
        if (disabled == null) {
            setDisabled(new BooleanFilter());
        }
        return disabled;
    }

    public void setDisabled(BooleanFilter disabled) {
        this.disabled = disabled;
    }

    public OrganizationLevelFilter getOrganizationLevel() {
        return organizationLevel;
    }

    public Optional<OrganizationLevelFilter> optionalOrganizationLevel() {
        return Optional.ofNullable(organizationLevel);
    }

    public OrganizationLevelFilter organizationLevel() {
        if (organizationLevel == null) {
            setOrganizationLevel(new OrganizationLevelFilter());
        }
        return organizationLevel;
    }

    public void setOrganizationLevel(OrganizationLevelFilter organizationLevel) {
        this.organizationLevel = organizationLevel;
    }

    public OrganizationTypeFilter getOrganizationType() {
        return organizationType;
    }

    public Optional<OrganizationTypeFilter> optionalOrganizationType() {
        return Optional.ofNullable(organizationType);
    }

    public OrganizationTypeFilter organizationType() {
        if (organizationType == null) {
            setOrganizationType(new OrganizationTypeFilter());
        }
        return organizationType;
    }

    public void setOrganizationType(OrganizationTypeFilter organizationType) {
        this.organizationType = organizationType;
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

    public LongFilter getParentOrganizationId() {
        return parentOrganizationId;
    }

    public Optional<LongFilter> optionalParentOrganizationId() {
        return Optional.ofNullable(parentOrganizationId);
    }

    public LongFilter parentOrganizationId() {
        if (parentOrganizationId == null) {
            setParentOrganizationId(new LongFilter());
        }
        return parentOrganizationId;
    }

    public void setParentOrganizationId(LongFilter parentOrganizationId) {
        this.parentOrganizationId = parentOrganizationId;
    }

    public LongFilter getChildOrganizationsId() {
        return childOrganizationsId;
    }

    public Optional<LongFilter> optionalChildOrganizationsId() {
        return Optional.ofNullable(childOrganizationsId);
    }

    public LongFilter childOrganizationsId() {
        if (childOrganizationsId == null) {
            setChildOrganizationsId(new LongFilter());
        }
        return childOrganizationsId;
    }

    public void setChildOrganizationsId(LongFilter childOrganizationsId) {
        this.childOrganizationsId = childOrganizationsId;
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
        final OrganizationCriteria that = (OrganizationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(code, that.code) &&
            Objects.equals(orgName, that.orgName) &&
            Objects.equals(address, that.address) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(mail, that.mail) &&
            Objects.equals(isSubOrg, that.isSubOrg) &&
            Objects.equals(disabled, that.disabled) &&
            Objects.equals(organizationLevel, that.organizationLevel) &&
            Objects.equals(organizationType, that.organizationType) &&
            Objects.equals(root, that.root) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(parentOrganizationId, that.parentOrganizationId) &&
            Objects.equals(childOrganizationsId, that.childOrganizationsId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            code,
            orgName,
            address,
            phone,
            mail,
            isSubOrg,
            disabled,
            organizationLevel,
            organizationType,
            root,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            parentOrganizationId,
            childOrganizationsId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrganizationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCode().map(f -> "code=" + f + ", ").orElse("") +
            optionalOrgName().map(f -> "orgName=" + f + ", ").orElse("") +
            optionalAddress().map(f -> "address=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalMail().map(f -> "mail=" + f + ", ").orElse("") +
            optionalIsSubOrg().map(f -> "isSubOrg=" + f + ", ").orElse("") +
            optionalDisabled().map(f -> "disabled=" + f + ", ").orElse("") +
            optionalOrganizationLevel().map(f -> "organizationLevel=" + f + ", ").orElse("") +
            optionalOrganizationType().map(f -> "organizationType=" + f + ", ").orElse("") +
            optionalRoot().map(f -> "root=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalParentOrganizationId().map(f -> "parentOrganizationId=" + f + ", ").orElse("") +
            optionalChildOrganizationsId().map(f -> "childOrganizationsId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
