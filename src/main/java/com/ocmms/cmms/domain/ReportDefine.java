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
 * A ReportDefine.
 */
@Entity
@Table(name = "report_define")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportDefine extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "parameters")
    private String parameters;

    @Column(name = "title")
    private String title;

    @Column(name = "entity_name")
    private String entityName;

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

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "reportDefines")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "mailTemplates", "reportDefines" }, allowSetters = true)
    private Set<ReportTemplate> reportTemplates = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ReportDefine id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public ReportDefine name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParameters() {
        return this.parameters;
    }

    public ReportDefine parameters(String parameters) {
        this.setParameters(parameters);
        return this;
    }

    public void setParameters(String parameters) {
        this.parameters = parameters;
    }

    public String getTitle() {
        return this.title;
    }

    public ReportDefine title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEntityName() {
        return this.entityName;
    }

    public ReportDefine entityName(String entityName) {
        this.setEntityName(entityName);
        return this;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public ReportDefine createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public ReportDefine createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public ReportDefine lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public ReportDefine lastModifiedDate(Instant lastModifiedDate) {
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

    public ReportDefine setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public Set<ReportTemplate> getReportTemplates() {
        return this.reportTemplates;
    }

    public void setReportTemplates(Set<ReportTemplate> reportTemplates) {
        if (this.reportTemplates != null) {
            this.reportTemplates.forEach(i -> i.removeReportDefine(this));
        }
        if (reportTemplates != null) {
            reportTemplates.forEach(i -> i.addReportDefine(this));
        }
        this.reportTemplates = reportTemplates;
    }

    public ReportDefine reportTemplates(Set<ReportTemplate> reportTemplates) {
        this.setReportTemplates(reportTemplates);
        return this;
    }

    public ReportDefine addReportTemplate(ReportTemplate reportTemplate) {
        this.reportTemplates.add(reportTemplate);
        reportTemplate.getReportDefines().add(this);
        return this;
    }

    public ReportDefine removeReportTemplate(ReportTemplate reportTemplate) {
        this.reportTemplates.remove(reportTemplate);
        reportTemplate.getReportDefines().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReportDefine)) {
            return false;
        }
        return getId() != null && getId().equals(((ReportDefine) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportDefine{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", parameters='" + getParameters() + "'" +
            ", title='" + getTitle() + "'" +
            ", entityName='" + getEntityName() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
