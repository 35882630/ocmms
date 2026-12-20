package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A ReportTemplate.
 */
@Entity
@Table(name = "report_template")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportTemplate extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "entity_name")
    private String entityName;

    @Column(name = "description")
    private String description;

    @Column(name = "parameters")
    private String parameters;

    @Column(name = "sql_query")
    private String sqlQuery;

    @Column(name = "report_template")
    private String reportTemplate;

    @Column(name = "title")
    private String title;

    @Column(name = "sub_report")
    private String subReport;

    @Column(name = "sub_report_entity_name")
    private String subReportEntityName;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @org.springframework.data.annotation.Transient
    @Transient
    private boolean isPersisted;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_report_template__mail_template",
        joinColumns = @JoinColumn(name = "report_template_id"),
        inverseJoinColumns = @JoinColumn(name = "mail_template_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "reportTemplates" }, allowSetters = true)
    private Set<MailTemplate> mailTemplates = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_report_template__report_define",
        joinColumns = @JoinColumn(name = "report_template_id"),
        inverseJoinColumns = @JoinColumn(name = "report_define_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "reportTemplates" }, allowSetters = true)
    private Set<ReportDefine> reportDefines = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ReportTemplate id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEntityName() {
        return this.entityName;
    }

    public ReportTemplate entityName(String entityName) {
        this.setEntityName(entityName);
        return this;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getDescription() {
        return this.description;
    }

    public ReportTemplate description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getParameters() {
        return this.parameters;
    }

    public ReportTemplate parameters(String parameters) {
        this.setParameters(parameters);
        return this;
    }

    public void setParameters(String parameters) {
        this.parameters = parameters;
    }

    public String getSqlQuery() {
        return this.sqlQuery;
    }

    public ReportTemplate sqlQuery(String sqlQuery) {
        this.setSqlQuery(sqlQuery);
        return this;
    }

    public void setSqlQuery(String sqlQuery) {
        this.sqlQuery = sqlQuery;
    }

    public String getReportTemplate() {
        return this.reportTemplate;
    }

    public ReportTemplate reportTemplate(String reportTemplate) {
        this.setReportTemplate(reportTemplate);
        return this;
    }

    public void setReportTemplate(String reportTemplate) {
        this.reportTemplate = reportTemplate;
    }

    public String getTitle() {
        return this.title;
    }

    public ReportTemplate title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubReport() {
        return this.subReport;
    }

    public ReportTemplate subReport(String subReport) {
        this.setSubReport(subReport);
        return this;
    }

    public void setSubReport(String subReport) {
        this.subReport = subReport;
    }

    public String getSubReportEntityName() {
        return this.subReportEntityName;
    }

    public ReportTemplate subReportEntityName(String subReportEntityName) {
        this.setSubReportEntityName(subReportEntityName);
        return this;
    }

    public void setSubReportEntityName(String subReportEntityName) {
        this.subReportEntityName = subReportEntityName;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ReportTemplate createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ReportTemplate createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ReportTemplate lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ReportTemplate lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @PostLoad
    @PostPersist
    public void updateEntityState() {
        this.setIsPersisted();
    }

    @org.springframework.data.annotation.Transient
    @Transient
    @Override
    public boolean isNew() {
        return !this.isPersisted;
    }

    public ReportTemplate setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Set<MailTemplate> getMailTemplates() {
        return this.mailTemplates;
    }

    public void setMailTemplates(Set<MailTemplate> mailTemplates) {
        this.mailTemplates = mailTemplates;
    }

    public ReportTemplate mailTemplates(Set<MailTemplate> mailTemplates) {
        this.setMailTemplates(mailTemplates);
        return this;
    }

    public ReportTemplate addMailTemplate(MailTemplate mailTemplate) {
        this.mailTemplates.add(mailTemplate);
        return this;
    }

    public ReportTemplate removeMailTemplate(MailTemplate mailTemplate) {
        this.mailTemplates.remove(mailTemplate);
        return this;
    }

    public Set<ReportDefine> getReportDefines() {
        return this.reportDefines;
    }

    public void setReportDefines(Set<ReportDefine> reportDefines) {
        this.reportDefines = reportDefines;
    }

    public ReportTemplate reportDefines(Set<ReportDefine> reportDefines) {
        this.setReportDefines(reportDefines);
        return this;
    }

    public ReportTemplate addReportDefine(ReportDefine reportDefine) {
        this.reportDefines.add(reportDefine);
        return this;
    }

    public ReportTemplate removeReportDefine(ReportDefine reportDefine) {
        this.reportDefines.remove(reportDefine);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReportTemplate)) {
            return false;
        }
        return getId() != null && getId().equals(((ReportTemplate) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportTemplate{" +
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
            "}";
    }
}
