package com.ocmms.cmms.service.criteria;

import com.ocmms.cmms.domain.enumeration.ChartType;
import com.ocmms.cmms.domain.enumeration.PeriodType;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.DashboardSubTopic} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.DashboardSubTopicResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /dashboard-sub-topics?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DashboardSubTopicCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PeriodType
     */
    public static class PeriodTypeFilter extends Filter<PeriodType> {

        public PeriodTypeFilter() {}

        public PeriodTypeFilter(PeriodTypeFilter filter) {
            super(filter);
        }

        @Override
        public PeriodTypeFilter copy() {
            return new PeriodTypeFilter(this);
        }
    }

    /**
     * Class for filtering ChartType
     */
    public static class ChartTypeFilter extends Filter<ChartType> {

        public ChartTypeFilter() {}

        public ChartTypeFilter(ChartTypeFilter filter) {
            super(filter);
        }

        @Override
        public ChartTypeFilter copy() {
            return new ChartTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter department;

    private StringFilter title;

    private StringFilter subTopic;

    private StringFilter description;

    private IntegerFilter sequence;

    private IntegerFilter periodCount;

    private StringFilter uom;

    private StringFilter format;

    private StringFilter legend;

    private BooleanFilter enabled;

    private StringFilter serviceClass;

    private PeriodTypeFilter periodType;

    private ChartTypeFilter chartType;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter dashboardTopicId;

    private LongFilter ownerId;

    private LongFilter otTagNameId;

    private Boolean distinct;

    public DashboardSubTopicCriteria() {}

    public DashboardSubTopicCriteria(DashboardSubTopicCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.department = other.optionalDepartment().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.subTopic = other.optionalSubTopic().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.sequence = other.optionalSequence().map(IntegerFilter::copy).orElse(null);
        this.periodCount = other.optionalPeriodCount().map(IntegerFilter::copy).orElse(null);
        this.uom = other.optionalUom().map(StringFilter::copy).orElse(null);
        this.format = other.optionalFormat().map(StringFilter::copy).orElse(null);
        this.legend = other.optionalLegend().map(StringFilter::copy).orElse(null);
        this.enabled = other.optionalEnabled().map(BooleanFilter::copy).orElse(null);
        this.serviceClass = other.optionalServiceClass().map(StringFilter::copy).orElse(null);
        this.periodType = other.optionalPeriodType().map(PeriodTypeFilter::copy).orElse(null);
        this.chartType = other.optionalChartType().map(ChartTypeFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.dashboardTopicId = other.optionalDashboardTopicId().map(LongFilter::copy).orElse(null);
        this.ownerId = other.optionalOwnerId().map(LongFilter::copy).orElse(null);
        this.otTagNameId = other.optionalOtTagNameId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DashboardSubTopicCriteria copy() {
        return new DashboardSubTopicCriteria(this);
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

    public StringFilter getSubTopic() {
        return subTopic;
    }

    public Optional<StringFilter> optionalSubTopic() {
        return Optional.ofNullable(subTopic);
    }

    public StringFilter subTopic() {
        if (subTopic == null) {
            setSubTopic(new StringFilter());
        }
        return subTopic;
    }

    public void setSubTopic(StringFilter subTopic) {
        this.subTopic = subTopic;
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

    public IntegerFilter getSequence() {
        return sequence;
    }

    public Optional<IntegerFilter> optionalSequence() {
        return Optional.ofNullable(sequence);
    }

    public IntegerFilter sequence() {
        if (sequence == null) {
            setSequence(new IntegerFilter());
        }
        return sequence;
    }

    public void setSequence(IntegerFilter sequence) {
        this.sequence = sequence;
    }

    public IntegerFilter getPeriodCount() {
        return periodCount;
    }

    public Optional<IntegerFilter> optionalPeriodCount() {
        return Optional.ofNullable(periodCount);
    }

    public IntegerFilter periodCount() {
        if (periodCount == null) {
            setPeriodCount(new IntegerFilter());
        }
        return periodCount;
    }

    public void setPeriodCount(IntegerFilter periodCount) {
        this.periodCount = periodCount;
    }

    public StringFilter getUom() {
        return uom;
    }

    public Optional<StringFilter> optionalUom() {
        return Optional.ofNullable(uom);
    }

    public StringFilter uom() {
        if (uom == null) {
            setUom(new StringFilter());
        }
        return uom;
    }

    public void setUom(StringFilter uom) {
        this.uom = uom;
    }

    public StringFilter getFormat() {
        return format;
    }

    public Optional<StringFilter> optionalFormat() {
        return Optional.ofNullable(format);
    }

    public StringFilter format() {
        if (format == null) {
            setFormat(new StringFilter());
        }
        return format;
    }

    public void setFormat(StringFilter format) {
        this.format = format;
    }

    public StringFilter getLegend() {
        return legend;
    }

    public Optional<StringFilter> optionalLegend() {
        return Optional.ofNullable(legend);
    }

    public StringFilter legend() {
        if (legend == null) {
            setLegend(new StringFilter());
        }
        return legend;
    }

    public void setLegend(StringFilter legend) {
        this.legend = legend;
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

    public StringFilter getServiceClass() {
        return serviceClass;
    }

    public Optional<StringFilter> optionalServiceClass() {
        return Optional.ofNullable(serviceClass);
    }

    public StringFilter serviceClass() {
        if (serviceClass == null) {
            setServiceClass(new StringFilter());
        }
        return serviceClass;
    }

    public void setServiceClass(StringFilter serviceClass) {
        this.serviceClass = serviceClass;
    }

    public PeriodTypeFilter getPeriodType() {
        return periodType;
    }

    public Optional<PeriodTypeFilter> optionalPeriodType() {
        return Optional.ofNullable(periodType);
    }

    public PeriodTypeFilter periodType() {
        if (periodType == null) {
            setPeriodType(new PeriodTypeFilter());
        }
        return periodType;
    }

    public void setPeriodType(PeriodTypeFilter periodType) {
        this.periodType = periodType;
    }

    public ChartTypeFilter getChartType() {
        return chartType;
    }

    public Optional<ChartTypeFilter> optionalChartType() {
        return Optional.ofNullable(chartType);
    }

    public ChartTypeFilter chartType() {
        if (chartType == null) {
            setChartType(new ChartTypeFilter());
        }
        return chartType;
    }

    public void setChartType(ChartTypeFilter chartType) {
        this.chartType = chartType;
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

    public LongFilter getDashboardTopicId() {
        return dashboardTopicId;
    }

    public Optional<LongFilter> optionalDashboardTopicId() {
        return Optional.ofNullable(dashboardTopicId);
    }

    public LongFilter dashboardTopicId() {
        if (dashboardTopicId == null) {
            setDashboardTopicId(new LongFilter());
        }
        return dashboardTopicId;
    }

    public void setDashboardTopicId(LongFilter dashboardTopicId) {
        this.dashboardTopicId = dashboardTopicId;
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

    public LongFilter getOtTagNameId() {
        return otTagNameId;
    }

    public Optional<LongFilter> optionalOtTagNameId() {
        return Optional.ofNullable(otTagNameId);
    }

    public LongFilter otTagNameId() {
        if (otTagNameId == null) {
            setOtTagNameId(new LongFilter());
        }
        return otTagNameId;
    }

    public void setOtTagNameId(LongFilter otTagNameId) {
        this.otTagNameId = otTagNameId;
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
        final DashboardSubTopicCriteria that = (DashboardSubTopicCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(department, that.department) &&
            Objects.equals(title, that.title) &&
            Objects.equals(subTopic, that.subTopic) &&
            Objects.equals(description, that.description) &&
            Objects.equals(sequence, that.sequence) &&
            Objects.equals(periodCount, that.periodCount) &&
            Objects.equals(uom, that.uom) &&
            Objects.equals(format, that.format) &&
            Objects.equals(legend, that.legend) &&
            Objects.equals(enabled, that.enabled) &&
            Objects.equals(serviceClass, that.serviceClass) &&
            Objects.equals(periodType, that.periodType) &&
            Objects.equals(chartType, that.chartType) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(dashboardTopicId, that.dashboardTopicId) &&
            Objects.equals(ownerId, that.ownerId) &&
            Objects.equals(otTagNameId, that.otTagNameId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            department,
            title,
            subTopic,
            description,
            sequence,
            periodCount,
            uom,
            format,
            legend,
            enabled,
            serviceClass,
            periodType,
            chartType,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            dashboardTopicId,
            ownerId,
            otTagNameId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DashboardSubTopicCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDepartment().map(f -> "department=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalSubTopic().map(f -> "subTopic=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalSequence().map(f -> "sequence=" + f + ", ").orElse("") +
            optionalPeriodCount().map(f -> "periodCount=" + f + ", ").orElse("") +
            optionalUom().map(f -> "uom=" + f + ", ").orElse("") +
            optionalFormat().map(f -> "format=" + f + ", ").orElse("") +
            optionalLegend().map(f -> "legend=" + f + ", ").orElse("") +
            optionalEnabled().map(f -> "enabled=" + f + ", ").orElse("") +
            optionalServiceClass().map(f -> "serviceClass=" + f + ", ").orElse("") +
            optionalPeriodType().map(f -> "periodType=" + f + ", ").orElse("") +
            optionalChartType().map(f -> "chartType=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalDashboardTopicId().map(f -> "dashboardTopicId=" + f + ", ").orElse("") +
            optionalOwnerId().map(f -> "ownerId=" + f + ", ").orElse("") +
            optionalOtTagNameId().map(f -> "otTagNameId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
