package com.ocmms.cmms.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.ocmms.cmms.domain.ReportTemplate} entity. This class is used
 * in {@link com.ocmms.cmms.web.rest.ReportTemplateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /report-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportTemplateCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter entityName;

    private StringFilter description;

    private StringFilter parameters;

    private StringFilter sqlQuery;

    private StringFilter reportTemplate;

    private StringFilter title;

    private StringFilter subReport;

    private StringFilter subReportEntityName;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private StringFilter lastModifiedBy;

    private InstantFilter lastModifiedDate;

    private LongFilter mailTemplateId;

    private LongFilter reportDefineId;

    private Boolean distinct;

    public ReportTemplateCriteria() {}

    public ReportTemplateCriteria(ReportTemplateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.entityName = other.optionalEntityName().map(StringFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.parameters = other.optionalParameters().map(StringFilter::copy).orElse(null);
        this.sqlQuery = other.optionalSqlQuery().map(StringFilter::copy).orElse(null);
        this.reportTemplate = other.optionalReportTemplate().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.subReport = other.optionalSubReport().map(StringFilter::copy).orElse(null);
        this.subReportEntityName = other.optionalSubReportEntityName().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.mailTemplateId = other.optionalMailTemplateId().map(LongFilter::copy).orElse(null);
        this.reportDefineId = other.optionalReportDefineId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ReportTemplateCriteria copy() {
        return new ReportTemplateCriteria(this);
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

    public StringFilter getEntityName() {
        return entityName;
    }

    public Optional<StringFilter> optionalEntityName() {
        return Optional.ofNullable(entityName);
    }

    public StringFilter entityName() {
        if (entityName == null) {
            setEntityName(new StringFilter());
        }
        return entityName;
    }

    public void setEntityName(StringFilter entityName) {
        this.entityName = entityName;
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

    public StringFilter getParameters() {
        return parameters;
    }

    public Optional<StringFilter> optionalParameters() {
        return Optional.ofNullable(parameters);
    }

    public StringFilter parameters() {
        if (parameters == null) {
            setParameters(new StringFilter());
        }
        return parameters;
    }

    public void setParameters(StringFilter parameters) {
        this.parameters = parameters;
    }

    public StringFilter getSqlQuery() {
        return sqlQuery;
    }

    public Optional<StringFilter> optionalSqlQuery() {
        return Optional.ofNullable(sqlQuery);
    }

    public StringFilter sqlQuery() {
        if (sqlQuery == null) {
            setSqlQuery(new StringFilter());
        }
        return sqlQuery;
    }

    public void setSqlQuery(StringFilter sqlQuery) {
        this.sqlQuery = sqlQuery;
    }

    public StringFilter getReportTemplate() {
        return reportTemplate;
    }

    public Optional<StringFilter> optionalReportTemplate() {
        return Optional.ofNullable(reportTemplate);
    }

    public StringFilter reportTemplate() {
        if (reportTemplate == null) {
            setReportTemplate(new StringFilter());
        }
        return reportTemplate;
    }

    public void setReportTemplate(StringFilter reportTemplate) {
        this.reportTemplate = reportTemplate;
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

    public StringFilter getSubReport() {
        return subReport;
    }

    public Optional<StringFilter> optionalSubReport() {
        return Optional.ofNullable(subReport);
    }

    public StringFilter subReport() {
        if (subReport == null) {
            setSubReport(new StringFilter());
        }
        return subReport;
    }

    public void setSubReport(StringFilter subReport) {
        this.subReport = subReport;
    }

    public StringFilter getSubReportEntityName() {
        return subReportEntityName;
    }

    public Optional<StringFilter> optionalSubReportEntityName() {
        return Optional.ofNullable(subReportEntityName);
    }

    public StringFilter subReportEntityName() {
        if (subReportEntityName == null) {
            setSubReportEntityName(new StringFilter());
        }
        return subReportEntityName;
    }

    public void setSubReportEntityName(StringFilter subReportEntityName) {
        this.subReportEntityName = subReportEntityName;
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

    public LongFilter getMailTemplateId() {
        return mailTemplateId;
    }

    public Optional<LongFilter> optionalMailTemplateId() {
        return Optional.ofNullable(mailTemplateId);
    }

    public LongFilter mailTemplateId() {
        if (mailTemplateId == null) {
            setMailTemplateId(new LongFilter());
        }
        return mailTemplateId;
    }

    public void setMailTemplateId(LongFilter mailTemplateId) {
        this.mailTemplateId = mailTemplateId;
    }

    public LongFilter getReportDefineId() {
        return reportDefineId;
    }

    public Optional<LongFilter> optionalReportDefineId() {
        return Optional.ofNullable(reportDefineId);
    }

    public LongFilter reportDefineId() {
        if (reportDefineId == null) {
            setReportDefineId(new LongFilter());
        }
        return reportDefineId;
    }

    public void setReportDefineId(LongFilter reportDefineId) {
        this.reportDefineId = reportDefineId;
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
        final ReportTemplateCriteria that = (ReportTemplateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(entityName, that.entityName) &&
            Objects.equals(description, that.description) &&
            Objects.equals(parameters, that.parameters) &&
            Objects.equals(sqlQuery, that.sqlQuery) &&
            Objects.equals(reportTemplate, that.reportTemplate) &&
            Objects.equals(title, that.title) &&
            Objects.equals(subReport, that.subReport) &&
            Objects.equals(subReportEntityName, that.subReportEntityName) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(mailTemplateId, that.mailTemplateId) &&
            Objects.equals(reportDefineId, that.reportDefineId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            entityName,
            description,
            parameters,
            sqlQuery,
            reportTemplate,
            title,
            subReport,
            subReportEntityName,
            createdBy,
            createdDate,
            lastModifiedBy,
            lastModifiedDate,
            mailTemplateId,
            reportDefineId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportTemplateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalEntityName().map(f -> "entityName=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalParameters().map(f -> "parameters=" + f + ", ").orElse("") +
            optionalSqlQuery().map(f -> "sqlQuery=" + f + ", ").orElse("") +
            optionalReportTemplate().map(f -> "reportTemplate=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalSubReport().map(f -> "subReport=" + f + ", ").orElse("") +
            optionalSubReportEntityName().map(f -> "subReportEntityName=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalMailTemplateId().map(f -> "mailTemplateId=" + f + ", ").orElse("") +
            optionalReportDefineId().map(f -> "reportDefineId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
