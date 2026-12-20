package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ChartType;
import com.ocmms.cmms.domain.enumeration.PeriodType;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A DashboardSubTopic.
 */
@Entity
@Table(name = "dashboard_sub_topic")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DashboardSubTopic extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "department")
    private String department;

    @Column(name = "title")
    private String title;

    @Column(name = "sub_topic")
    private String subTopic;

    @Column(name = "description")
    private String description;

    @Column(name = "sequence")
    private Integer sequence;

    @Column(name = "period_count")
    private Integer periodCount;

    @Column(name = "uom")
    private String uom;

    @Column(name = "format")
    private String format;

    @Column(name = "legend")
    private String legend;

    @Column(name = "enabled")
    private Boolean enabled;

    @Column(name = "service_class")
    private String serviceClass;

    @Enumerated(EnumType.STRING)
    @Column(name = "period_type")
    private PeriodType periodType;

    @Enumerated(EnumType.STRING)
    @Column(name = "chart_type")
    private ChartType chartType;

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

    @ManyToOne(fetch = FetchType.LAZY)
    private DashboardTopic dashboardTopic;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "organization" }, allowSetters = true)
    private OrganizationMember owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dataSource" }, allowSetters = true)
    private OtTagConfiguration otTagName;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DashboardSubTopic id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartment() {
        return this.department;
    }

    public DashboardSubTopic department(String department) {
        this.setDepartment(department);
        return this;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getTitle() {
        return this.title;
    }

    public DashboardSubTopic title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubTopic() {
        return this.subTopic;
    }

    public DashboardSubTopic subTopic(String subTopic) {
        this.setSubTopic(subTopic);
        return this;
    }

    public void setSubTopic(String subTopic) {
        this.subTopic = subTopic;
    }

    public String getDescription() {
        return this.description;
    }

    public DashboardSubTopic description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSequence() {
        return this.sequence;
    }

    public DashboardSubTopic sequence(Integer sequence) {
        this.setSequence(sequence);
        return this;
    }

    public void setSequence(Integer sequence) {
        this.sequence = sequence;
    }

    public Integer getPeriodCount() {
        return this.periodCount;
    }

    public DashboardSubTopic periodCount(Integer periodCount) {
        this.setPeriodCount(periodCount);
        return this;
    }

    public void setPeriodCount(Integer periodCount) {
        this.periodCount = periodCount;
    }

    public String getUom() {
        return this.uom;
    }

    public DashboardSubTopic uom(String uom) {
        this.setUom(uom);
        return this;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getFormat() {
        return this.format;
    }

    public DashboardSubTopic format(String format) {
        this.setFormat(format);
        return this;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getLegend() {
        return this.legend;
    }

    public DashboardSubTopic legend(String legend) {
        this.setLegend(legend);
        return this;
    }

    public void setLegend(String legend) {
        this.legend = legend;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public DashboardSubTopic enabled(Boolean enabled) {
        this.setEnabled(enabled);
        return this;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getServiceClass() {
        return this.serviceClass;
    }

    public DashboardSubTopic serviceClass(String serviceClass) {
        this.setServiceClass(serviceClass);
        return this;
    }

    public void setServiceClass(String serviceClass) {
        this.serviceClass = serviceClass;
    }

    public PeriodType getPeriodType() {
        return this.periodType;
    }

    public DashboardSubTopic periodType(PeriodType periodType) {
        this.setPeriodType(periodType);
        return this;
    }

    public void setPeriodType(PeriodType periodType) {
        this.periodType = periodType;
    }

    public ChartType getChartType() {
        return this.chartType;
    }

    public DashboardSubTopic chartType(ChartType chartType) {
        this.setChartType(chartType);
        return this;
    }

    public void setChartType(ChartType chartType) {
        this.chartType = chartType;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public DashboardSubTopic createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public DashboardSubTopic createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public DashboardSubTopic lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public DashboardSubTopic lastModifiedDate(Instant lastModifiedDate) {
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

    public DashboardSubTopic setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public DashboardTopic getDashboardTopic() {
        return this.dashboardTopic;
    }

    public void setDashboardTopic(DashboardTopic dashboardTopic) {
        this.dashboardTopic = dashboardTopic;
    }

    public DashboardSubTopic dashboardTopic(DashboardTopic dashboardTopic) {
        this.setDashboardTopic(dashboardTopic);
        return this;
    }

    public OrganizationMember getOwner() {
        return this.owner;
    }

    public void setOwner(OrganizationMember organizationMember) {
        this.owner = organizationMember;
    }

    public DashboardSubTopic owner(OrganizationMember organizationMember) {
        this.setOwner(organizationMember);
        return this;
    }

    public OtTagConfiguration getOtTagName() {
        return this.otTagName;
    }

    public void setOtTagName(OtTagConfiguration otTagConfiguration) {
        this.otTagName = otTagConfiguration;
    }

    public DashboardSubTopic otTagName(OtTagConfiguration otTagConfiguration) {
        this.setOtTagName(otTagConfiguration);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DashboardSubTopic)) {
            return false;
        }
        return getId() != null && getId().equals(((DashboardSubTopic) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DashboardSubTopic{" +
            "id=" + getId() +
            ", department='" + getDepartment() + "'" +
            ", title='" + getTitle() + "'" +
            ", subTopic='" + getSubTopic() + "'" +
            ", description='" + getDescription() + "'" +
            ", sequence=" + getSequence() +
            ", periodCount=" + getPeriodCount() +
            ", uom='" + getUom() + "'" +
            ", format='" + getFormat() + "'" +
            ", legend='" + getLegend() + "'" +
            ", enabled='" + getEnabled() + "'" +
            ", serviceClass='" + getServiceClass() + "'" +
            ", periodType='" + getPeriodType() + "'" +
            ", chartType='" + getChartType() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
