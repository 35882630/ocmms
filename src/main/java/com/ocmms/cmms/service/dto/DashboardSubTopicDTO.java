package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ChartType;
import com.ocmms.cmms.domain.enumeration.PeriodType;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DashboardSubTopic} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DashboardSubTopicDTO implements Serializable {

    private Long id;

    private String department;

    private String title;

    private String subTopic;

    private String description;

    private Integer sequence;

    private Integer periodCount;

    private String uom;

    private String format;

    private String legend;

    private Boolean enabled;

    private String serviceClass;

    private PeriodType periodType;

    private ChartType chartType;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    private DashboardTopicDTO dashboardTopic;

    private OrganizationMemberDTO owner;

    private OtTagConfigurationDTO otTagName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubTopic() {
        return subTopic;
    }

    public void setSubTopic(String subTopic) {
        this.subTopic = subTopic;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSequence() {
        return sequence;
    }

    public void setSequence(Integer sequence) {
        this.sequence = sequence;
    }

    public Integer getPeriodCount() {
        return periodCount;
    }

    public void setPeriodCount(Integer periodCount) {
        this.periodCount = periodCount;
    }

    public String getUom() {
        return uom;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getLegend() {
        return legend;
    }

    public void setLegend(String legend) {
        this.legend = legend;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getServiceClass() {
        return serviceClass;
    }

    public void setServiceClass(String serviceClass) {
        this.serviceClass = serviceClass;
    }

    public PeriodType getPeriodType() {
        return periodType;
    }

    public void setPeriodType(PeriodType periodType) {
        this.periodType = periodType;
    }

    public ChartType getChartType() {
        return chartType;
    }

    public void setChartType(ChartType chartType) {
        this.chartType = chartType;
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

    public DashboardTopicDTO getDashboardTopic() {
        return dashboardTopic;
    }

    public void setDashboardTopic(DashboardTopicDTO dashboardTopic) {
        this.dashboardTopic = dashboardTopic;
    }

    public OrganizationMemberDTO getOwner() {
        return owner;
    }

    public void setOwner(OrganizationMemberDTO owner) {
        this.owner = owner;
    }

    public OtTagConfigurationDTO getOtTagName() {
        return otTagName;
    }

    public void setOtTagName(OtTagConfigurationDTO otTagName) {
        this.otTagName = otTagName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DashboardSubTopicDTO)) {
            return false;
        }

        DashboardSubTopicDTO dashboardSubTopicDTO = (DashboardSubTopicDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, dashboardSubTopicDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DashboardSubTopicDTO{" +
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
            ", dashboardTopic=" + getDashboardTopic() +
            ", owner=" + getOwner() +
            ", otTagName=" + getOtTagName() +
            "}";
    }
}
