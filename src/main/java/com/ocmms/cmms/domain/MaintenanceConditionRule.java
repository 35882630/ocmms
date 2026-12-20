package com.ocmms.cmms.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ocmms.cmms.domain.enumeration.ConditionComparisonOperator;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.data.domain.Persistable;

/**
 * A MaintenanceConditionRule.
 */
@Entity
@Table(name = "maintenance_condition_rule")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@JsonIgnoreProperties(value = { "new" })
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MaintenanceConditionRule extends AbstractAuditingEntity<Long> implements Serializable, Persistable<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "rule_code", nullable = false, unique = true)
    private String ruleCode;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "monitored_parameter", nullable = false)
    private String monitoredParameter;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "comparison_operator", nullable = false)
    private ConditionComparisonOperator comparisonOperator;

    @NotNull
    @Column(name = "threshold_value", precision = 21, scale = 2, nullable = false)
    private BigDecimal thresholdValue;

    @Column(name = "upper_threshold_value", precision = 21, scale = 2)
    private BigDecimal upperThresholdValue;

    @Column(name = "persistence_minutes")
    private Integer persistenceMinutes;

    @NotNull
    @Column(name = "enabled", nullable = false)
    private Boolean enabled;

    @Lob
    @Column(name = "memo")
    private String memo;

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

    @ManyToOne(optional = false)
    @NotNull
    private MaintenanceStandard standard;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "dataSource" }, allowSetters = true)
    private OtTagConfiguration otTagConfiguration;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MaintenanceConditionRule id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRuleCode() {
        return this.ruleCode;
    }

    public MaintenanceConditionRule ruleCode(String ruleCode) {
        this.setRuleCode(ruleCode);
        return this;
    }

    public void setRuleCode(String ruleCode) {
        this.ruleCode = ruleCode;
    }

    public String getName() {
        return this.name;
    }

    public MaintenanceConditionRule name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMonitoredParameter() {
        return this.monitoredParameter;
    }

    public MaintenanceConditionRule monitoredParameter(String monitoredParameter) {
        this.setMonitoredParameter(monitoredParameter);
        return this;
    }

    public void setMonitoredParameter(String monitoredParameter) {
        this.monitoredParameter = monitoredParameter;
    }

    public ConditionComparisonOperator getComparisonOperator() {
        return this.comparisonOperator;
    }

    public MaintenanceConditionRule comparisonOperator(ConditionComparisonOperator comparisonOperator) {
        this.setComparisonOperator(comparisonOperator);
        return this;
    }

    public void setComparisonOperator(ConditionComparisonOperator comparisonOperator) {
        this.comparisonOperator = comparisonOperator;
    }

    public BigDecimal getThresholdValue() {
        return this.thresholdValue;
    }

    public MaintenanceConditionRule thresholdValue(BigDecimal thresholdValue) {
        this.setThresholdValue(thresholdValue);
        return this;
    }

    public void setThresholdValue(BigDecimal thresholdValue) {
        this.thresholdValue = thresholdValue;
    }

    public BigDecimal getUpperThresholdValue() {
        return this.upperThresholdValue;
    }

    public MaintenanceConditionRule upperThresholdValue(BigDecimal upperThresholdValue) {
        this.setUpperThresholdValue(upperThresholdValue);
        return this;
    }

    public void setUpperThresholdValue(BigDecimal upperThresholdValue) {
        this.upperThresholdValue = upperThresholdValue;
    }

    public Integer getPersistenceMinutes() {
        return this.persistenceMinutes;
    }

    public MaintenanceConditionRule persistenceMinutes(Integer persistenceMinutes) {
        this.setPersistenceMinutes(persistenceMinutes);
        return this;
    }

    public void setPersistenceMinutes(Integer persistenceMinutes) {
        this.persistenceMinutes = persistenceMinutes;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public MaintenanceConditionRule enabled(Boolean enabled) {
        this.setEnabled(enabled);
        return this;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getMemo() {
        return this.memo;
    }

    public MaintenanceConditionRule memo(String memo) {
        this.setMemo(memo);
        return this;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MaintenanceConditionRule createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MaintenanceConditionRule createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public MaintenanceConditionRule lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public MaintenanceConditionRule lastModifiedDate(Instant lastModifiedDate) {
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

    public MaintenanceConditionRule setIsPersisted() {
        this.isPersisted = true;
        return this;
    }

    public MaintenanceStandard getStandard() {
        return this.standard;
    }

    public void setStandard(MaintenanceStandard maintenanceStandard) {
        this.standard = maintenanceStandard;
    }

    public MaintenanceConditionRule standard(MaintenanceStandard maintenanceStandard) {
        this.setStandard(maintenanceStandard);
        return this;
    }

    public OtTagConfiguration getOtTagConfiguration() {
        return this.otTagConfiguration;
    }

    public void setOtTagConfiguration(OtTagConfiguration otTagConfiguration) {
        this.otTagConfiguration = otTagConfiguration;
    }

    public MaintenanceConditionRule otTagConfiguration(OtTagConfiguration otTagConfiguration) {
        this.setOtTagConfiguration(otTagConfiguration);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MaintenanceConditionRule)) {
            return false;
        }
        return getId() != null && getId().equals(((MaintenanceConditionRule) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MaintenanceConditionRule{" +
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
            "}";
    }
}
