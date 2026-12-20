package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.LotoGeneralInformation} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.LotoGeneralInformationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /loto-general-informations?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LotoGeneralInformationCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter logoUrl;

    private StringFilter preparation;

    private StringFilter restorationEnergySource;

    private StringFilter safetyReminder;

    private StringFilter shutdown;

    private StringFilter title;

    private StringFilter execution;

    private StringFilter pointReminder;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private Boolean distinct;

    public LotoGeneralInformationCriteria() {}

    public LotoGeneralInformationCriteria(LotoGeneralInformationCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.logoUrl = other.optionalLogoUrl().map(StringFilter::copy).orElse(null);
        this.preparation = other.optionalPreparation().map(StringFilter::copy).orElse(null);
        this.restorationEnergySource = other.optionalRestorationEnergySource().map(StringFilter::copy).orElse(null);
        this.safetyReminder = other.optionalSafetyReminder().map(StringFilter::copy).orElse(null);
        this.shutdown = other.optionalShutdown().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.execution = other.optionalExecution().map(StringFilter::copy).orElse(null);
        this.pointReminder = other.optionalPointReminder().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public LotoGeneralInformationCriteria copy() {
        return new LotoGeneralInformationCriteria(this);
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

    public StringFilter getLogoUrl() {
        return logoUrl;
    }

    public Optional<StringFilter> optionalLogoUrl() {
        return Optional.ofNullable(logoUrl);
    }

    public StringFilter logoUrl() {
        if (logoUrl == null) {
            setLogoUrl(new StringFilter());
        }
        return logoUrl;
    }

    public void setLogoUrl(StringFilter logoUrl) {
        this.logoUrl = logoUrl;
    }

    public StringFilter getPreparation() {
        return preparation;
    }

    public Optional<StringFilter> optionalPreparation() {
        return Optional.ofNullable(preparation);
    }

    public StringFilter preparation() {
        if (preparation == null) {
            setPreparation(new StringFilter());
        }
        return preparation;
    }

    public void setPreparation(StringFilter preparation) {
        this.preparation = preparation;
    }

    public StringFilter getRestorationEnergySource() {
        return restorationEnergySource;
    }

    public Optional<StringFilter> optionalRestorationEnergySource() {
        return Optional.ofNullable(restorationEnergySource);
    }

    public StringFilter restorationEnergySource() {
        if (restorationEnergySource == null) {
            setRestorationEnergySource(new StringFilter());
        }
        return restorationEnergySource;
    }

    public void setRestorationEnergySource(StringFilter restorationEnergySource) {
        this.restorationEnergySource = restorationEnergySource;
    }

    public StringFilter getSafetyReminder() {
        return safetyReminder;
    }

    public Optional<StringFilter> optionalSafetyReminder() {
        return Optional.ofNullable(safetyReminder);
    }

    public StringFilter safetyReminder() {
        if (safetyReminder == null) {
            setSafetyReminder(new StringFilter());
        }
        return safetyReminder;
    }

    public void setSafetyReminder(StringFilter safetyReminder) {
        this.safetyReminder = safetyReminder;
    }

    public StringFilter getShutdown() {
        return shutdown;
    }

    public Optional<StringFilter> optionalShutdown() {
        return Optional.ofNullable(shutdown);
    }

    public StringFilter shutdown() {
        if (shutdown == null) {
            setShutdown(new StringFilter());
        }
        return shutdown;
    }

    public void setShutdown(StringFilter shutdown) {
        this.shutdown = shutdown;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public StringFilter getExecution() {
        return execution;
    }

    public Optional<StringFilter> optionalExecution() {
        return Optional.ofNullable(execution);
    }

    public StringFilter execution() {
        if (execution == null) {
            setExecution(new StringFilter());
        }
        return execution;
    }

    public void setExecution(StringFilter execution) {
        this.execution = execution;
    }

    public StringFilter getPointReminder() {
        return pointReminder;
    }

    public Optional<StringFilter> optionalPointReminder() {
        return Optional.ofNullable(pointReminder);
    }

    public StringFilter pointReminder() {
        if (pointReminder == null) {
            setPointReminder(new StringFilter());
        }
        return pointReminder;
    }

    public void setPointReminder(StringFilter pointReminder) {
        this.pointReminder = pointReminder;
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
        final LotoGeneralInformationCriteria that = (LotoGeneralInformationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(logoUrl, that.logoUrl) &&
            Objects.equals(preparation, that.preparation) &&
            Objects.equals(restorationEnergySource, that.restorationEnergySource) &&
            Objects.equals(safetyReminder, that.safetyReminder) &&
            Objects.equals(shutdown, that.shutdown) &&
            Objects.equals(title, that.title) &&
            Objects.equals(execution, that.execution) &&
            Objects.equals(pointReminder, that.pointReminder) &&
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
            logoUrl,
            preparation,
            restorationEnergySource,
            safetyReminder,
            shutdown,
            title,
            execution,
            pointReminder,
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
        return "LotoGeneralInformationCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalLogoUrl().map(f -> "logoUrl=" + f + ", ").orElse("") +
            optionalPreparation().map(f -> "preparation=" + f + ", ").orElse("") +
            optionalRestorationEnergySource().map(f -> "restorationEnergySource=" + f + ", ").orElse("") +
            optionalSafetyReminder().map(f -> "safetyReminder=" + f + ", ").orElse("") +
            optionalShutdown().map(f -> "shutdown=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalExecution().map(f -> "execution=" + f + ", ").orElse("") +
            optionalPointReminder().map(f -> "pointReminder=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
