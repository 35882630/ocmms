package com.ocmms.cmms.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.ReportTemplate} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportTemplateDTO implements Serializable {

    private Long id;

    private String entityName;

    private String description;

    private String parameters;

    private String sqlQuery;

    private String reportTemplate;

    private String title;

    private String subReport;

    private String subReportEntityName;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private Set<MailTemplateDTO> mailTemplates = new HashSet<>();

    private Set<ReportDefineDTO> reportDefines = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getParameters() {
        return parameters;
    }

    public void setParameters(String parameters) {
        this.parameters = parameters;
    }

    public String getSqlQuery() {
        return sqlQuery;
    }

    public void setSqlQuery(String sqlQuery) {
        this.sqlQuery = sqlQuery;
    }

    public String getReportTemplate() {
        return reportTemplate;
    }

    public void setReportTemplate(String reportTemplate) {
        this.reportTemplate = reportTemplate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubReport() {
        return subReport;
    }

    public void setSubReport(String subReport) {
        this.subReport = subReport;
    }

    public String getSubReportEntityName() {
        return subReportEntityName;
    }

    public void setSubReportEntityName(String subReportEntityName) {
        this.subReportEntityName = subReportEntityName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Set<MailTemplateDTO> getMailTemplates() {
        return mailTemplates;
    }

    public void setMailTemplates(Set<MailTemplateDTO> mailTemplates) {
        this.mailTemplates = mailTemplates;
    }

    public Set<ReportDefineDTO> getReportDefines() {
        return reportDefines;
    }

    public void setReportDefines(Set<ReportDefineDTO> reportDefines) {
        this.reportDefines = reportDefines;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReportTemplateDTO)) {
            return false;
        }

        ReportTemplateDTO reportTemplateDTO = (ReportTemplateDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, reportTemplateDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportTemplateDTO{" +
            "id=" + getId() +
            ", entityName='" + getEntityName() + "'" +
            ", description='" + getDescription() + "'" +
            ", parameters='" + getParameters() + "'" +
            ", sqlQuery='" + getSqlQuery() + "'" +
            ", reportTemplate='" + getReportTemplate() + "'" +
            ", title='" + getTitle() + "'" +
            ", subReport='" + getSubReport() + "'" +
            ", subReportEntityName='" + getSubReportEntityName() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", mailTemplates=" + getMailTemplates() +
            ", reportDefines=" + getReportDefines() +
            "}";
    }
}
