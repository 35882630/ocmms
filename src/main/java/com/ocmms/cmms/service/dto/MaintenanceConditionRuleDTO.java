package com.ocmms.cmms.service.dto;

import com.ocmms.cmms.domain.enumeration.ConditionComparisonOperator;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.MaintenanceConditionRule} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceConditionRuleDTO implements Serializable {

    private Long id;

    @NotNull
    private String ruleCode;

    @NotNull
    private String name;

    @NotNull
    private String monitoredParameter;

    @NotNull
    private ConditionComparisonOperator comparisonOperator;

    @NotNull
    private BigDecimal thresholdValue;

    private BigDecimal upperThresholdValue;

    private Integer persistenceMinutes;

    @NotNull
    private Boolean enabled;

    @Lob
    private String memo;

    private String createdBy;

    private Instant createdDate;

    private String lastModifiedBy;

    private Instant lastModifiedDate;

    @NotNull
    private MaintenanceStandardDTO standard;

    private OtTagConfigurationDTO otTagConfiguration;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRuleCode() {
        return ruleCode;
    }

    public void setRuleCode(String ruleCode) {
        this.ruleCode = ruleCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMonitoredParameter() {
        return monitoredParameter;
    }

    public void setMonitoredParameter(String monitoredParameter) {
        this.monitoredParameter = monitoredParameter;
    }

    public ConditionComparisonOperator getComparisonOperator() {
        return comparisonOperator;
    }

    public void setComparisonOperator(ConditionComparisonOperator comparisonOperator) {
        this.comparisonOperator = comparisonOperator;
    }

    public BigDecimal getThresholdValue() {
        return thresholdValue;
    }

    public void setThresholdValue(BigDecimal thresholdValue) {
        this.thresholdValue = thresholdValue;
    }

    public BigDecimal getUpperThresholdValue() {
        return upperThresholdValue;
    }

    public void setUpperThresholdValue(BigDecimal upperThresholdValue) {
        this.upperThresholdValue = upperThresholdValue;
    }

    public Integer getPersistenceMinutes() {
        return persistenceMinutes;
    }

    public void setPersistenceMinutes(Integer persistenceMinutes) {
        this.persistenceMinutes = persistenceMinutes;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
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

    public MaintenanceStandardDTO getStandard() {
        return standard;
    }

    public void setStandard(MaintenanceStandardDTO standard) {
        this.standard = standard;
    }

    public OtTagConfigurationDTO getOtTagConfiguration() {
        return otTagConfiguration;
    }

    public void setOtTagConfiguration(OtTagConfigurationDTO otTagConfiguration) {
        this.otTagConfiguration = otTagConfiguration;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceConditionRuleDTO)) {
            return false;
        }

        MaintenanceConditionRuleDTO maintenanceConditionRuleDTO = (MaintenanceConditionRuleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, maintenanceConditionRuleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceConditionRuleDTO{" +
            "id=" + getId() +
            ", ruleCode='" + getRuleCode() + "'" +
            ", name='" + getName() + "'" +
            ", monitoredParameter='" + getMonitoredParameter() + "'" +
            ", comparisonOperator='" + getComparisonOperator() + "'" +
            ", thresholdValue=" + getThresholdValue() +
            ", upperThresholdValue=" + getUpperThresholdValue() +
            ", persistenceMinutes=" + getPersistenceMinutes() +
            ", enabled='" + getEnabled() + "'" +
            ", memo='" + getMemo() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", standard=" + getStandard() +
            ", otTagConfiguration=" + getOtTagConfiguration() +
            "}";
    }
}
